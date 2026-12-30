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

/** Generated Model for HSE_CAPAAction
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_CAPAAction")
public class X_HSE_CAPAAction extends PO implements I_HSE_CAPAAction, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_CAPAAction (Properties ctx, int HSE_CAPAAction_ID, String trxName)
    {
      super (ctx, HSE_CAPAAction_ID, trxName);
      /** if (HSE_CAPAAction_ID == 0)
        {
			setHSE_CAPAAction_ID (0);
			setHSE_CAPA_ID (0);
			setIsDone (false);
// N
			setName (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_CAPAAction WHERE HSE_CAPA_ID=@HSE_CAPA_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_CAPAAction (Properties ctx, int HSE_CAPAAction_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_CAPAAction_ID, trxName, virtualColumns);
      /** if (HSE_CAPAAction_ID == 0)
        {
			setHSE_CAPAAction_ID (0);
			setHSE_CAPA_ID (0);
			setIsDone (false);
// N
			setName (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_CAPAAction WHERE HSE_CAPA_ID=@HSE_CAPA_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_CAPAAction (Properties ctx, String HSE_CAPAAction_UU, String trxName)
    {
      super (ctx, HSE_CAPAAction_UU, trxName);
      /** if (HSE_CAPAAction_UU == null)
        {
			setHSE_CAPAAction_ID (0);
			setHSE_CAPA_ID (0);
			setIsDone (false);
// N
			setName (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_CAPAAction WHERE HSE_CAPA_ID=@HSE_CAPA_ID@
        } */
    }

    /** Standard Constructor */
    public X_HSE_CAPAAction (Properties ctx, String HSE_CAPAAction_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_CAPAAction_UU, trxName, virtualColumns);
      /** if (HSE_CAPAAction_UU == null)
        {
			setHSE_CAPAAction_ID (0);
			setHSE_CAPA_ID (0);
			setIsDone (false);
// N
			setName (null);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_CAPAAction WHERE HSE_CAPA_ID=@HSE_CAPA_ID@
        } */
    }

    /** Load Constructor */
    public X_HSE_CAPAAction (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_CAPAAction[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
      return sb.toString();
    }

	/** Set Due Date.
		@param DueDate Date when the payment is due
	*/
	public void setDueDate (Timestamp DueDate)
	{
		set_Value (COLUMNNAME_DueDate, DueDate);
	}

	/** Get Due Date.
		@return Date when the payment is due
	  */
	public Timestamp getDueDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_DueDate);
	}

	/** Set CAPA Action.
		@param HSE_CAPAAction_ID CAPA Action
	*/
	public void setHSE_CAPAAction_ID (int HSE_CAPAAction_ID)
	{
		if (HSE_CAPAAction_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_CAPAAction_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_CAPAAction_ID, Integer.valueOf(HSE_CAPAAction_ID));
	}

	/** Get CAPA Action.
		@return CAPA Action	  */
	public int getHSE_CAPAAction_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_CAPAAction_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_CAPAAction_UU.
		@param HSE_CAPAAction_UU HSE_CAPAAction_UU
	*/
	public void setHSE_CAPAAction_UU (String HSE_CAPAAction_UU)
	{
		set_Value (COLUMNNAME_HSE_CAPAAction_UU, HSE_CAPAAction_UU);
	}

	/** Get HSE_CAPAAction_UU.
		@return HSE_CAPAAction_UU	  */
	public String getHSE_CAPAAction_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_CAPAAction_UU);
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_CAPA getHSE_CAPA() throws RuntimeException
	{
		return (I_HSE_CAPA)MTable.get(getCtx(), I_HSE_CAPA.Table_ID)
			.getPO(getHSE_CAPA_ID(), get_TrxName());
	}

	/** Set CAPA.
		@param HSE_CAPA_ID CAPA
	*/
	public void setHSE_CAPA_ID (int HSE_CAPA_ID)
	{
		if (HSE_CAPA_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_CAPA_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_CAPA_ID, Integer.valueOf(HSE_CAPA_ID));
	}

	/** Get CAPA.
		@return CAPA	  */
	public int getHSE_CAPA_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_CAPA_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Done.
		@param IsDone Done
	*/
	public void setIsDone (boolean IsDone)
	{
		set_Value (COLUMNNAME_IsDone, Boolean.valueOf(IsDone));
	}

	/** Get Done.
		@return Done	  */
	public boolean isDone()
	{
		Object oo = get_Value(COLUMNNAME_IsDone);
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