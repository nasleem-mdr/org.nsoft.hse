package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;

import org.compiere.util.DB;
import org.compiere.util.Env;

/**
 * Dokumen dengan siklus status. Semua aturan ada di beforeSave sehingga berlaku
 * untuk UI, REST API, import, dan background process.
 */
public abstract class MHSEDoc extends MHSE {
	private static final long serialVersionUID = 1L;
	public static final String STATUS = "HSEStatus";

	/** Transisi yang wajib punya baris di HSE_ApprovalMatrix. */
	private static final Set<String> MATRIX_REQUIRED = Set.of(
			"HSE_HIRA:AP", "HSE_Permit:AC", "HSE_Incident:CL", "HSE_CAPA:CL");

	private static final Set<String> ALWAYS_EDITABLE = Set.of(
			STATUS, "StatusNote", "Processing", "IsActive", "Updated", "UpdatedBy");

	protected MHSEDoc(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	protected MHSEDoc(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	protected MHSEDoc(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }

	public abstract String initialStatus();
	/** dari -> daftar tujuan yang sah */
	public abstract Map<String, List<String>> flow();
	/** Status yang membekukan isi dokumen. */
	protected abstract Set<String> lockedStatuses();
	/** Kolom yang tetap boleh diubah saat terkunci. */
	protected Set<String> editableWhenLocked() { return Set.of(); }
	protected abstract void validateTransition(String from, String to);
	protected void validateData() {}

	public String status() { return str(STATUS); }
	private String oldStatus() { return Objects.toString(get_ValueOld(STATUS), ""); }

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		if (newRecord) {
			if (status().isEmpty())
				set(STATUS, initialStatus());
			check(initialStatus().equals(status()), "Dokumen baru harus berstatus " + initialStatus());
			checkSystemColumnsUntouched();
		} else {
			boolean changed = is_ValueChanged(STATUS);
			String from = changed ? oldStatus() : status();
			if (lockedStatuses().contains(from)) {
				for (int i = 0; i < get_ColumnCount(); i++) {
					String c = get_ColumnName(i);
					check(!is_ValueChanged(i) || ALWAYS_EDITABLE.contains(c) || editableWhenLocked().contains(c),
							"Dokumen terkunci, kolom " + c + " tidak boleh diubah");
				}
			}
			checkSystemColumnsUntouched();
			if (changed) {
				check(flow().getOrDefault(from, List.of()).contains(status()),
						"Perubahan status " + from + " -> " + status() + " tidak diizinkan");
				checkAuthority(status());
				validateTransition(from, status());
			}
		}
		validateData();
		return true;
	}

	/** Jejak approval hanya boleh diisi sistem. */
	private void checkSystemColumnsUntouched() {
		for (String c : new String[] { "ApprovedBy_ID", "DateApproved", "ClosedBy_ID", "DateClosed" })
			if (get_ColumnIndex(c) >= 0)
				check(!is_ValueChanged(c), c + " diisi otomatis oleh sistem");
	}

	protected void stampApproval() {
		set("ApprovedBy_ID", Env.getAD_User_ID(getCtx()));
		set("DateApproved", now());
	}

	protected void stampClose() {
		set("ClosedBy_ID", Env.getAD_User_ID(getCtx()));
		set("DateClosed", now());
	}

	protected static Timestamp now() { return new Timestamp(System.currentTimeMillis()); }

	private void checkAuthority(String to) {
		String where = " FROM HSE_ApprovalMatrix WHERE IsActive='Y' AND AD_Client_ID=? AND AD_Org_ID IN (0,?)"
				+ " AND HSETable=? AND ToStatus=? AND (PermitType IS NULL OR PermitType=?)";
		String type = get_ColumnIndex("PermitType") >= 0 ? str("PermitType") : "";
		int rows = count("SELECT COUNT(*)" + where, getAD_Client_ID(), getAD_Org_ID(), tableName(), to, type);
		if (rows == 0) {
			check(!MATRIX_REQUIRED.contains(tableName() + ":" + to),
					"Matriks approval belum dikonfigurasi untuk " + tableName() + " status " + to);
			return;
		}
		check(count("SELECT COUNT(*)" + where + " AND AD_Role_ID=?", getAD_Client_ID(), getAD_Org_ID(),
				tableName(), to, type, Env.getAD_Role_ID(getCtx())) > 0, "Role Anda tidak berwenang untuk status " + to);
	}

	@Override
	protected boolean afterSave(boolean newRecord, boolean success) {
		if (success && (newRecord || is_ValueChanged(STATUS))) {
			MStatusHistory h = new MStatusHistory(getCtx(), 0, get_TrxName());
			h.setAD_Org_ID(getAD_Org_ID());
			h.set("AD_Table_ID", get_Table_ID());
			h.set("Record_ID", get_ID());
			h.set("DocumentNo", str("DocumentNo"));
			h.set("FromStatus", newRecord ? null : oldStatus());
			h.set("ToStatus", status());
			h.set("StatusNote", str("StatusNote"));
			h.saveEx();
		}
		return success;
	}

	@Override
	protected boolean beforeDelete() {
		check(initialStatus().equals(status()), "Hanya dokumen berstatus awal yang boleh dihapus");
		DB.executeUpdateEx("DELETE FROM HSE_StatusHistory WHERE AD_Table_ID=? AND Record_ID=?",
				new Object[] { get_Table_ID(), get_ID() }, get_TrxName());
		return true;
	}
}
