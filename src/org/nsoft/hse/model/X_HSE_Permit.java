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

/** Generated Model for HSE_Permit
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_Permit")
public class X_HSE_Permit extends PO implements I_HSE_Permit, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_Permit (Properties ctx, int HSE_Permit_ID, String trxName)
    {
      super (ctx, HSE_Permit_ID, trxName);
      /** if (HSE_Permit_ID == 0)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDescription (null);
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setEndTime (new Timestamp( System.currentTimeMillis() ));
			setHSEStatus (null);
// DR
			setHSE_Permit_ID (0);
			setHSE_WorkReference_ID (0);
			setIsApproved (false);
// N
			setIsWorkAreaChecked (false);
// N
			setPermitType (null);
			setProcessed (false);
// N
			setRequester_ID (0);
// @#AD_User_ID@
			setStartTime (new Timestamp( System.currentTimeMillis() ));
			setWorkLocation (null);
			setWorkSupervisor_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_Permit (Properties ctx, int HSE_Permit_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_Permit_ID, trxName, virtualColumns);
      /** if (HSE_Permit_ID == 0)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDescription (null);
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setEndTime (new Timestamp( System.currentTimeMillis() ));
			setHSEStatus (null);
// DR
			setHSE_Permit_ID (0);
			setHSE_WorkReference_ID (0);
			setIsApproved (false);
// N
			setIsWorkAreaChecked (false);
// N
			setPermitType (null);
			setProcessed (false);
// N
			setRequester_ID (0);
// @#AD_User_ID@
			setStartTime (new Timestamp( System.currentTimeMillis() ));
			setWorkLocation (null);
			setWorkSupervisor_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_Permit (Properties ctx, String HSE_Permit_UU, String trxName)
    {
      super (ctx, HSE_Permit_UU, trxName);
      /** if (HSE_Permit_UU == null)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDescription (null);
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setEndTime (new Timestamp( System.currentTimeMillis() ));
			setHSEStatus (null);
// DR
			setHSE_Permit_ID (0);
			setHSE_WorkReference_ID (0);
			setIsApproved (false);
// N
			setIsWorkAreaChecked (false);
// N
			setPermitType (null);
			setProcessed (false);
// N
			setRequester_ID (0);
// @#AD_User_ID@
			setStartTime (new Timestamp( System.currentTimeMillis() ));
			setWorkLocation (null);
			setWorkSupervisor_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_Permit (Properties ctx, String HSE_Permit_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_Permit_UU, trxName, virtualColumns);
      /** if (HSE_Permit_UU == null)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDescription (null);
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setEndTime (new Timestamp( System.currentTimeMillis() ));
			setHSEStatus (null);
// DR
			setHSE_Permit_ID (0);
			setHSE_WorkReference_ID (0);
			setIsApproved (false);
// N
			setIsWorkAreaChecked (false);
// N
			setPermitType (null);
			setProcessed (false);
// N
			setRequester_ID (0);
// @#AD_User_ID@
			setStartTime (new Timestamp( System.currentTimeMillis() ));
			setWorkLocation (null);
			setWorkSupervisor_ID (0);
        } */
    }

    /** Load Constructor */
    public X_HSE_Permit (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_Permit[")
        .append(get_ID()).append("]");
      return sb.toString();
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
	public org.compiere.model.I_C_BPartner getC_BPartner() throws RuntimeException
	{
		return (org.compiere.model.I_C_BPartner)MTable.get(getCtx(), org.compiere.model.I_C_BPartner.Table_ID)
			.getPO(getC_BPartner_ID(), get_TrxName());
	}

	/** Set Business Partner.
		@param C_BPartner_ID Identifies a Business Partner
	*/
	public void setC_BPartner_ID (int C_BPartner_ID)
	{
		if (C_BPartner_ID < 1)
			set_Value (COLUMNNAME_C_BPartner_ID, null);
		else
			set_Value (COLUMNNAME_C_BPartner_ID, Integer.valueOf(C_BPartner_ID));
	}

	/** Get Business Partner.
		@return Identifies a Business Partner
	  */
	public int getC_BPartner_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_C_BPartner_ID);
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

	/** Set Closure Note.
		@param ClosureNote Closure Note
	*/
	public void setClosureNote (String ClosureNote)
	{
		set_Value (COLUMNNAME_ClosureNote, ClosureNote);
	}

	/** Get Closure Note.
		@return Closure Note	  */
	public String getClosureNote()
	{
		return (String)get_Value(COLUMNNAME_ClosureNote);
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

	/** Set Emergency Plan.
		@param EmergencyPlan Emergency Plan
	*/
	public void setEmergencyPlan (String EmergencyPlan)
	{
		set_Value (COLUMNNAME_EmergencyPlan, EmergencyPlan);
	}

	/** Get Emergency Plan.
		@return Emergency Plan	  */
	public String getEmergencyPlan()
	{
		return (String)get_Value(COLUMNNAME_EmergencyPlan);
	}

	/** Set End Time.
		@param EndTime End of the time span
	*/
	public void setEndTime (Timestamp EndTime)
	{
		set_Value (COLUMNNAME_EndTime, EndTime);
	}

	/** Get End Time.
		@return End of the time span
	  */
	public Timestamp getEndTime()
	{
		return (Timestamp)get_Value(COLUMNNAME_EndTime);
	}

	/** Set Gas Test.
		@param GasTest Gas Test
	*/
	public void setGasTest (String GasTest)
	{
		set_Value (COLUMNNAME_GasTest, GasTest);
	}

	/** Get Gas Test.
		@return Gas Test	  */
	public String getGasTest()
	{
		return (String)get_Value(COLUMNNAME_GasTest);
	}

	/** Set HIRA Exception Reason.
		@param HIRAExceptionReason HIRA Exception Reason
	*/
	public void setHIRAExceptionReason (String HIRAExceptionReason)
	{
		set_Value (COLUMNNAME_HIRAExceptionReason, HIRAExceptionReason);
	}

	/** Get HIRA Exception Reason.
		@return HIRA Exception Reason	  */
	public String getHIRAExceptionReason()
	{
		return (String)get_Value(COLUMNNAME_HIRAExceptionReason);
	}

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getHSEOfficer() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getHSEOfficer_ID(), get_TrxName());
	}

	/** Set HSE Officer.
		@param HSEOfficer_ID HSE Officer
	*/
	public void setHSEOfficer_ID (int HSEOfficer_ID)
	{
		if (HSEOfficer_ID < 1)
			set_Value (COLUMNNAME_HSEOfficer_ID, null);
		else
			set_Value (COLUMNNAME_HSEOfficer_ID, Integer.valueOf(HSEOfficer_ID));
	}

	/** Get HSE Officer.
		@return HSE Officer	  */
	public int getHSEOfficer_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSEOfficer_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Active = AC */
	public static final String HSESTATUS_Active = "AC";
	/** Closed = CL */
	public static final String HSESTATUS_Closed = "CL";
	/** Closure Review = CR */
	public static final String HSESTATUS_ClosureReview = "CR";
	/** Draft = DR */
	public static final String HSESTATUS_Draft = "DR";
	/** Expired = EX */
	public static final String HSESTATUS_Expired = "EX";
	/** Awaiting Authorized Person = RV */
	public static final String HSESTATUS_AwaitingAuthorizedPerson = "RV";
	/** Awaiting HSE Review = SB */
	public static final String HSESTATUS_AwaitingHSEReview = "SB";
	/** Suspended = SP */
	public static final String HSESTATUS_Suspended = "SP";
	/** Void = VO */
	public static final String HSESTATUS_Void = "VO";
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

	/** Set Permit.
		@param HSE_Permit_ID Permit
	*/
	public void setHSE_Permit_ID (int HSE_Permit_ID)
	{
		if (HSE_Permit_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Permit_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Permit_ID, Integer.valueOf(HSE_Permit_ID));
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

	/** Set HSE_Permit_UU.
		@param HSE_Permit_UU HSE_Permit_UU
	*/
	public void setHSE_Permit_UU (String HSE_Permit_UU)
	{
		set_Value (COLUMNNAME_HSE_Permit_UU, HSE_Permit_UU);
	}

	/** Get HSE_Permit_UU.
		@return HSE_Permit_UU	  */
	public String getHSE_Permit_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_Permit_UU);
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

	/** Set Work Area Checked.
		@param IsWorkAreaChecked Work Area Checked
	*/
	public void setIsWorkAreaChecked (boolean IsWorkAreaChecked)
	{
		set_Value (COLUMNNAME_IsWorkAreaChecked, Boolean.valueOf(IsWorkAreaChecked));
	}

	/** Get Work Area Checked.
		@return Work Area Checked	  */
	public boolean isWorkAreaChecked()
	{
		Object oo = get_Value(COLUMNNAME_IsWorkAreaChecked);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Isolation / LOTO.
		@param Isolation Isolation / LOTO
	*/
	public void setIsolation (String Isolation)
	{
		set_Value (COLUMNNAME_Isolation, Isolation);
	}

	/** Get Isolation / LOTO.
		@return Isolation / LOTO	  */
	public String getIsolation()
	{
		return (String)get_Value(COLUMNNAME_Isolation);
	}

	/** Set PPE.
		@param PPE PPE
	*/
	public void setPPE (String PPE)
	{
		set_Value (COLUMNNAME_PPE, PPE);
	}

	/** Get PPE.
		@return PPE	  */
	public String getPPE()
	{
		return (String)get_Value(COLUMNNAME_PPE);
	}

	/** Confined Space = CS */
	public static final String PERMITTYPE_ConfinedSpace = "CS";
	/** Cold Work = CW */
	public static final String PERMITTYPE_ColdWork = "CW";
	/** Electrical / LOTO = EL */
	public static final String PERMITTYPE_ElectricalLOTO = "EL";
	/** Excavation = EX */
	public static final String PERMITTYPE_Excavation = "EX";
	/** General Work = GW */
	public static final String PERMITTYPE_GeneralWork = "GW";
	/** Hot Work = HW */
	public static final String PERMITTYPE_HotWork = "HW";
	/** Lifting Operation = LF */
	public static final String PERMITTYPE_LiftingOperation = "LF";
	/** Work at Height = WH */
	public static final String PERMITTYPE_WorkAtHeight = "WH";
	/** Set Permit Type.
		@param PermitType Permit Type
	*/
	public void setPermitType (String PermitType)
	{

		set_Value (COLUMNNAME_PermitType, PermitType);
	}

	/** Get Permit Type.
		@return Permit Type	  */
	public String getPermitType()
	{
		return (String)get_Value(COLUMNNAME_PermitType);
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

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getRequester() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getRequester_ID(), get_TrxName());
	}

	/** Set Requester.
		@param Requester_ID Requester
	*/
	public void setRequester_ID (int Requester_ID)
	{
		if (Requester_ID < 1)
			set_Value (COLUMNNAME_Requester_ID, null);
		else
			set_Value (COLUMNNAME_Requester_ID, Integer.valueOf(Requester_ID));
	}

	/** Get Requester.
		@return Requester	  */
	public int getRequester_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_Requester_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Simultaneous Operations.
		@param SimultaneousOps Simultaneous Operations
	*/
	public void setSimultaneousOps (String SimultaneousOps)
	{
		set_Value (COLUMNNAME_SimultaneousOps, SimultaneousOps);
	}

	/** Get Simultaneous Operations.
		@return Simultaneous Operations	  */
	public String getSimultaneousOps()
	{
		return (String)get_Value(COLUMNNAME_SimultaneousOps);
	}

	/** Set Start Time.
		@param StartTime Time started
	*/
	public void setStartTime (Timestamp StartTime)
	{
		set_Value (COLUMNNAME_StartTime, StartTime);
	}

	/** Get Start Time.
		@return Time started
	  */
	public Timestamp getStartTime()
	{
		return (Timestamp)get_Value(COLUMNNAME_StartTime);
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

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getWorkSupervisor() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getWorkSupervisor_ID(), get_TrxName());
	}

	/** Set Work Supervisor.
		@param WorkSupervisor_ID Work Supervisor
	*/
	public void setWorkSupervisor_ID (int WorkSupervisor_ID)
	{
		if (WorkSupervisor_ID < 1)
			set_Value (COLUMNNAME_WorkSupervisor_ID, null);
		else
			set_Value (COLUMNNAME_WorkSupervisor_ID, Integer.valueOf(WorkSupervisor_ID));
	}

	/** Get Work Supervisor.
		@return Work Supervisor	  */
	public int getWorkSupervisor_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_WorkSupervisor_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}
}