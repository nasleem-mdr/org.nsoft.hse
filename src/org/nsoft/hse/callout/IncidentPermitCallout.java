package org.nsoft.hse.callout;

import java.util.Properties;

import org.adempiere.base.IColumnCallout;
import org.compiere.model.GridField;
import org.compiere.model.GridTab;
import org.nsoft.hse.model.MPermit;

/** PTW di Incident adalah rujukan utama: Work Reference, HIRA dan JSA langsung mengikuti. */
public class IncidentPermitCallout implements IColumnCallout {
	@Override
	public String start(Properties ctx, int windowNo, GridTab tab, GridField field, Object value, Object oldValue) {
		if (!(value instanceof Number id) || id.intValue() <= 0) {
			tab.setValue("HSE_HIRA_ID", null);
			tab.setValue("HSE_JSA_ID", null);
			return null;
		}
		MPermit permit = new MPermit(ctx, id.intValue(), null);
		for (String column : new String[] { "HSE_WorkReference_ID", "HSE_HIRA_ID", "HSE_JSA_ID" })
			tab.setValue(column, permit.num(column) > 0 ? permit.num(column) : null);
		// lokasi kejadian boleh berbeda dari lokasi PTW: hanya diisi bila masih kosong
		Object location = tab.getValue("WorkLocation");
		if (location == null || location.toString().isBlank())
			tab.setValue("WorkLocation", permit.str("WorkLocation"));
		return null;
	}
}
