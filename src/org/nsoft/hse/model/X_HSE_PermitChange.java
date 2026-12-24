/** Model PO untuk HSE_PermitChange (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_PermitChange extends PO implements I_HSE_PermitChange, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_PermitChange (Properties ctx, int HSE_PermitChange_ID, String trxName)
	{
		super (ctx, HSE_PermitChange_ID, trxName);
	}

	public X_HSE_PermitChange (Properties ctx, String HSE_PermitChange_UU, String trxName)
	{
		super (ctx, HSE_PermitChange_UU, trxName);
	}

	public X_HSE_PermitChange (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_PermitChange[" + get_ID() + "]";
	}

	@Override
	public void setHSE_PermitChange_ID (int HSE_PermitChange_ID)
	{
		if (HSE_PermitChange_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PermitChange_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PermitChange_ID, Integer.valueOf(HSE_PermitChange_ID));
	}

	@Override
	public int getHSE_PermitChange_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_PermitChange_ID);
	}

	@Override
	public void setHSE_PermitChange_UU (String HSE_PermitChange_UU)
	{
		set_Value (COLUMNNAME_HSE_PermitChange_UU, HSE_PermitChange_UU);
	}

	@Override
	public String getHSE_PermitChange_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_PermitChange_UU);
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

	@Override
	public void setHSE_Permit_ID (int HSE_Permit_ID)
	{
		if (HSE_Permit_ID < 1)
			set_Value (COLUMNNAME_HSE_Permit_ID, null);
		else
			set_Value (COLUMNNAME_HSE_Permit_ID, Integer.valueOf(HSE_Permit_ID));
	}

	@Override
	public int getHSE_Permit_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_Permit_ID);
	}

	@Override
	public PO getHSE_Permit() throws RuntimeException
	{
		if (getHSE_Permit_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_Permit")
			.getPO(getHSE_Permit_ID(), get_TrxName());
	}

	@Override
	public void setDescription (String Description)
	{
		set_Value (COLUMNNAME_Description, Description);
	}

	@Override
	public String getDescription()
	{
		return (String)get_Value(COLUMNNAME_Description);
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

	// Reference list HSE_ChangeStatus
	/** Draft = DR */
	public static final String HSESTATUS_Draft = "DR";
	/** Menunggu Review HSE = SB */
	public static final String HSESTATUS_MenungguReviewHse = "SB";
	/** Menunggu Authorized Person = RV */
	public static final String HSESTATUS_MenungguAuthorizedPerson = "RV";
	/** Approved = AP */
	public static final String HSESTATUS_Approved = "AP";
	/** Void = VO */
	public static final String HSESTATUS_Void = "VO";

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
