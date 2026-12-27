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

/** Generated Model for HSE_PermitEquipment
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_PermitEquipment")
public class X_HSE_PermitEquipment extends PO implements I_HSE_PermitEquipment, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261227L;

    /** Standard Constructor */
    public X_HSE_PermitEquipment (Properties ctx, int HSE_PermitEquipment_ID, String trxName)
    {
      super (ctx, HSE_PermitEquipment_ID, trxName);
      /** if (HSE_PermitEquipment_ID == 0)
        {
			setHSE_PermitEquipment_ID (0);
			setHSE_Permit_ID (0);
			setIsCertificateRequired (false);
// N
			setIsCertified (false);
// N
			setName (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_PermitEquipment WHERE HSE_Permit_ID=@HSE_Permit_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_PermitEquipment (Properties ctx, int HSE_PermitEquipment_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_PermitEquipment_ID, trxName, virtualColumns);
      /** if (HSE_PermitEquipment_ID == 0)
        {
			setHSE_PermitEquipment_ID (0);
			setHSE_Permit_ID (0);
			setIsCertificateRequired (false);
// N
			setIsCertified (false);
// N
			setName (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_PermitEquipment WHERE HSE_Permit_ID=@HSE_Permit_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_PermitEquipment (Properties ctx, String HSE_PermitEquipment_UU, String trxName)
    {
      super (ctx, HSE_PermitEquipment_UU, trxName);
      /** if (HSE_PermitEquipment_UU == null)
        {
			setHSE_PermitEquipment_ID (0);
			setHSE_Permit_ID (0);
			setIsCertificateRequired (false);
// N
			setIsCertified (false);
// N
			setName (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_PermitEquipment WHERE HSE_Permit_ID=@HSE_Permit_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_PermitEquipment (Properties ctx, String HSE_PermitEquipment_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_PermitEquipment_UU, trxName, virtualColumns);
      /** if (HSE_PermitEquipment_UU == null)
        {
			setHSE_PermitEquipment_ID (0);
			setHSE_Permit_ID (0);
			setIsCertificateRequired (false);
// N
			setIsCertified (false);
// N
			setName (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_PermitEquipment WHERE HSE_Permit_ID=@HSE_Permit_ID@
        } */
    }

    /** Load Constructor */
    public X_HSE_PermitEquipment (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_PermitEquipment[")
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

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_Equipment getHSE_Equipment() throws RuntimeException
	{
		return (I_HSE_Equipment)MTable.get(getCtx(), I_HSE_Equipment.Table_ID)
			.getPO(getHSE_Equipment_ID(), get_TrxName());
	}

	/** Set Replacement Unit.
		@param HSE_Equipment_ID Replacement Unit
	*/
	public void setHSE_Equipment_ID (int HSE_Equipment_ID)
	{
		if (HSE_Equipment_ID < 1)
			set_Value (COLUMNNAME_HSE_Equipment_ID, null);
		else
			set_Value (COLUMNNAME_HSE_Equipment_ID, Integer.valueOf(HSE_Equipment_ID));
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

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_PermitChange getHSE_PermitChange() throws RuntimeException
	{
		return (I_HSE_PermitChange)MTable.get(getCtx(), I_HSE_PermitChange.Table_ID)
			.getPO(getHSE_PermitChange_ID(), get_TrxName());
	}

	/** Set Permit Change.
		@param HSE_PermitChange_ID Permit Change
	*/
	public void setHSE_PermitChange_ID (int HSE_PermitChange_ID)
	{
		if (HSE_PermitChange_ID < 1)
			set_Value (COLUMNNAME_HSE_PermitChange_ID, null);
		else
			set_Value (COLUMNNAME_HSE_PermitChange_ID, Integer.valueOf(HSE_PermitChange_ID));
	}

	/** Get Permit Change.
		@return Permit Change	  */
	public int getHSE_PermitChange_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_PermitChange_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Old Equipment.
		@param HSE_PermitEquipment_ID Old Equipment
	*/
	public void setHSE_PermitEquipment_ID (int HSE_PermitEquipment_ID)
	{
		if (HSE_PermitEquipment_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PermitEquipment_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PermitEquipment_ID, Integer.valueOf(HSE_PermitEquipment_ID));
	}

	/** Get Old Equipment.
		@return Old Equipment	  */
	public int getHSE_PermitEquipment_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_PermitEquipment_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_PermitEquipment_UU.
		@param HSE_PermitEquipment_UU HSE_PermitEquipment_UU
	*/
	public void setHSE_PermitEquipment_UU (String HSE_PermitEquipment_UU)
	{
		set_Value (COLUMNNAME_HSE_PermitEquipment_UU, HSE_PermitEquipment_UU);
	}

	/** Get HSE_PermitEquipment_UU.
		@return HSE_PermitEquipment_UU	  */
	public String getHSE_PermitEquipment_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_PermitEquipment_UU);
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

	/** Set Certified.
		@param IsCertified Certified
	*/
	public void setIsCertified (boolean IsCertified)
	{
		set_Value (COLUMNNAME_IsCertified, Boolean.valueOf(IsCertified));
	}

	/** Get Certified.
		@return Certified	  */
	public boolean isCertified()
	{
		Object oo = get_Value(COLUMNNAME_IsCertified);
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

	/** Set Note.
		@param Note Optional additional user defined information
	*/
	public void setNote (String Note)
	{
		set_Value (COLUMNNAME_Note, Note);
	}

	/** Get Note.
		@return Optional additional user defined information
	  */
	public String getNote()
	{
		return (String)get_Value(COLUMNNAME_Note);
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