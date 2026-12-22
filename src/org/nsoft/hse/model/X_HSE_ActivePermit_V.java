/** Model PO untuk HSE_ActivePermit_V (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_ActivePermit_V extends PO implements I_HSE_ActivePermit_V, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_ActivePermit_V (Properties ctx, int HSE_ActivePermit_V_ID, String trxName)
	{
		super (ctx, HSE_ActivePermit_V_ID, trxName);
	}

	public X_HSE_ActivePermit_V (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_ActivePermit_V[" + get_ID() + "]";
	}

	@Override
	public void setHSE_ActivePermit_V_ID (int HSE_ActivePermit_V_ID)
	{
		if (HSE_ActivePermit_V_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_ActivePermit_V_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_ActivePermit_V_ID, Integer.valueOf(HSE_ActivePermit_V_ID));
	}

	@Override
	public int getHSE_ActivePermit_V_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_ActivePermit_V_ID);
	}

	@Override
	public void setDocumentNo (String DocumentNo)
	{
		set_ValueNoCheck (COLUMNNAME_DocumentNo, DocumentNo);
	}

	@Override
	public String getDocumentNo()
	{
		return (String)get_Value(COLUMNNAME_DocumentNo);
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
		set_ValueNoCheck (COLUMNNAME_PermitType, PermitType);
	}

	@Override
	public String getPermitType()
	{
		return (String)get_Value(COLUMNNAME_PermitType);
	}

	@Override
	public void setWorkLocation (String WorkLocation)
	{
		set_ValueNoCheck (COLUMNNAME_WorkLocation, WorkLocation);
	}

	@Override
	public String getWorkLocation()
	{
		return (String)get_Value(COLUMNNAME_WorkLocation);
	}

	@Override
	public void setWorkSupervisor_ID (int WorkSupervisor_ID)
	{
		if (WorkSupervisor_ID < 1)
			set_ValueNoCheck (COLUMNNAME_WorkSupervisor_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_WorkSupervisor_ID, Integer.valueOf(WorkSupervisor_ID));
	}

	@Override
	public int getWorkSupervisor_ID()
	{
		return get_ValueAsInt(COLUMNNAME_WorkSupervisor_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getWorkSupervisor() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getWorkSupervisor_ID(), get_TrxName());
	}

	@Override
	public void setStartTime (Timestamp StartTime)
	{
		set_ValueNoCheck (COLUMNNAME_StartTime, StartTime);
	}

	@Override
	public Timestamp getStartTime()
	{
		return (Timestamp)get_Value(COLUMNNAME_StartTime);
	}

	@Override
	public void setEndTime (Timestamp EndTime)
	{
		set_ValueNoCheck (COLUMNNAME_EndTime, EndTime);
	}

	@Override
	public Timestamp getEndTime()
	{
		return (Timestamp)get_Value(COLUMNNAME_EndTime);
	}
}
