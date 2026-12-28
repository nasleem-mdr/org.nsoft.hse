package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Properties;

/** Job Safety Analysis: pengganti HIRA untuk pekerjaan yang belum punya HIRA. */
public class MJsa extends MHSEWorkflowDoc {
	private static final long serialVersionUID = 1L;

	public MJsa(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MJsa(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MJsa(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_JSA"; }

	@Override
	public List<Step> steps() { return List.of(new Step("HSE Officer", "RV", null)); }
	@Override protected String initialStatus() { return "DR"; }
	@Override protected String completedStatus() { return "AP"; }
	@Override protected String closedStatus() { return "CL"; }

	private String lineError() {
		String from = "SELECT COUNT(*) FROM HSE_JSALine WHERE HSE_JSA_ID=? AND IsActive='Y'";
		if (count(from, get_ID()) == 0)
			return "JSA belum punya langkah kerja";
		if (count(from + " AND IsResidualAcceptable='N'", get_ID()) > 0)
			return "Masih ada risiko residual yang tidak dapat diterima";
		return count("SELECT COUNT(*) FROM HSE_WorkReference WHERE HSE_WorkReference_ID=? AND HSEStatus='AP'",
				num("HSE_WorkReference_ID")) != 1 ? "Work Reference belum Approved" : null;
	}

	@Override
	protected void validatePrepare() {
		String error = lineError();
		check(error == null, error);
	}

	@Override protected String completionError() { return lineError(); }

	@Override
	protected String approvalError(int step, int userId) {
		return userId == getCreatedBy() ? "Pembuat JSA tidak boleh menyetujui sendiri" : lineError();
	}
}
