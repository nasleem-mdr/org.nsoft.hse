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

/** Generated Model for HSE_PermitChangeLine
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_PermitChangeLine")
public class X_HSE_PermitChangeLine extends PO implements I_HSE_PermitChangeLine, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261228L;

    /** Standard Constructor */
    public X_HSE_PermitChangeLine (Properties ctx, int HSE_PermitChangeLine_ID, String trxName)
    {
      super (ctx, HSE_PermitChangeLine_ID, trxName);
      /** if (HSE_PermitChangeLine_ID == 0)
        {
			setChangeAction (null);
			setChangeType (null);
			setHSE_PermitChangeLine_ID (0);
			setHSE_PermitChange_ID (0);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_PermitChangeLine WHERE HSE_PermitChange_ID=@HSE_PermitChange_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_PermitChangeLine (Properties ctx, int HSE_PermitChangeLine_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_PermitChangeLine_ID, trxName, virtualColumns);
      /** if (HSE_PermitChangeLine_ID == 0)
        {
			setChangeAction (null);
			setChangeType (null);
			setHSE_PermitChangeLine_ID (0);
			setHSE_PermitChange_ID (0);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_PermitChangeLine WHERE HSE_PermitChange_ID=@HSE_PermitChange_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_PermitChangeLine (Properties ctx, String HSE_PermitChangeLine_UU, String trxName)
    {
      super (ctx, HSE_PermitChangeLine_UU, trxName);
      /** if (HSE_PermitChangeLine_UU == null)
        {
			setChangeAction (null);
			setChangeType (null);
			setHSE_PermitChangeLine_ID (0);
			setHSE_PermitChange_ID (0);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_PermitChangeLine WHERE HSE_PermitChange_ID=@HSE_PermitChange_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_PermitChangeLine (Properties ctx, String HSE_PermitChangeLine_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_PermitChangeLine_UU, trxName, virtualColumns);
      /** if (HSE_PermitChangeLine_UU == null)
        {
			setChangeAction (null);
			setChangeType (null);
			setHSE_PermitChangeLine_ID (0);
			setHSE_PermitChange_ID (0);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_PermitChangeLine WHERE HSE_PermitChange_ID=@HSE_PermitChange_ID@
        } */
    }

    /** Load Constructor */
    public X_HSE_PermitChangeLine (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_PermitChangeLine[")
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

	/** Set Certificate Warning.
		@param CertificateWarning Certificate Warning
	*/
	public void setCertificateWarning (String CertificateWarning)
	{
		set_Value (COLUMNNAME_CertificateWarning, CertificateWarning);
	}

	/** Get Certificate Warning.
		@return Certificate Warning	  */
	public String getCertificateWarning()
	{
		return (String)get_Value(COLUMNNAME_CertificateWarning);
	}

	/** Add = AD */
	public static final String CHANGEACTION_Add = "AD";
	/** Remove = RM */
	public static final String CHANGEACTION_Remove = "RM";
	/** Replace = RP */
	public static final String CHANGEACTION_Replace = "RP";
	/** Set Action.
		@param ChangeAction Action
	*/
	public void setChangeAction (String ChangeAction)
	{

		set_Value (COLUMNNAME_ChangeAction, ChangeAction);
	}

	/** Get Action.
		@return Action	  */
	public String getChangeAction()
	{
		return (String)get_Value(COLUMNNAME_ChangeAction);
	}

	/** Equipment = EQ */
	public static final String CHANGETYPE_Equipment = "EQ";
	/** Personnel = PS */
	public static final String CHANGETYPE_Personnel = "PS";
	/** Set Change Type.
		@param ChangeType Change Type
	*/
	public void setChangeType (String ChangeType)
	{

		set_Value (COLUMNNAME_ChangeType, ChangeType);
	}

	/** Get Change Type.
		@return Change Type	  */
	public String getChangeType()
	{
		return (String)get_Value(COLUMNNAME_ChangeType);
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

	/** Set Permit Change Line.
		@param HSE_PermitChangeLine_ID Permit Change Line
	*/
	public void setHSE_PermitChangeLine_ID (int HSE_PermitChangeLine_ID)
	{
		if (HSE_PermitChangeLine_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PermitChangeLine_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PermitChangeLine_ID, Integer.valueOf(HSE_PermitChangeLine_ID));
	}

	/** Get Permit Change Line.
		@return Permit Change Line	  */
	public int getHSE_PermitChangeLine_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_PermitChangeLine_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_PermitChangeLine_UU.
		@param HSE_PermitChangeLine_UU HSE_PermitChangeLine_UU
	*/
	public void setHSE_PermitChangeLine_UU (String HSE_PermitChangeLine_UU)
	{
		set_Value (COLUMNNAME_HSE_PermitChangeLine_UU, HSE_PermitChangeLine_UU);
	}

	/** Get HSE_PermitChangeLine_UU.
		@return HSE_PermitChangeLine_UU	  */
	public String getHSE_PermitChangeLine_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_PermitChangeLine_UU);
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
			set_ValueNoCheck (COLUMNNAME_HSE_PermitChange_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PermitChange_ID, Integer.valueOf(HSE_PermitChange_ID));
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

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_PermitEquipment getHSE_PermitEquipment() throws RuntimeException
	{
		return (I_HSE_PermitEquipment)MTable.get(getCtx(), I_HSE_PermitEquipment.Table_ID)
			.getPO(getHSE_PermitEquipment_ID(), get_TrxName());
	}

	/** Set Old Equipment.
		@param HSE_PermitEquipment_ID Old Equipment
	*/
	public void setHSE_PermitEquipment_ID (int HSE_PermitEquipment_ID)
	{
		if (HSE_PermitEquipment_ID < 1)
			set_Value (COLUMNNAME_HSE_PermitEquipment_ID, null);
		else
			set_Value (COLUMNNAME_HSE_PermitEquipment_ID, Integer.valueOf(HSE_PermitEquipment_ID));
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

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_PermitPersonnel getHSE_PermitPersonnel() throws RuntimeException
	{
		return (I_HSE_PermitPersonnel)MTable.get(getCtx(), I_HSE_PermitPersonnel.Table_ID)
			.getPO(getHSE_PermitPersonnel_ID(), get_TrxName());
	}

	/** Set Old Personnel.
		@param HSE_PermitPersonnel_ID Old Personnel
	*/
	public void setHSE_PermitPersonnel_ID (int HSE_PermitPersonnel_ID)
	{
		if (HSE_PermitPersonnel_ID < 1)
			set_Value (COLUMNNAME_HSE_PermitPersonnel_ID, null);
		else
			set_Value (COLUMNNAME_HSE_PermitPersonnel_ID, Integer.valueOf(HSE_PermitPersonnel_ID));
	}

	/** Get Old Personnel.
		@return Old Personnel	  */
	public int getHSE_PermitPersonnel_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_PermitPersonnel_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_PersonnelDetail getHSE_PersonnelDetail() throws RuntimeException
	{
		return (I_HSE_PersonnelDetail)MTable.get(getCtx(), I_HSE_PersonnelDetail.Table_ID)
			.getPO(getHSE_PersonnelDetail_ID(), get_TrxName());
	}

	/** Set Registered Certificate.
		@param HSE_PersonnelDetail_ID Registered Certificate
	*/
	public void setHSE_PersonnelDetail_ID (int HSE_PersonnelDetail_ID)
	{
		if (HSE_PersonnelDetail_ID < 1)
			set_Value (COLUMNNAME_HSE_PersonnelDetail_ID, null);
		else
			set_Value (COLUMNNAME_HSE_PersonnelDetail_ID, Integer.valueOf(HSE_PersonnelDetail_ID));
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
			set_Value (COLUMNNAME_HSE_PersonnelTemplate_ID, null);
		else
			set_Value (COLUMNNAME_HSE_PersonnelTemplate_ID, Integer.valueOf(HSE_PersonnelTemplate_ID));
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