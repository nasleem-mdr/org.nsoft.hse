package org.nsoft.hse.model;

import java.io.File;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.process.DocAction;
import org.compiere.process.DocumentEngine;
import org.compiere.util.DB;
import org.compiere.util.Env;

/**
 * Dasar semua dokumen transaksi HSE. Approval lewat AD_Workflow (DocAction);
 * HSEStatus menunjukkan tahap. Aturan ada di model agar berlaku untuk UI, REST dan import.
 */
public abstract class MHSEWorkflowDoc extends MHSE implements DocAction {
	private static final long serialVersionUID = 1L;
	public static final String STATUS = "HSEStatus";

	/** Tabel dokumen -> DocBaseType pada C_DocType (tiga karakter). */
	public static final Map<String, String> DOC_BASE_TYPES = Map.of(
			"HSE_WorkReference", "HSW", "HSE_HIRA", "HSH", "HSE_JSA", "HSJ", "HSE_Permit", "HSP", "HSE_PermitChange", "HSC",
			"HSE_Incident", "HSI", "HSE_SEO", "HSS", "HSE_CAPA", "HSA");

	/** Satu tahap approval: role (nama responsible) atau user dari kolom dokumen. */
	public record Step(String responsible, String waitingStatus, String userColumn) {}

	/** true bila perubahan status berasal dari method DocAction. */
	private boolean byEngine;
	private String processMsg;

	private static final Set<String> ALWAYS_EDITABLE = Set.of(STATUS, "StatusNote", "Processing", "IsActive",
			"Updated", "UpdatedBy", "DocStatus", "DocAction", "IsApproved", "Processed", "ApprovalStep",
			"ApprovedBy_ID", "DateApproved", "ClosedBy_ID", "DateClosed");

	protected MHSEWorkflowDoc(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	protected MHSEWorkflowDoc(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	protected MHSEWorkflowDoc(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }

	// ---------- diisi tiap dokumen

	public abstract List<Step> steps();
	protected abstract String initialStatus();
	protected abstract String completedStatus();
	protected String rejectedStatus() { return initialStatus(); }
	/** Perubahan status manual (tombol Ubah Status), di luar approval. */
	protected Map<String, List<String>> manualFlow() { return Map.of(); }
	protected int requiredSteps() { return steps().size(); }
	/** Kolom yang tetap boleh diubah setelah diajukan. */
	protected Set<String> editableAfterSubmit() { return Set.of(); }
	protected void validateData() {}
	protected void validateManual(String from, String to) {}
	protected void validatePrepare() {}
	/** Kembalikan pesan penolakan, atau null bila boleh disetujui. */
	protected String approvalError(int step, int userId) { return null; }
	protected void onApproved(int step, int userId) {}
	protected void onRejected() {}
	protected void afterComplete() {}
	protected String closedStatus() { return completedStatus(); }
	protected void validateClose() {}

	/** Aturan bisnis yang tetap diperiksa saat Complete bila workflow tanpa node approval. */
	protected String completionError() { return null; }

	/** 0 bila workflow tombol dokumen tidak punya node approval (User Choice). */
	private int approvalSteps() {
		return count("SELECT COUNT(*) FROM AD_WF_Node n JOIN AD_Process p ON (p.AD_Workflow_ID=n.AD_Workflow_ID)"
				+ " WHERE p.Value=? AND n.Action='C' AND n.IsActive='Y'", tableName() + "_Workflow") == 0 ? 0 : requiredSteps();
	}

	public String status() { return str(STATUS); }

	private boolean submitted() {
		String s = str("DocStatus");
		return !(s.isEmpty() || s.equals(STATUS_Drafted) || s.equals(STATUS_NotApproved) || s.equals(STATUS_Invalid));
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		if (newRecord) {
			applyDocType();
			set(STATUS, initialStatus());
			set("DocStatus", STATUS_Drafted);
			set("DocAction", ACTION_Complete);
			set("ApprovalStep", 0);
			set("Processed", false);
			set("IsApproved", false);
			for (String c : new String[] { "ApprovedBy_ID", "DateApproved", "ClosedBy_ID", "DateClosed" })
				if (get_ColumnIndex(c) >= 0)
					set(c, null);
		} else if (!byEngine) {
			for (String c : new String[] { "DocStatus", "ApprovalStep", "Processed", "ApprovedBy_ID", "DateApproved",
					"ClosedBy_ID", "DateClosed" })
				check(get_ColumnIndex(c) < 0 || !is_ValueChanged(c), c + " hanya diubah oleh proses dokumen");
			if (submitted())
				for (int i = 0; i < get_ColumnCount(); i++) {
					String c = get_ColumnName(i);
					check(!is_ValueChanged(i) || ALWAYS_EDITABLE.contains(c) || editableAfterSubmit().contains(c),
							"Dokumen sudah diajukan, kolom " + c + " tidak boleh diubah");
				}
			if (is_ValueChanged(STATUS)) {
				String from = Objects.toString(get_ValueOld(STATUS), "");
				check(manualFlow().getOrDefault(from, List.of()).contains(status()),
						"Perubahan status " + from + " -> " + status() + " tidak diizinkan");
				validateManual(from, status());
			}
		}
		validateData();
		return true;
	}

	/**
	 * Isi atau validasi C_DocType_ID sebelum PO membuat DocumentNo. Diletakkan di model agar berlaku
	 * juga untuk REST, import dan process. Tanpa document type, nomor diambil dari sequence DocumentNo_&lt;tabel&gt;.
	 */
	private void applyDocType() {
		if (get_ColumnIndex("C_DocType_ID") < 0) // HSE_Setup versi ini belum dijalankan
			return;
		String baseType = DOC_BASE_TYPES.get(tableName());
		int id = num("C_DocType_ID");
		if (id > 0) {
			check(count("SELECT COUNT(*) FROM C_DocType WHERE C_DocType_ID=? AND AD_Client_ID=? AND DocBaseType=?"
					+ " AND IsActive='Y'", id, getAD_Client_ID(), baseType) == 1,
					"Document Type tidak sesuai untuk dokumen ini");
			return;
		}
		id = count("SELECT C_DocType_ID FROM C_DocType WHERE AD_Client_ID=? AND AD_Org_ID IN (0,?) AND DocBaseType=?"
				+ " AND IsActive='Y' ORDER BY IsDefault DESC, AD_Org_ID DESC, C_DocType_ID",
				getAD_Client_ID(), getAD_Org_ID(), baseType);
		set("C_DocType_ID", id > 0 ? id : null);
	}

	@Override
	protected boolean afterSave(boolean newRecord, boolean success) {
		if (success && (newRecord || is_ValueChanged(STATUS)))
			MStatusHistory.record(this, newRecord ? null : Objects.toString(get_ValueOld(STATUS), null), status(),
					str("StatusNote"));
		byEngine = false;
		return success;
	}

	@Override
	protected boolean beforeDelete() {
		check(STATUS_Drafted.equals(getDocStatus()) && initialStatus().equals(status()),
				"Hanya dokumen Draft yang boleh dihapus");
		MWeatherSnapshot.delete(this);
		DB.executeUpdateEx("DELETE FROM HSE_StatusHistory WHERE AD_Table_ID=? AND Record_ID=?",
				new Object[] { get_Table_ID(), get_ID() }, get_TrxName());
		return true;
	}

	/** Set status dari logika sistem (bukan tombol Ubah Status). */
	protected void systemStatus(String status) {
		byEngine = true;
		set(STATUS, status);
	}

	// ---------- DocAction

	@Override
	public boolean processIt(String action) throws Exception {
		processMsg = null;
		return new DocumentEngine(this, getDocStatus()).processIt(action, getDocAction());
	}

	@Override
	public String prepareIt() {
		byEngine = true;
		validatePrepare();
		int steps = approvalSteps();
		for (int i = 0; i < steps; i++) {
			Step step = steps().get(i);
			if (step.userColumn() == null)
				check(roleOf(step.responsible()) > 0, "Role untuk '" + step.responsible()
						+ "' belum diatur (window HSE Approval Matrix, tombol Set Role Workflow)");
		}
		clearNote();
		set("ApprovalStep", 0);
		set("IsApproved", false);
		if (steps > 0)
			set(STATUS, steps().get(0).waitingStatus());
		set("DocAction", ACTION_Complete);
		return STATUS_InProgress;
	}

	/**
	 * Dipanggil workflow setiap tahap approval. IsApproved='Y' berarti user memutuskan sendiri;
	 * selain itu auto-approval iDempiere, yang cukup dilewati bila tidak memenuhi syarat.
	 */
	@Override
	public boolean approveIt() {
		byEngine = true;
		boolean manual = yes("IsApproved");
		int index = num("ApprovalStep");
		if (index >= approvalSteps())
			return true;
		Step step = steps().get(index);
		int user = Env.getAD_User_ID(getCtx());
		String error = null;
		if (step.userColumn() != null) {
			if (user != num(step.userColumn()))
				error = "Hanya user pada " + step.userColumn() + " yang dapat menyetujui";
		} else if (count("SELECT COUNT(*) FROM AD_User_Roles WHERE AD_User_ID=? AND AD_Role_ID=? AND IsActive='Y'",
				user, roleOf(step.responsible())) == 0) {
			error = "Anda tidak memiliki role " + step.responsible();
		}
		if (error == null)
			error = matrixError(step);
		if (error == null)
			error = approvalError(index, user);
		if (error != null) {
			if (manual)
				throw new AdempiereException(error);
			return false;
		}
		clearNote();
		onApproved(index, user);
		set("ApprovalStep", index + 1);
		set("IsApproved", false);
		if (index + 1 < requiredSteps())
			set(STATUS, steps().get(index + 1).waitingStatus());
		return true;
	}

	/** Role tenant dari Workflow Responsible override. */
	private int roleOf(String responsible) {
		return DB.getSQLValueEx(get_TrxName(), "SELECT COALESCE(MAX(o.AD_Role_ID),0) FROM AD_WF_Responsible o"
				+ " JOIN AD_WF_Responsible s ON (s.AD_WF_Responsible_ID=o.Override_ID)"
				+ " WHERE s.Name=? AND s.AD_Client_ID=0 AND o.AD_Client_ID=? AND o.IsActive='Y'",
				responsible, getAD_Client_ID());
	}

	/** Pembatasan tambahan per jenis permit (baris matriks yang PermitType-nya diisi). */
	private String matrixError(Step step) {
		if (get_ColumnIndex("PermitType") < 0)
			return null;
		String where = " FROM HSE_ApprovalMatrix WHERE IsActive='Y' AND AD_Client_ID=? AND AD_Org_ID IN (0,?)"
				+ " AND HSETable=? AND ToStatus=? AND PermitType=?";
		Object[] base = { getAD_Client_ID(), getAD_Org_ID(), tableName(), step.waitingStatus(), str("PermitType") };
		if (count("SELECT COUNT(*)" + where, base) == 0)
			return null;
		return count("SELECT COUNT(*)" + where + " AND AD_Role_ID=?", base[0], base[1], base[2], base[3], base[4],
				Env.getAD_Role_ID(getCtx())) > 0 ? null : "Role Anda tidak berwenang untuk jenis permit ini";
	}

	@Override
	public boolean rejectIt() {
		byEngine = true;
		int index = num("ApprovalStep");
		if (index < approvalSteps()) {
			String column = steps().get(index).userColumn();
			check(column == null || Env.getAD_User_ID(getCtx()) == num(column), "Anda tidak berwenang menolak");
		}
		clearNote();
		onRejected();
		set("ApprovalStep", 0);
		set("IsApproved", false);
		set(STATUS, rejectedStatus());
		// status Not Approved hanya menawarkan Prepare
		set("DocAction", ACTION_Prepare);
		return true;
	}

	@Override
	public String completeIt() {
		byEngine = true;
		int steps = approvalSteps();
		check(num("ApprovalStep") >= steps, "Dokumen harus disetujui lewat workflow");
		if (steps == 0) {
			String error = completionError();
			check(error == null, error);
		}
		clearNote();
		set(STATUS, completedStatus());
		set("IsApproved", true);
		set("Processed", true);
		set("DocAction", ACTION_Close);
		if (get_ColumnIndex("ApprovedBy_ID") >= 0) {
			set("ApprovedBy_ID", Env.getAD_User_ID(getCtx()));
			set("DateApproved", now());
		}
		afterComplete();
		return STATUS_Completed;
	}

	@Override
	public boolean closeIt() {
		byEngine = true;
		validateClose();
		// riwayat penutupan memakai ClosureNote, bukan catatan transisi sebelumnya
		set("StatusNote", get_ColumnIndex("ClosureNote") >= 0 ? get_Value("ClosureNote") : null);
		set(STATUS, closedStatus());
		set("Processed", true);
		set("DocAction", ACTION_None);
		if (get_ColumnIndex("ClosedBy_ID") >= 0) {
			set("ClosedBy_ID", Env.getAD_User_ID(getCtx()));
			set("DateClosed", now());
		}
		return true;
	}

	@Override
	public boolean voidIt() {
		byEngine = true;
		check(!STATUS_Completed.equals(getDocStatus()), "Dokumen yang sudah Complete tidak dapat di-void");
		require("StatusNote", "Alasan void (Status Note)");
		set("Processed", true);
		set("DocAction", ACTION_None);
		return true;
	}

	/** Catatan dari transisi sebelumnya tidak boleh terbawa ke riwayat transisi approval. */
	private void clearNote() { set("StatusNote", null); }

	protected static Timestamp now() { return new Timestamp(System.currentTimeMillis()); }

	@Override public boolean unlockIt() { return true; }
	@Override public boolean invalidateIt() { byEngine = true; set("DocAction", ACTION_Prepare); return true; }
	@Override public boolean reverseCorrectIt() { return false; }
	@Override public boolean reverseAccrualIt() { return false; }
	@Override public boolean reActivateIt() { return false; }

	@Override public void setDocStatus(String newStatus) { byEngine = true; set("DocStatus", newStatus); }
	@Override public String getDocStatus() { return str("DocStatus"); }
	@Override public String getDocAction() { return str("DocAction"); }
	@Override public String getDocumentNo() { return str("DocumentNo"); }
	@Override public String getDocumentInfo() { return tableName().substring(4) + " " + getDocumentNo(); }
	@Override public String getSummary() {
		String text = get_ColumnIndex("Description") >= 0 ? str("Description")
				: get_ColumnIndex("Finding") >= 0 ? str("Finding") : str("Name");
		return getDocumentNo() + ": " + text;
	}
	@Override public File createPDF() { return null; }
	@Override public String getProcessMsg() { return processMsg; }
	@Override public int getDoc_User_ID() { return getCreatedBy(); }
	@Override public int getC_Currency_ID() { return 0; }
	@Override public BigDecimal getApprovalAmt() { return BigDecimal.ZERO; }
}
