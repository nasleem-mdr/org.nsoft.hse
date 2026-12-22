package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MCapa extends MHSEDoc {
	private static final long serialVersionUID = 1L;

	public MCapa(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MCapa(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MCapa(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_CAPA"; }

	@Override public String initialStatus() { return "OP"; }

	@Override
	public Map<String, List<String>> flow() {
		return Map.of("OP", List.of("AS"), "AS", List.of("IP"), "IP", List.of("PV"),
				"PV", List.of("CL", "RO"), "CL", List.of("RO"), "RO", List.of("IP"));
	}

	@Override protected Set<String> lockedStatuses() { return Set.of("CL"); }
	@Override protected Set<String> editableWhenLocked() { return Set.of("ClosedBy_ID", "DateClosed"); }

	@Override
	protected void validateTransition(String from, String to) {
		int user = org.compiere.util.Env.getAD_User_ID(getCtx());
		if (to.equals("AS")) {
			require("PIC_ID", "PIC");
			require("DueDate", "Due date");
		}
		if (to.equals("PV")) {
			require("ActionPlan", "Rencana tindakan");
			boolean attached = count("SELECT COUNT(*) FROM AD_Attachment WHERE AD_Table_ID=? AND Record_ID=?",
					get_Table_ID(), get_ID()) > 0;
			check(attached || !str("EvidenceNote").isEmpty(), "Bukti wajib: lampiran atau catatan bukti");
		}
		if (to.equals("CL")) {
			check(user != num("PIC_ID"), "PIC tidak boleh memverifikasi tindakannya sendiri");
			require("VerificationResult", "Hasil verifikasi");
			require("Effectiveness", "Penilaian efektivitas");
			stampClose();
		}
		if (to.equals("RO"))
			require("StatusNote", "Alasan reopen");
	}
}
