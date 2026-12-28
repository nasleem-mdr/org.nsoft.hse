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

/** Generated Model for HSE_Incident
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_Incident")
public class X_HSE_Incident extends PO implements I_HSE_Incident, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261228L;

    /** Standard Constructor */
    public X_HSE_Incident (Properties ctx, int HSE_Incident_ID, String trxName)
    {
      super (ctx, HSE_Incident_ID, trxName);
      /** if (HSE_Incident_ID == 0)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDescription (null);
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setEventDate (new Timestamp( System.currentTimeMillis() ));
			setHSEStatus (null);
// RP
			setHSE_Incident_ID (0);
			setIsApproved (false);
// N
			setIsHazardMissing (false);
// N
			setIsLostTime (false);
// N
			setIsRecordable (false);
// N
			setProcessed (false);
// N
			setWorkLocation (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_Incident (Properties ctx, int HSE_Incident_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_Incident_ID, trxName, virtualColumns);
      /** if (HSE_Incident_ID == 0)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDescription (null);
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setEventDate (new Timestamp( System.currentTimeMillis() ));
			setHSEStatus (null);
// RP
			setHSE_Incident_ID (0);
			setIsApproved (false);
// N
			setIsHazardMissing (false);
// N
			setIsLostTime (false);
// N
			setIsRecordable (false);
// N
			setProcessed (false);
// N
			setWorkLocation (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_Incident (Properties ctx, String HSE_Incident_UU, String trxName)
    {
      super (ctx, HSE_Incident_UU, trxName);
      /** if (HSE_Incident_UU == null)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDescription (null);
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setEventDate (new Timestamp( System.currentTimeMillis() ));
			setHSEStatus (null);
// RP
			setHSE_Incident_ID (0);
			setIsApproved (false);
// N
			setIsHazardMissing (false);
// N
			setIsLostTime (false);
// N
			setIsRecordable (false);
// N
			setProcessed (false);
// N
			setWorkLocation (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_Incident (Properties ctx, String HSE_Incident_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_Incident_UU, trxName, virtualColumns);
      /** if (HSE_Incident_UU == null)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDescription (null);
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setEventDate (new Timestamp( System.currentTimeMillis() ));
			setHSEStatus (null);
// RP
			setHSE_Incident_ID (0);
			setIsApproved (false);
// N
			setIsHazardMissing (false);
// N
			setIsLostTime (false);
// N
			setIsRecordable (false);
// N
			setProcessed (false);
// N
			setWorkLocation (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_Incident (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_Incident[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Actual Impact.
		@param ActualImpact Actual Impact
	*/
	public void setActualImpact (String ActualImpact)
	{
		set_Value (COLUMNNAME_ActualImpact, ActualImpact);
	}

	/** Get Actual Impact.
		@return Actual Impact	  */
	public String getActualImpact()
	{
		return (String)get_Value(COLUMNNAME_ActualImpact);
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

	/** Environmental = EN */
	public static final String CLASSIFICATION_Environmental = "EN";
	/** Injury / Illness = IJ */
	public static final String CLASSIFICATION_InjuryIllness = "IJ";
	/** Near Miss = NM */
	public static final String CLASSIFICATION_NearMiss = "NM";
	/** Property Damage = PD */
	public static final String CLASSIFICATION_PropertyDamage = "PD";
	/** Unsafe Act / Condition = UA */
	public static final String CLASSIFICATION_UnsafeActCondition = "UA";
	/** Set Classification.
		@param Classification Classification for grouping
	*/
	public void setClassification (String Classification)
	{

		set_Value (COLUMNNAME_Classification, Classification);
	}

	/** Get Classification.
		@return Classification for grouping
	  */
	public String getClassification()
	{
		return (String)get_Value(COLUMNNAME_Classification);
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

	/** Action Open = AO */
	public static final String HSESTATUS_ActionOpen = "AO";
	/** Initial Assessment = AS */
	public static final String HSESTATUS_InitialAssessment = "AS";
	/** Closed = CL */
	public static final String HSESTATUS_Closed = "CL";
	/** Investigation = IN */
	public static final String HSESTATUS_Investigation = "IN";
	/** Awaiting Approval = PA */
	public static final String HSESTATUS_AwaitingApproval = "PA";
	/** Reported = RP */
	public static final String HSESTATUS_Reported = "RP";
	/** Verification = VF */
	public static final String HSESTATUS_Verification = "VF";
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

	/** Set Incident.
		@param HSE_Incident_ID Incident
	*/
	public void setHSE_Incident_ID (int HSE_Incident_ID)
	{
		if (HSE_Incident_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, Integer.valueOf(HSE_Incident_ID));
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

	/** Set HSE_Incident_UU.
		@param HSE_Incident_UU HSE_Incident_UU
	*/
	public void setHSE_Incident_UU (String HSE_Incident_UU)
	{
		set_Value (COLUMNNAME_HSE_Incident_UU, HSE_Incident_UU);
	}

	/** Get HSE_Incident_UU.
		@return HSE_Incident_UU	  */
	public String getHSE_Incident_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_Incident_UU);
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_JSA getHSE_JSA() throws RuntimeException
	{
		return (I_HSE_JSA)MTable.get(getCtx(), I_HSE_JSA.Table_ID)
			.getPO(getHSE_JSA_ID(), get_TrxName());
	}

	/** Set JSA.
		@param HSE_JSA_ID JSA
	*/
	public void setHSE_JSA_ID (int HSE_JSA_ID)
	{
		if (HSE_JSA_ID < 1)
			set_Value (COLUMNNAME_HSE_JSA_ID, null);
		else
			set_Value (COLUMNNAME_HSE_JSA_ID, Integer.valueOf(HSE_JSA_ID));
	}

	/** Get JSA.
		@return JSA	  */
	public int getHSE_JSA_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_JSA_ID);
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

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_WorkReference getHSE_WorkReference() throws RuntimeException
	{
		return (I_HSE_WorkReference)MTable.get(getCtx(), I_HSE_WorkReference.Table_ID)
			.getPO(getHSE_WorkReference_ID(), get_TrxName());
	}

	/** Set Work Reference.
		@param HSE_WorkReference_ID Work Reference
	*/
	public void setHSE_WorkReference_ID (int HSE_WorkReference_ID)
	{
		if (HSE_WorkReference_ID < 1)
			set_Value (COLUMNNAME_HSE_WorkReference_ID, null);
		else
			set_Value (COLUMNNAME_HSE_WorkReference_ID, Integer.valueOf(HSE_WorkReference_ID));
	}

	/** Get Work Reference.
		@return Work Reference	  */
	public int getHSE_WorkReference_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_WorkReference_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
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

	/** Set Hazard Not in HIRA.
		@param IsHazardMissing Hazard Not in HIRA
	*/
	public void setIsHazardMissing (boolean IsHazardMissing)
	{
		set_Value (COLUMNNAME_IsHazardMissing, Boolean.valueOf(IsHazardMissing));
	}

	/** Get Hazard Not in HIRA.
		@return Hazard Not in HIRA	  */
	public boolean isHazardMissing()
	{
		Object oo = get_Value(COLUMNNAME_IsHazardMissing);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Lost Time Injury.
		@param IsLostTime Lost Time Injury
	*/
	public void setIsLostTime (boolean IsLostTime)
	{
		set_Value (COLUMNNAME_IsLostTime, Boolean.valueOf(IsLostTime));
	}

	/** Get Lost Time Injury.
		@return Lost Time Injury	  */
	public boolean isLostTime()
	{
		Object oo = get_Value(COLUMNNAME_IsLostTime);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Recordable Case.
		@param IsRecordable Recordable Case
	*/
	public void setIsRecordable (boolean IsRecordable)
	{
		set_Value (COLUMNNAME_IsRecordable, Boolean.valueOf(IsRecordable));
	}

	/** Get Recordable Case.
		@return Recordable Case	  */
	public boolean isRecordable()
	{
		Object oo = get_Value(COLUMNNAME_IsRecordable);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Load PTW Data.
		@param LoadPermitData Load PTW Data
	*/
	public void setLoadPermitData (String LoadPermitData)
	{
		set_Value (COLUMNNAME_LoadPermitData, LoadPermitData);
	}

	/** Get Load PTW Data.
		@return Load PTW Data	  */
	public String getLoadPermitData()
	{
		return (String)get_Value(COLUMNNAME_LoadPermitData);
	}

	/** Set New Hazard Description.
		@param MissingHazard New Hazard Description
	*/
	public void setMissingHazard (String MissingHazard)
	{
		set_Value (COLUMNNAME_MissingHazard, MissingHazard);
	}

	/** Get New Hazard Description.
		@return New Hazard Description	  */
	public String getMissingHazard()
	{
		return (String)get_Value(COLUMNNAME_MissingHazard);
	}

	/** Set Reason Without PTW.
		@param PermitExceptionReason Reason Without PTW
	*/
	public void setPermitExceptionReason (String PermitExceptionReason)
	{
		set_Value (COLUMNNAME_PermitExceptionReason, PermitExceptionReason);
	}

	/** Get Reason Without PTW.
		@return Reason Without PTW	  */
	public String getPermitExceptionReason()
	{
		return (String)get_Value(COLUMNNAME_PermitExceptionReason);
	}

	/** Set Potential Impact.
		@param PotentialImpact Potential Impact
	*/
	public void setPotentialImpact (String PotentialImpact)
	{
		set_Value (COLUMNNAME_PotentialImpact, PotentialImpact);
	}

	/** Get Potential Impact.
		@return Potential Impact	  */
	public String getPotentialImpact()
	{
		return (String)get_Value(COLUMNNAME_PotentialImpact);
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