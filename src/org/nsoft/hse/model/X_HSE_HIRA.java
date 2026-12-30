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

/** Generated Model for HSE_HIRA
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_HIRA")
public class X_HSE_HIRA extends PO implements I_HSE_HIRA, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_HIRA (Properties ctx, int HSE_HIRA_ID, String trxName)
    {
      super (ctx, HSE_HIRA_ID, trxName);
      /** if (HSE_HIRA_ID == 0)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setHSEStatus (null);
// DR
			setHSE_HIRA_ID (0);
			setIsApproved (false);
// N
			setName (null);
			setProcessed (false);
// N
        } */
    }

    /** Standard Constructor */
    public X_HSE_HIRA (Properties ctx, int HSE_HIRA_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_HIRA_ID, trxName, virtualColumns);
      /** if (HSE_HIRA_ID == 0)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setHSEStatus (null);
// DR
			setHSE_HIRA_ID (0);
			setIsApproved (false);
// N
			setName (null);
			setProcessed (false);
// N
        } */
    }

    /** Standard Constructor */
    public X_HSE_HIRA (Properties ctx, String HSE_HIRA_UU, String trxName)
    {
      super (ctx, HSE_HIRA_UU, trxName);
      /** if (HSE_HIRA_UU == null)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setHSEStatus (null);
// DR
			setHSE_HIRA_ID (0);
			setIsApproved (false);
// N
			setName (null);
			setProcessed (false);
// N
        } */
    }

    /** Standard Constructor */
    public X_HSE_HIRA (Properties ctx, String HSE_HIRA_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_HIRA_UU, trxName, virtualColumns);
      /** if (HSE_HIRA_UU == null)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setDocAction (null);
// CO
			setDocStatus (null);
// DR
			setHSEStatus (null);
// DR
			setHSE_HIRA_ID (0);
			setIsApproved (false);
// N
			setName (null);
			setProcessed (false);
// N
        } */
    }

    /** Load Constructor */
    public X_HSE_HIRA (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_HIRA[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
      return sb.toString();
    }

	/** Set Activity.
		@param Activity Activity
	*/
	public void setActivity (String Activity)
	{
		set_Value (COLUMNNAME_Activity, Activity);
	}

	/** Get Activity.
		@return Activity	  */
	public String getActivity()
	{
		return (String)get_Value(COLUMNNAME_Activity);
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

	/** Approved / Active = AP */
	public static final String HSESTATUS_ApprovedActive = "AP";
	/** Draft = DR */
	public static final String HSESTATUS_Draft = "DR";
	/** Awaiting HSE Review = IR */
	public static final String HSESTATUS_AwaitingHSEReview = "IR";
	/** Awaiting HSE Manager = MG */
	public static final String HSESTATUS_AwaitingHSEManager = "MG";
	/** Obsolete = OB */
	public static final String HSESTATUS_Obsolete = "OB";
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

	/** Set HIRA.
		@param HSE_HIRA_ID HIRA
	*/
	public void setHSE_HIRA_ID (int HSE_HIRA_ID)
	{
		if (HSE_HIRA_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_HIRA_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_HIRA_ID, Integer.valueOf(HSE_HIRA_ID));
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

	/** Set HSE_HIRA_UU.
		@param HSE_HIRA_UU HSE_HIRA_UU
	*/
	public void setHSE_HIRA_UU (String HSE_HIRA_UU)
	{
		set_Value (COLUMNNAME_HSE_HIRA_UU, HSE_HIRA_UU);
	}

	/** Get HSE_HIRA_UU.
		@return HSE_HIRA_UU	  */
	public String getHSE_HIRA_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_HIRA_UU);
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

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getOwner() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getOwner_ID(), get_TrxName());
	}

	/** Set Owner.
		@param Owner_ID Owner
	*/
	public void setOwner_ID (int Owner_ID)
	{
		if (Owner_ID < 1)
			set_Value (COLUMNNAME_Owner_ID, null);
		else
			set_Value (COLUMNNAME_Owner_ID, Integer.valueOf(Owner_ID));
	}

	/** Get Owner.
		@return Owner	  */
	public int getOwner_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_Owner_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_HIRA getPreviousHIRA() throws RuntimeException
	{
		return (I_HSE_HIRA)MTable.get(getCtx(), I_HSE_HIRA.Table_ID)
			.getPO(getPreviousHIRA_ID(), get_TrxName());
	}

	/** Set Previous HIRA.
		@param PreviousHIRA_ID Previous HIRA
	*/
	public void setPreviousHIRA_ID (int PreviousHIRA_ID)
	{
		if (PreviousHIRA_ID < 1)
			set_Value (COLUMNNAME_PreviousHIRA_ID, null);
		else
			set_Value (COLUMNNAME_PreviousHIRA_ID, Integer.valueOf(PreviousHIRA_ID));
	}

	/** Get Previous HIRA.
		@return Previous HIRA	  */
	public int getPreviousHIRA_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_PreviousHIRA_ID);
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

	/** Set Create Revision.
		@param ReviseHIRA Create Revision
	*/
	public void setReviseHIRA (String ReviseHIRA)
	{
		set_Value (COLUMNNAME_ReviseHIRA, ReviseHIRA);
	}

	/** Get Create Revision.
		@return Create Revision	  */
	public String getReviseHIRA()
	{
		return (String)get_Value(COLUMNNAME_ReviseHIRA);
	}

	/** Set Revision.
		@param RevisionNo Revision
	*/
	public void setRevisionNo (int RevisionNo)
	{
		set_Value (COLUMNNAME_RevisionNo, Integer.valueOf(RevisionNo));
	}

	/** Get Revision.
		@return Revision	  */
	public int getRevisionNo()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_RevisionNo);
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