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

/** Generated Model for HSE_ApprovalMatrix
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_ApprovalMatrix")
public class X_HSE_ApprovalMatrix extends PO implements I_HSE_ApprovalMatrix, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_ApprovalMatrix (Properties ctx, int HSE_ApprovalMatrix_ID, String trxName)
    {
      super (ctx, HSE_ApprovalMatrix_ID, trxName);
      /** if (HSE_ApprovalMatrix_ID == 0)
        {
			setAD_Role_ID (0);
			setHSETable (null);
			setHSE_ApprovalMatrix_ID (0);
			setToStatus (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_ApprovalMatrix (Properties ctx, int HSE_ApprovalMatrix_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_ApprovalMatrix_ID, trxName, virtualColumns);
      /** if (HSE_ApprovalMatrix_ID == 0)
        {
			setAD_Role_ID (0);
			setHSETable (null);
			setHSE_ApprovalMatrix_ID (0);
			setToStatus (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_ApprovalMatrix (Properties ctx, String HSE_ApprovalMatrix_UU, String trxName)
    {
      super (ctx, HSE_ApprovalMatrix_UU, trxName);
      /** if (HSE_ApprovalMatrix_UU == null)
        {
			setAD_Role_ID (0);
			setHSETable (null);
			setHSE_ApprovalMatrix_ID (0);
			setToStatus (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_ApprovalMatrix (Properties ctx, String HSE_ApprovalMatrix_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_ApprovalMatrix_UU, trxName, virtualColumns);
      /** if (HSE_ApprovalMatrix_UU == null)
        {
			setAD_Role_ID (0);
			setHSETable (null);
			setHSE_ApprovalMatrix_ID (0);
			setToStatus (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_ApprovalMatrix (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_ApprovalMatrix[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_Role getAD_Role() throws RuntimeException
	{
		return (org.compiere.model.I_AD_Role)MTable.get(getCtx(), org.compiere.model.I_AD_Role.Table_ID)
			.getPO(getAD_Role_ID(), get_TrxName());
	}

	/** Set Role.
		@param AD_Role_ID Responsibility Role
	*/
	public void setAD_Role_ID (int AD_Role_ID)
	{
		if (AD_Role_ID < 0)
			set_Value (COLUMNNAME_AD_Role_ID, null);
		else
			set_Value (COLUMNNAME_AD_Role_ID, Integer.valueOf(AD_Role_ID));
	}

	/** Get Role.
		@return Responsibility Role
	  */
	public int getAD_Role_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_AD_Role_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** CAPA = HSE_CAPA */
	public static final String HSETABLE_CAPA = "HSE_CAPA";
	/** HIRA = HSE_HIRA */
	public static final String HSETABLE_HIRA = "HSE_HIRA";
	/** Incident = HSE_Incident */
	public static final String HSETABLE_Incident = "HSE_Incident";
	/** JSA = HSE_JSA */
	public static final String HSETABLE_JSA = "HSE_JSA";
	/** Permit to Work = HSE_Permit */
	public static final String HSETABLE_PermitToWork = "HSE_Permit";
	/** SEO = HSE_SEO */
	public static final String HSETABLE_SEO = "HSE_SEO";
	/** Set HSE Document.
		@param HSETable HSE Document
	*/
	public void setHSETable (String HSETable)
	{

		set_Value (COLUMNNAME_HSETable, HSETable);
	}

	/** Get HSE Document.
		@return HSE Document	  */
	public String getHSETable()
	{
		return (String)get_Value(COLUMNNAME_HSETable);
	}

	/** Set HSE Approval Matrix.
		@param HSE_ApprovalMatrix_ID HSE Approval Matrix
	*/
	public void setHSE_ApprovalMatrix_ID (int HSE_ApprovalMatrix_ID)
	{
		if (HSE_ApprovalMatrix_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_ApprovalMatrix_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_ApprovalMatrix_ID, Integer.valueOf(HSE_ApprovalMatrix_ID));
	}

	/** Get HSE Approval Matrix.
		@return HSE Approval Matrix	  */
	public int getHSE_ApprovalMatrix_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_ApprovalMatrix_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_ApprovalMatrix_UU.
		@param HSE_ApprovalMatrix_UU HSE_ApprovalMatrix_UU
	*/
	public void setHSE_ApprovalMatrix_UU (String HSE_ApprovalMatrix_UU)
	{
		set_Value (COLUMNNAME_HSE_ApprovalMatrix_UU, HSE_ApprovalMatrix_UU);
	}

	/** Get HSE_ApprovalMatrix_UU.
		@return HSE_ApprovalMatrix_UU	  */
	public String getHSE_ApprovalMatrix_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_ApprovalMatrix_UU);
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