package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MIncident extends MHSEDoc {
	private static final long serialVersionUID = 1L;

	public MIncident(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MIncident(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MIncident(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_Incident"; }

	@Override public String initialStatus() { return "RP"; }

	@Override
	public Map<String, List<String>> flow() {
		return Map.of("RP", List.of("AS"), "AS", List.of("IN"), "IN", List.of("AO"),
				"AO", List.of("VF"), "VF", List.of("CL", "AO"));
	}

	@Override protected Set<String> lockedStatuses() { return Set.of("CL"); }
	@Override protected Set<String> editableWhenLocked() { return Set.of("ClosedBy_ID", "DateClosed"); }

	@Override
	protected void validateData() {
		check(time("EventDate") != null && !time("EventDate").after(now()), "Waktu kejadian tidak boleh di masa depan");
		if (yes("IsLostTime"))
			set("IsRecordable", true);
	}

	@Override
	protected void validateTransition(String from, String to) {
		if (to.equals("IN"))
			require("Classification", "Klasifikasi");
		if (to.equals("AO") && from.equals("IN"))
			check(count("SELECT COUNT(*) FROM HSE_IncidentInvestigation WHERE HSE_Incident_ID=? AND IsActive='Y'"
					+ " AND RootCause IS NOT NULL", get_ID()) > 0, "Investigasi dengan root cause belum diisi");
		if (to.equals("VF"))
			check(count("SELECT COUNT(*) FROM HSE_CAPA WHERE HSE_Incident_ID=? AND IsActive='Y'", get_ID()) > 0,
					"Belum ada CAPA untuk incident ini");
		if (to.equals("CL")) {
			check(count("SELECT COUNT(*) FROM HSE_CAPA WHERE HSE_Incident_ID=? AND IsActive='Y' AND HSEStatus<>'CL'",
					get_ID()) == 0, "Masih ada CAPA yang belum Closed");
			stampClose();
		}
	}
}
