package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.compiere.util.Env;

public class MSeo extends MHSEWorkflowDoc {
	private static final long serialVersionUID = 1L;

	public MSeo(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MSeo(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MSeo(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_SEO"; }

	/** Review QC, lalu PIC. Positive Observation cukup QC. */
	@Override
	public List<Step> steps() {
		return List.of(new Step("HSE QC Reviewer", "RV", null), new Step("HSE PIC", "AS", "PIC_Role_ID"));
	}
	@Override protected int requiredSteps() { return isPositive() ? 1 : 2; }
	@Override protected String initialStatus() { return "SB"; }
	@Override protected String completedStatus() { return openCapa() > 0 ? "IP" : "CL"; }
	@Override protected String closedStatus() { return "CL"; }
	@Override public int getDoc_User_ID() { return num("Reporter_ID"); }

	private boolean isPositive() { return str("ObservationType").equals("PO"); }

	@Override
	protected Set<String> editableAfterSubmit() {
		// QC boleh memperbaiki PIC sebelum menyetujui
		return status().equals("RV") && num("ApprovalStep") == 0
				? Set.of("PIC_Role_ID", "DueDate", "ObservedPerson_ID", "CreateCAPA", "CreateIncident")
				: Set.of("ActionTaken", "CreateCAPA", "CreateIncident");
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		if (newRecord) {
			set("Reporter_ID", Env.getAD_User_ID(getCtx()));
			set("IsQCReviewed", false);
			set("IsPICAcknowledged", false);
		} else
			check(!is_ValueChanged("Reporter_ID"), "Pelapor tidak boleh diubah");
		return super.beforeSave(newRecord);
	}

	private void checkPic() {
		if (isPositive())
			return;
		require("PIC_Role_ID", "PIC Role");
		check(count("SELECT COUNT(*) FROM AD_Role r WHERE r.AD_Role_ID=? AND r.AD_Client_ID=? AND r.IsActive='Y'"
				+ " AND EXISTS (SELECT 1 FROM AD_User_Roles ur JOIN AD_User u ON (u.AD_User_ID=ur.AD_User_ID)"
				+ " WHERE ur.AD_Role_ID=r.AD_Role_ID AND ur.IsActive='Y' AND u.IsActive='Y')",
				num("PIC_Role_ID"), getAD_Client_ID()) == 1, "PIC Role tidak aktif atau belum punya user");
	}

	@Override
	protected void validatePrepare() {
		require("Description", "Uraian");
		checkPic();
		set("IsQCReviewed", false);
		set("IsPICAcknowledged", false);
	}

	@Override
	protected String approvalError(int step, int userId) {
		return step == 0 && !isPositive() && num("PIC_Role_ID") <= 0 ? "PIC Role wajib diisi" : null;
	}

	@Override
	protected void onApproved(int step, int userId) {
		if (step == 0) {
			checkPic();
			set("IsQCReviewed", true);
			set("QCReviewedBy_ID", userId);
			set("DateQCReviewed", now());
		} else {
			set("IsPICAcknowledged", true);
			set("DatePICAcknowledged", now());
		}
	}

	@Override
	protected void onRejected() {
		set("IsQCReviewed", false);
		set("IsPICAcknowledged", false);
	}

	private int openCapa() {
		return count("SELECT COUNT(*) FROM HSE_CAPA WHERE HSE_SEO_ID=? AND IsActive='Y' AND HSEStatus<>'CL'", get_ID());
	}

	@Override
	protected void validateClose() {
		check(openCapa() == 0, "Masih ada CAPA yang belum Closed");
	}
}
