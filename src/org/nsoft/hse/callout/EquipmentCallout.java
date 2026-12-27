package org.nsoft.hse.callout;

import java.util.Properties;

import org.adempiere.base.IColumnCallout;
import org.compiere.model.GridField;
import org.compiere.model.GridTab;
import org.nsoft.hse.model.MEquipment;

/** Isi otomatis di layar saat unit alat dipilih; aturan yang mengikat tetap di beforeSave. */
public class EquipmentCallout implements IColumnCallout {
	@Override
	public String start(Properties ctx, int windowNo, GridTab tab, GridField field, Object value, Object oldValue) {
		int id = value instanceof Number number ? number.intValue() : 0;
		if (id > 0) {
			MEquipment unit = new MEquipment(ctx, id, null);
			unit.values().forEach(tab::setValue);
			int category = unit.num("HSE_EquipmentTemplate_ID");
			if (category > 0 && tab.getValue("HSE_EquipmentTemplate_ID") == null)
				tab.setValue("HSE_EquipmentTemplate_ID", category);
			if (unit.yes("IsCertificateRequired"))
				tab.setValue("IsCertificateRequired", true);
			tab.setValue("IsCertified", !unit.str("CertificateNo").isEmpty());
		} else if (oldValue != null) {
			tab.setValue("CertificateNo", null);
			tab.setValue("CertificateExpiry", null);
			tab.setValue("IsCertified", false);
		}
		return null;
	}
}
