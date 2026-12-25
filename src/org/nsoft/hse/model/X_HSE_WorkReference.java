/** Model PO untuk HSE_WorkReference (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_WorkReference extends PO implements I_HSE_WorkReference, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_WorkReference (Properties ctx, int HSE_WorkReference_ID, String trxName)
	{
		super (ctx, HSE_WorkReference_ID, trxName);
	}

	public X_HSE_WorkReference (Properties ctx, String HSE_WorkReference_UU, String trxName)
	{
		super (ctx, HSE_WorkReference_UU, trxName);
	}

	public X_HSE_WorkReference (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_WorkReference[" + get_ID() + "]";
	}

	@Override
	public void setHSE_WorkReference_ID (int HSE_WorkReference_ID)
	{
		if (HSE_WorkReference_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_WorkReference_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_WorkReference_ID, Integer.valueOf(HSE_WorkReference_ID));
	}

	@Override
	public int getHSE_WorkReference_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_WorkReference_ID);
	}

	@Override
	public void setHSE_WorkReference_UU (String HSE_WorkReference_UU)
	{
		set_Value (COLUMNNAME_HSE_WorkReference_UU, HSE_WorkReference_UU);
	}

	@Override
	public String getHSE_WorkReference_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_WorkReference_UU);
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

	// Reference list HSE_SourceType
	/** Purchase Order = PO */
	public static final String SOURCETYPE_PurchaseOrder = "PO";
	/** Sales Order = SO */
	public static final String SOURCETYPE_SalesOrder = "SO";
	/** Project = PJ */
	public static final String SOURCETYPE_Project = "PJ";
	/** Request / Work Order = RQ */
	public static final String SOURCETYPE_RequestWorkOrder = "RQ";
	/** Internal = IN */
	public static final String SOURCETYPE_Internal = "IN";
	/** Manual = MN */
	public static final String SOURCETYPE_Manual = "MN";

	@Override
	public void setSourceType (String SourceType)
	{
		set_Value (COLUMNNAME_SourceType, SourceType);
	}

	@Override
	public String getSourceType()
	{
		return (String)get_Value(COLUMNNAME_SourceType);
	}

	@Override
	public void setIsSOTrx (boolean IsSOTrx)
	{
		set_Value (COLUMNNAME_IsSOTrx, Boolean.valueOf(IsSOTrx));
	}

	@Override
	public boolean isSOTrx()
	{
		Object oo = get_Value(COLUMNNAME_IsSOTrx);
		return oo instanceof Boolean b ? b.booleanValue() : "Y".equals(oo);
	}

	@Override
	public void setC_Order_ID (int C_Order_ID)
	{
		if (C_Order_ID < 1)
			set_Value (COLUMNNAME_C_Order_ID, null);
		else
			set_Value (COLUMNNAME_C_Order_ID, Integer.valueOf(C_Order_ID));
	}

	@Override
	public int getC_Order_ID()
	{
		return get_ValueAsInt(COLUMNNAME_C_Order_ID);
	}

	@Override
	public org.compiere.model.I_C_Order getC_Order() throws RuntimeException
	{
		return (org.compiere.model.I_C_Order)MTable.get(getCtx(), org.compiere.model.I_C_Order.Table_ID)
			.getPO(getC_Order_ID(), get_TrxName());
	}

	@Override
	public void setC_Project_ID (int C_Project_ID)
	{
		if (C_Project_ID < 1)
			set_Value (COLUMNNAME_C_Project_ID, null);
		else
			set_Value (COLUMNNAME_C_Project_ID, Integer.valueOf(C_Project_ID));
	}

	@Override
	public int getC_Project_ID()
	{
		return get_ValueAsInt(COLUMNNAME_C_Project_ID);
	}

	@Override
	public org.compiere.model.I_C_Project getC_Project() throws RuntimeException
	{
		return (org.compiere.model.I_C_Project)MTable.get(getCtx(), org.compiere.model.I_C_Project.Table_ID)
			.getPO(getC_Project_ID(), get_TrxName());
	}

	@Override
	public void setR_Request_ID (int R_Request_ID)
	{
		if (R_Request_ID < 1)
			set_Value (COLUMNNAME_R_Request_ID, null);
		else
			set_Value (COLUMNNAME_R_Request_ID, Integer.valueOf(R_Request_ID));
	}

	@Override
	public int getR_Request_ID()
	{
		return get_ValueAsInt(COLUMNNAME_R_Request_ID);
	}

	@Override
	public org.compiere.model.I_R_Request getR_Request() throws RuntimeException
	{
		return (org.compiere.model.I_R_Request)MTable.get(getCtx(), org.compiere.model.I_R_Request.Table_ID)
			.getPO(getR_Request_ID(), get_TrxName());
	}

	@Override
	public void setC_BPartner_ID (int C_BPartner_ID)
	{
		if (C_BPartner_ID < 1)
			set_Value (COLUMNNAME_C_BPartner_ID, null);
		else
			set_Value (COLUMNNAME_C_BPartner_ID, Integer.valueOf(C_BPartner_ID));
	}

	@Override
	public int getC_BPartner_ID()
	{
		return get_ValueAsInt(COLUMNNAME_C_BPartner_ID);
	}

	@Override
	public org.compiere.model.I_C_BPartner getC_BPartner() throws RuntimeException
	{
		return (org.compiere.model.I_C_BPartner)MTable.get(getCtx(), org.compiere.model.I_C_BPartner.Table_ID)
			.getPO(getC_BPartner_ID(), get_TrxName());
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
	public void setStartDate (Timestamp StartDate)
	{
		set_Value (COLUMNNAME_StartDate, StartDate);
	}

	@Override
	public Timestamp getStartDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_StartDate);
	}

	@Override
	public void setEndDate (Timestamp EndDate)
	{
		set_Value (COLUMNNAME_EndDate, EndDate);
	}

	@Override
	public Timestamp getEndDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_EndDate);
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

	// Reference list HSE_WrStatus
	/** Draft = DR */
	public static final String HSESTATUS_Draft = "DR";
	/** Menunggu Review HSE = RV */
	public static final String HSESTATUS_MenungguReviewHse = "RV";
	/** Approved = AP */
	public static final String HSESTATUS_Approved = "AP";
	/** Closed = CL */
	public static final String HSESTATUS_Closed = "CL";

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
