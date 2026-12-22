package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MSeo extends MHSEDoc {
	private static final long serialVersionUID = 1L;

	public MSeo(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MSeo(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MSeo(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_SEO"; }

	@Override public String initialStatus() { return "SB"; }

	@Override
	public Map<String, List<String>> flow() {
		return Map.of("SB", List.of("RV"), "RV", List.of("AS", "CL"), "AS", List.of("IP"),
				"IP", List.of("VF"), "VF", List.of("CL", "IP"));
	}

	@Override protected Set<String> lockedStatuses() { return Set.of("CL"); }

	@Override
	protected Set<String> editableWhenLocked() {
		return Set.of("ClosedBy_ID", "DateClosed", "CreateCAPA", "CreateIncident");
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		// Identitas pelapor selalu diambil dari login
		if (newRecord)
			set("Reporter_ID", org.compiere.util.Env.getAD_User_ID(getCtx()));
		else
			check(!is_ValueChanged("Reporter_ID"), "Pelapor tidak boleh diubah");
		return super.beforeSave(newRecord);
	}

	@Override
	protected void validateTransition(String from, String to) {
		if (to.equals("AS")) {
			require("PIC_ID", "PIC");
			require("DueDate", "Due date");
		}
		if (to.equals("VF"))
			require("ActionTaken", "Tindakan follow-up");
		if (to.equals("CL")) {
			if (from.equals("RV") && !str("ObservationType").equals("PO"))
				require("StatusNote", "Alasan menutup tanpa tindakan");
			check(count("SELECT COUNT(*) FROM HSE_CAPA WHERE HSE_SEO_ID=? AND IsActive='Y' AND HSEStatus<>'CL'",
					get_ID()) == 0, "Masih ada CAPA yang belum Closed");
			stampClose();
		}
	}
}
