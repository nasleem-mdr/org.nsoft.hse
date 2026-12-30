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

/** Generated Model for HSE_PermitLine
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_PermitLine")
public class X_HSE_PermitLine extends PO implements I_HSE_PermitLine, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_PermitLine (Properties ctx, int HSE_PermitLine_ID, String trxName)
    {
      super (ctx, HSE_PermitLine_ID, trxName);
      /** if (HSE_PermitLine_ID == 0)
        {
			setHSE_PermitLine_ID (0);
			setHSE_Permit_ID (0);
			setIsChecked (false);
// N
			setIsMandatory (false);
// N
			setName (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_PermitLine WHERE HSE_Permit_ID=@HSE_Permit_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_PermitLine (Properties ctx, int HSE_PermitLine_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_PermitLine_ID, trxName, virtualColumns);
      /** if (HSE_PermitLine_ID == 0)
        {
			setHSE_PermitLine_ID (0);
			setHSE_Permit_ID (0);
			setIsChecked (false);
// N
			setIsMandatory (false);
// N
			setName (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_PermitLine WHERE HSE_Permit_ID=@HSE_Permit_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_PermitLine (Properties ctx, String HSE_PermitLine_UU, String trxName)
    {
      super (ctx, HSE_PermitLine_UU, trxName);
      /** if (HSE_PermitLine_UU == null)
        {
			setHSE_PermitLine_ID (0);
			setHSE_Permit_ID (0);
			setIsChecked (false);
// N
			setIsMandatory (false);
// N
			setName (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_PermitLine WHERE HSE_Permit_ID=@HSE_Permit_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_PermitLine (Properties ctx, String HSE_PermitLine_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_PermitLine_UU, trxName, virtualColumns);
      /** if (HSE_PermitLine_UU == null)
        {
			setHSE_PermitLine_ID (0);
			setHSE_Permit_ID (0);
			setIsChecked (false);
// N
			setIsMandatory (false);
// N
			setName (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_PermitLine WHERE HSE_Permit_ID=@HSE_Permit_ID@
        } */
    }

    /** Load Constructor */
    public X_HSE_PermitLine (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_PermitLine[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
      return sb.toString();
    }

	/** JSA = JS */
	public static final String CHECKLISTSOURCE_JSA = "JS";
	/** Manual = MN */
	public static final String CHECKLISTSOURCE_Manual = "MN";
	/** Template = TP */
	public static final String CHECKLISTSOURCE_Template = "TP";
	/** Set Source.
		@param ChecklistSource Source
	*/
	public void setChecklistSource (String ChecklistSource)
	{

		set_Value (COLUMNNAME_ChecklistSource, ChecklistSource);
	}

	/** Get Source.
		@return Source	  */
	public String getChecklistSource()
	{
		return (String)get_Value(COLUMNNAME_ChecklistSource);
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

	/** Set Permit Checklist.
		@param HSE_PermitLine_ID Permit Checklist
	*/
	public void setHSE_PermitLine_ID (int HSE_PermitLine_ID)
	{
		if (HSE_PermitLine_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PermitLine_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PermitLine_ID, Integer.valueOf(HSE_PermitLine_ID));
	}

	/** Get Permit Checklist.
		@return Permit Checklist	  */
	public int getHSE_PermitLine_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_PermitLine_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_PermitLine_UU.
		@param HSE_PermitLine_UU HSE_PermitLine_UU
	*/
	public void setHSE_PermitLine_UU (String HSE_PermitLine_UU)
	{
		set_Value (COLUMNNAME_HSE_PermitLine_UU, HSE_PermitLine_UU);
	}

	/** Get HSE_PermitLine_UU.
		@return HSE_PermitLine_UU	  */
	public String getHSE_PermitLine_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_PermitLine_UU);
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

	/** Set Checked.
		@param IsChecked Checked
	*/
	public void setIsChecked (boolean IsChecked)
	{
		set_Value (COLUMNNAME_IsChecked, Boolean.valueOf(IsChecked));
	}

	/** Get Checked.
		@return Checked	  */
	public boolean isChecked()
	{
		Object oo = get_Value(COLUMNNAME_IsChecked);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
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