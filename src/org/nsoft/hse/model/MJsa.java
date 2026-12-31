package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;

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

	/** Kolom langkah JSA yang diisi dari Checklist Template. */
	private static final String[] FROM_TEMPLATE = { "Hazard", "Consequence", "ExistingControl", "InitialRisk",
			"ControlMeasure", "ControlType", "ResidualRisk" };

	/**
	 * Langkah kerja beserta bahaya dan risikonya diambil dari Checklist Template sesuai Permit Type.
	 * Saat Permit Type diganti, baris yang belum diubah user dibuang; baris yang sudah diubah dipertahankan.
	 */
	private void loadTemplateSteps() {
		List<MChecklistTemplate> templates = new Query(getCtx(), "HSE_ChecklistTemplate",
				"AD_Client_ID=? AND AD_Org_ID IN (0,?)", get_TrxName())
				.setParameters(getAD_Client_ID(), getAD_Org_ID()).setOnlyActiveRecords(true)
				.setOrderBy("SeqNo, HSE_ChecklistTemplate_ID").list();
		Set<String> keptSteps = new HashSet<>();
		Set<String> keptHazards = new HashSet<>();
		int seqNo = 0;
		for (PO po : new Query(getCtx(), "HSE_JSALine", "HSE_JSA_ID=?", get_TrxName())
				.setParameters(get_ID()).list()) {
			MJsaLine line = (MJsaLine) po;
			if (line.isUntouched() || templates.stream().anyMatch(t -> isCopyOf(line, t)))
				line.deleteEx(true);
			else {
				keptSteps.add(line.str("WorkStep"));
				keptHazards.add(line.str("WorkStep") + "\n" + line.str("Hazard"));
				seqNo = Math.max(seqNo, line.num("SeqNo"));
			}
		}
		for (MChecklistTemplate template : templates) {
			if (!template.str("PermitType").equals(str("PermitType")))
				continue;
			// satu langkah boleh punya beberapa bahaya (beberapa baris template bernama sama)
			String step = template.str("Name");
			String hazard = template.str("Hazard");
			if (hazard.isEmpty() ? keptSteps.contains(step) : keptHazards.contains(step + "\n" + hazard))
				continue;
			MJsaLine line = new MJsaLine(getCtx(), 0, get_TrxName());
			line.setAD_Org_ID(getAD_Org_ID());
			line.set("HSE_JSA_ID", get_ID());
			line.set("SeqNo", seqNo += 10);
			line.set("WorkStep", step);
			for (String column : FROM_TEMPLATE)
				line.set(column, template.str(column).isEmpty() ? null : template.str(column));
			line.set("IsMandatory", template.yes("IsMandatory"));
			line.saveEx();
		}
	}

	/** Baris masih sama persis dengan isian template (belum diubah user). */
	private static boolean isCopyOf(MJsaLine line, MChecklistTemplate template) {
		if (!line.str("WorkStep").equals(template.str("Name")) || line.num("PIC_ID") > 0
				|| line.get_Value("DueDate") != null || line.yes("IsMandatory") != template.yes("IsMandatory"))
			return false;
		for (String column : FROM_TEMPLATE) {
			// tanpa pilihan di template, Residual Risk diisi sistem saat baris disimpan
			if (column.equals("ResidualRisk") && template.str(column).isEmpty())
				continue;
			if (!line.str(column).equals(template.str(column)))
				return false;
		}
		return true;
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
