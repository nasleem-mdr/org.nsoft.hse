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
import java.util.Properties;
import org.compiere.model.*;

/** Generated Model for HSE_StatusHistory
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_StatusHistory")
public class X_HSE_StatusHistory extends PO implements I_HSE_StatusHistory, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_StatusHistory (Properties ctx, int HSE_StatusHistory_ID, String trxName)
    {
      super (ctx, HSE_StatusHistory_ID, trxName);
      /** if (HSE_StatusHistory_ID == 0)
        {
			setAD_Table_ID (0);
			setHSE_StatusHistory_ID (0);
			setRecord_ID (0);
			setToStatus (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_StatusHistory (Properties ctx, int HSE_StatusHistory_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_StatusHistory_ID, trxName, virtualColumns);
      /** if (HSE_StatusHistory_ID == 0)
        {
			setAD_Table_ID (0);
			setHSE_StatusHistory_ID (0);
			setRecord_ID (0);
			setToStatus (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_StatusHistory (Properties ctx, String HSE_StatusHistory_UU, String trxName)
    {
      super (ctx, HSE_StatusHistory_UU, trxName);
      /** if (HSE_StatusHistory_UU == null)
        {
			setAD_Table_ID (0);
			setHSE_StatusHistory_ID (0);
			setRecord_ID (0);
			setToStatus (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_StatusHistory (Properties ctx, String HSE_StatusHistory_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_StatusHistory_UU, trxName, virtualColumns);
      /** if (HSE_StatusHistory_UU == null)
        {
			setAD_Table_ID (0);
			setHSE_StatusHistory_ID (0);
			setRecord_ID (0);
			setToStatus (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_StatusHistory (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_StatusHistory[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_Table getAD_Table() throws RuntimeException
	{
		return (org.compiere.model.I_AD_Table)MTable.get(getCtx(), org.compiere.model.I_AD_Table.Table_ID)
			.getPO(getAD_Table_ID(), get_TrxName());
	}

	/** Set Table.
		@param AD_Table_ID Database Table information
	*/
	public void setAD_Table_ID (int AD_Table_ID)
	{
		if (AD_Table_ID < 1)
			set_Value (COLUMNNAME_AD_Table_ID, null);
		else
			set_Value (COLUMNNAME_AD_Table_ID, Integer.valueOf(AD_Table_ID));
	}

	/** Get Table.
		@return Database Table information
	  */
	public int getAD_Table_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_AD_Table_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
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

	/** Active = AC */
	public static final String FROMSTATUS_Active = "AC";
	/** Action Open = AO */
	public static final String FROMSTATUS_ActionOpen = "AO";
	/** Approved = AP */
	public static final String FROMSTATUS_Approved = "AP";
	/** Assigned / Assessment = AS */
	public static final String FROMSTATUS_AssignedAssessment = "AS";
	/** Closed = CL */
	public static final String FROMSTATUS_Closed = "CL";
	/** Closure Review = CR */
	public static final String FROMSTATUS_ClosureReview = "CR";
	/** Draft = DR */
	public static final String FROMSTATUS_Draft = "DR";
	/** Expired = EX */
	public static final String FROMSTATUS_Expired = "EX";
	/** Investigation = IN */
	public static final String FROMSTATUS_Investigation = "IN";
	/** In Progress = IP */
	public static final String FROMSTATUS_InProgress = "IP";
	/** In Review = IR */
	public static final String FROMSTATUS_InReview = "IR";
	/** Awaiting HSE Manager = MG */
	public static final String FROMSTATUS_AwaitingHSEManager = "MG";
	/** Obsolete = OB */
	public static final String FROMSTATUS_Obsolete = "OB";
	/** Open = OP */
	public static final String FROMSTATUS_Open = "OP";
	/** Awaiting Approval = PA */
	public static final String FROMSTATUS_AwaitingApproval = "PA";
	/** Pending Verification = PV */
	public static final String FROMSTATUS_PendingVerification = "PV";
	/** Reopened = RO */
	public static final String FROMSTATUS_Reopened = "RO";
	/** Reported = RP */
	public static final String FROMSTATUS_Reported = "RP";
	/** Reviewed = RV */
	public static final String FROMSTATUS_Reviewed = "RV";
	/** Submitted = SB */
	public static final String FROMSTATUS_Submitted = "SB";
	/** Suspended = SP */
	public static final String FROMSTATUS_Suspended = "SP";
	/** Verification = VF */
	public static final String FROMSTATUS_Verification = "VF";
	/** Void = VO */
	public static final String FROMSTATUS_Void = "VO";
	/** Set From Status.
		@param FromStatus From Status
	*/
	public void setFromStatus (String FromStatus)
	{

		set_Value (COLUMNNAME_FromStatus, FromStatus);
	}

	/** Get From Status.
		@return From Status	  */
	public String getFromStatus()
	{
		return (String)get_Value(COLUMNNAME_FromStatus);
	}

	/** Set HSE Status History.
		@param HSE_StatusHistory_ID HSE Status History
	*/
	public void setHSE_StatusHistory_ID (int HSE_StatusHistory_ID)
	{
		if (HSE_StatusHistory_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_StatusHistory_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_StatusHistory_ID, Integer.valueOf(HSE_StatusHistory_ID));
	}

	/** Get HSE Status History.
		@return HSE Status History	  */
	public int getHSE_StatusHistory_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_StatusHistory_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_StatusHistory_UU.
		@param HSE_StatusHistory_UU HSE_StatusHistory_UU
	*/
	public void setHSE_StatusHistory_UU (String HSE_StatusHistory_UU)
	{
		set_Value (COLUMNNAME_HSE_StatusHistory_UU, HSE_StatusHistory_UU);
	}

	/** Get HSE_StatusHistory_UU.
		@return HSE_StatusHistory_UU	  */
	public String getHSE_StatusHistory_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_StatusHistory_UU);
	}

	/** Set Record ID.
		@param Record_ID Direct internal record ID
	*/
	public void setRecord_ID (int Record_ID)
	{
		if (Record_ID < 0)
			set_Value (COLUMNNAME_Record_ID, null);
		else
			set_Value (COLUMNNAME_Record_ID, Integer.valueOf(Record_ID));
	}

	/** Get Record ID.
		@return Direct internal record ID
	  */
	public int getRecord_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_Record_ID);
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

	/** Active = AC */
	public static final String TOSTATUS_Active = "AC";
	/** Action Open = AO */
	public static final String TOSTATUS_ActionOpen = "AO";
	/** Approved = AP */
	public static final String TOSTATUS_Approved = "AP";
	/** Assigned / Assessment = AS */
	public static final String TOSTATUS_AssignedAssessment = "AS";
	/** Closed = CL */
	public static final String TOSTATUS_Closed = "CL";
	/** Closure Review = CR */
	public static final String TOSTATUS_ClosureReview = "CR";
	/** Draft = DR */
	public static final String TOSTATUS_Draft = "DR";
	/** Expired = EX */
	public static final String TOSTATUS_Expired = "EX";
	/** Investigation = IN */
	public static final String TOSTATUS_Investigation = "IN";
	/** In Progress = IP */
	public static final String TOSTATUS_InProgress = "IP";
	/** In Review = IR */
	public static final String TOSTATUS_InReview = "IR";
	/** Awaiting HSE Manager = MG */
	public static final String TOSTATUS_AwaitingHSEManager = "MG";
	/** Obsolete = OB */
	public static final String TOSTATUS_Obsolete = "OB";
	/** Open = OP */
	public static final String TOSTATUS_Open = "OP";
	/** Awaiting Approval = PA */
	public static final String TOSTATUS_AwaitingApproval = "PA";
	/** Pending Verification = PV */
	public static final String TOSTATUS_PendingVerification = "PV";
	/** Reopened = RO */
	public static final String TOSTATUS_Reopened = "RO";
	/** Reported = RP */
	public static final String TOSTATUS_Reported = "RP";
	/** Reviewed = RV */
	public static final String TOSTATUS_Reviewed = "RV";
	/** Submitted = SB */
	public static final String TOSTATUS_Submitted = "SB";
	/** Suspended = SP */
	public static final String TOSTATUS_Suspended = "SP";
	/** Verification = VF */
	public static final String TOSTATUS_Verification = "VF";
	/** Void = VO */
	public static final String TOSTATUS_Void = "VO";
	/** Set To Status.
		@param ToStatus To Status
	*/
	public void setToStatus (String ToStatus)
	{

		set_Value (COLUMNNAME_ToStatus, ToStatus);
	}

	/** Get To Status.
		@return To Status	  */
	public String getToStatus()
	{
		return (String)get_Value(COLUMNNAME_ToStatus);
	}
}