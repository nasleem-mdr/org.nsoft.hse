/** Model PO untuk HSE_StatusHistory (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_StatusHistory extends PO implements I_HSE_StatusHistory, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_StatusHistory (Properties ctx, int HSE_StatusHistory_ID, String trxName)
	{
		super (ctx, HSE_StatusHistory_ID, trxName);
	}

	public X_HSE_StatusHistory (Properties ctx, String HSE_StatusHistory_UU, String trxName)
	{
		super (ctx, HSE_StatusHistory_UU, trxName);
	}

	public X_HSE_StatusHistory (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_StatusHistory[" + get_ID() + "]";
	}

	@Override
	public void setHSE_StatusHistory_ID (int HSE_StatusHistory_ID)
	{
		if (HSE_StatusHistory_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_StatusHistory_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_StatusHistory_ID, Integer.valueOf(HSE_StatusHistory_ID));
	}

	@Override
	public int getHSE_StatusHistory_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_StatusHistory_ID);
	}

	@Override
	public void setHSE_StatusHistory_UU (String HSE_StatusHistory_UU)
	{
		set_Value (COLUMNNAME_HSE_StatusHistory_UU, HSE_StatusHistory_UU);
	}

	@Override
	public String getHSE_StatusHistory_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_StatusHistory_UU);
	}

	@Override
	public void setAD_Table_ID (int AD_Table_ID)
	{
		if (AD_Table_ID < 1)
			set_Value (COLUMNNAME_AD_Table_ID, null);
		else
			set_Value (COLUMNNAME_AD_Table_ID, Integer.valueOf(AD_Table_ID));
	}

	@Override
	public int getAD_Table_ID()
	{
		return get_ValueAsInt(COLUMNNAME_AD_Table_ID);
	}

	@Override
	public org.compiere.model.I_AD_Table getAD_Table() throws RuntimeException
	{
		return (org.compiere.model.I_AD_Table)MTable.get(getCtx(), org.compiere.model.I_AD_Table.Table_ID)
			.getPO(getAD_Table_ID(), get_TrxName());
	}

	@Override
	public void setRecord_ID (int Record_ID)
	{
		if (Record_ID < 0)
			set_Value (COLUMNNAME_Record_ID, null);
		else
			set_Value (COLUMNNAME_Record_ID, Integer.valueOf(Record_ID));
	}

	@Override
	public int getRecord_ID()
	{
		return get_ValueAsInt(COLUMNNAME_Record_ID);
	}

	@Override
	public void setDocumentNo (String DocumentNo)
	{
		set_Value (COLUMNNAME_DocumentNo, DocumentNo);
	}

	@Override
	public String getDocumentNo()
	{
		return (String)get_Value(COLUMNNAME_DocumentNo);
	}

	// Reference list HSE_AllStatus
	/** Draft = DR */
	public static final String FROMSTATUS_Draft = "DR";
	/** In Review = IR */
	public static final String FROMSTATUS_InReview = "IR";
	/** Approved = AP */
	public static final String FROMSTATUS_Approved = "AP";
	/** Obsolete = OB */
	public static final String FROMSTATUS_Obsolete = "OB";
	/** Submitted = SB */
	public static final String FROMSTATUS_Submitted = "SB";
	/** Reviewed = RV */
	public static final String FROMSTATUS_Reviewed = "RV";
	/** Active = AC */
	public static final String FROMSTATUS_Active = "AC";
	/** Suspended = SP */
	public static final String FROMSTATUS_Suspended = "SP";
	/** Expired = EX */
	public static final String FROMSTATUS_Expired = "EX";
	/** Closure Review = CR */
	public static final String FROMSTATUS_ClosureReview = "CR";
	/** Closed = CL */
	public static final String FROMSTATUS_Closed = "CL";
	/** Void = VO */
	public static final String FROMSTATUS_Void = "VO";
	/** Reported = RP */
	public static final String FROMSTATUS_Reported = "RP";
	/** Assigned / Assessment = AS */
	public static final String FROMSTATUS_AssignedAssessment = "AS";
	/** Investigation = IN */
	public static final String FROMSTATUS_Investigation = "IN";
	/** Action Open = AO */
	public static final String FROMSTATUS_ActionOpen = "AO";
	/** Verification = VF */
	public static final String FROMSTATUS_Verification = "VF";
	/** In Progress = IP */
	public static final String FROMSTATUS_InProgress = "IP";
	/** Pending Verification = PV */
	public static final String FROMSTATUS_PendingVerification = "PV";
	/** Open = OP */
	public static final String FROMSTATUS_Open = "OP";
	/** Reopened = RO */
	public static final String FROMSTATUS_Reopened = "RO";

	@Override
	public void setFromStatus (String FromStatus)
	{
		set_Value (COLUMNNAME_FromStatus, FromStatus);
	}

	@Override
	public String getFromStatus()
	{
		return (String)get_Value(COLUMNNAME_FromStatus);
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

	@Override
	public void setStatusNote (String StatusNote)
	{
		set_Value (COLUMNNAME_StatusNote, StatusNote);
	}

	@Override
	public String getStatusNote()
	{
		return (String)get_Value(COLUMNNAME_StatusNote);
	}
}
