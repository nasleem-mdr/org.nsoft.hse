package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.compiere.model.PO;
import org.compiere.model.Query;
import org.compiere.util.DB;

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

	/** Work Reference milik JSA, 0 bila tidak ada. */
	public static int workReferenceId(int jsaId, String trxName) {
		return Math.max(0, DB.getSQLValueEx(trxName,
				"SELECT HSE_WorkReference_ID FROM HSE_JSA WHERE HSE_JSA_ID=?", jsaId));
	}

	/** Work Reference harus Approved; uraian dan lokasi yang kosong diisi darinya (REST/import). */
	@Override
	protected void validateData() {
		if (get_ID() > 0 && !is_ValueChanged("HSE_WorkReference_ID"))
			return;
		int id = num("HSE_WorkReference_ID");
		if (id <= 0)
			return;
		checkSameClient("HSE_WorkReference_ID", "HSE_WorkReference");
		MWorkReference.checkApproved(id, get_TrxName());
		MWorkReference.SourceData data = MWorkReference.sourceData("HSE_WorkReference_ID", id, get_TrxName());
		if (data.description() != null && str("Description").isBlank())
			set("Description", data.description());
		if (data.workLocation() != null && str("WorkLocation").isBlank())
			set("WorkLocation", data.workLocation());
	}

	@Override
	protected boolean afterSave(boolean newRecord, boolean success) {
		success = super.afterSave(newRecord, success);
		if (success && status().equals("DR") && (newRecord || is_ValueChanged("PermitType")))
			loadTemplateSteps();
		return success;
	}

	/**
	 * Langkah kerja diambil dari Checklist Template sesuai Permit Type. Saat Permit Type diganti,
	 * baris yang belum dilengkapi user dibuang; baris yang sudah diisi dipertahankan.
	 */
	private void loadTemplateSteps() {
		List<String> steps = new ArrayList<>();
		int seqNo = 0;
		for (PO po : new Query(getCtx(), "HSE_JSALine", "HSE_JSA_ID=?", get_TrxName())
				.setParameters(get_ID()).list()) {
			MJsaLine line = (MJsaLine) po;
			if (line.isUntouched())
				line.deleteEx(true);
			else {
				steps.add(line.str("WorkStep"));
				seqNo = Math.max(seqNo, line.num("SeqNo"));
			}
		}
		List<List<Object>> rows = DB.getSQLArrayObjectsEx(get_TrxName(),
				"SELECT Name, IsMandatory FROM HSE_ChecklistTemplate WHERE IsActive='Y' AND AD_Client_ID=?"
				+ " AND AD_Org_ID IN (0,?) AND PermitType=? ORDER BY SeqNo",
				getAD_Client_ID(), getAD_Org_ID(), str("PermitType"));
		if (rows == null)
			return;
		for (List<Object> row : rows) {
			if (steps.contains(row.get(0).toString().trim()))
				continue;
			MJsaLine line = new MJsaLine(getCtx(), 0, get_TrxName());
			line.setAD_Org_ID(getAD_Org_ID());
			line.set("HSE_JSA_ID", get_ID());
			line.set("SeqNo", seqNo += 10);
			line.set("WorkStep", row.get(0));
			line.set("IsMandatory", "Y".equals(row.get(1).toString()));
			line.saveEx();
		}
	}

	/** JSA final: samakan checklist PTW Draft yang sudah memakai JSA ini. */
	@Override
	protected void afterComplete() {
		for (PO po : new Query(getCtx(), "HSE_Permit", "HSE_JSA_ID=? AND HSEStatus='DR'", get_TrxName())
				.setParameters(get_ID()).setOnlyActiveRecords(true).list())
			((MPermit) po).syncJsaChecklist();
	}

	private String lineError() {
		String from = "SELECT COUNT(*) FROM HSE_JSALine WHERE HSE_JSA_ID=? AND IsActive='Y'";
		if (count(from, get_ID()) == 0)
			return "JSA belum punya langkah kerja";
		if (count(from + " AND (Hazard IS NULL OR TRIM(Hazard)='' OR InitialRisk IS NULL)", get_ID()) > 0)
			return "Masih ada langkah tanpa Hazard atau Initial Risk";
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
