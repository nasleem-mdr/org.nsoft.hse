package org.nsoft.hse.factory;

import org.adempiere.base.IColumnCallout;
import org.adempiere.base.IColumnCalloutFactory;
import org.nsoft.hse.callout.EquipmentCallout;
import org.nsoft.hse.callout.PersonnelCallout;

public class HSECalloutFactory implements IColumnCalloutFactory {
	@Override
	public IColumnCallout[] getColumnCallouts(String tableName, String columnName) {
		if (tableName.equals("HSE_PermitEquipment") && columnName.equals("HSE_Equipment_ID"))
			return new IColumnCallout[] { new EquipmentCallout() };
		boolean permit = tableName.equals("HSE_PermitPersonnel") && columnName.equals("HSE_PersonnelTemplate_ID");
		boolean master = tableName.equals("HSE_PersonnelTemplate") && columnName.equals("AD_User_ID");
		return permit || master ? new IColumnCallout[] { new PersonnelCallout() } : new IColumnCallout[0];
	}
}
