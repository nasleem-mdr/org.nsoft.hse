package org.nsoft.hse.model;

import java.sql.Timestamp;
import java.time.Duration;
import java.util.List;

import org.adempiere.model.GenericPO;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.Query;
import org.compiere.util.DB;

/** Salin cuaca terkini (data lokal hasil fetch BMKG) ke transaksi. Tidak pernah memblokir perubahan status. */
final class MWeatherSnapshot {
	private static final String TABLE = "HSE_WeatherSnapshot";

	private MWeatherSnapshot() {}

	static void capture(MHSE doc, String status) {
		String parent = doc.get_TableName();
		boolean permit = "HSE_Permit".equals(parent) && ("SB".equals(status) || "AC".equals(status) || "SP".equals(status)
				|| "CR".equals(status) || "CL".equals(status));
		boolean incident = "HSE_Incident".equals(parent) && "RP".equals(status);
		// HSE_Setup belum dijalankan ulang: lewati
		if ((!permit && !incident) || MTable.get(doc.getCtx(), TABLE) == null)
			return;
		Timestamp now = new Timestamp(System.currentTimeMillis());
		Timestamp event = incident ? (Timestamp) doc.get_Value("EventDate") : null;
		if (event != null && older(event, now, Duration.ofHours(3))) {
			save(doc, status, now, null, "Kejadian lebih dari 3 jam sebelum dilaporkan. Lihat snapshot pada PTW.");
			return;
		}
		List<PO> locations = locations(doc, "HSE_WorkReference_ID=?", doc.get_ValueAsInt("HSE_WorkReference_ID"));
		if (locations.isEmpty())
			locations = locations(doc, "COALESCE(HSE_WorkReference_ID,0)=?", 0);
		if (locations.isEmpty())
			save(doc, status, now, null, "Lokasi cuaca belum dikonfigurasi");
		for (PO location : locations)
			save(doc, status, now, location, null);
	}

	static void delete(MHSE doc) {
		String parent = doc.get_TableName();
		if (("HSE_Permit".equals(parent) || "HSE_Incident".equals(parent)) && MTable.get(doc.getCtx(), TABLE) != null)
			DB.executeUpdateEx("DELETE FROM " + TABLE + " WHERE " + parent + "_ID=?", new Object[] { doc.get_ID() },
					doc.get_TrxName());
	}

	private static List<PO> locations(MHSE doc, String where, int workReference) {
		return new Query(doc.getCtx(), "HSE_WeatherLocation", "AD_Client_ID=? AND AD_Org_ID IN (0,?) AND " + where,
				doc.get_TrxName()).setParameters(doc.getAD_Client_ID(), doc.getAD_Org_ID(), workReference)
				.setOnlyActiveRecords(true).list();
	}

	private static boolean older(Timestamp value, Timestamp now, Duration limit) {
		return value == null || now.getTime() - value.getTime() > limit.toMillis();
	}

	private static void save(MHSE doc, String status, Timestamp now, PO location, String note) {
		GenericPO row = new GenericPO(TABLE, doc.getCtx(), 0, doc.get_TrxName());
		row.setAD_Org_ID(doc.getAD_Org_ID());
		row.set_ValueOfColumn(doc.get_TableName() + "_ID", doc.get_ID());
		row.set_ValueOfColumn("SnapshotStatus", status);
		row.set_ValueOfColumn("Note", note);
		String weather = "UK";
		if (location != null) {
			row.set_ValueOfColumn("LocationName", location.get_ValueAsString("Name"));
			Timestamp fetched = (Timestamp) location.get_Value("FetchedAt");
			Timestamp checked = (Timestamp) location.get_Value("WarningCheckedAt");
			Timestamp expires = (Timestamp) location.get_Value("WarningExpires");
			row.set_ValueOfColumn("FetchedAt", fetched);
			row.set_ValueOfColumn("WarningCheckedAt", checked);
			// Data basi tidak disalin sebagai kondisi saat itu
			if (!older(fetched, now, Duration.ofHours(13)))
				for (String column : new String[] { "WeatherDesc", "Temperature", "WindSpeed", "ForecastTime" })
					row.set_ValueOfColumn(column, location.get_Value(column));
			String warning = location.get_ValueAsString("WarningText");
			if (!warning.isBlank() && (expires == null || expires.after(now))) {
				weather = "WR";
				row.set_ValueOfColumn("WarningText", warning);
			} else if (!older(checked, now, Duration.ofHours(1))) {
				weather = "NW";
			}
		}
		row.set_ValueOfColumn("WeatherStatus", weather);
		row.saveEx();
	}
}
