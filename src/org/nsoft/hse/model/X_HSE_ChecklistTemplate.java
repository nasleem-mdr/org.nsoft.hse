/** Model PO untuk HSE_ChecklistTemplate (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_ChecklistTemplate extends PO implements I_HSE_ChecklistTemplate, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_ChecklistTemplate (Properties ctx, int HSE_ChecklistTemplate_ID, String trxName)
	{
		super (ctx, HSE_ChecklistTemplate_ID, trxName);
	}

	public X_HSE_ChecklistTemplate (Properties ctx, String HSE_ChecklistTemplate_UU, String trxName)
	{
		super (ctx, HSE_ChecklistTemplate_UU, trxName);
	}

	public X_HSE_ChecklistTemplate (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_ChecklistTemplate[" + get_ID() + "]";
	}

	@Override
	public void setHSE_ChecklistTemplate_ID (int HSE_ChecklistTemplate_ID)
	{
		if (HSE_ChecklistTemplate_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_ChecklistTemplate_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_ChecklistTemplate_ID, Integer.valueOf(HSE_ChecklistTemplate_ID));
	}

	@Override
	public int getHSE_ChecklistTemplate_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_ChecklistTemplate_ID);
	}

	@Override
	public void setHSE_ChecklistTemplate_UU (String HSE_ChecklistTemplate_UU)
	{
		set_Value (COLUMNNAME_HSE_ChecklistTemplate_UU, HSE_ChecklistTemplate_UU);
	}

	@Override
	public String getHSE_ChecklistTemplate_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_ChecklistTemplate_UU);
	}

	// Reference list HSE_PermitType
	/** Hot Work = HW */
	public static final String PERMITTYPE_HotWork = "HW";
	/** Cold Work = CW */
	public static final String PERMITTYPE_ColdWork = "CW";
	/** Work at Height = WH */
	public static final String PERMITTYPE_WorkatHeight = "WH";
	/** Confined Space = CS */
	public static final String PERMITTYPE_ConfinedSpace = "CS";
	/** Electrical / LOTO = EL */
	public static final String PERMITTYPE_ElectricalLOTO = "EL";
	/** Excavation = EX */
	public static final String PERMITTYPE_Excavation = "EX";
	/** Lifting Operation = LF */
	public static final String PERMITTYPE_LiftingOperation = "LF";
	/** General Work = GW */
	public static final String PERMITTYPE_GeneralWork = "GW";

	@Override
	public void setPermitType (String PermitType)
	{
		set_Value (COLUMNNAME_PermitType, PermitType);
	}

	@Override
	public String getPermitType()
	{
		return (String)get_Value(COLUMNNAME_PermitType);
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
}
