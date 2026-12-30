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

	static void record(MHSE doc, String from, String to, String note) {
		MStatusHistory h = new MStatusHistory(doc.getCtx(), 0, doc.get_TrxName());
		h.setAD_Org_ID(doc.getAD_Org_ID());
		h.set("AD_Table_ID", doc.get_Table_ID());
		h.set("Record_ID", doc.get_ID());
		h.set("DocumentNo", doc.str("DocumentNo"));
		h.set("FromStatus", from);
		h.set("ToStatus", to);
		h.set("StatusNote", note);
		h.saveEx();
		MWeatherSnapshot.capture(doc, to);
	}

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
