package org.nsoft.hse.callout;

import java.util.Properties;

import org.adempiere.base.IColumnCallout;
import org.compiere.model.GridField;
import org.compiere.model.GridTab;
import org.compiere.model.MUser;
import org.compiere.util.DB;
import org.nsoft.hse.model.MPermitPersonnel;
import org.nsoft.hse.model.MPersonnelDetail;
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
		} else if (field.getColumnName().equals("HSE_PersonnelDetail_ID")) {
			if (id > 0)
				copy(ctx, tab, id);
			else if (oldValue != null)
				copy(ctx, tab, 0);
		} else if (id > 0) {
			MPersonnelTemplate template = new MPersonnelTemplate(ctx, id, null);
			template.values().forEach(tab::setValue);
			int detailId = template.soleDetailId();
			tab.setValue("HSE_PersonnelDetail_ID", detailId > 0 ? detailId : null);
			copy(ctx, tab, detailId);
		} else if (oldValue != null) {
			for (String column : MPersonnelTemplate.COPIED)
				tab.setValue(column, null);
			tab.setValue("HSE_PersonnelDetail_ID", null);
			copy(ctx, tab, 0);
		}
		return null;
	}

	/** id 0 mengosongkan kolom sertifikat. */
	private void copy(Properties ctx, GridTab tab, int id) {
		MPersonnelDetail detail = id > 0 ? new MPersonnelDetail(ctx, id, null) : null;
		for (String column : MPersonnelDetail.COPIED)
			tab.setValue(column, detail == null ? null : detail.get_Value(column));
		// peringatan langsung tampil; aturan blokir tetap di beforeSave
		if (tab.getValue("HSE_Permit_ID") instanceof Number permitId)
			tab.setValue("CertificateWarning", MPermitPersonnel.expiryWarning(
					detail == null ? null : detail.time("CertificateExpiry"), DB.getSQLValueTSEx(null,
					"SELECT EndTime FROM HSE_Permit WHERE HSE_Permit_ID=?", permitId.intValue())));
	}
}
