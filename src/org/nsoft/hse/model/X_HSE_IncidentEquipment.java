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

/** Generated Model for HSE_IncidentEquipment
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_IncidentEquipment")
public class X_HSE_IncidentEquipment extends PO implements I_HSE_IncidentEquipment, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261227L;

    /** Standard Constructor */
    public X_HSE_IncidentEquipment (Properties ctx, int HSE_IncidentEquipment_ID, String trxName)
    {
      super (ctx, HSE_IncidentEquipment_ID, trxName);
      /** if (HSE_IncidentEquipment_ID == 0)
        {
			setHSE_IncidentEquipment_ID (0);
			setHSE_Incident_ID (0);
			setIsCertificateRequired (false);
// N
			setIsCertified (false);
// N
			setIsInvolved (false);
// N
			setName (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_IncidentEquipment (Properties ctx, int HSE_IncidentEquipment_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_IncidentEquipment_ID, trxName, virtualColumns);
      /** if (HSE_IncidentEquipment_ID == 0)
        {
			setHSE_IncidentEquipment_ID (0);
			setHSE_Incident_ID (0);
			setIsCertificateRequired (false);
// N
			setIsCertified (false);
// N
			setIsInvolved (false);
// N
			setName (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_IncidentEquipment (Properties ctx, String HSE_IncidentEquipment_UU, String trxName)
    {
      super (ctx, HSE_IncidentEquipment_UU, trxName);
      /** if (HSE_IncidentEquipment_UU == null)
        {
			setHSE_IncidentEquipment_ID (0);
			setHSE_Incident_ID (0);
			setIsCertificateRequired (false);
// N
			setIsCertified (false);
// N
			setIsInvolved (false);
// N
			setName (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_IncidentEquipment (Properties ctx, String HSE_IncidentEquipment_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_IncidentEquipment_UU, trxName, virtualColumns);
      /** if (HSE_IncidentEquipment_UU == null)
        {
			setHSE_IncidentEquipment_ID (0);
			setHSE_Incident_ID (0);
			setIsCertificateRequired (false);
// N
			setIsCertified (false);
// N
			setIsInvolved (false);
// N
			setName (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_IncidentEquipment (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_IncidentEquipment[")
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

	/** Set Incident Equipment.
		@param HSE_IncidentEquipment_ID Incident Equipment
	*/
	public void setHSE_IncidentEquipment_ID (int HSE_IncidentEquipment_ID)
	{
		if (HSE_IncidentEquipment_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentEquipment_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentEquipment_ID, Integer.valueOf(HSE_IncidentEquipment_ID));
	}

	/** Get Incident Equipment.
		@return Incident Equipment	  */
	public int getHSE_IncidentEquipment_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_IncidentEquipment_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_IncidentEquipment_UU.
		@param HSE_IncidentEquipment_UU HSE_IncidentEquipment_UU
	*/
	public void setHSE_IncidentEquipment_UU (String HSE_IncidentEquipment_UU)
	{
		set_Value (COLUMNNAME_HSE_IncidentEquipment_UU, HSE_IncidentEquipment_UU);
	}

	/** Get HSE_IncidentEquipment_UU.
		@return HSE_IncidentEquipment_UU	  */
	public String getHSE_IncidentEquipment_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_IncidentEquipment_UU);
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_Incident getHSE_Incident() throws RuntimeException
	{
		return (I_HSE_Incident)MTable.get(getCtx(), I_HSE_Incident.Table_ID)
			.getPO(getHSE_Incident_ID(), get_TrxName());
	}

	/** Set Incident.
		@param HSE_Incident_ID Incident
	*/
	public void setHSE_Incident_ID (int HSE_Incident_ID)
	{
		if (HSE_Incident_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, Integer.valueOf(HSE_Incident_ID));
	}

	/** Get Incident.
		@return Incident	  */
	public int getHSE_Incident_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_Incident_ID);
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

	/** Set Involved in Incident.
		@param IsInvolved Involved in Incident
	*/
	public void setIsInvolved (boolean IsInvolved)
	{
		set_Value (COLUMNNAME_IsInvolved, Boolean.valueOf(IsInvolved));
	}

	/** Get Involved in Incident.
		@return Involved in Incident	  */
	public boolean isInvolved()
	{
		Object oo = get_Value(COLUMNNAME_IsInvolved);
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