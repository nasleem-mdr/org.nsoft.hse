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

/** Generated Model for HSE_PersonnelDetail
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_PersonnelDetail")
public class X_HSE_PersonnelDetail extends PO implements I_HSE_PersonnelDetail, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261228L;

    /** Standard Constructor */
    public X_HSE_PersonnelDetail (Properties ctx, int HSE_PersonnelDetail_ID, String trxName)
    {
      super (ctx, HSE_PersonnelDetail_ID, trxName);
      /** if (HSE_PersonnelDetail_ID == 0)
        {
			setHSE_PersonnelDetail_ID (0);
			setHSE_PersonnelTemplate_ID (0);
			setIsBlockIfExpired (false);
// N
        } */
    }

    /** Standard Constructor */
    public X_HSE_PersonnelDetail (Properties ctx, int HSE_PersonnelDetail_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_PersonnelDetail_ID, trxName, virtualColumns);
      /** if (HSE_PersonnelDetail_ID == 0)
        {
			setHSE_PersonnelDetail_ID (0);
			setHSE_PersonnelTemplate_ID (0);
			setIsBlockIfExpired (false);
// N
        } */
    }

    /** Standard Constructor */
    public X_HSE_PersonnelDetail (Properties ctx, String HSE_PersonnelDetail_UU, String trxName)
    {
      super (ctx, HSE_PersonnelDetail_UU, trxName);
      /** if (HSE_PersonnelDetail_UU == null)
        {
			setHSE_PersonnelDetail_ID (0);
			setHSE_PersonnelTemplate_ID (0);
			setIsBlockIfExpired (false);
// N
        } */
    }

    /** Standard Constructor */
    public X_HSE_PersonnelDetail (Properties ctx, String HSE_PersonnelDetail_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_PersonnelDetail_UU, trxName, virtualColumns);
      /** if (HSE_PersonnelDetail_UU == null)
        {
			setHSE_PersonnelDetail_ID (0);
			setHSE_PersonnelTemplate_ID (0);
			setIsBlockIfExpired (false);
// N
        } */
    }

    /** Load Constructor */
    public X_HSE_PersonnelDetail (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_PersonnelDetail[")
        .append(get_ID()).append("]");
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

	/** Set Registered Certificate.
		@param HSE_PersonnelDetail_ID Registered Certificate
	*/
	public void setHSE_PersonnelDetail_ID (int HSE_PersonnelDetail_ID)
	{
		if (HSE_PersonnelDetail_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PersonnelDetail_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PersonnelDetail_ID, Integer.valueOf(HSE_PersonnelDetail_ID));
	}

	/** Get Registered Certificate.
		@return Registered Certificate	  */
	public int getHSE_PersonnelDetail_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_PersonnelDetail_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_PersonnelDetail_UU.
		@param HSE_PersonnelDetail_UU HSE_PersonnelDetail_UU
	*/
	public void setHSE_PersonnelDetail_UU (String HSE_PersonnelDetail_UU)
	{
		set_Value (COLUMNNAME_HSE_PersonnelDetail_UU, HSE_PersonnelDetail_UU);
	}

	/** Get HSE_PersonnelDetail_UU.
		@return HSE_PersonnelDetail_UU	  */
	public String getHSE_PersonnelDetail_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_PersonnelDetail_UU);
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_PersonnelTemplate getHSE_PersonnelTemplate() throws RuntimeException
	{
		return (I_HSE_PersonnelTemplate)MTable.get(getCtx(), I_HSE_PersonnelTemplate.Table_ID)
			.getPO(getHSE_PersonnelTemplate_ID(), get_TrxName());
	}

	/** Set Registered Personnel.
		@param HSE_PersonnelTemplate_ID Registered Personnel
	*/
	public void setHSE_PersonnelTemplate_ID (int HSE_PersonnelTemplate_ID)
	{
		if (HSE_PersonnelTemplate_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PersonnelTemplate_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PersonnelTemplate_ID, Integer.valueOf(HSE_PersonnelTemplate_ID));
	}

	/** Get Registered Personnel.
		@return Registered Personnel	  */
	public int getHSE_PersonnelTemplate_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_PersonnelTemplate_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Block If Expired.
		@param IsBlockIfExpired Block If Expired
	*/
	public void setIsBlockIfExpired (boolean IsBlockIfExpired)
	{
		set_Value (COLUMNNAME_IsBlockIfExpired, Boolean.valueOf(IsBlockIfExpired));
	}

	/** Get Block If Expired.
		@return Block If Expired	  */
	public boolean isBlockIfExpired()
	{
		Object oo = get_Value(COLUMNNAME_IsBlockIfExpired);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Role in Work.
		@param PersonnelRole Role in Work
	*/
	public void setPersonnelRole (String PersonnelRole)
	{
		set_Value (COLUMNNAME_PersonnelRole, PersonnelRole);
	}

	/** Get Role in Work.
		@return Role in Work	  */
	public String getPersonnelRole()
	{
		return (String)get_Value(COLUMNNAME_PersonnelRole);
	}
}