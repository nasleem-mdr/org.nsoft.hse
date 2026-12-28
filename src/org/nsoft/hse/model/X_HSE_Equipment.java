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

/** Generated Model for HSE_Equipment
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_Equipment")
public class X_HSE_Equipment extends PO implements I_HSE_Equipment, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261228L;

    /** Standard Constructor */
    public X_HSE_Equipment (Properties ctx, int HSE_Equipment_ID, String trxName)
    {
      super (ctx, HSE_Equipment_ID, trxName);
      /** if (HSE_Equipment_ID == 0)
        {
			setHSE_Equipment_ID (0);
			setIsCertificateRequired (true);
// Y
			setIsOutOfService (false);
// N
			setName (null);
			setValue (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_Equipment (Properties ctx, int HSE_Equipment_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_Equipment_ID, trxName, virtualColumns);
      /** if (HSE_Equipment_ID == 0)
        {
			setHSE_Equipment_ID (0);
			setIsCertificateRequired (true);
// Y
			setIsOutOfService (false);
// N
			setName (null);
			setValue (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_Equipment (Properties ctx, String HSE_Equipment_UU, String trxName)
    {
      super (ctx, HSE_Equipment_UU, trxName);
      /** if (HSE_Equipment_UU == null)
        {
			setHSE_Equipment_ID (0);
			setIsCertificateRequired (true);
// Y
			setIsOutOfService (false);
// N
			setName (null);
			setValue (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_Equipment (Properties ctx, String HSE_Equipment_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_Equipment_UU, trxName, virtualColumns);
      /** if (HSE_Equipment_UU == null)
        {
			setHSE_Equipment_ID (0);
			setIsCertificateRequired (true);
// Y
			setIsOutOfService (false);
// N
			setName (null);
			setValue (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_Equipment (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_Equipment[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
      return sb.toString();
    }

	/** Set Valid Until.
		@param CertificateExpiry Valid Until
	*/
	public void setCertificateExpiry (Timestamp CertificateExpiry)
	{
		set_Value (COLUMNNAME_CertificateExpiry, CertificateExpiry);
	}

	/** Get Valid Until.
		@return Valid Until	  */
	public Timestamp getCertificateExpiry()
	{
		return (Timestamp)get_Value(COLUMNNAME_CertificateExpiry);
	}

	/** Set Certificate Name.
		@param CertificateName Certificate Name
	*/
	public void setCertificateName (String CertificateName)
	{
		set_Value (COLUMNNAME_CertificateName, CertificateName);
	}

	/** Get Certificate Name.
		@return Certificate Name	  */
	public String getCertificateName()
	{
		return (String)get_Value(COLUMNNAME_CertificateName);
	}

	/** Set Certificate No.
		@param CertificateNo Certificate No
	*/
	public void setCertificateNo (String CertificateNo)
	{
		set_Value (COLUMNNAME_CertificateNo, CertificateNo);
	}

	/** Get Certificate No.
		@return Certificate No	  */
	public String getCertificateNo()
	{
		return (String)get_Value(COLUMNNAME_CertificateNo);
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

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_EquipmentTemplate getHSE_EquipmentTemplate() throws RuntimeException
	{
		return (I_HSE_EquipmentTemplate)MTable.get(getCtx(), I_HSE_EquipmentTemplate.Table_ID)
			.getPO(getHSE_EquipmentTemplate_ID(), get_TrxName());
	}

	/** Set Equipment Template.
		@param HSE_EquipmentTemplate_ID Equipment Template
	*/
	public void setHSE_EquipmentTemplate_ID (int HSE_EquipmentTemplate_ID)
	{
		if (HSE_EquipmentTemplate_ID < 1)
			set_Value (COLUMNNAME_HSE_EquipmentTemplate_ID, null);
		else
			set_Value (COLUMNNAME_HSE_EquipmentTemplate_ID, Integer.valueOf(HSE_EquipmentTemplate_ID));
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

	/** Set Replacement Unit.
		@param HSE_Equipment_ID Replacement Unit
	*/
	public void setHSE_Equipment_ID (int HSE_Equipment_ID)
	{
		if (HSE_Equipment_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Equipment_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Equipment_ID, Integer.valueOf(HSE_Equipment_ID));
	}

	/** Get Replacement Unit.
		@return Replacement Unit	  */
	public int getHSE_Equipment_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_Equipment_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_Equipment_UU.
		@param HSE_Equipment_UU HSE_Equipment_UU
	*/
	public void setHSE_Equipment_UU (String HSE_Equipment_UU)
	{
		set_Value (COLUMNNAME_HSE_Equipment_UU, HSE_Equipment_UU);
	}

	/** Get HSE_Equipment_UU.
		@return HSE_Equipment_UU	  */
	public String getHSE_Equipment_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_Equipment_UU);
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

	/** Set Out of Service.
		@param IsOutOfService Out of Service
	*/
	public void setIsOutOfService (boolean IsOutOfService)
	{
		set_Value (COLUMNNAME_IsOutOfService, Boolean.valueOf(IsOutOfService));
	}

	/** Get Out of Service.
		@return Out of Service	  */
	public boolean isOutOfService()
	{
		Object oo = get_Value(COLUMNNAME_IsOutOfService);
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

	/** Set Search Key.
		@param Value Search key for the record in the format required - must be unique
	*/
	public void setValue (String Value)
	{
		set_Value (COLUMNNAME_Value, Value);
	}

	/** Get Search Key.
		@return Search key for the record in the format required - must be unique
	  */
	public String getValue()
	{
		return (String)get_Value(COLUMNNAME_Value);
	}
}