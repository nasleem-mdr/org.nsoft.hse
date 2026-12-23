package org.nsoft.hse.callout;

import java.util.Properties;

import org.adempiere.base.IColumnCallout;
import org.compiere.model.GridField;
import org.compiere.model.GridTab;
import org.compiere.model.MUser;
import org.nsoft.hse.model.MPersonnelTemplate;

/** Isi otomatis di layar saat dipilih; aturan yang mengikat tetap di beforeSave. */
public class PersonnelCallout implements IColumnCallout {
	@Override
	public String start(Properties ctx, int windowNo, GridTab tab, GridField field, Object value, Object oldValue) {
		int id = value instanceof Number number ? number.intValue() : 0;
		if (field.getColumnName().equals("AD_User_ID")) {
			// window master: Name mengikuti user
			if (id > 0)
				tab.setValue("Name", MUser.get(ctx, id).getName());
		} else if (id > 0) {
			new MPersonnelTemplate(ctx, id, null).values().forEach(tab::setValue);
		} else if (oldValue != null) {
			for (String column : MPersonnelTemplate.COPIED)
				tab.setValue(column, null);
		}
		return null;
	}
}
