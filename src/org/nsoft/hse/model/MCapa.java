package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.compiere.util.Env;

public class MCapa extends MHSEWorkflowDoc implements org.compiere.process.DocOptions {
	private static final long serialVersionUID = 1L;

	public MCapa(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MCapa(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MCapa(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_CAPA"; }

	/** Pengerjaan saat Draft; workflow memverifikasi hasilnya. */
	@Override public List<Step> steps() { return List.of(new Step("HSE Officer", "PV", null)); }
	@Override protected String initialStatus() { return "OP"; }
	@Override protected String completedStatus() { return "CL"; }
	@Override protected String rejectedStatus() { return "RO"; }

	@Override
	protected Map<String, List<String>> manualFlow() {
		return Map.of("OP", List.of("AS"), "AS", List.of("IP"), "RO", List.of("IP"));
	}

	/** Diisi verifikator saat menunggu verifikasi. */
	@Override
	protected Set<String> editableAfterSubmit() {
		return status().equals("PV") ? Set.of("VerificationResult", "Effectiveness") : Set.of();
	}

	@Override
	protected void validateManual(String from, String to) {
		if (to.equals("AS")) {
			require("PIC_ID", "PIC");
			require("DueDate", "Due date");
		}
	}

	/** IP diisi otomatis begitu tindakan mulai diisi, tanpa tombol Ubah Status. */
	@Override
	protected boolean beforeSave(boolean newRecord) {
		if (!super.beforeSave(newRecord))
			return false;
		// diisi setelah cek manualFlow di super; afterSave tetap mencatat riwayatnya
		if (!newRecord && !is_ValueChanged(STATUS) && (status().equals("AS") || status().equals("RO"))
				&& (is_ValueChanged("ActionPlan") || is_ValueChanged("EvidenceNote"))) {
			set(STATUS, "IP");
			set("StatusNote", "Otomatis: tindakan mulai diisi");
		}
		return true;
	}

	@Override
	protected void validatePrepare() {
		check(status().equals("AS") || status().equals("IP") || status().equals("RO"),
				"CAPA harus sudah di-assign sebelum diajukan verifikasi");
		require("PIC_ID", "PIC");
		require("ActionPlan", "Rencana tindakan");
		boolean attached = count("SELECT COUNT(*) FROM AD_Attachment WHERE AD_Table_ID=? AND Record_ID=?",
				get_Table_ID(), get_ID()) > 0;
		check(attached || !str("EvidenceNote").isEmpty(), "Bukti wajib: lampiran atau catatan bukti");
	}

	@Override
	protected String completionError() {
		return str("VerificationResult").isEmpty() || str("Effectiveness").isEmpty()
				? "Isi Verification Result dan Effectiveness sebelum Complete" : null;
	}

	@Override
	protected String approvalError(int step, int userId) {
		if (userId == num("PIC_ID"))
			return "PIC tidak boleh memverifikasi tindakannya sendiri";
		return str("VerificationResult").isEmpty() || str("Effectiveness").isEmpty()
				? "Isi Verification Result dan Effectiveness pada CAPA, simpan, lalu approve" : null;
	}

	/** Reopen CAPA yang sudah Closed (Document Action: Re-activate). */
	@Override
	public boolean reActivateIt() {
		require("StatusNote", "Alasan reopen");
		systemStatus("RO");
		set("ApprovalStep", 0);
		set("Processed", false);
		set("IsApproved", false);
		set("VerificationResult", null);
		set("Effectiveness", null);
		set("DocAction", ACTION_Complete);
		return true;
	}

	@Override
	public int customizeValidActions(String docStatus, Object processing, String orderType, String isSOTrx,
			int AD_Table_ID, String[] docAction, String[] options, int index) {
		if (STATUS_Completed.equals(docStatus))
			options[index++] = ACTION_ReActivate;
		return index;
	}
}
