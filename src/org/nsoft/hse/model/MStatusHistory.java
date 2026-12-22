package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MStatusHistory extends MHSE {
	private static final long serialVersionUID = 1L;

	public MStatusHistory(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MStatusHistory(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MStatusHistory(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_StatusHistory"; }

	@Override
	protected boolean beforeSave(boolean newRecord) {
		check(newRecord, "Riwayat status tidak boleh diubah");
		return true;
	}

	@Override
	protected boolean beforeDelete() {
		check(false, "Riwayat status tidak boleh dihapus");
		return false;
	}
}
