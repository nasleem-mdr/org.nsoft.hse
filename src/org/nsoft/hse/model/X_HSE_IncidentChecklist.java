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

/** Generated Model for HSE_IncidentChecklist
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_IncidentChecklist")
public class X_HSE_IncidentChecklist extends PO implements I_HSE_IncidentChecklist, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261228L;

    /** Standard Constructor */
    public X_HSE_IncidentChecklist (Properties ctx, int HSE_IncidentChecklist_ID, String trxName)
    {
      super (ctx, HSE_IncidentChecklist_ID, trxName);
      /** if (HSE_IncidentChecklist_ID == 0)
        {
			setHSE_IncidentChecklist_ID (0);
			setHSE_Incident_ID (0);
			setIsChecked (false);
// N
			setIsMandatory (false);
// N
			setName (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_IncidentChecklist (Properties ctx, int HSE_IncidentChecklist_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_IncidentChecklist_ID, trxName, virtualColumns);
      /** if (HSE_IncidentChecklist_ID == 0)
        {
			setHSE_IncidentChecklist_ID (0);
			setHSE_Incident_ID (0);
			setIsChecked (false);
// N
			setIsMandatory (false);
// N
			setName (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_IncidentChecklist (Properties ctx, String HSE_IncidentChecklist_UU, String trxName)
    {
      super (ctx, HSE_IncidentChecklist_UU, trxName);
      /** if (HSE_IncidentChecklist_UU == null)
        {
			setHSE_IncidentChecklist_ID (0);
			setHSE_Incident_ID (0);
			setIsChecked (false);
// N
			setIsMandatory (false);
// N
			setName (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_IncidentChecklist (Properties ctx, String HSE_IncidentChecklist_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_IncidentChecklist_UU, trxName, virtualColumns);
      /** if (HSE_IncidentChecklist_UU == null)
        {
			setHSE_IncidentChecklist_ID (0);
			setHSE_Incident_ID (0);
			setIsChecked (false);
// N
			setIsMandatory (false);
// N
			setName (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_IncidentChecklist (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_IncidentChecklist[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
      return sb.toString();
    }

	/** Set Incident Checklist PTW.
		@param HSE_IncidentChecklist_ID Incident Checklist PTW
	*/
	public void setHSE_IncidentChecklist_ID (int HSE_IncidentChecklist_ID)
	{
		if (HSE_IncidentChecklist_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentChecklist_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentChecklist_ID, Integer.valueOf(HSE_IncidentChecklist_ID));
	}

	/** Get Incident Checklist PTW.
		@return Incident Checklist PTW	  */
	public int getHSE_IncidentChecklist_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_IncidentChecklist_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_IncidentChecklist_UU.
		@param HSE_IncidentChecklist_UU HSE_IncidentChecklist_UU
	*/
	public void setHSE_IncidentChecklist_UU (String HSE_IncidentChecklist_UU)
	{
		set_Value (COLUMNNAME_HSE_IncidentChecklist_UU, HSE_IncidentChecklist_UU);
	}

	/** Get HSE_IncidentChecklist_UU.
		@return HSE_IncidentChecklist_UU	  */
	public String getHSE_IncidentChecklist_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_IncidentChecklist_UU);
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