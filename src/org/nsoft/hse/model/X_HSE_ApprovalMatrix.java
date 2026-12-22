/** Model PO untuk HSE_ApprovalMatrix (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_ApprovalMatrix extends PO implements I_HSE_ApprovalMatrix, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_ApprovalMatrix (Properties ctx, int HSE_ApprovalMatrix_ID, String trxName)
	{
		super (ctx, HSE_ApprovalMatrix_ID, trxName);
	}

	public X_HSE_ApprovalMatrix (Properties ctx, String HSE_ApprovalMatrix_UU, String trxName)
	{
		super (ctx, HSE_ApprovalMatrix_UU, trxName);
	}

	public X_HSE_ApprovalMatrix (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_ApprovalMatrix[" + get_ID() + "]";
	}

	@Override
	public void setHSE_ApprovalMatrix_ID (int HSE_ApprovalMatrix_ID)
	{
		if (HSE_ApprovalMatrix_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_ApprovalMatrix_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_ApprovalMatrix_ID, Integer.valueOf(HSE_ApprovalMatrix_ID));
	}

	@Override
	public int getHSE_ApprovalMatrix_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_ApprovalMatrix_ID);
	}

	@Override
	public void setHSE_ApprovalMatrix_UU (String HSE_ApprovalMatrix_UU)
	{
		set_Value (COLUMNNAME_HSE_ApprovalMatrix_UU, HSE_ApprovalMatrix_UU);
	}

	@Override
	public String getHSE_ApprovalMatrix_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_ApprovalMatrix_UU);
	}

	// Reference list HSE_TableList
	/** HIRA = HSE_HIRA */
	public static final String HSETABLE_HIRA = "HSE_HIRA";
	/** Permit to Work = HSE_Permit */
	public static final String HSETABLE_PermittoWork = "HSE_Permit";
	/** Incident = HSE_Incident */
	public static final String HSETABLE_Incident = "HSE_Incident";
	/** SEO = HSE_SEO */
	public static final String HSETABLE_SEO = "HSE_SEO";
	/** CAPA = HSE_CAPA */
	public static final String HSETABLE_CAPA = "HSE_CAPA";

	@Override
	public void setHSETable (String HSETable)
	{
		set_Value (COLUMNNAME_HSETable, HSETable);
	}

	@Override
	public String getHSETable()
	{
		return (String)get_Value(COLUMNNAME_HSETable);
	}

	// Reference list HSE_AllStatus
	/** Draft = DR */
	public static final String TOSTATUS_Draft = "DR";
	/** In Review = IR */
	public static final String TOSTATUS_InReview = "IR";
	/** Approved = AP */
	public static final String TOSTATUS_Approved = "AP";
	/** Obsolete = OB */
	public static final String TOSTATUS_Obsolete = "OB";
	/** Submitted = SB */
	public static final String TOSTATUS_Submitted = "SB";
	/** Reviewed = RV */
	public static final String TOSTATUS_Reviewed = "RV";
	/** Active = AC */
	public static final String TOSTATUS_Active = "AC";
	/** Suspended = SP */
	public static final String TOSTATUS_Suspended = "SP";
	/** Expired = EX */
	public static final String TOSTATUS_Expired = "EX";
	/** Closure Review = CR */
	public static final String TOSTATUS_ClosureReview = "CR";
	/** Closed = CL */
	public static final String TOSTATUS_Closed = "CL";
	/** Void = VO */
	public static final String TOSTATUS_Void = "VO";
	/** Reported = RP */
	public static final String TOSTATUS_Reported = "RP";
	/** Assigned / Assessment = AS */
	public static final String TOSTATUS_AssignedAssessment = "AS";
	/** Investigation = IN */
	public static final String TOSTATUS_Investigation = "IN";
	/** Action Open = AO */
	public static final String TOSTATUS_ActionOpen = "AO";
	/** Verification = VF */
	public static final String TOSTATUS_Verification = "VF";
	/** In Progress = IP */
	public static final String TOSTATUS_InProgress = "IP";
	/** Pending Verification = PV */
	public static final String TOSTATUS_PendingVerification = "PV";
	/** Open = OP */
	public static final String TOSTATUS_Open = "OP";
	/** Reopened = RO */
	public static final String TOSTATUS_Reopened = "RO";

	@Override
	public void setToStatus (String ToStatus)
	{
		set_Value (COLUMNNAME_ToStatus, ToStatus);
	}

	@Override
	public String getToStatus()
	{
		return (String)get_Value(COLUMNNAME_ToStatus);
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
	public void setAD_Role_ID (int AD_Role_ID)
	{
		if (AD_Role_ID < 1)
			set_Value (COLUMNNAME_AD_Role_ID, null);
		else
			set_Value (COLUMNNAME_AD_Role_ID, Integer.valueOf(AD_Role_ID));
	}

	@Override
	public int getAD_Role_ID()
	{
		return get_ValueAsInt(COLUMNNAME_AD_Role_ID);
	}

	@Override
	public org.compiere.model.I_AD_Role getAD_Role() throws RuntimeException
	{
		return (org.compiere.model.I_AD_Role)MTable.get(getCtx(), org.compiere.model.I_AD_Role.Table_ID)
			.getPO(getAD_Role_ID(), get_TrxName());
	}
}
