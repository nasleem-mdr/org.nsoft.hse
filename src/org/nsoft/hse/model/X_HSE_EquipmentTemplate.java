/** Model PO untuk HSE_EquipmentTemplate (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_EquipmentTemplate extends PO implements I_HSE_EquipmentTemplate, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_EquipmentTemplate (Properties ctx, int HSE_EquipmentTemplate_ID, String trxName)
	{
		super (ctx, HSE_EquipmentTemplate_ID, trxName);
	}

	public X_HSE_EquipmentTemplate (Properties ctx, String HSE_EquipmentTemplate_UU, String trxName)
	{
		super (ctx, HSE_EquipmentTemplate_UU, trxName);
	}

	public X_HSE_EquipmentTemplate (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_EquipmentTemplate[" + get_ID() + "]";
	}

	@Override
	public void setHSE_EquipmentTemplate_ID (int HSE_EquipmentTemplate_ID)
	{
		if (HSE_EquipmentTemplate_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_EquipmentTemplate_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_EquipmentTemplate_ID, Integer.valueOf(HSE_EquipmentTemplate_ID));
	}

	@Override
	public int getHSE_EquipmentTemplate_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_EquipmentTemplate_ID);
	}

	@Override
	public void setHSE_EquipmentTemplate_UU (String HSE_EquipmentTemplate_UU)
	{
		set_Value (COLUMNNAME_HSE_EquipmentTemplate_UU, HSE_EquipmentTemplate_UU);
	}

	@Override
	public String getHSE_EquipmentTemplate_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_EquipmentTemplate_UU);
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
	public void setIsCertificateRequired (boolean IsCertificateRequired)
	{
		set_Value (COLUMNNAME_IsCertificateRequired, Boolean.valueOf(IsCertificateRequired));
	}

	@Override
	public boolean isCertificateRequired()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsCertificateRequired);
	}
}
