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

/** Generated Model for HSE_JSA
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_JSA")
public class X_HSE_JSA extends PO implements I_HSE_JSA, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_JSA (Properties ctx, int HSE_JSA_ID, String trxName)
    {
      super (ctx, HSE_JSA_ID, trxName);
      /** if (HSE_JSA_ID == 0)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setHSEStatus (null);
// DR
			setHSE_JSA_ID (0);
			setHSE_WorkReference_ID (0);
			setIsApproved (false);
// N
			setName (null);
			setProcessed (false);
// N
			setWorkLocation (null);
			setWorkSupervisor_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_JSA (Properties ctx, int HSE_JSA_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_JSA_ID, trxName, virtualColumns);
      /** if (HSE_JSA_ID == 0)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setHSEStatus (null);
// DR
			setHSE_JSA_ID (0);
			setHSE_WorkReference_ID (0);
			setIsApproved (false);
// N
			setName (null);
			setProcessed (false);
// N
			setWorkLocation (null);
			setWorkSupervisor_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_JSA (Properties ctx, String HSE_JSA_UU, String trxName)
    {
      super (ctx, HSE_JSA_UU, trxName);
      /** if (HSE_JSA_UU == null)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setHSEStatus (null);
// DR
			setHSE_JSA_ID (0);
			setHSE_WorkReference_ID (0);
			setIsApproved (false);
// N
			setName (null);
			setProcessed (false);
// N
			setWorkLocation (null);
			setWorkSupervisor_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_JSA (Properties ctx, String HSE_JSA_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_JSA_UU, trxName, virtualColumns);
      /** if (HSE_JSA_UU == null)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setHSEStatus (null);
// DR
			setHSE_JSA_ID (0);
			setHSE_WorkReference_ID (0);
			setIsApproved (false);
// N
			setName (null);
			setProcessed (false);
// N
			setWorkLocation (null);
			setWorkSupervisor_ID (0);
        } */
    }

    /** Load Constructor */
    public X_HSE_JSA (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_JSA[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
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

	/** Approved = AP */
	public static final String HSESTATUS_Approved = "AP";
	/** Closed = CL */
	public static final String HSESTATUS_Closed = "CL";
	/** Draft = DR */
	public static final String HSESTATUS_Draft = "DR";
	/** Awaiting HSE Review = RV */
	public static final String HSESTATUS_AwaitingHSEReview = "RV";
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

	/** Set JSA.
		@param HSE_JSA_ID JSA
	*/
	public void setHSE_JSA_ID (int HSE_JSA_ID)
	{
		if (HSE_JSA_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_JSA_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_JSA_ID, Integer.valueOf(HSE_JSA_ID));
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

	/** Set HSE_JSA_UU.
		@param HSE_JSA_UU HSE_JSA_UU
	*/
	public void setHSE_JSA_UU (String HSE_JSA_UU)
	{
		set_Value (COLUMNNAME_HSE_JSA_UU, HSE_JSA_UU);
	}

	/** Get HSE_JSA_UU.
		@return HSE_JSA_UU	  */
	public String getHSE_JSA_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_JSA_UU);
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

	/** Set Name.
		@param Name Alphanumeric identifier of the entity
	*/
	public void setName (String Name)
	{
		set_Value (COLUMNNAME_Name, Name);
	}

	/** Get Name.
		@return Alphanumeric identifier of the entity
	  */
	public String getName()
	{
		return (String)get_Value(COLUMNNAME_Name);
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