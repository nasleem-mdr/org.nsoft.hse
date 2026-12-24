/** Model PO untuk HSE_IncidentChecklist (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_IncidentChecklist extends PO implements I_HSE_IncidentChecklist, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_IncidentChecklist (Properties ctx, int HSE_IncidentChecklist_ID, String trxName)
	{
		super (ctx, HSE_IncidentChecklist_ID, trxName);
	}

	public X_HSE_IncidentChecklist (Properties ctx, String HSE_IncidentChecklist_UU, String trxName)
	{
		super (ctx, HSE_IncidentChecklist_UU, trxName);
	}

	public X_HSE_IncidentChecklist (Properties ctx, ResultSet rs, String trxName)
	{
		super (ctx, rs, trxName);
	}

	@Override
	protected int get_AccessLevel()
	{
		return accessLevel.intValue();
	}

	@Override
	protected POInfo initPO (Properties ctx)
	{
		return POInfo.getPOInfo (ctx, Table_ID, get_TrxName());
	}

	@Override
	public String toString()
	{
		return "X_HSE_IncidentChecklist[" + get_ID() + "]";
	}

	@Override
	public void setHSE_IncidentChecklist_ID (int HSE_IncidentChecklist_ID)
	{
		if (HSE_IncidentChecklist_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentChecklist_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentChecklist_ID, Integer.valueOf(HSE_IncidentChecklist_ID));
	}

	@Override
	public int getHSE_IncidentChecklist_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_IncidentChecklist_ID);
	}

	@Override
	public void setHSE_IncidentChecklist_UU (String HSE_IncidentChecklist_UU)
	{
		set_Value (COLUMNNAME_HSE_IncidentChecklist_UU, HSE_IncidentChecklist_UU);
	}

	@Override
	public String getHSE_IncidentChecklist_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_IncidentChecklist_UU);
	}

	@Override
	public void setHSE_Incident_ID (int HSE_Incident_ID)
	{
		if (HSE_Incident_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, Integer.valueOf(HSE_Incident_ID));
	}

	@Override
	public int getHSE_Incident_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_Incident_ID);
	}

	@Override
	public PO getHSE_Incident() throws RuntimeException
	{
		if (getHSE_Incident_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_Incident")
			.getPO(getHSE_Incident_ID(), get_TrxName());
	}

	@Override
	public void setSeqNo (int SeqNo)
	{
		set_Value (COLUMNNAME_SeqNo, Integer.valueOf(SeqNo));
	}

	@Override
	public int getSeqNo()
	{
		return get_ValueAsInt(COLUMNNAME_SeqNo);
	}

	@Override
	public void setName (String Name)
	{
		set_Value (COLUMNNAME_Name, Name);
	}

	@Override
	public String getName()
	{
		return (String)get_Value(COLUMNNAME_Name);
	}

	@Override
	public void setIsMandatory (boolean IsMandatory)
	{
		set_Value (COLUMNNAME_IsMandatory, Boolean.valueOf(IsMandatory));
	}

	@Override
	public boolean isMandatory()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsMandatory);
	}

	@Override
	public void setIsChecked (boolean IsChecked)
	{
		set_Value (COLUMNNAME_IsChecked, Boolean.valueOf(IsChecked));
	}

	@Override
	public boolean isChecked()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsChecked);
	}

	@Override
	public void setNote (String Note)
	{
		set_Value (COLUMNNAME_Note, Note);
	}

	@Override
	public String getNote()
	{
		return (String)get_Value(COLUMNNAME_Note);
	}
}
