package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;
import org.compiere.util.DB;

/** Base PO untuk semua tabel HSE_ (tanpa generated X_ class). */
public abstract class MHSE extends PO {
	private static final long serialVersionUID = 1L;

	protected MHSE(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	protected MHSE(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	protected MHSE(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }

	/** Harus mengembalikan literal: dipanggil dari konstruktor PO. */
	protected abstract String tableName();

	@Override
	protected POInfo initPO(Properties ctx) {
		return POInfo.getPOInfo(ctx, MTable.getTable_ID(tableName()), null);
	}

	@Override
	protected int get_AccessLevel() { return 3; }

	public String str(String column) {
		Object v = get_Value(column);
		return v == null ? "" : v.toString().trim();
	}
	public int num(String column) { return get_ValueAsInt(column); }
	public boolean yes(String column) { return get_ValueAsBoolean(column); }
	public Timestamp time(String column) { return (Timestamp) get_Value(column); }
	public void set(String column, Object value) { set_ValueNoCheck(column, value); }

	protected static void check(boolean ok, String message) {
		if (!ok)
			throw new AdempiereException(message);
	}

	protected void require(String column, String label) {
		Object v = get_Value(column);
		check(v != null && !v.toString().trim().isEmpty() && !Integer.valueOf(0).equals(v), label + " wajib diisi");
	}

	protected int count(String sql, Object... params) {
		return DB.getSQLValueEx(get_TrxName(), sql, params);
	}

	/** Cegah referensi lintas tenant (penting untuk jalur API/import). */
	protected void checkSameClient(String column, String table) {
		int id = num(column);
		if (id > 0)
			check(count("SELECT COUNT(*) FROM " + table + " WHERE " + table + "_ID=? AND AD_Client_ID=?",
					id, getAD_Client_ID()) == 1, column + " bukan milik tenant ini");
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		// PO generik tidak punya setInitialDefaults: cegah NULL pada Y/N dan tanggal dokumen
		for (int i = 0; i < get_ColumnCount(); i++)
			if (p_info.getColumnDisplayType(i) == org.compiere.util.DisplayType.YesNo && get_Value(i) == null)
				set(get_ColumnName(i), false);
		if (get_ColumnIndex("DateDoc") >= 0 && get_Value("DateDoc") == null)
			set("DateDoc", new Timestamp(System.currentTimeMillis()));
		for (int i = 0; i < get_ColumnCount(); i++) {
			String column = get_ColumnName(i);
			if (column.startsWith("HSE_") && column.endsWith("_ID") && !column.equals(tableName() + "_ID")
					&& (newRecord || is_ValueChanged(column)))
				checkSameClient(column, column.substring(0, column.length() - 3));
		}
		return true;
	}
}
