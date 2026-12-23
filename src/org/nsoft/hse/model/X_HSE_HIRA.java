/** Model PO untuk HSE_HIRA (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_HIRA extends PO implements I_HSE_HIRA, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_HIRA (Properties ctx, int HSE_HIRA_ID, String trxName)
	{
		super (ctx, HSE_HIRA_ID, trxName);
	}

	public X_HSE_HIRA (Properties ctx, String HSE_HIRA_UU, String trxName)
	{
		super (ctx, HSE_HIRA_UU, trxName);
	}

	public X_HSE_HIRA (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_HIRA[" + get_ID() + "]";
	}

	@Override
	public void setHSE_HIRA_ID (int HSE_HIRA_ID)
	{
		if (HSE_HIRA_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_HIRA_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_HIRA_ID, Integer.valueOf(HSE_HIRA_ID));
	}

	@Override
	public int getHSE_HIRA_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_HIRA_ID);
	}

	@Override
	public void setHSE_HIRA_UU (String HSE_HIRA_UU)
	{
		set_Value (COLUMNNAME_HSE_HIRA_UU, HSE_HIRA_UU);
	}

	@Override
	public String getHSE_HIRA_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_HIRA_UU);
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

	@Override
	public void setDateDoc (Timestamp DateDoc)
	{
		set_Value (COLUMNNAME_DateDoc, DateDoc);
	}

	@Override
	public Timestamp getDateDoc()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateDoc);
	}

	// Reference list HSE_HiraStatus
	/** Draft = DR */
	public static final String HSESTATUS_Draft = "DR";
	/** Menunggu Review HSE = IR */
	public static final String HSESTATUS_MenungguReviewHse = "IR";
	/** Menunggu HSE Manager = MG */
	public static final String HSESTATUS_MenungguHseManager = "MG";
	/** Approved / Active = AP */
	public static final String HSESTATUS_ApprovedActive = "AP";
	/** Obsolete = OB */
	public static final String HSESTATUS_Obsolete = "OB";

	@Override
	public void setHSEStatus (String HSEStatus)
	{
		set_Value (COLUMNNAME_HSEStatus, HSEStatus);
	}

	@Override
	public String getHSEStatus()
	{
		return (String)get_Value(COLUMNNAME_HSEStatus);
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
	public void setActivity (String Activity)
	{
		set_Value (COLUMNNAME_Activity, Activity);
	}

	@Override
	public String getActivity()
	{
		return (String)get_Value(COLUMNNAME_Activity);
	}

	@Override
	public void setWorkLocation (String WorkLocation)
	{
		set_Value (COLUMNNAME_WorkLocation, WorkLocation);
	}

	@Override
	public String getWorkLocation()
	{
		return (String)get_Value(COLUMNNAME_WorkLocation);
	}

	@Override
	public void setHSE_WorkReference_ID (int HSE_WorkReference_ID)
	{
		if (HSE_WorkReference_ID < 1)
			set_Value (COLUMNNAME_HSE_WorkReference_ID, null);
		else
			set_Value (COLUMNNAME_HSE_WorkReference_ID, Integer.valueOf(HSE_WorkReference_ID));
	}

	@Override
	public int getHSE_WorkReference_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_WorkReference_ID);
	}

	@Override
	public PO getHSE_WorkReference() throws RuntimeException
	{
		if (getHSE_WorkReference_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_WorkReference")
			.getPO(getHSE_WorkReference_ID(), get_TrxName());
	}

	@Override
	public void setOwner_ID (int Owner_ID)
	{
		if (Owner_ID < 1)
			set_Value (COLUMNNAME_Owner_ID, null);
		else
			set_Value (COLUMNNAME_Owner_ID, Integer.valueOf(Owner_ID));
	}

	@Override
	public int getOwner_ID()
	{
		return get_ValueAsInt(COLUMNNAME_Owner_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getOwner() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getOwner_ID(), get_TrxName());
	}

	@Override
	public void setRevisionNo (int RevisionNo)
	{
		set_Value (COLUMNNAME_RevisionNo, Integer.valueOf(RevisionNo));
	}

	@Override
	public int getRevisionNo()
	{
		return get_ValueAsInt(COLUMNNAME_RevisionNo);
	}

	@Override
	public void setPreviousHIRA_ID (int PreviousHIRA_ID)
	{
		if (PreviousHIRA_ID < 1)
			set_Value (COLUMNNAME_PreviousHIRA_ID, null);
		else
			set_Value (COLUMNNAME_PreviousHIRA_ID, Integer.valueOf(PreviousHIRA_ID));
	}

	@Override
	public int getPreviousHIRA_ID()
	{
		return get_ValueAsInt(COLUMNNAME_PreviousHIRA_ID);
	}

	@Override
	public PO getPreviousHIRA() throws RuntimeException
	{
		if (getPreviousHIRA_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_HIRA")
			.getPO(getPreviousHIRA_ID(), get_TrxName());
	}

	@Override
	public void setApprovedBy_ID (int ApprovedBy_ID)
	{
		if (ApprovedBy_ID < 1)
			set_Value (COLUMNNAME_ApprovedBy_ID, null);
		else
			set_Value (COLUMNNAME_ApprovedBy_ID, Integer.valueOf(ApprovedBy_ID));
	}

	@Override
	public int getApprovedBy_ID()
	{
		return get_ValueAsInt(COLUMNNAME_ApprovedBy_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getApprovedBy() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getApprovedBy_ID(), get_TrxName());
	}

	@Override
	public void setDateApproved (Timestamp DateApproved)
	{
		set_Value (COLUMNNAME_DateApproved, DateApproved);
	}

	@Override
	public Timestamp getDateApproved()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateApproved);
	}

	@Override
	public void setReviseHIRA (String ReviseHIRA)
	{
		set_Value (COLUMNNAME_ReviseHIRA, ReviseHIRA);
	}

	@Override
	public String getReviseHIRA()
	{
		return (String)get_Value(COLUMNNAME_ReviseHIRA);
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

	/** Drafted = DR */
	public static final String DOCSTATUS_Drafted = "DR";
	/** InProgress = IP */
	public static final String DOCSTATUS_Inprogress = "IP";
	/** Completed = CO */
	public static final String DOCSTATUS_Completed = "CO";
	/** NotApproved = NA */
	public static final String DOCSTATUS_Notapproved = "NA";
	/** Invalid = IN */
	public static final String DOCSTATUS_Invalid = "IN";
	/** Voided = VO */
	public static final String DOCSTATUS_Voided = "VO";
	/** Closed = CL */
	public static final String DOCSTATUS_Closed = "CL";

	@Override
	public void setDocStatus (String DocStatus)
	{
		set_Value (COLUMNNAME_DocStatus, DocStatus);
	}

	@Override
	public String getDocStatus()
	{
		return (String)get_Value(COLUMNNAME_DocStatus);
	}

	@Override
	public void setApprovalStep (int ApprovalStep)
	{
		set_Value (COLUMNNAME_ApprovalStep, Integer.valueOf(ApprovalStep));
	}

	@Override
	public int getApprovalStep()
	{
		return get_ValueAsInt(COLUMNNAME_ApprovalStep);
	}

	@Override
	public void setIsApproved (boolean IsApproved)
	{
		set_Value (COLUMNNAME_IsApproved, Boolean.valueOf(IsApproved));
	}

	@Override
	public boolean isApproved()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsApproved);
	}

	@Override
	public void setProcessed (boolean Processed)
	{
		set_Value (COLUMNNAME_Processed, Boolean.valueOf(Processed));
	}

	@Override
	public boolean isProcessed()
	{
		return get_ValueAsBoolean(COLUMNNAME_Processed);
	}

	@Override
	public void setClosedBy_ID (int ClosedBy_ID)
	{
		if (ClosedBy_ID < 1)
			set_Value (COLUMNNAME_ClosedBy_ID, null);
		else
			set_Value (COLUMNNAME_ClosedBy_ID, Integer.valueOf(ClosedBy_ID));
	}

	@Override
	public int getClosedBy_ID()
	{
		return get_ValueAsInt(COLUMNNAME_ClosedBy_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getClosedBy() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getClosedBy_ID(), get_TrxName());
	}

	@Override
	public void setDateClosed (Timestamp DateClosed)
	{
		set_Value (COLUMNNAME_DateClosed, DateClosed);
	}

	@Override
	public Timestamp getDateClosed()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateClosed);
	}

	/** Complete = CO */
	public static final String DOCACTION_Complete = "CO";
	/** Prepare = PR */
	public static final String DOCACTION_Prepare = "PR";
	/** Close = CL */
	public static final String DOCACTION_Close = "CL";
	/** Void = VO */
	public static final String DOCACTION_Void = "VO";
	/** None = -- */
	public static final String DOCACTION_None = "--";

	@Override
	public void setDocAction (String DocAction)
	{
		set_Value (COLUMNNAME_DocAction, DocAction);
	}

	@Override
	public String getDocAction()
	{
		return (String)get_Value(COLUMNNAME_DocAction);
	}
}
