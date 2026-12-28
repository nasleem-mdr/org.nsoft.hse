package org.nsoft.hse.callout;

import java.util.Properties;

import org.adempiere.base.IColumnCallout;
import org.compiere.model.GridField;
import org.compiere.model.GridTab;
import org.compiere.util.DB;
import org.nsoft.hse.model.MJsa;
import org.nsoft.hse.model.MWorkReference;

/** Saat JSA dipilih di PTW: isi Work Reference dari JSA, lalu lengkapi Description dan Work Location. */
public class PermitJsaCallout implements IColumnCallout {
	@Override
	public String start(Properties ctx, int windowNo, GridTab tab, GridField field, Object value, Object oldValue) {
		if (!(value instanceof Number jsa) || jsa.intValue() <= 0)
			return null;
		int workReference = MJsa.workReferenceId(jsa.intValue(), null);
		if (workReference > 0 && !(tab.getValue("HSE_WorkReference_ID") instanceof Number n && n.intValue() > 0)) {
			tab.setValue("HSE_WorkReference_ID", workReference);
			MWorkReference.SourceData data = MWorkReference.sourceData("HSE_WorkReference_ID", workReference, null);
			if (data.bpartnerId() != null)
				tab.setValue("C_BPartner_ID", data.bpartnerId());
			if (data.description() != null)
				tab.setValue("Description", data.description());
			if (data.workLocation() != null)
				tab.setValue("WorkLocation", data.workLocation());
		}
		// Work Reference tanpa lokasi atau uraian: pakai milik JSA, isian yang ada tidak ditimpa
		fillBlank(tab, "WorkLocation", jsa.intValue());
		fillBlank(tab, "Description", jsa.intValue());
		return null;
	}

	/** column berasal dari literal di atas, bukan input user. */
	private static void fillBlank(GridTab tab, String column, int jsaId) {
		Object current = tab.getValue(column);
		if (current != null && !current.toString().isBlank())
			return;
		String text = DB.getSQLValueStringEx(null, "SELECT " + column + " FROM HSE_JSA WHERE HSE_JSA_ID=?", jsaId);
		if (text != null && !text.isBlank())
			tab.setValue(column, text);
	}
}
