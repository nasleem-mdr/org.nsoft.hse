package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MHira extends MHSEDoc {
	private static final long serialVersionUID = 1L;

	public MHira(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MHira(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MHira(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_HIRA"; }

	@Override public String initialStatus() { return "DR"; }

	@Override
	public Map<String, List<String>> flow() {
		return Map.of("DR", List.of("IR"), "IR", List.of("AP", "DR"), "AP", List.of("OB"));
	}

	@Override protected Set<String> lockedStatuses() { return Set.of("IR", "AP", "OB"); }

	@Override protected Set<String> editableWhenLocked() { return Set.of("ReviseHIRA"); }

	@Override
	protected void validateData() {
		if (num("PreviousHIRA_ID") > 0)
			check(count("SELECT COUNT(*) FROM HSE_HIRA WHERE HSE_HIRA_ID=? AND AD_Client_ID=?",
					num("PreviousHIRA_ID"), getAD_Client_ID()) == 1, "HIRA sebelumnya bukan milik tenant ini");
	}

	@Override
	protected void validateTransition(String from, String to) {
		if (to.equals("IR")) {
			check(count("SELECT COUNT(*) FROM HSE_HIRALine WHERE HSE_HIRA_ID=? AND IsActive='Y'", get_ID()) > 0,
					"HIRA belum punya detail bahaya");
		}
		if (to.equals("AP")) {
			check(getCreatedBy() != org.compiere.util.Env.getAD_User_ID(getCtx()),
					"Pembuat HIRA tidak boleh menyetujui sendiri");
			check(count("SELECT COUNT(*) FROM HSE_HIRALine WHERE HSE_HIRA_ID=? AND IsActive='Y'"
					+ " AND IsResidualAcceptable='N'", get_ID()) == 0, "Masih ada risiko residual yang tidak dapat diterima");
			stampApproval();
		}
	}

	@Override
	protected boolean afterSave(boolean newRecord, boolean success) {
		success = super.afterSave(newRecord, success);
		if (success && !newRecord && is_ValueChanged(STATUS) && status().equals("AP") && num("PreviousHIRA_ID") > 0) {
			MHira previous = new MHira(getCtx(), num("PreviousHIRA_ID"), get_TrxName());
			if (previous.status().equals("AP")) {
				previous.set(STATUS, "OB");
				previous.set("StatusNote", "Digantikan oleh " + str("DocumentNo"));
				previous.saveEx();
			}
		}
		return success;
	}
}
