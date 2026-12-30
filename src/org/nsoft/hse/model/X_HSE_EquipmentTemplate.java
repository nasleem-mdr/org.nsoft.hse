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
import org.compiere.util.KeyNamePair;

/** Generated Model for HSE_EquipmentTemplate
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_EquipmentTemplate")
public class X_HSE_EquipmentTemplate extends PO implements I_HSE_EquipmentTemplate, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_EquipmentTemplate (Properties ctx, int HSE_EquipmentTemplate_ID, String trxName)
    {
      super (ctx, HSE_EquipmentTemplate_ID, trxName);
      /** if (HSE_EquipmentTemplate_ID == 0)
        {
			setHSE_EquipmentTemplate_ID (0);
			setIsCertificateRequired (true);
// Y
			setName (null);
			setPermitType (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_EquipmentTemplate WHERE AD_Client_ID=@#AD_Client_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_EquipmentTemplate (Properties ctx, int HSE_EquipmentTemplate_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_EquipmentTemplate_ID, trxName, virtualColumns);
      /** if (HSE_EquipmentTemplate_ID == 0)
        {
			setHSE_EquipmentTemplate_ID (0);
			setIsCertificateRequired (true);
// Y
			setName (null);
			setPermitType (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_EquipmentTemplate WHERE AD_Client_ID=@#AD_Client_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_EquipmentTemplate (Properties ctx, String HSE_EquipmentTemplate_UU, String trxName)
    {
      super (ctx, HSE_EquipmentTemplate_UU, trxName);
      /** if (HSE_EquipmentTemplate_UU == null)
        {
			setHSE_EquipmentTemplate_ID (0);
			setIsCertificateRequired (true);
// Y
			setName (null);
			setPermitType (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_EquipmentTemplate WHERE AD_Client_ID=@#AD_Client_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_EquipmentTemplate (Properties ctx, String HSE_EquipmentTemplate_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_EquipmentTemplate_UU, trxName, virtualColumns);
      /** if (HSE_EquipmentTemplate_UU == null)
        {
			setHSE_EquipmentTemplate_ID (0);
			setIsCertificateRequired (true);
// Y
			setName (null);
			setPermitType (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_EquipmentTemplate WHERE AD_Client_ID=@#AD_Client_ID@
        } */
    }

    /** Load Constructor */
    public X_HSE_EquipmentTemplate (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_EquipmentTemplate[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
      return sb.toString();
    }

	/** Set Equipment Template.
		@param HSE_EquipmentTemplate_ID Equipment Template
	*/
	public void setHSE_EquipmentTemplate_ID (int HSE_EquipmentTemplate_ID)
	{
		if (HSE_EquipmentTemplate_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_EquipmentTemplate_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_EquipmentTemplate_ID, Integer.valueOf(HSE_EquipmentTemplate_ID));
	}

	/** Get Equipment Template.
		@return Equipment Template	  */
	public int getHSE_EquipmentTemplate_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_EquipmentTemplate_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_EquipmentTemplate_UU.
		@param HSE_EquipmentTemplate_UU HSE_EquipmentTemplate_UU
	*/
	public void setHSE_EquipmentTemplate_UU (String HSE_EquipmentTemplate_UU)
	{
		set_Value (COLUMNNAME_HSE_EquipmentTemplate_UU, HSE_EquipmentTemplate_UU);
	}

	/** Get HSE_EquipmentTemplate_UU.
		@return HSE_EquipmentTemplate_UU	  */
	public String getHSE_EquipmentTemplate_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_EquipmentTemplate_UU);
	}

	/** Set Certificate Required.
		@param IsCertificateRequired Certificate Required
	*/
	public void setIsCertificateRequired (boolean IsCertificateRequired)
	{
		set_Value (COLUMNNAME_IsCertificateRequired, Boolean.valueOf(IsCertificateRequired));
	}

	/** Get Certificate Required.
		@return Certificate Required	  */
	public boolean isCertificateRequired()
	{
		Object oo = get_Value(COLUMNNAME_IsCertificateRequired);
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

    /** Get Record ID/ColumnName
        @return ID/ColumnName pair
      */
    public KeyNamePair getKeyNamePair()
    {
        return new KeyNamePair(get_ID(), getName());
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