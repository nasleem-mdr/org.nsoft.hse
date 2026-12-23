package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.compiere.util.Env;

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
		if (to.equals("AO") && from.equals("IN"))
			check(count("SELECT COUNT(*) FROM HSE_IncidentInvestigation WHERE HSE_Incident_ID=? AND IsActive='Y'"
					+ " AND RootCause IS NOT NULL", get_ID()) > 0, "Investigasi dengan root cause belum diisi");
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
		check(openCapa() == 0, "Masih ada CAPA yang belum Closed");
	}

	@Override
	protected String completionError() {
		return openCapa() > 0 ? "Masih ada CAPA yang belum Closed" : null;
	}

	@Override
	protected String approvalError(int step, int userId) {
		if (userId == getCreatedBy())
			return "Pelapor tidak boleh menyetujui penutupan sendiri";
		return openCapa() > 0 ? "Masih ada CAPA yang belum Closed" : null;
	}
}
