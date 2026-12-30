package org.nsoft.hse.process;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilderFactory;

import org.adempiere.model.GenericPO;
import org.compiere.model.MSysConfig;
import org.compiere.model.PO;
import org.compiere.model.Query;
import org.compiere.process.SvrProcess;
import org.compiere.util.DB;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/** Untuk Scheduler: ambil prakiraan dan peringatan dini BMKG ke HSE_WeatherLocation. */
public class FetchWeather extends SvrProcess {
	private static final String FORECAST_URL = "https://www.bmkg.go.id/publik/cuaca/{code}";
	private static final String WARNING_URL = "https://www.bmkg.go.id/alerts/nowcast/id";

	private record Warning(String text, Instant expires, List<double[][]> polygons) {}

	@Override
	protected void prepare() {}

	@Override
	protected String doIt() throws Exception {
		List<PO> locations = new Query(getCtx(), "HSE_WeatherLocation", "AD_Client_ID=?", get_TrxName())
				.setParameters(getAD_Client_ID()).setOnlyActiveRecords(true).list();
		if (locations.isEmpty())
			return "Belum ada lokasi cuaca";
		List<Warning> warnings = null;
		String warningError = null;
		try {
			warnings = warnings();
		} catch (Exception e) {
			warningError = "Peringatan dini gagal diambil: " + e.getMessage();
		}
		int failed = 0;
		for (PO location : locations) {
			List<String> errors = new ArrayList<>();
			try {
				forecast(location);
			} catch (Exception e) {
				errors.add("Prakiraan gagal diambil: " + e.getMessage());
			}
			if (warningError != null)
				errors.add(warningError);
			else
				applyWarnings(location, warnings, errors);
			location.set_ValueOfColumn("FetchError", errors.isEmpty() ? null : String.join("; ", errors));
			location.saveEx();
			record(location, errors);
			if (!errors.isEmpty()) {
				failed++;
				addLog(location.get_ValueAsString("Name") + ": " + String.join("; ", errors));
			}
		}
		purge();
		return "Lokasi diperbarui: " + locations.size() + ", bermasalah: " + failed;
	}

	/** Tambah riwayat hanya bila cuaca, status/teks peringatan, atau kondisi error berubah. */
	private void record(PO location, List<String> errors) {
		boolean forecastOk = errors.stream().noneMatch(e -> e.startsWith("Prakiraan"));
		boolean warningOk = errors.stream().noneMatch(e -> e.startsWith("Peringatan") || e.startsWith("Koordinat"));
		String desc = forecastOk ? location.get_ValueAsString("WeatherDesc") : "";
		String warning = warningOk ? location.get_ValueAsString("WarningText") : "";
		String status = !warningOk ? "UK" : warning.isEmpty() ? "NW" : "WR";
		String error = String.join("; ", errors);
		PO last = new Query(getCtx(), "HSE_WeatherLocationDetail", "HSE_WeatherLocation_ID=?", get_TrxName())
				.setParameters(location.get_ID()).setOrderBy("CheckedAt DESC, HSE_WeatherLocationDetail_ID DESC").first();
		if (last != null && desc.equals(text(last, "WeatherDesc")) && warning.equals(text(last, "WarningText"))
				&& status.equals(text(last, "WeatherStatus")) && error.isEmpty() == text(last, "FetchError").isEmpty())
			return;
		GenericPO row = new GenericPO("HSE_WeatherLocationDetail", getCtx(), 0, get_TrxName());
		row.setAD_Org_ID(location.getAD_Org_ID());
		row.set_ValueOfColumn("HSE_WeatherLocation_ID", location.get_ID());
		row.set_ValueOfColumn("CheckedAt", new Timestamp(System.currentTimeMillis()));
		row.set_ValueOfColumn("WeatherStatus", status);
		row.set_ValueOfColumn("WeatherDesc", desc);
		row.set_ValueOfColumn("WarningText", warning);
		row.set_ValueOfColumn("FetchError", error);
		if (forecastOk) {
			row.set_ValueOfColumn("Temperature", location.get_Value("Temperature"));
			row.set_ValueOfColumn("WindSpeed", location.get_Value("WindSpeed"));
		}
		row.saveEx();
	}

	private static String text(PO po, String column) {
		Object value = po.get_Value(column);
		return value == null ? "" : value.toString();
	}

	private void purge() {
		int days = MSysConfig.getIntValue("HSE_WEATHER_HISTORY_DAYS", 365, getAD_Client_ID());
		if (days <= 0) // 0 = simpan selamanya
			return;
		DB.executeUpdateEx("DELETE FROM HSE_WeatherLocationDetail WHERE AD_Client_ID=? AND CheckedAt<?",
				new Object[] { getAD_Client_ID(), Timestamp.from(Instant.now().minus(Duration.ofDays(days))) },
				get_TrxName());
	}

	private void forecast(PO location) throws Exception {
		String url = MSysConfig.getValue("HSE_BMKG_FORECAST_URL", FORECAST_URL, getAD_Client_ID())
				.replace("{code}", location.get_ValueAsString("AreaCode").trim());
		JsonObject root = JsonParser.parseString(new String(get(url), StandardCharsets.UTF_8)).getAsJsonObject();
		JsonObject place = root.getAsJsonObject("lokasi");
		ZoneId zone = ZoneId.of(place.has("timezone") ? place.get("timezone").getAsString() : "Asia/Jakarta");
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM HH:mm").withZone(zone);
		Instant now = Instant.now();
		JsonObject current = null;
		Instant currentTime = null;
		StringBuilder next = new StringBuilder();
		for (JsonElement day : root.getAsJsonArray("data").get(0).getAsJsonObject().getAsJsonArray("cuaca")) {
			for (JsonElement element : (JsonArray) day) {
				JsonObject item = element.getAsJsonObject();
				Instant time = time(item);
				if (time.isBefore(now.minus(Duration.ofMinutes(90))) || time.isAfter(now.plus(Duration.ofHours(24))))
					continue;
				if (current == null) {
					current = item;
					currentTime = time;
				}
				next.append(format.format(time)).append("  ").append(item.get("weather_desc").getAsString())
						.append(", angin ").append(item.get("ws").getAsString()).append(" km/jam\n");
			}
		}
		if (current == null)
			throw new IOException("tidak ada prakiraan untuk 24 jam ke depan");
		location.set_ValueOfColumn("Latitude", place.get("lat").getAsBigDecimal());
		location.set_ValueOfColumn("Longitude", place.get("lon").getAsBigDecimal());
		location.set_ValueOfColumn("WeatherDesc", current.get("weather_desc").getAsString());
		location.set_ValueOfColumn("Temperature", current.get("t").getAsBigDecimal());
		location.set_ValueOfColumn("WindSpeed", current.get("ws").getAsBigDecimal());
		location.set_ValueOfColumn("ForecastTime", Timestamp.from(currentTime));
		location.set_ValueOfColumn("Forecast", next.toString().trim());
		location.set_ValueOfColumn("FetchedAt", Timestamp.from(now));
	}

	private static Instant time(JsonObject item) {
		if (item.has("datetime"))
			return Instant.parse(item.get("datetime").getAsString());
		return Instant.parse(item.get("utc_datetime").getAsString().replace(' ', 'T') + "Z");
	}

	private void applyWarnings(PO location, List<Warning> warnings, List<String> errors) {
		BigDecimal lat = (BigDecimal) location.get_Value("Latitude");
		BigDecimal lon = (BigDecimal) location.get_Value("Longitude");
		if (lat == null || lon == null || (lat.signum() == 0 && lon.signum() == 0)) {
			errors.add("Koordinat kosong, peringatan dini belum bisa dicek");
			return;
		}
		List<String> texts = new ArrayList<>();
		Instant expires = null;
		for (Warning warning : warnings) {
			if (warning.polygons().stream().noneMatch(p -> contains(p, lat.doubleValue(), lon.doubleValue())))
				continue;
			texts.add(warning.text());
			if (expires == null || warning.expires().isAfter(expires))
				expires = warning.expires();
		}
		location.set_ValueOfColumn("WarningText", texts.isEmpty() ? null : String.join("\n\n", texts));
		location.set_ValueOfColumn("WarningExpires", expires == null ? null : Timestamp.from(expires));
		location.set_ValueOfColumn("WarningCheckedAt", Timestamp.from(Instant.now()));
	}

	/** Semua peringatan aktif. Gagal satu detail berarti gagal semua, supaya tidak dianggap aman. */
	private List<Warning> warnings() throws Exception {
		List<Warning> result = new ArrayList<>();
		NodeList items = xml(get(WARNING_URL)).getElementsByTagName("item");
		for (int i = 0; i < items.getLength(); i++) {
			String link = text((Element) items.item(i), "link");
			if (!link.startsWith("https://www.bmkg.go.id/"))
				throw new IOException("tautan peringatan tidak dikenal: " + link);
			Document cap = xml(get(link));
			Element root = cap.getDocumentElement();
			Instant expires = OffsetDateTime.parse(text(root, "expires")).toInstant();
			if (expires.isBefore(Instant.now()))
				continue;
			List<double[][]> polygons = new ArrayList<>();
			NodeList nodes = cap.getElementsByTagName("polygon");
			for (int p = 0; p < nodes.getLength(); p++) {
				String[] pairs = nodes.item(p).getTextContent().trim().split("\\s+");
				double[][] polygon = new double[pairs.length][];
				for (int k = 0; k < pairs.length; k++) {
					String[] point = pairs[k].split(",");
					polygon[k] = new double[] { Double.parseDouble(point[0]), Double.parseDouble(point[1]) };
				}
				polygons.add(polygon);
			}
			result.add(new Warning(text(root, "headline") + ". " + text(root, "description"), expires, polygons));
		}
		return result;
	}

	/** Ray casting; titik berformat {lat, lon}. */
	private static boolean contains(double[][] polygon, double lat, double lon) {
		boolean inside = false;
		for (int i = 0, j = polygon.length - 1; i < polygon.length; j = i++) {
			double[] a = polygon[i], b = polygon[j];
			if ((a[0] > lat) != (b[0] > lat) && lon < (b[1] - a[1]) * (lat - a[0]) / (b[0] - a[0]) + a[1])
				inside = !inside;
		}
		return inside;
	}

	private static String text(Element parent, String tag) throws IOException {
		NodeList nodes = parent.getElementsByTagName(tag);
		if (nodes.getLength() == 0)
			throw new IOException("elemen " + tag + " tidak ada");
		return nodes.item(0).getTextContent().trim();
	}

	private static Document xml(byte[] bytes) throws Exception {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
		return factory.newDocumentBuilder().parse(new ByteArrayInputStream(bytes));
	}

	private static byte[] get(String url) throws Exception {
		Thread.sleep(1100); // batas BMKG: 60 permintaan per menit per IP
		HttpURLConnection connection = (HttpURLConnection) URI.create(url).toURL().openConnection();
		connection.setConnectTimeout(10000);
		connection.setReadTimeout(20000);
		connection.setRequestProperty("User-Agent", "org.nsoft.hse");
		int code = connection.getResponseCode();
		if (code != 200)
			throw new IOException("HTTP " + code + " " + url);
		try (InputStream in = connection.getInputStream()) {
			return in.readAllBytes();
		}
	}
}
