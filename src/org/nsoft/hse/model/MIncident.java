package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.compiere.model.PO;
import org.compiere.model.Query;
import org.compiere.util.DB;

public class MIncident extends MHSEWorkflowDoc {
	private static final long serialVersionUID = 1L;

	public MIncident(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MIncident(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MIncident(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_Incident"; }

	/** Penanganan dikerjakan saat Draft; workflow menyetujui penutupan. */
	@Override public List<Step> steps() { return List.of(new Step("HSE Manager", "PA", null)); }
	@Override protected String initialStatus() { return "RP"; }
	@Override protected String completedStatus() { return "CL"; }
	@Override protected String rejectedStatus() { return "VF"; }

	@Override
	protected Map<String, List<String>> manualFlow() {
		return Map.of("RP", List.of("AS"), "AS", List.of("IN"), "IN", List.of("AO"),
				"AO", List.of("VF"), "VF", List.of("AO"));
	}

	private static final String[] SNAPSHOTS = { "HSE_IncidentEquipment", "HSE_IncidentChecklist", "HSE_IncidentHIRAReview" };

	/** Hapus salinan PTW lama; ditolak bila investigator sudah menilai barisnya. */
	public void clearPermitSnapshot() {
		check(count("SELECT (SELECT COUNT(*) FROM HSE_IncidentEquipment WHERE HSE_Incident_ID=? AND (IsInvolved='Y' OR Note IS NOT NULL))"
				+ " + (SELECT COUNT(*) FROM HSE_IncidentChecklist WHERE HSE_Incident_ID=? AND Note IS NOT NULL)"
				+ " + (SELECT COUNT(*) FROM HSE_IncidentHIRAReview WHERE HSE_Incident_ID=? AND (ReviewResult IS NOT NULL OR Note IS NOT NULL))"
				+ " + (SELECT COUNT(*) FROM HSE_IncidentPerson WHERE HSE_Incident_ID=? AND IsFromPermit='Y' AND (PersonRole<>'PT' OR Note IS NOT NULL))",
				get_ID(), get_ID(), get_ID(), get_ID()) == 0,
				"Data PTW sudah dinilai investigator. Kosongkan penilaiannya dulu sebelum memuat ulang atau mengganti PTW");
		for (String table : SNAPSHOTS)
			DB.executeUpdateEx("DELETE FROM " + table + " WHERE HSE_Incident_ID=?", new Object[] { get_ID() }, get_TrxName());
		DB.executeUpdateEx("DELETE FROM HSE_IncidentPerson WHERE HSE_Incident_ID=? AND IsFromPermit='Y'",
				new Object[] { get_ID() }, get_TrxName());
	}

	private static final Set<String> LOADABLE = Set.of("RP", "AS", "IN");

	public record LoadResult(String summary, List<String> warnings) {}

	/** Salin personel, alat, checklist dan bahaya HIRA/JSA dari PTW. Snapshot lama harus sudah dibersihkan. */
	public LoadResult loadPermitData() {
		check(LOADABLE.contains(status()), "Data PTW hanya bisa diambil sampai tahap Investigation");
		check(num("HSE_Permit_ID") > 0, "Pilih Permit to Work lalu simpan dulu");
		MPermit permit = new MPermit(getCtx(), num("HSE_Permit_ID"), get_TrxName());

		int equipment = 0;
		for (PO from : linesAtEvent("HSE_PermitEquipment", permit.get_ID(), time("EventDate"))) {
			copy(new MIncidentEquipment(getCtx(), 0, get_TrxName()), from);
			equipment++;
		}
		int checklist = 0;
		for (PO from : lines("HSE_PermitLine", "HSE_Permit_ID", permit.get_ID())) {
			copy(new MIncidentChecklist(getCtx(), 0, get_TrxName()), from);
			checklist++;
		}
		int hazards = 0;
		if (permit.num("HSE_HIRA_ID") > 0)
			for (PO from : lines("HSE_HIRALine", "HSE_HIRA_ID", permit.num("HSE_HIRA_ID"))) {
				copy(new MIncidentHIRAReview(getCtx(), 0, get_TrxName()), from);
				hazards++;
			}
		if (permit.num("HSE_JSA_ID") > 0)
			for (PO from : lines("HSE_JSALine", "HSE_JSA_ID", permit.num("HSE_JSA_ID"))) {
				copy(new MIncidentHIRAReview(getCtx(), 0, get_TrxName()), from);
				hazards++;
			}
		int persons = 0;
		for (PO from : linesAtEvent("HSE_PermitPersonnel", permit.get_ID(), time("EventDate"))) {
			// korban/saksi yang sudah dicatat manual tidak digandakan
			if (DB.getSQLValueEx(get_TrxName(), "SELECT COUNT(*) FROM HSE_IncidentPerson WHERE HSE_Incident_ID=?"
					+ " AND (AD_User_ID=? OR UPPER(Name)=UPPER(?))", get_ID(), from.get_ValueAsInt("AD_User_ID"),
					from.get_ValueAsString("Name")) > 0)
				continue;
			MIncidentPerson person = new MIncidentPerson(getCtx(), 0, get_TrxName());
			person.setAD_Org_ID(getAD_Org_ID());
			person.set("HSE_Incident_ID", get_ID());
			for (String c : new String[] { "Name", "AD_User_ID", "PersonnelRole", "CompanyName", "CertificateName",
					"CertificateNo", "CertificateExpiry" })
				person.set(c, from.get_Value(c));
			person.set("PersonRole", "PT");
			person.set("IsFromPermit", true);
			person.saveEx();
			persons++;
		}

		List<String> warnings = new ArrayList<>();
		Timestamp event = time("EventDate");
		Timestamp start = permit.time("StartTime"), end = permit.time("EndTime");
		if ((start != null && event.before(start)) || (end != null && event.after(end)))
			warnings.add("PERHATIAN: waktu kejadian di luar masa berlaku PTW");
		if (!str("WorkLocation").equalsIgnoreCase(permit.str("WorkLocation")))
			warnings.add("PERHATIAN: lokasi kejadian berbeda dengan lokasi PTW (" + permit.str("WorkLocation") + ")");
		return new LoadResult("Diambil: " + persons + " personel, " + equipment + " alat, " + checklist
				+ " checklist, " + hazards + " baris HIRA/JSA", warnings);
	}

	private List<PO> lines(String table, String column, int id) {
		return new Query(getCtx(), table, column + "=?", get_TrxName()).setParameters(id)
				.setOnlyActiveRecords(true).setOrderBy("SeqNo").list();
	}

	/** Alat / personel yang berlaku saat kejadian, walau sesudahnya diganti lewat Permit Change. */
	private List<PO> linesAtEvent(String table, int permitId, Timestamp event) {
		return new Query(getCtx(), table, "HSE_Permit_ID=? AND (HSE_PermitChange_ID IS NULL OR Created<=?)"
				+ " AND (IsActive='Y' OR Updated>?)", get_TrxName())
				.setParameters(permitId, event, event).setOrderBy("SeqNo").list();
	}

	private void copy(MIncidentSnapshot to, PO from) {
		to.setAD_Org_ID(getAD_Org_ID());
		to.set("HSE_Incident_ID", get_ID());
		for (String c : to.copiedColumns())
			to.set(c, from.get_Value(c));
		to.saveEx();
	}

	@Override
	protected boolean afterSave(boolean newRecord, boolean success) {
		boolean load = success && num("HSE_Permit_ID") > 0 && (newRecord || is_ValueChanged("HSE_Permit_ID"));
		boolean ok = super.afterSave(newRecord, success);
		if (ok && load)
			loadPermitData();
		return ok;
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		if (!newRecord && is_ValueChanged("HSE_Permit_ID")) {
			check(LOADABLE.contains(status()), "PTW hanya bisa diganti sampai tahap Investigation");
			clearPermitSnapshot();
		}
		// Work Reference dan HIRA mengikuti PTW
		int permitId = num("HSE_Permit_ID");
		if (permitId > 0) {
			MPermit permit = new MPermit(getCtx(), permitId, get_TrxName());
			check(permit.getAD_Client_ID() == getAD_Client_ID()
					&& (permit.str("DocStatus").equals("CO") || permit.str("DocStatus").equals("CL")),
					"PTW harus sudah disetujui");
			set("HSE_WorkReference_ID", permit.get_Value("HSE_WorkReference_ID"));
			set("HSE_HIRA_ID", permit.get_Value("HSE_HIRA_ID"));
			set("HSE_JSA_ID", permit.get_Value("HSE_JSA_ID"));
		} else {
			set("HSE_HIRA_ID", null);
			set("HSE_JSA_ID", null);
		}
		return super.beforeSave(newRecord);
	}

	private void checkPermitReview() {
		if (num("HSE_Permit_ID") <= 0) {
			check(!str("PermitExceptionReason").isEmpty(), "Pilih PTW atau isi Alasan Tanpa PTW");
			return;
		}
		check(count("SELECT COUNT(*) FROM HSE_IncidentChecklist WHERE HSE_Incident_ID=?", get_ID()) > 0,
				"Data PTW belum diambil (tombol Ambil Data PTW)");
		if (num("HSE_HIRA_ID") <= 0 && num("HSE_JSA_ID") <= 0)
			return;
		String from = "SELECT COUNT(*) FROM HSE_IncidentHIRAReview WHERE HSE_Incident_ID=? AND IsActive='Y'";
		check(count(from, get_ID()) > 0, "Review HIRA/JSA kosong, jalankan Ambil Data PTW");
		check(count(from + " AND ReviewResult IS NULL", get_ID()) == 0, "Semua baris Review HIRA/JSA wajib dinilai");
		check(count(from + " AND ReviewResult IN ('IE','NI') AND Note IS NULL", get_ID()) == 0,
				"Isi Bukti / Catatan untuk kontrol yang gagal atau tidak diterapkan");
		check(yes("IsHazardMissing") || count(from + " AND ReviewResult<>'NR'", get_ID()) > 0,
				"Tidak ada bahaya HIRA yang relevan: tandai Bahaya Tidak Ada di HIRA");
		if (yes("IsHazardMissing"))
			require("MissingHazard", "Uraian Bahaya Baru");
	}

	/** Bahaya terlewat atau kontrol gagal: revisi HIRA harus Approved setelah kejadian. */
	private String hiraRevisionError() {
		int hiraId = num("HSE_HIRA_ID");
		if (hiraId <= 0 || !(yes("IsHazardMissing")
				|| count("SELECT COUNT(*) FROM HSE_IncidentHIRAReview WHERE HSE_Incident_ID=? AND IsActive='Y' AND ReviewResult='IE'", get_ID()) > 0))
			return null;
		return count("WITH RECURSIVE r(id) AS (SELECT HSE_HIRA_ID FROM HSE_HIRA WHERE PreviousHIRA_ID=?"
				+ " UNION ALL SELECT h.HSE_HIRA_ID FROM HSE_HIRA h JOIN r ON (h.PreviousHIRA_ID=r.id))"
				+ " SELECT COUNT(*) FROM HSE_HIRA h JOIN r ON (h.HSE_HIRA_ID=r.id)"
				+ " WHERE h.HSEStatus IN ('AP','OB') AND h.DateApproved>=?", hiraId, time("EventDate")) > 0
				? null : "Revisi HIRA wajib dibuat dan Approved sebelum Incident ditutup";
	}

	private String closeError() {
		return openCapa() > 0 ? "Masih ada CAPA yang belum Closed" : hiraRevisionError();
	}

	@Override
	protected void validateData() {
		check(time("EventDate") != null && !time("EventDate").after(now()), "Waktu kejadian tidak boleh di masa depan");
		if (yes("IsLostTime"))
			set("IsRecordable", true);
	}

	@Override
	protected void validateManual(String from, String to) {
		if (to.equals("IN"))
			require("Classification", "Klasifikasi");
		if (to.equals("AO") && from.equals("IN")) {
			checkPermitReview();
			check(count("SELECT COUNT(*) FROM HSE_IncidentInvestigation WHERE HSE_Incident_ID=? AND IsActive='Y'"
					+ " AND RootCause IS NOT NULL", get_ID()) > 0, "Investigasi dengan root cause belum diisi");
		}
		if (to.equals("VF"))
			check(count("SELECT COUNT(*) FROM HSE_CAPA WHERE HSE_Incident_ID=? AND IsActive='Y'", get_ID()) > 0,
					"Belum ada CAPA untuk incident ini");
	}

	private int openCapa() {
		return count("SELECT COUNT(*) FROM HSE_CAPA WHERE HSE_Incident_ID=? AND IsActive='Y' AND HSEStatus<>'CL'", get_ID());
	}

	@Override
	protected void validatePrepare() {
		check(status().equals("VF"), "Status harus Verification sebelum diajukan untuk ditutup");
		String error = closeError();
		check(error == null, error);
	}

	@Override
	protected String completionError() {
		return closeError();
	}

	@Override
	protected String approvalError(int step, int userId) {
		if (userId == getCreatedBy())
			return "Pelapor tidak boleh menyetujui penutupan sendiri";
		return closeError();
	}
}
