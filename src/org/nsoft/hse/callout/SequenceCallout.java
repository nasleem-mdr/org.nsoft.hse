package org.nsoft.hse.callout;

import java.util.Properties;

import org.adempiere.base.IColumnCallout;
import org.compiere.model.GridField;
import org.compiere.model.GridTab;
import org.compiere.util.DB;
import org.compiere.util.Env;

/** Template: nomor urut record baru dihitung per Permit Type. */
public class SequenceCallout implements IColumnCallout {
	@Override
	public String start(Properties ctx, int windowNo, GridTab tab, GridField field, Object value, Object oldValue) {
		if (value == null || !tab.getTableModel().isInserting())
			return null;
		// nama tabel berasal dari daftar di HSECalloutFactory, bukan input user
		int next = DB.getSQLValueEx(null, "SELECT COALESCE(MAX(SeqNo),0)+1 FROM " + tab.getTableName()
				+ " WHERE AD_Client_ID=? AND PermitType=?", Env.getAD_Client_ID(ctx), value.toString());
		tab.setValue("SeqNo", next);
		return null;
	}
}
