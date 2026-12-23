package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.compiere.util.Env;

public class MHira extends MHSEWorkflowDoc {
	private static final long serialVersionUID = 1L;

	public MHira(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MHira(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MHira(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_HIRA"; }

	@Override
	public List<Step> steps() {
		return List.of(new Step("HSE Officer", "IR", null), new Step("HSE Manager", "MG", null));
	}
	@Override protected String initialStatus() { return "DR"; }
	@Override protected String completedStatus() { return "AP"; }
	@Override protected String closedStatus() { return "OB"; }
	@Override protected Set<String> editableAfterSubmit() { return Set.of("ReviseHIRA"); }

	@Override
	protected void validateData() {
		if (num("PreviousHIRA_ID") > 0)
			check(count("SELECT COUNT(*) FROM HSE_HIRA WHERE HSE_HIRA_ID=? AND AD_Client_ID=?",
					num("PreviousHIRA_ID"), getAD_Client_ID()) == 1, "HIRA sebelumnya bukan milik tenant ini");
	}

	@Override
	protected void validatePrepare() {
		check(count("SELECT COUNT(*) FROM HSE_HIRALine WHERE HSE_HIRA_ID=? AND IsActive='Y'", get_ID()) > 0,
				"HIRA belum punya detail bahaya");
	}

	@Override
	protected String completionError() {
		return count("SELECT COUNT(*) FROM HSE_HIRALine WHERE HSE_HIRA_ID=? AND IsActive='Y'"
				+ " AND IsResidualAcceptable='N'", get_ID()) > 0 ? "Masih ada risiko residual yang tidak dapat diterima" : null;
	}

	@Override
	protected String approvalError(int step, int userId) {
		if (userId == getCreatedBy())
			return "Pembuat HIRA tidak boleh menyetujui sendiri";
		return count("SELECT COUNT(*) FROM HSE_HIRALine WHERE HSE_HIRA_ID=? AND IsActive='Y'"
				+ " AND IsResidualAcceptable='N'", get_ID()) > 0 ? "Masih ada risiko residual yang tidak dapat diterima" : null;
	}

	/** Revisi disetujui: versi sebelumnya menjadi Obsolete. */
	@Override
	protected void afterComplete() {
		if (num("PreviousHIRA_ID") <= 0)
			return;
		MHira previous = new MHira(getCtx(), num("PreviousHIRA_ID"), get_TrxName());
		if (previous.status().equals("AP")) {
			previous.set("StatusNote", "Digantikan oleh " + str("DocumentNo"));
			previous.systemStatus("OB");
			previous.set("DocStatus", STATUS_Closed);
			previous.set("DocAction", ACTION_None);
			previous.saveEx();
		}
	}
}
