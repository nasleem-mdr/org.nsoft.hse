package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;
import java.util.Set;

/** Baris detail: ikut terkunci bila status induk terkunci. */
public abstract class MHSEChild extends MHSE {
	private static final long serialVersionUID = 1L;

	protected MHSEChild(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	protected MHSEChild(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	protected MHSEChild(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }

	protected abstract String parentTable();
	/** Status induk yang mengizinkan baris ditambah/diubah. */
	protected abstract Set<String> openStatuses();

	protected void checkParentOpen() {
		String p = parentTable();
		String status = org.compiere.util.DB.getSQLValueStringEx(get_TrxName(),
				"SELECT HSEStatus FROM " + p + " WHERE " + p + "_ID=?", num(p + "_ID"));
		check(status != null && openStatuses().contains(status),
				"Baris tidak boleh diubah pada status induk " + status);
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		checkParentOpen();
		check(newRecord || !is_ValueChanged(parentTable() + "_ID"), "Baris tidak boleh dipindah ke dokumen lain");
		return true;
	}

	@Override
	protected boolean beforeDelete() {
		checkParentOpen();
		return true;
	}
}
