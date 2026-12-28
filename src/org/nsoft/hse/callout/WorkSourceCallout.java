package org.nsoft.hse.callout;

import java.util.Properties;

import org.adempiere.base.IColumnCallout;
import org.compiere.model.GridField;
import org.compiere.model.GridTab;
import org.nsoft.hse.model.MJsa;
import org.nsoft.hse.model.MWorkReference;

/** Saat Order/Project/Request (atau Work Reference di PTW dan JSA) dipilih, ambil Business Partner, Description, dan Work Location dari sumbernya. */
public class WorkSourceCallout implements IColumnCallout {
	@Override
	public String start(Properties ctx, int windowNo, GridTab tab, GridField field, Object value, Object oldValue) {
		if (!(value instanceof Number id) || id.intValue() <= 0)
			return null;
		MWorkReference.SourceData data = MWorkReference.sourceData(field.getColumnName(), id.intValue(), null);
		if (data.bpartnerId() != null)
			tab.setValue("C_BPartner_ID", data.bpartnerId());
		if (data.description() != null)
			tab.setValue("Description", data.description());
		// hanya Work Reference yang punya lokasi; sumber lain mengembalikan null
		if (data.workLocation() != null)
			tab.setValue("WorkLocation", data.workLocation());
		// PTW: lepaskan JSA milik Work Reference lain
		if ("HSE_Permit".equals(tab.getTableName()) && "HSE_WorkReference_ID".equals(field.getColumnName())
				&& tab.getValue("HSE_JSA_ID") instanceof Number jsa
				&& MJsa.workReferenceId(jsa.intValue(), null) != id.intValue())
			tab.setValue("HSE_JSA_ID", null);
		return null;
	}
}
