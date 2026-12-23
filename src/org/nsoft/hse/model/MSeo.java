package org.nsoft.hse.model;

import java.io.File;
import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;

import org.compiere.process.DocAction;
import org.compiere.process.DocumentEngine;
import org.compiere.util.Env;

/**
 * SEO sebagai dokumen: Reporter (Prepare) -> QC (Approve) -> PIC (Approve) -> Complete.
 * HSEStatus hanya cermin tahap: SB draft, RV menunggu QC, AS menunggu PIC,
 * IP selesai tapi CAPA masih terbuka, CL closed.
 */
public class MSeo extends MHSE implements DocAction {
	private static final long serialVersionUID = 1L;
	private String processMsg;

	public MSeo(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MSeo(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MSeo(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_SEO"; }

	private boolean isPositive() { return str("ObservationType").equals("PO"); }

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		if (newRecord) {
			set("Reporter_ID", Env.getAD_User_ID(getCtx()));
			set("HSEStatus", "SB");
			set("DocStatus", STATUS_Drafted);
			set("DocAction", ACTION_Complete);
			for (String c : new String[] { "Processed", "IsApproved", "IsQCReviewed", "IsPICAcknowledged" })
				set(c, false);
		} else {
			check(!is_ValueChanged("Reporter_ID"), "Pelapor tidak boleh diubah");
			// setelah QC menyetujui, isi temuan dan PIC dibekukan
			boolean frozen = yes("Processed") && !is_ValueChanged("Processed")
					|| yes("IsQCReviewed") && !is_ValueChanged("IsQCReviewed");
			if (frozen)
				for (String c : new String[] { "ObservationType", "Category", "Description", "WorkLocation",
						"EventDate", "PIC_ID", "ObservedPerson_ID", "DueDate" })
					check(!is_ValueChanged(c), c + " tidak boleh diubah setelah direview QC");
		}
		return true;
	}

	@Override
	protected boolean afterSave(boolean newRecord, boolean success) {
		if (success && (newRecord || is_ValueChanged("HSEStatus")))
			MStatusHistory.record(this, newRecord ? null : String.valueOf(get_ValueOld("HSEStatus")),
					str("HSEStatus"), str("StatusNote"));
		return success;
	}

	@Override
	protected boolean beforeDelete() {
		check(STATUS_Drafted.equals(getDocStatus()), "Hanya SEO Draft yang boleh dihapus");
		org.compiere.util.DB.executeUpdateEx("DELETE FROM HSE_StatusHistory WHERE AD_Table_ID=? AND Record_ID=?",
				new Object[] { get_Table_ID(), get_ID() }, get_TrxName());
		return true;
	}

	// ---------- DocAction

	@Override
	public boolean processIt(String action) throws Exception {
		processMsg = null;
		return new DocumentEngine(this, getDocStatus()).processIt(action, getDocAction());
	}

	@Override
	public String prepareIt() {
		require("Description", "Uraian");
		if (!isPositive()) {
			require("PIC_ID", "PIC");
			checkSameClientUser("PIC_ID");
		}
		set("IsQCReviewed", false);
		set("IsPICAcknowledged", false);
		set("IsApproved", false);
		set("HSEStatus", "RV");
		set("DocAction", ACTION_Complete);
		return STATUS_InProgress;
	}

	/** Dipanggil workflow untuk setiap approval: pertama QC, kedua PIC. */
	@Override
	public boolean approveIt() {
		int user = Env.getAD_User_ID(getCtx());
		if (!yes("IsQCReviewed")) {
			checkQcAuthority();
			if (!isPositive()) {
				require("PIC_ID", "PIC");
				checkSameClientUser("PIC_ID");
			}
			set("IsQCReviewed", true);
			set("QCReviewedBy_ID", user);
			set("DateQCReviewed", now());
			set("HSEStatus", isPositive() ? "RV" : "AS");
		} else {
			// exception (bukan return false) supaya workflow tidak ikut Aborted
			check(user == num("PIC_ID"), "Hanya PIC yang ditunjuk yang dapat menyetujui SEO ini");
			set("IsPICAcknowledged", true);
			set("DatePICAcknowledged", now());
		}
		set("IsApproved", true);
		return true;
	}

	/** Ditolak QC/PIC: kembali ke Reporter untuk diperbaiki dan diajukan ulang. */
	@Override
	public boolean rejectIt() {
		check(!yes("IsQCReviewed") || Env.getAD_User_ID(getCtx()) == num("PIC_ID"),
				"Hanya PIC yang ditunjuk yang dapat menolak SEO ini");
		set("IsQCReviewed", false);
		set("IsPICAcknowledged", false);
		set("IsApproved", false);
		set("HSEStatus", "SB");
		// status NotApproved hanya menawarkan Prepare (workflow tetap dijalankan dari awal)
		set("DocAction", ACTION_Prepare);
		return true;
	}

	@Override
	public String completeIt() {
		check(yes("IsQCReviewed") && (isPositive() || yes("IsPICAcknowledged")),
				"SEO harus disetujui QC dan PIC lewat workflow");
		boolean open = openCapa() > 0;
		set("HSEStatus", open ? "IP" : "CL");
		set("Processed", true);
		set("DocAction", ACTION_Close);
		return STATUS_Completed;
	}

	@Override
	public boolean closeIt() {
		check(openCapa() == 0, "Masih ada CAPA yang belum Closed");
		set("HSEStatus", "CL");
		set("ClosedBy_ID", Env.getAD_User_ID(getCtx()));
		set("DateClosed", now());
		set("Processed", true);
		set("DocAction", ACTION_None);
		return true;
	}

	@Override
	public boolean voidIt() {
		check(!STATUS_Completed.equals(getDocStatus()), "SEO yang sudah Complete tidak dapat di-void");
		require("StatusNote", "Alasan void (Status Note)");
		set("Processed", true);
		set("DocAction", ACTION_None);
		return true;
	}

	private int openCapa() {
		return count("SELECT COUNT(*) FROM HSE_CAPA WHERE HSE_SEO_ID=? AND IsActive='Y' AND HSEStatus<>'CL'", get_ID());
	}

	private void checkSameClientUser(String column) {
		check(count("SELECT COUNT(*) FROM AD_User WHERE AD_User_ID=? AND AD_Client_ID=? AND IsActive='Y'",
				num(column), getAD_Client_ID()) == 1, column + " bukan user aktif tenant ini");
	}

	/** Pembatasan opsional lewat HSE_ApprovalMatrix (SEO, Reviewed). */
	private void checkQcAuthority() {
		String where = " FROM HSE_ApprovalMatrix WHERE IsActive='Y' AND AD_Client_ID=? AND AD_Org_ID IN (0,?)"
				+ " AND HSETable='HSE_SEO' AND ToStatus='RV'";
		if (count("SELECT COUNT(*)" + where, getAD_Client_ID(), getAD_Org_ID()) > 0)
			check(count("SELECT COUNT(*)" + where + " AND AD_Role_ID=?", getAD_Client_ID(), getAD_Org_ID(),
					Env.getAD_Role_ID(getCtx())) > 0, "Role Anda tidak berwenang me-review SEO");
	}

	private static Timestamp now() { return new Timestamp(System.currentTimeMillis()); }

	@Override public boolean unlockIt() { return true; }
	@Override public boolean invalidateIt() { set("DocAction", ACTION_Prepare); return true; }
	@Override public boolean reverseCorrectIt() { return false; }
	@Override public boolean reverseAccrualIt() { return false; }
	@Override public boolean reActivateIt() { return false; }

	@Override public void setDocStatus(String newStatus) { set("DocStatus", newStatus); }
	@Override public String getDocStatus() { return str("DocStatus"); }
	@Override public String getDocAction() { return str("DocAction"); }
	@Override public String getDocumentNo() { return str("DocumentNo"); }
	@Override public String getDocumentInfo() { return "SEO " + getDocumentNo(); }
	@Override public String getSummary() { return getDocumentNo() + ": " + str("Description"); }
	@Override public File createPDF() { return null; }
	@Override public String getProcessMsg() { return processMsg; }
	@Override public int getDoc_User_ID() { return num("Reporter_ID"); }
	@Override public int getC_Currency_ID() { return 0; }
	@Override public BigDecimal getApprovalAmt() { return BigDecimal.ZERO; }

}
