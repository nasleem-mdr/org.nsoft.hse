/******************************************************************************
 * Product: iDempiere ERP & CRM Smart Business Solution                       *
 * Copyright (C) 1999-2012 ComPiere, Inc. All Rights Reserved.                *
 * This program is free software, you can redistribute it and/or modify it    *
 * under the terms version 2 of the GNU General Public License as published   *
 * by the Free Software Foundation. This program is distributed in the hope   *
 * that it will be useful, but WITHOUT ANY WARRANTY, without even the implied *
 * warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.           *
 * See the GNU General Public License for more details.                       *
 * You should have received a copy of the GNU General Public License along    *
 * with this program, if not, write to the Free Software Foundation, Inc.,    *
 * 59 Temple Place, Suite 330, Boston, MA 02111-1307 USA.                     *
 * For the text or an alternative of this public license, you may reach us    *
 * ComPiere, Inc., 2620 Augustine Dr. #245, Santa Clara, CA 95054, USA        *
 * or via info@compiere.org or http://www.compiere.org/license.html           *
 *****************************************************************************/
/** Generated Model - DO NOT CHANGE */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.*;

/** Generated Model for HSE_SEO
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_SEO")
public class X_HSE_SEO extends PO implements I_HSE_SEO, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_SEO (Properties ctx, int HSE_SEO_ID, String trxName)
    {
      super (ctx, HSE_SEO_ID, trxName);
      /** if (HSE_SEO_ID == 0)
        {
			setCategory (null);
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDescription (null);
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setEventDate (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setHSEStatus (null);
// SB
			setHSE_SEO_ID (0);
			setIsApproved (false);
// N
			setIsPICAcknowledged (false);
// N
			setIsQCReviewed (false);
// N
			setObservationType (null);
			setProcessed (false);
// N
			setWorkLocation (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_SEO (Properties ctx, int HSE_SEO_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_SEO_ID, trxName, virtualColumns);
      /** if (HSE_SEO_ID == 0)
        {
			setCategory (null);
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDescription (null);
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setEventDate (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setHSEStatus (null);
// SB
			setHSE_SEO_ID (0);
			setIsApproved (false);
// N
			setIsPICAcknowledged (false);
// N
			setIsQCReviewed (false);
// N
			setObservationType (null);
			setProcessed (false);
// N
			setWorkLocation (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_SEO (Properties ctx, String HSE_SEO_UU, String trxName)
    {
      super (ctx, HSE_SEO_UU, trxName);
      /** if (HSE_SEO_UU == null)
        {
			setCategory (null);
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDescription (null);
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setEventDate (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setHSEStatus (null);
// SB
			setHSE_SEO_ID (0);
			setIsApproved (false);
// N
			setIsPICAcknowledged (false);
// N
			setIsQCReviewed (false);
// N
			setObservationType (null);
			setProcessed (false);
// N
			setWorkLocation (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_SEO (Properties ctx, String HSE_SEO_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_SEO_UU, trxName, virtualColumns);
      /** if (HSE_SEO_UU == null)
        {
			setCategory (null);
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDescription (null);
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setEventDate (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setHSEStatus (null);
// SB
			setHSE_SEO_ID (0);
			setIsApproved (false);
// N
			setIsPICAcknowledged (false);
// N
			setIsQCReviewed (false);
// N
			setObservationType (null);
			setProcessed (false);
// N
			setWorkLocation (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_SEO (Properties ctx, ResultSet rs, String trxName)
    {
      super (ctx, rs, trxName);
    }

    /** AccessLevel
      * @return 3 - Client - Org
      */
    protected int get_AccessLevel()
    {
      return accessLevel.intValue();
    }

    /** Load Meta Data */
    protected POInfo initPO (Properties ctx)
    {
      POInfo poi = POInfo.getPOInfo (ctx, Table_ID, get_TrxName());
      return poi;
    }

    public String toString()
    {
      StringBuilder sb = new StringBuilder ("X_HSE_SEO[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Action Taken.
		@param ActionTaken Action Taken
	*/
	public void setActionTaken (String ActionTaken)
	{
		set_Value (COLUMNNAME_ActionTaken, ActionTaken);
	}

	/** Get Action Taken.
		@return Action Taken	  */
	public String getActionTaken()
	{
		return (String)get_Value(COLUMNNAME_ActionTaken);
	}

	/** Set Approval Step.
		@param ApprovalStep Approval Step
	*/
	public void setApprovalStep (int ApprovalStep)
	{
		set_Value (COLUMNNAME_ApprovalStep, Integer.valueOf(ApprovalStep));
	}

	/** Get Approval Step.
		@return Approval Step	  */
	public int getApprovalStep()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ApprovalStep);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getApprovedBy() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getApprovedBy_ID(), get_TrxName());
	}

	/** Set Approved By.
		@param ApprovedBy_ID Approved By
	*/
	public void setApprovedBy_ID (int ApprovedBy_ID)
	{
		if (ApprovedBy_ID < 1)
			set_Value (COLUMNNAME_ApprovedBy_ID, null);
		else
			set_Value (COLUMNNAME_ApprovedBy_ID, Integer.valueOf(ApprovedBy_ID));
	}

	/** Get Approved By.
		@return Approved By	  */
	public int getApprovedBy_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ApprovedBy_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_C_DocType getC_DocType() throws RuntimeException
	{
		return (org.compiere.model.I_C_DocType)MTable.get(getCtx(), org.compiere.model.I_C_DocType.Table_ID)
			.getPO(getC_DocType_ID(), get_TrxName());
	}

	/** Set Document Type.
		@param C_DocType_ID Document type or rules
	*/
	public void setC_DocType_ID (int C_DocType_ID)
	{
		if (C_DocType_ID < 0)
			set_ValueNoCheck (COLUMNNAME_C_DocType_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_C_DocType_ID, Integer.valueOf(C_DocType_ID));
	}

	/** Get Document Type.
		@return Document type or rules
	  */
	public int getC_DocType_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_C_DocType_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Electrical = EL */
	public static final String CATEGORY_Electrical = "EL";
	/** Environment = EV */
	public static final String CATEGORY_Environment = "EV";
	/** Fire = FR */
	public static final String CATEGORY_Fire = "FR";
	/** Housekeeping = HK */
	public static final String CATEGORY_Housekeeping = "HK";
	/** Machine = MC */
	public static final String CATEGORY_Machine = "MC";
	/** Other = OT */
	public static final String CATEGORY_Other = "OT";
	/** PPE = PP */
	public static final String CATEGORY_PPE = "PP";
	/** Work at Height = WH */
	public static final String CATEGORY_WorkAtHeight = "WH";
	/** Set Category.
		@param Category Category
	*/
	public void setCategory (String Category)
	{

		set_Value (COLUMNNAME_Category, Category);
	}

	/** Get Category.
		@return Category	  */
	public String getCategory()
	{
		return (String)get_Value(COLUMNNAME_Category);
	}

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getClosedBy() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getClosedBy_ID(), get_TrxName());
	}

	/** Set Closed By.
		@param ClosedBy_ID Closed By
	*/
	public void setClosedBy_ID (int ClosedBy_ID)
	{
		if (ClosedBy_ID < 1)
			set_Value (COLUMNNAME_ClosedBy_ID, null);
		else
			set_Value (COLUMNNAME_ClosedBy_ID, Integer.valueOf(ClosedBy_ID));
	}

	/** Get Closed By.
		@return Closed By	  */
	public int getClosedBy_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ClosedBy_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Create CAPA.
		@param CreateCAPA Create CAPA
	*/
	public void setCreateCAPA (String CreateCAPA)
	{
		set_Value (COLUMNNAME_CreateCAPA, CreateCAPA);
	}

	/** Get Create CAPA.
		@return Create CAPA	  */
	public String getCreateCAPA()
	{
		return (String)get_Value(COLUMNNAME_CreateCAPA);
	}

	/** Set Create Incident.
		@param CreateIncident Create Incident
	*/
	public void setCreateIncident (String CreateIncident)
	{
		set_Value (COLUMNNAME_CreateIncident, CreateIncident);
	}

	/** Get Create Incident.
		@return Create Incident	  */
	public String getCreateIncident()
	{
		return (String)get_Value(COLUMNNAME_CreateIncident);
	}

	/** Set Date Approved.
		@param DateApproved Date Approved
	*/
	public void setDateApproved (Timestamp DateApproved)
	{
		set_Value (COLUMNNAME_DateApproved, DateApproved);
	}

	/** Get Date Approved.
		@return Date Approved	  */
	public Timestamp getDateApproved()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateApproved);
	}

	/** Set Date Closed.
		@param DateClosed Date Closed
	*/
	public void setDateClosed (Timestamp DateClosed)
	{
		set_Value (COLUMNNAME_DateClosed, DateClosed);
	}

	/** Get Date Closed.
		@return Date Closed	  */
	public Timestamp getDateClosed()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateClosed);
	}

	/** Set Document Date.
		@param DateDoc Date of the Document
	*/
	public void setDateDoc (Timestamp DateDoc)
	{
		set_Value (COLUMNNAME_DateDoc, DateDoc);
	}

	/** Get Document Date.
		@return Date of the Document
	  */
	public Timestamp getDateDoc()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateDoc);
	}

	/** Set Date PIC Acknowledged.
		@param DatePICAcknowledged Date PIC Acknowledged
	*/
	public void setDatePICAcknowledged (Timestamp DatePICAcknowledged)
	{
		set_Value (COLUMNNAME_DatePICAcknowledged, DatePICAcknowledged);
	}

	/** Get Date PIC Acknowledged.
		@return Date PIC Acknowledged	  */
	public Timestamp getDatePICAcknowledged()
	{
		return (Timestamp)get_Value(COLUMNNAME_DatePICAcknowledged);
	}

	/** Set Date QC Reviewed.
		@param DateQCReviewed Date QC Reviewed
	*/
	public void setDateQCReviewed (Timestamp DateQCReviewed)
	{
		set_Value (COLUMNNAME_DateQCReviewed, DateQCReviewed);
	}

	/** Get Date QC Reviewed.
		@return Date QC Reviewed	  */
	public Timestamp getDateQCReviewed()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateQCReviewed);
	}

	/** Set Description.
		@param Description Optional short description of the record
	*/
	public void setDescription (String Description)
	{
		set_Value (COLUMNNAME_Description, Description);
	}

	/** Get Description.
		@return Optional short description of the record
	  */
	public String getDescription()
	{
		return (String)get_Value(COLUMNNAME_Description);
	}

	/** DocAction AD_Reference_ID=135 */
	public static final int DOCACTION_AD_Reference_ID=135;
	/** &lt;None&gt; = -- */
	public static final String DOCACTION_None = "--";
	/** Approve = AP */
	public static final String DOCACTION_Approve = "AP";
	/** Close = CL */
	public static final String DOCACTION_Close = "CL";
	/** Complete = CO */
	public static final String DOCACTION_Complete = "CO";
	/** Invalidate = IN */
	public static final String DOCACTION_Invalidate = "IN";
	/** Post = PO */
	public static final String DOCACTION_Post = "PO";
	/** Prepare = PR */
	public static final String DOCACTION_Prepare = "PR";
	/** Reverse - Accrual = RA */
	public static final String DOCACTION_Reverse_Accrual = "RA";
	/** Reverse - Correct = RC */
	public static final String DOCACTION_Reverse_Correct = "RC";
	/** Re-activate = RE */
	public static final String DOCACTION_Re_Activate = "RE";
	/** Reject = RJ */
	public static final String DOCACTION_Reject = "RJ";
	/** Void = VO */
	public static final String DOCACTION_Void = "VO";
	/** Wait Complete = WC */
	public static final String DOCACTION_WaitComplete = "WC";
	/** Unlock = XL */
	public static final String DOCACTION_Unlock = "XL";
	/** Set Document Action.
		@param DocAction The targeted status of the document
	*/
	public void setDocAction (String DocAction)
	{

		set_Value (COLUMNNAME_DocAction, DocAction);
	}

	/** Get Document Action.
		@return The targeted status of the document
	  */
	public String getDocAction()
	{
		return (String)get_Value(COLUMNNAME_DocAction);
	}

	/** DocStatus AD_Reference_ID=131 */
	public static final int DOCSTATUS_AD_Reference_ID=131;
	/** Unknown = ?? */
	public static final String DOCSTATUS_Unknown = "??";
	/** Approved = AP */
	public static final String DOCSTATUS_Approved = "AP";
	/** Closed = CL */
	public static final String DOCSTATUS_Closed = "CL";
	/** Completed = CO */
	public static final String DOCSTATUS_Completed = "CO";
	/** Drafted = DR */
	public static final String DOCSTATUS_Drafted = "DR";
	/** Invalid = IN */
	public static final String DOCSTATUS_Invalid = "IN";
	/** In Progress = IP */
	public static final String DOCSTATUS_InProgress = "IP";
	/** Not Approved = NA */
	public static final String DOCSTATUS_NotApproved = "NA";
	/** Reversed = RE */
	public static final String DOCSTATUS_Reversed = "RE";
	/** Voided = VO */
	public static final String DOCSTATUS_Voided = "VO";
	/** Waiting Confirmation = WC */
	public static final String DOCSTATUS_WaitingConfirmation = "WC";
	/** Waiting Payment = WP */
	public static final String DOCSTATUS_WaitingPayment = "WP";
	/** Set Document Status.
		@param DocStatus The current status of the document
	*/
	public void setDocStatus (String DocStatus)
	{

		set_Value (COLUMNNAME_DocStatus, DocStatus);
	}

	/** Get Document Status.
		@return The current status of the document
	  */
	public String getDocStatus()
	{
		return (String)get_Value(COLUMNNAME_DocStatus);
	}

	/** Set Document No.
		@param DocumentNo Document sequence number of the document
	*/
	public void setDocumentNo (String DocumentNo)
	{
		set_Value (COLUMNNAME_DocumentNo, DocumentNo);
	}

	/** Get Document No.
		@return Document sequence number of the document
	  */
	public String getDocumentNo()
	{
		return (String)get_Value(COLUMNNAME_DocumentNo);
	}

	/** Set Due Date.
		@param DueDate Date when the payment is due
	*/
	public void setDueDate (Timestamp DueDate)
	{
		set_Value (COLUMNNAME_DueDate, DueDate);
	}

	/** Get Due Date.
		@return Date when the payment is due
	  */
	public Timestamp getDueDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_DueDate);
	}

	/** Set Event Date.
		@param EventDate Event Date
	*/
	public void setEventDate (Timestamp EventDate)
	{
		set_Value (COLUMNNAME_EventDate, EventDate);
	}

	/** Get Event Date.
		@return Event Date	  */
	public Timestamp getEventDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_EventDate);
	}

	/** Awaiting PIC = AS */
	public static final String HSESTATUS_AwaitingPIC = "AS";
	/** Closed = CL */
	public static final String HSESTATUS_Closed = "CL";
	/** Follow Up = IP */
	public static final String HSESTATUS_FollowUp = "IP";
	/** Awaiting QC Review = RV */
	public static final String HSESTATUS_AwaitingQCReview = "RV";
	/** Draft = SB */
	public static final String HSESTATUS_Draft = "SB";
	/** Set HSE Status.
		@param HSEStatus HSE Status
	*/
	public void setHSEStatus (String HSEStatus)
	{

		set_Value (COLUMNNAME_HSEStatus, HSEStatus);
	}

	/** Get HSE Status.
		@return HSE Status	  */
	public String getHSEStatus()
	{
		return (String)get_Value(COLUMNNAME_HSEStatus);
	}

	/** Set SEO.
		@param HSE_SEO_ID SEO
	*/
	public void setHSE_SEO_ID (int HSE_SEO_ID)
	{
		if (HSE_SEO_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_SEO_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_SEO_ID, Integer.valueOf(HSE_SEO_ID));
	}

	/** Get SEO.
		@return SEO	  */
	public int getHSE_SEO_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_SEO_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_SEO_UU.
		@param HSE_SEO_UU HSE_SEO_UU
	*/
	public void setHSE_SEO_UU (String HSE_SEO_UU)
	{
		set_Value (COLUMNNAME_HSE_SEO_UU, HSE_SEO_UU);
	}

	/** Get HSE_SEO_UU.
		@return HSE_SEO_UU	  */
	public String getHSE_SEO_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_SEO_UU);
	}

	/** Set Immediate Action.
		@param ImmediateAction Immediate Action
	*/
	public void setImmediateAction (String ImmediateAction)
	{
		set_Value (COLUMNNAME_ImmediateAction, ImmediateAction);
	}

	/** Get Immediate Action.
		@return Immediate Action	  */
	public String getImmediateAction()
	{
		return (String)get_Value(COLUMNNAME_ImmediateAction);
	}

	/** Set Approved.
		@param IsApproved Indicates if this document requires approval
	*/
	public void setIsApproved (boolean IsApproved)
	{
		set_Value (COLUMNNAME_IsApproved, Boolean.valueOf(IsApproved));
	}

	/** Get Approved.
		@return Indicates if this document requires approval
	  */
	public boolean isApproved()
	{
		Object oo = get_Value(COLUMNNAME_IsApproved);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set PIC Acknowledged.
		@param IsPICAcknowledged PIC Acknowledged
	*/
	public void setIsPICAcknowledged (boolean IsPICAcknowledged)
	{
		set_Value (COLUMNNAME_IsPICAcknowledged, Boolean.valueOf(IsPICAcknowledged));
	}

	/** Get PIC Acknowledged.
		@return PIC Acknowledged	  */
	public boolean isPICAcknowledged()
	{
		Object oo = get_Value(COLUMNNAME_IsPICAcknowledged);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set QC Reviewed.
		@param IsQCReviewed QC Reviewed
	*/
	public void setIsQCReviewed (boolean IsQCReviewed)
	{
		set_Value (COLUMNNAME_IsQCReviewed, Boolean.valueOf(IsQCReviewed));
	}

	/** Get QC Reviewed.
		@return QC Reviewed	  */
	public boolean isQCReviewed()
	{
		Object oo = get_Value(COLUMNNAME_IsQCReviewed);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Improvement = IM */
	public static final String OBSERVATIONTYPE_Improvement = "IM";
	/** Near Miss = NM */
	public static final String OBSERVATIONTYPE_NearMiss = "NM";
	/** Positive Observation = PO */
	public static final String OBSERVATIONTYPE_PositiveObservation = "PO";
	/** Unsafe Act = UA */
	public static final String OBSERVATIONTYPE_UnsafeAct = "UA";
	/** Unsafe Condition = UC */
	public static final String OBSERVATIONTYPE_UnsafeCondition = "UC";
	/** Set Observation Type.
		@param ObservationType Observation Type
	*/
	public void setObservationType (String ObservationType)
	{

		set_Value (COLUMNNAME_ObservationType, ObservationType);
	}

	/** Get Observation Type.
		@return Observation Type	  */
	public String getObservationType()
	{
		return (String)get_Value(COLUMNNAME_ObservationType);
	}

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getObservedPerson() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getObservedPerson_ID(), get_TrxName());
	}

	/** Set Related Person.
		@param ObservedPerson_ID Related Person
	*/
	public void setObservedPerson_ID (int ObservedPerson_ID)
	{
		if (ObservedPerson_ID < 1)
			set_Value (COLUMNNAME_ObservedPerson_ID, null);
		else
			set_Value (COLUMNNAME_ObservedPerson_ID, Integer.valueOf(ObservedPerson_ID));
	}

	/** Get Related Person.
		@return Related Person	  */
	public int getObservedPerson_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ObservedPerson_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_Role getPIC_Role() throws RuntimeException
	{
		return (org.compiere.model.I_AD_Role)MTable.get(getCtx(), org.compiere.model.I_AD_Role.Table_ID)
			.getPO(getPIC_Role_ID(), get_TrxName());
	}

	/** Set PIC Role.
		@param PIC_Role_ID PIC Role
	*/
	public void setPIC_Role_ID (int PIC_Role_ID)
	{
		if (PIC_Role_ID < 1)
			set_Value (COLUMNNAME_PIC_Role_ID, null);
		else
			set_Value (COLUMNNAME_PIC_Role_ID, Integer.valueOf(PIC_Role_ID));
	}

	/** Get PIC Role.
		@return PIC Role	  */
	public int getPIC_Role_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_PIC_Role_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Processed.
		@param Processed The document has been processed
	*/
	public void setProcessed (boolean Processed)
	{
		set_Value (COLUMNNAME_Processed, Boolean.valueOf(Processed));
	}

	/** Get Processed.
		@return The document has been processed
	  */
	public boolean isProcessed()
	{
		Object oo = get_Value(COLUMNNAME_Processed);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getQCReviewedBy() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getQCReviewedBy_ID(), get_TrxName());
	}

	/** Set QC Reviewed By.
		@param QCReviewedBy_ID QC Reviewed By
	*/
	public void setQCReviewedBy_ID (int QCReviewedBy_ID)
	{
		if (QCReviewedBy_ID < 1)
			set_Value (COLUMNNAME_QCReviewedBy_ID, null);
		else
			set_Value (COLUMNNAME_QCReviewedBy_ID, Integer.valueOf(QCReviewedBy_ID));
	}

	/** Get QC Reviewed By.
		@return QC Reviewed By	  */
	public int getQCReviewedBy_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_QCReviewedBy_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getReporter() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getReporter_ID(), get_TrxName());
	}

	/** Set Reporter.
		@param Reporter_ID Reporter
	*/
	public void setReporter_ID (int Reporter_ID)
	{
		if (Reporter_ID < 1)
			set_Value (COLUMNNAME_Reporter_ID, null);
		else
			set_Value (COLUMNNAME_Reporter_ID, Integer.valueOf(Reporter_ID));
	}

	/** Get Reporter.
		@return Reporter	  */
	public int getReporter_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_Reporter_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Status Note.
		@param StatusNote Status Note
	*/
	public void setStatusNote (String StatusNote)
	{
		set_Value (COLUMNNAME_StatusNote, StatusNote);
	}

	/** Get Status Note.
		@return Status Note	  */
	public String getStatusNote()
	{
		return (String)get_Value(COLUMNNAME_StatusNote);
	}

	/** Set Work Location.
		@param WorkLocation Work Location
	*/
	public void setWorkLocation (String WorkLocation)
	{
		set_Value (COLUMNNAME_WorkLocation, WorkLocation);
	}

	/** Get Work Location.
		@return Work Location	  */
	public String getWorkLocation()
	{
		return (String)get_Value(COLUMNNAME_WorkLocation);
	}
}