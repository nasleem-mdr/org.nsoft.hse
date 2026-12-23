package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.compiere.util.Env;

public class MWorkReference extends MHSEWorkflowDoc {
	private static final long serialVersionUID = 1L;

	public MWorkReference(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MWorkReference(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MWorkReference(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_WorkReference"; }

	@Override public List<Step> steps() { return List.of(new Step("HSE Officer", "RV", null)); }
	@Override protected String initialStatus() { return "DR"; }
	@Override protected String completedStatus() { return "AP"; }
	@Override protected String closedStatus() { return "CL"; }
	@Override protected String approvalError(int step, int userId) {
		return userId == getCreatedBy() ? "Pembuat tidak boleh menyetujui sendiri" : null;
	}

	@Override
	protected void validateData() {
		checkSameClient("C_Order_ID", "C_Order");
		checkSameClient("C_Project_ID", "C_Project");
		checkSameClient("R_Request_ID", "R_Request");
		checkSameClient("C_BPartner_ID", "C_BPartner");
		String type = str("SourceType");
		if (type.equals("PO") || type.equals("SO")) {
			require("C_Order_ID", "Order");
			String isSOTrx = type.equals("SO") ? "Y" : "N";
			check(count("SELECT COUNT(*) FROM C_Order WHERE C_Order_ID=? AND IsSOTrx=? AND DocStatus IN ('CO','CL')",
					num("C_Order_ID"), isSOTrx) == 1, "Order harus " + type + " yang sudah Complete");
		}
		if (type.equals("PJ"))
			require("C_Project_ID", "Project");
		if (type.equals("RQ"))
			require("R_Request_ID", "Request");
		check(time("StartDate") == null || time("EndDate") == null || !time("EndDate").before(time("StartDate")),
				"Tanggal selesai sebelum tanggal mulai");
	}
}
