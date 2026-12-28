package org.nsoft.hse.factory;

import org.adempiere.base.IColumnCallout;
import org.nsoft.hse.callout.SequenceCallout;
import org.adempiere.base.IColumnCalloutFactory;
import org.nsoft.hse.callout.EquipmentCallout;
import org.nsoft.hse.callout.EquipmentTemplateCallout;
import org.nsoft.hse.callout.IncidentPermitCallout;
import org.nsoft.hse.callout.PermitJsaCallout;
import org.nsoft.hse.callout.PersonnelCallout;
import org.nsoft.hse.callout.SourceTypeCallout;
import org.nsoft.hse.callout.WorkSourceCallout;

public class HSECalloutFactory implements IColumnCalloutFactory {
	@Override
	public IColumnCallout[] getColumnCallouts(String tableName, String columnName) {
		if (tableName.equals("HSE_Incident") && columnName.equals("HSE_Permit_ID"))
			return new IColumnCallout[] { new IncidentPermitCallout() };
		if (tableName.equals("HSE_PermitEquipment") && columnName.equals("HSE_Equipment_ID"))
			return new IColumnCallout[] { new EquipmentCallout() };
		if (tableName.equals("HSE_PermitEquipment") && columnName.equals("HSE_EquipmentTemplate_ID"))
			return new IColumnCallout[] { new EquipmentTemplateCallout() };
		if (tableName.equals("HSE_WorkReference") && columnName.equals("SourceType"))
			return new IColumnCallout[] { new SourceTypeCallout() };
		if (tableName.equals("HSE_WorkReference")
				&& (columnName.equals("C_Order_ID") || columnName.equals("C_Project_ID") || columnName.equals("R_Request_ID")))
			return new IColumnCallout[] { new WorkSourceCallout() };
		if ((tableName.equals("HSE_Permit") || tableName.equals("HSE_JSA"))
				&& columnName.equals("HSE_WorkReference_ID"))
			return new IColumnCallout[] { new WorkSourceCallout() };
		if (tableName.equals("HSE_Permit") && columnName.equals("HSE_JSA_ID"))
			return new IColumnCallout[] { new PermitJsaCallout() };
		if ((tableName.equals("HSE_ChecklistTemplate") || tableName.equals("HSE_EquipmentTemplate"))
				&& columnName.equals("PermitType"))
			return new IColumnCallout[] { new SequenceCallout() };
		boolean permit = tableName.equals("HSE_PermitPersonnel") && (columnName.equals("HSE_PersonnelTemplate_ID")
				|| columnName.equals("HSE_PersonnelDetail_ID"));
		boolean master = tableName.equals("HSE_PersonnelTemplate") && columnName.equals("AD_User_ID");
		return permit || master ? new IColumnCallout[] { new PersonnelCallout() } : new IColumnCallout[0];
	}
}
