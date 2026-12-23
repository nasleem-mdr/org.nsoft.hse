/** Model PO untuk HSE_SEO (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_SEO extends PO implements I_HSE_SEO, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_SEO (Properties ctx, int HSE_SEO_ID, String trxName)
	{
		super (ctx, HSE_SEO_ID, trxName);
	}

	public X_HSE_SEO (Properties ctx, String HSE_SEO_UU, String trxName)
	{
		super (ctx, HSE_SEO_UU, trxName);
	}

	public X_HSE_SEO (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_SEO[" + get_ID() + "]";
	}

	@Override
	public void setHSE_SEO_ID (int HSE_SEO_ID)
	{
		if (HSE_SEO_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_SEO_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_SEO_ID, Integer.valueOf(HSE_SEO_ID));
	}

	@Override
	public int getHSE_SEO_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_SEO_ID);
	}

	@Override
	public void setHSE_SEO_UU (String HSE_SEO_UU)
	{
		set_Value (COLUMNNAME_HSE_SEO_UU, HSE_SEO_UU);
	}

	@Override
	public String getHSE_SEO_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_SEO_UU);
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

	// Reference list HSE_SeoStatus
	/** Draft = SB */
	public static final String HSESTATUS_Draft = "SB";
	/** Menunggu Review QC = RV */
	public static final String HSESTATUS_MenungguReviewQc = "RV";
	/** Menunggu PIC = AS */
	public static final String HSESTATUS_MenungguPic = "AS";
	/** Tindak Lanjut = IP */
	public static final String HSESTATUS_TindakLanjut = "IP";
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

	@Override
	public void setReporter_ID (int Reporter_ID)
	{
		if (Reporter_ID < 1)
			set_Value (COLUMNNAME_Reporter_ID, null);
		else
			set_Value (COLUMNNAME_Reporter_ID, Integer.valueOf(Reporter_ID));
	}

	@Override
	public int getReporter_ID()
	{
		return get_ValueAsInt(COLUMNNAME_Reporter_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getReporter() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getReporter_ID(), get_TrxName());
	}

	@Override
	public void setEventDate (Timestamp EventDate)
	{
		set_Value (COLUMNNAME_EventDate, EventDate);
	}

	@Override
	public Timestamp getEventDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_EventDate);
	}

	// Reference list HSE_ObservationType
	/** Unsafe Act = UA */
	public static final String OBSERVATIONTYPE_UnsafeAct = "UA";
	/** Unsafe Condition = UC */
	public static final String OBSERVATIONTYPE_UnsafeCondition = "UC";
	/** Positive Observation = PO */
	public static final String OBSERVATIONTYPE_PositiveObservation = "PO";
	/** Improvement = IM */
	public static final String OBSERVATIONTYPE_Improvement = "IM";
	/** Near Miss = NM */
	public static final String OBSERVATIONTYPE_NearMiss = "NM";

	@Override
	public void setObservationType (String ObservationType)
	{
		set_Value (COLUMNNAME_ObservationType, ObservationType);
	}

	@Override
	public String getObservationType()
	{
		return (String)get_Value(COLUMNNAME_ObservationType);
	}

	// Reference list HSE_Category
	/** PPE = PP */
	public static final String CATEGORY_PPE = "PP";
	/** Housekeeping = HK */
	public static final String CATEGORY_Housekeeping = "HK";
	/** Electrical = EL */
	public static final String CATEGORY_Electrical = "EL";
	/** Work at Height = WH */
	public static final String CATEGORY_WorkatHeight = "WH";
	/** Fire = FR */
	public static final String CATEGORY_Fire = "FR";
	/** Machine = MC */
	public static final String CATEGORY_Machine = "MC";
	/** Environment = EV */
	public static final String CATEGORY_Environment = "EV";
	/** Other = OT */
	public static final String CATEGORY_Other = "OT";

	@Override
	public void setCategory (String Category)
	{
		set_Value (COLUMNNAME_Category, Category);
	}

	@Override
	public String getCategory()
	{
		return (String)get_Value(COLUMNNAME_Category);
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
	public void setImmediateAction (String ImmediateAction)
	{
		set_Value (COLUMNNAME_ImmediateAction, ImmediateAction);
	}

	@Override
	public String getImmediateAction()
	{
		return (String)get_Value(COLUMNNAME_ImmediateAction);
	}

	@Override
	public void setPIC_ID (int PIC_ID)
	{
		if (PIC_ID < 1)
			set_Value (COLUMNNAME_PIC_ID, null);
		else
			set_Value (COLUMNNAME_PIC_ID, Integer.valueOf(PIC_ID));
	}

	@Override
	public int getPIC_ID()
	{
		return get_ValueAsInt(COLUMNNAME_PIC_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getPIC() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getPIC_ID(), get_TrxName());
	}

	@Override
	public void setDueDate (Timestamp DueDate)
	{
		set_Value (COLUMNNAME_DueDate, DueDate);
	}

	@Override
	public Timestamp getDueDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_DueDate);
	}

	@Override
	public void setActionTaken (String ActionTaken)
	{
		set_Value (COLUMNNAME_ActionTaken, ActionTaken);
	}

	@Override
	public String getActionTaken()
	{
		return (String)get_Value(COLUMNNAME_ActionTaken);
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
	public void setCreateCAPA (String CreateCAPA)
	{
		set_Value (COLUMNNAME_CreateCAPA, CreateCAPA);
	}

	@Override
	public String getCreateCAPA()
	{
		return (String)get_Value(COLUMNNAME_CreateCAPA);
	}

	@Override
	public void setCreateIncident (String CreateIncident)
	{
		set_Value (COLUMNNAME_CreateIncident, CreateIncident);
	}

	@Override
	public String getCreateIncident()
	{
		return (String)get_Value(COLUMNNAME_CreateIncident);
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
	public static final String DOCSTATUS_InProgress = "IP";
	/** Completed = CO */
	public static final String DOCSTATUS_Completed = "CO";
	/** NotApproved = NA */
	public static final String DOCSTATUS_NotApproved = "NA";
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
	public void setObservedPerson_ID (int ObservedPerson_ID)
	{
		if (ObservedPerson_ID < 1)
			set_Value (COLUMNNAME_ObservedPerson_ID, null);
		else
			set_Value (COLUMNNAME_ObservedPerson_ID, Integer.valueOf(ObservedPerson_ID));
	}

	@Override
	public int getObservedPerson_ID()
	{
		return get_ValueAsInt(COLUMNNAME_ObservedPerson_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getObservedPerson() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getObservedPerson_ID(), get_TrxName());
	}

	@Override
	public void setIsQCReviewed (boolean IsQCReviewed)
	{
		set_Value (COLUMNNAME_IsQCReviewed, Boolean.valueOf(IsQCReviewed));
	}

	@Override
	public boolean isQCReviewed()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsQCReviewed);
	}

	@Override
	public void setQCReviewedBy_ID (int QCReviewedBy_ID)
	{
		if (QCReviewedBy_ID < 1)
			set_Value (COLUMNNAME_QCReviewedBy_ID, null);
		else
			set_Value (COLUMNNAME_QCReviewedBy_ID, Integer.valueOf(QCReviewedBy_ID));
	}

	@Override
	public int getQCReviewedBy_ID()
	{
		return get_ValueAsInt(COLUMNNAME_QCReviewedBy_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getQCReviewedBy() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getQCReviewedBy_ID(), get_TrxName());
	}

	@Override
	public void setDateQCReviewed (Timestamp DateQCReviewed)
	{
		set_Value (COLUMNNAME_DateQCReviewed, DateQCReviewed);
	}

	@Override
	public Timestamp getDateQCReviewed()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateQCReviewed);
	}

	@Override
	public void setIsPICAcknowledged (boolean IsPICAcknowledged)
	{
		set_Value (COLUMNNAME_IsPICAcknowledged, Boolean.valueOf(IsPICAcknowledged));
	}

	@Override
	public boolean isPICAcknowledged()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsPICAcknowledged);
	}

	@Override
	public void setDatePICAcknowledged (Timestamp DatePICAcknowledged)
	{
		set_Value (COLUMNNAME_DatePICAcknowledged, DatePICAcknowledged);
	}

	@Override
	public Timestamp getDatePICAcknowledged()
	{
		return (Timestamp)get_Value(COLUMNNAME_DatePICAcknowledged);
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
}
