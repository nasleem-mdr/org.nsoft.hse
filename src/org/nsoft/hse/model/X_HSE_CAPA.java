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

/** Generated Model for HSE_CAPA
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_CAPA")
public class X_HSE_CAPA extends PO implements I_HSE_CAPA, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_CAPA (Properties ctx, int HSE_CAPA_ID, String trxName)
    {
      super (ctx, HSE_CAPA_ID, trxName);
      /** if (HSE_CAPA_ID == 0)
        {
			setActionType (null);
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setFinding (null);
			setHSEStatus (null);
// OP
			setHSE_CAPA_ID (0);
			setIsApproved (false);
// N
			setProcessed (false);
// N
			setSourceType (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_CAPA (Properties ctx, int HSE_CAPA_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_CAPA_ID, trxName, virtualColumns);
      /** if (HSE_CAPA_ID == 0)
        {
			setActionType (null);
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setFinding (null);
			setHSEStatus (null);
// OP
			setHSE_CAPA_ID (0);
			setIsApproved (false);
// N
			setProcessed (false);
// N
			setSourceType (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_CAPA (Properties ctx, String HSE_CAPA_UU, String trxName)
    {
      super (ctx, HSE_CAPA_UU, trxName);
      /** if (HSE_CAPA_UU == null)
        {
			setActionType (null);
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setFinding (null);
			setHSEStatus (null);
// OP
			setHSE_CAPA_ID (0);
			setIsApproved (false);
// N
			setProcessed (false);
// N
			setSourceType (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_CAPA (Properties ctx, String HSE_CAPA_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_CAPA_UU, trxName, virtualColumns);
      /** if (HSE_CAPA_UU == null)
        {
			setActionType (null);
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setFinding (null);
			setHSEStatus (null);
// OP
			setHSE_CAPA_ID (0);
			setIsApproved (false);
// N
			setProcessed (false);
// N
			setSourceType (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_CAPA (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_CAPA[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Action Plan.
		@param ActionPlan Action Plan
	*/
	public void setActionPlan (String ActionPlan)
	{
		set_Value (COLUMNNAME_ActionPlan, ActionPlan);
	}

	/** Get Action Plan.
		@return Action Plan	  */
	public String getActionPlan()
	{
		return (String)get_Value(COLUMNNAME_ActionPlan);
	}

	/** Corrective = C */
	public static final String ACTIONTYPE_Corrective = "C";
	/** Preventive = P */
	public static final String ACTIONTYPE_Preventive = "P";
	/** Set Action Type.
		@param ActionType Action Type
	*/
	public void setActionType (String ActionType)
	{

		set_Value (COLUMNNAME_ActionType, ActionType);
	}

	/** Get Action Type.
		@return Action Type	  */
	public String getActionType()
	{
		return (String)get_Value(COLUMNNAME_ActionType);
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

	/** Effective = EF */
	public static final String EFFECTIVENESS_Effective = "EF";
	/** Not Effective = NE */
	public static final String EFFECTIVENESS_NotEffective = "NE";
	/** Partial = PA */
	public static final String EFFECTIVENESS_Partial = "PA";
	/** Set Effectiveness.
		@param Effectiveness Effectiveness
	*/
	public void setEffectiveness (String Effectiveness)
	{

		set_Value (COLUMNNAME_Effectiveness, Effectiveness);
	}

	/** Get Effectiveness.
		@return Effectiveness	  */
	public String getEffectiveness()
	{
		return (String)get_Value(COLUMNNAME_Effectiveness);
	}

	/** Set Evidence Note.
		@param EvidenceNote Evidence Note
	*/
	public void setEvidenceNote (String EvidenceNote)
	{
		set_Value (COLUMNNAME_EvidenceNote, EvidenceNote);
	}

	/** Get Evidence Note.
		@return Evidence Note	  */
	public String getEvidenceNote()
	{
		return (String)get_Value(COLUMNNAME_EvidenceNote);
	}

	/** Set Problem / Finding.
		@param Finding Problem / Finding
	*/
	public void setFinding (String Finding)
	{
		set_Value (COLUMNNAME_Finding, Finding);
	}

	/** Get Problem / Finding.
		@return Problem / Finding	  */
	public String getFinding()
	{
		return (String)get_Value(COLUMNNAME_Finding);
	}

	/** Assigned = AS */
	public static final String HSESTATUS_Assigned = "AS";
	/** Closed = CL */
	public static final String HSESTATUS_Closed = "CL";
	/** In Progress = IP */
	public static final String HSESTATUS_InProgress = "IP";
	/** Open = OP */
	public static final String HSESTATUS_Open = "OP";
	/** Pending Verification = PV */
	public static final String HSESTATUS_PendingVerification = "PV";
	/** Reopened = RO */
	public static final String HSESTATUS_Reopened = "RO";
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

	/** Set CAPA.
		@param HSE_CAPA_ID CAPA
	*/
	public void setHSE_CAPA_ID (int HSE_CAPA_ID)
	{
		if (HSE_CAPA_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_CAPA_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_CAPA_ID, Integer.valueOf(HSE_CAPA_ID));
	}

	/** Get CAPA.
		@return CAPA	  */
	public int getHSE_CAPA_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_CAPA_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_CAPA_UU.
		@param HSE_CAPA_UU HSE_CAPA_UU
	*/
	public void setHSE_CAPA_UU (String HSE_CAPA_UU)
	{
		set_Value (COLUMNNAME_HSE_CAPA_UU, HSE_CAPA_UU);
	}

	/** Get HSE_CAPA_UU.
		@return HSE_CAPA_UU	  */
	public String getHSE_CAPA_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_CAPA_UU);
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_HIRA getHSE_HIRA() throws RuntimeException
	{
		return (I_HSE_HIRA)MTable.get(getCtx(), I_HSE_HIRA.Table_ID)
			.getPO(getHSE_HIRA_ID(), get_TrxName());
	}

	/** Set HIRA.
		@param HSE_HIRA_ID HIRA
	*/
	public void setHSE_HIRA_ID (int HSE_HIRA_ID)
	{
		if (HSE_HIRA_ID < 1)
			set_Value (COLUMNNAME_HSE_HIRA_ID, null);
		else
			set_Value (COLUMNNAME_HSE_HIRA_ID, Integer.valueOf(HSE_HIRA_ID));
	}

	/** Get HIRA.
		@return HIRA	  */
	public int getHSE_HIRA_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_HIRA_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_Incident getHSE_Incident() throws RuntimeException
	{
		return (I_HSE_Incident)MTable.get(getCtx(), I_HSE_Incident.Table_ID)
			.getPO(getHSE_Incident_ID(), get_TrxName());
	}

	/** Set Incident.
		@param HSE_Incident_ID Incident
	*/
	public void setHSE_Incident_ID (int HSE_Incident_ID)
	{
		if (HSE_Incident_ID < 1)
			set_Value (COLUMNNAME_HSE_Incident_ID, null);
		else
			set_Value (COLUMNNAME_HSE_Incident_ID, Integer.valueOf(HSE_Incident_ID));
	}

	/** Get Incident.
		@return Incident	  */
	public int getHSE_Incident_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_Incident_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_Permit getHSE_Permit() throws RuntimeException
	{
		return (I_HSE_Permit)MTable.get(getCtx(), I_HSE_Permit.Table_ID)
			.getPO(getHSE_Permit_ID(), get_TrxName());
	}

	/** Set Permit.
		@param HSE_Permit_ID Permit
	*/
	public void setHSE_Permit_ID (int HSE_Permit_ID)
	{
		if (HSE_Permit_ID < 1)
			set_Value (COLUMNNAME_HSE_Permit_ID, null);
		else
			set_Value (COLUMNNAME_HSE_Permit_ID, Integer.valueOf(HSE_Permit_ID));
	}

	/** Get Permit.
		@return Permit	  */
	public int getHSE_Permit_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_Permit_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_SEO getHSE_SEO() throws RuntimeException
	{
		return (I_HSE_SEO)MTable.get(getCtx(), I_HSE_SEO.Table_ID)
			.getPO(getHSE_SEO_ID(), get_TrxName());
	}

	/** Set SEO.
		@param HSE_SEO_ID SEO
	*/
	public void setHSE_SEO_ID (int HSE_SEO_ID)
	{
		if (HSE_SEO_ID < 1)
			set_Value (COLUMNNAME_HSE_SEO_ID, null);
		else
			set_Value (COLUMNNAME_HSE_SEO_ID, Integer.valueOf(HSE_SEO_ID));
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

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getPIC() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getPIC_ID(), get_TrxName());
	}

	/** Set PIC.
		@param PIC_ID PIC
	*/
	public void setPIC_ID (int PIC_ID)
	{
		if (PIC_ID < 1)
			set_Value (COLUMNNAME_PIC_ID, null);
		else
			set_Value (COLUMNNAME_PIC_ID, Integer.valueOf(PIC_ID));
	}

	/** Get PIC.
		@return PIC	  */
	public int getPIC_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_PIC_ID);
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

	/** Set Process Now.
		@param Processing Process Now
	*/
	public void setProcessing (boolean Processing)
	{
		set_Value (COLUMNNAME_Processing, Boolean.valueOf(Processing));
	}

	/** Get Process Now.
		@return Process Now	  */
	public boolean isProcessing()
	{
		Object oo = get_Value(COLUMNNAME_Processing);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Root Cause.
		@param RootCause Root Cause
	*/
	public void setRootCause (String RootCause)
	{
		set_Value (COLUMNNAME_RootCause, RootCause);
	}

	/** Get Root Cause.
		@return Root Cause	  */
	public String getRootCause()
	{
		return (String)get_Value(COLUMNNAME_RootCause);
	}

	/** Audit / Inspection = AUD */
	public static final String SOURCETYPE_AuditInspection = "AUD";
	/** HIRA = HIR */
	public static final String SOURCETYPE_HIRA = "HIR";
	/** Incident = INC */
	public static final String SOURCETYPE_Incident = "INC";
	/** Permit = PTW */
	public static final String SOURCETYPE_Permit = "PTW";
	/** SEO = SEO */
	public static final String SOURCETYPE_SEO = "SEO";
	/** Set Source Type.
		@param SourceType Source Type
	*/
	public void setSourceType (String SourceType)
	{

		set_Value (COLUMNNAME_SourceType, SourceType);
	}

	/** Get Source Type.
		@return Source Type	  */
	public String getSourceType()
	{
		return (String)get_Value(COLUMNNAME_SourceType);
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

	/** Set Verification Result.
		@param VerificationResult Verification Result
	*/
	public void setVerificationResult (String VerificationResult)
	{
		set_Value (COLUMNNAME_VerificationResult, VerificationResult);
	}

	/** Get Verification Result.
		@return Verification Result	  */
	public String getVerificationResult()
	{
		return (String)get_Value(COLUMNNAME_VerificationResult);
	}
}