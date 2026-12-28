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

/** Generated Model for HSE_ChecklistTemplate
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_ChecklistTemplate")
public class X_HSE_ChecklistTemplate extends PO implements I_HSE_ChecklistTemplate, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261228L;

    /** Standard Constructor */
    public X_HSE_ChecklistTemplate (Properties ctx, int HSE_ChecklistTemplate_ID, String trxName)
    {
      super (ctx, HSE_ChecklistTemplate_ID, trxName);
      /** if (HSE_ChecklistTemplate_ID == 0)
        {
			setHSE_ChecklistTemplate_ID (0);
			setIsMandatory (true);
// Y
			setName (null);
			setPermitType (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_ChecklistTemplate WHERE AD_Client_ID=@#AD_Client_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_ChecklistTemplate (Properties ctx, int HSE_ChecklistTemplate_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_ChecklistTemplate_ID, trxName, virtualColumns);
      /** if (HSE_ChecklistTemplate_ID == 0)
        {
			setHSE_ChecklistTemplate_ID (0);
			setIsMandatory (true);
// Y
			setName (null);
			setPermitType (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_ChecklistTemplate WHERE AD_Client_ID=@#AD_Client_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_ChecklistTemplate (Properties ctx, String HSE_ChecklistTemplate_UU, String trxName)
    {
      super (ctx, HSE_ChecklistTemplate_UU, trxName);
      /** if (HSE_ChecklistTemplate_UU == null)
        {
			setHSE_ChecklistTemplate_ID (0);
			setIsMandatory (true);
// Y
			setName (null);
			setPermitType (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_ChecklistTemplate WHERE AD_Client_ID=@#AD_Client_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_ChecklistTemplate (Properties ctx, String HSE_ChecklistTemplate_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_ChecklistTemplate_UU, trxName, virtualColumns);
      /** if (HSE_ChecklistTemplate_UU == null)
        {
			setHSE_ChecklistTemplate_ID (0);
			setIsMandatory (true);
// Y
			setName (null);
			setPermitType (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_ChecklistTemplate WHERE AD_Client_ID=@#AD_Client_ID@
        } */
    }

    /** Load Constructor */
    public X_HSE_ChecklistTemplate (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_ChecklistTemplate[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
      return sb.toString();
    }

	/** Set HSE Checklist Template.
		@param HSE_ChecklistTemplate_ID HSE Checklist Template
	*/
	public void setHSE_ChecklistTemplate_ID (int HSE_ChecklistTemplate_ID)
	{
		if (HSE_ChecklistTemplate_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_ChecklistTemplate_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_ChecklistTemplate_ID, Integer.valueOf(HSE_ChecklistTemplate_ID));
	}

	/** Get HSE Checklist Template.
		@return HSE Checklist Template	  */
	public int getHSE_ChecklistTemplate_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_ChecklistTemplate_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_ChecklistTemplate_UU.
		@param HSE_ChecklistTemplate_UU HSE_ChecklistTemplate_UU
	*/
	public void setHSE_ChecklistTemplate_UU (String HSE_ChecklistTemplate_UU)
	{
		set_Value (COLUMNNAME_HSE_ChecklistTemplate_UU, HSE_ChecklistTemplate_UU);
	}

	/** Get HSE_ChecklistTemplate_UU.
		@return HSE_ChecklistTemplate_UU	  */
	public String getHSE_ChecklistTemplate_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_ChecklistTemplate_UU);
	}

	/** Set Mandatory.
		@param IsMandatory Data entry is required in this column
	*/
	public void setIsMandatory (boolean IsMandatory)
	{
		set_Value (COLUMNNAME_IsMandatory, Boolean.valueOf(IsMandatory));
	}

	/** Get Mandatory.
		@return Data entry is required in this column
	  */
	public boolean isMandatory()
	{
		Object oo = get_Value(COLUMNNAME_IsMandatory);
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

	/** Set Sequence.
		@param SeqNo Method of ordering records; lowest number comes first
	*/
	public void setSeqNo (int SeqNo)
	{
		set_Value (COLUMNNAME_SeqNo, Integer.valueOf(SeqNo));
	}

	/** Get Sequence.
		@return Method of ordering records; lowest number comes first
	  */
	public int getSeqNo()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_SeqNo);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}
}