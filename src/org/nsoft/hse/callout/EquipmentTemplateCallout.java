package org.nsoft.hse.callout;

import java.util.Properties;

import org.adempiere.base.IColumnCallout;
import org.compiere.model.GridField;
import org.compiere.model.GridTab;
import org.compiere.util.DB;
import org.nsoft.hse.model.MEquipment;

/** Ganti template pada baris PTW: unit dari kategori lain dilepas, nama mengikuti template. */
public class EquipmentTemplateCallout implements IColumnCallout {
	@Override
	public String start(Properties ctx, int windowNo, GridTab tab, GridField field, Object value, Object oldValue) {
		int id = value instanceof Number number ? number.intValue() : 0;
		if (id <= 0)
			return null;
		if (tab.getValue("HSE_Equipment_ID") instanceof Number unitId && unitId.intValue() > 0) {
			if (new MEquipment(ctx, unitId.intValue(), null).num("HSE_EquipmentTemplate_ID") == id)
				return null;
			tab.setValue("HSE_Equipment_ID", null);
		}
		tab.setValue("Name", DB.getSQLValueStringEx(null,
				"SELECT Name FROM HSE_EquipmentTemplate WHERE HSE_EquipmentTemplate_ID=?", id));
		tab.setValue("IsCertificateRequired", "Y".equals(DB.getSQLValueStringEx(null,
				"SELECT IsCertificateRequired FROM HSE_EquipmentTemplate WHERE HSE_EquipmentTemplate_ID=?", id)));
		return null;
	}
}
