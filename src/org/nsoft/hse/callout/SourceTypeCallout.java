package org.nsoft.hse.callout;

import java.util.Objects;
import java.util.Properties;

import org.adempiere.base.IColumnCallout;
import org.compiere.model.GridField;
import org.compiere.model.GridTab;

/** Kosongkan referensi lama saat Source Type diganti. */
public class SourceTypeCallout implements IColumnCallout {
	@Override
	public String start(Properties ctx, int windowNo, GridTab tab, GridField field, Object value, Object oldValue) {
		tab.setValue("IsSOTrx", "SO".equals(value));
		if (!Objects.equals(value, oldValue)) {
			tab.setValue("C_Order_ID", null);
			tab.setValue("C_Project_ID", null);
			tab.setValue("R_Request_ID", null);
		}
		return null;
	}
}
