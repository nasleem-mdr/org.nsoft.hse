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

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.*;
import org.compiere.util.Env;

/** Generated Model for HSE_ManHoursStandard
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_ManHoursStandard")
public class X_HSE_ManHoursStandard extends PO implements I_HSE_ManHoursStandard, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261228L;

    /** Standard Constructor */
    public X_HSE_ManHoursStandard (Properties ctx, int HSE_ManHoursStandard_ID, String trxName)
    {
      super (ctx, HSE_ManHoursStandard_ID, trxName);
      /** if (HSE_ManHoursStandard_ID == 0)
        {
			setHSE_ManHoursStandard_ID (0);
			setHeadcount (0);
			setHoursPerPerson (Env.ZERO);
// 8
        } */
    }

    /** Standard Constructor */
    public X_HSE_ManHoursStandard (Properties ctx, int HSE_ManHoursStandard_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_ManHoursStandard_ID, trxName, virtualColumns);
      /** if (HSE_ManHoursStandard_ID == 0)
        {
			setHSE_ManHoursStandard_ID (0);
			setHeadcount (0);
			setHoursPerPerson (Env.ZERO);
// 8
        } */
    }

    /** Standard Constructor */
    public X_HSE_ManHoursStandard (Properties ctx, String HSE_ManHoursStandard_UU, String trxName)
    {
      super (ctx, HSE_ManHoursStandard_UU, trxName);
      /** if (HSE_ManHoursStandard_UU == null)
        {
			setHSE_ManHoursStandard_ID (0);
			setHeadcount (0);
			setHoursPerPerson (Env.ZERO);
// 8
        } */
    }

    /** Standard Constructor */
    public X_HSE_ManHoursStandard (Properties ctx, String HSE_ManHoursStandard_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_ManHoursStandard_UU, trxName, virtualColumns);
      /** if (HSE_ManHoursStandard_UU == null)
        {
			setHSE_ManHoursStandard_ID (0);
			setHeadcount (0);
			setHoursPerPerson (Env.ZERO);
// 8
        } */
    }

    /** Load Constructor */
    public X_HSE_ManHoursStandard (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_ManHoursStandard[")
        .append(get_ID()).append("]");
      return sb.toString();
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

	/** Set HSE Man Hours Standard.
		@param HSE_ManHoursStandard_ID HSE Man Hours Standard
	*/
	public void setHSE_ManHoursStandard_ID (int HSE_ManHoursStandard_ID)
	{
		if (HSE_ManHoursStandard_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_ManHoursStandard_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_ManHoursStandard_ID, Integer.valueOf(HSE_ManHoursStandard_ID));
	}

	/** Get HSE Man Hours Standard.
		@return HSE Man Hours Standard	  */
	public int getHSE_ManHoursStandard_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_ManHoursStandard_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_ManHoursStandard_UU.
		@param HSE_ManHoursStandard_UU HSE_ManHoursStandard_UU
	*/
	public void setHSE_ManHoursStandard_UU (String HSE_ManHoursStandard_UU)
	{
		set_Value (COLUMNNAME_HSE_ManHoursStandard_UU, HSE_ManHoursStandard_UU);
	}

	/** Get HSE_ManHoursStandard_UU.
		@return HSE_ManHoursStandard_UU	  */
	public String getHSE_ManHoursStandard_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_ManHoursStandard_UU);
	}

	/** Set Headcount.
		@param Headcount Headcount
	*/
	public void setHeadcount (int Headcount)
	{
		set_Value (COLUMNNAME_Headcount, Integer.valueOf(Headcount));
	}

	/** Get Headcount.
		@return Headcount	  */
	public int getHeadcount()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_Headcount);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Hours per Person.
		@param HoursPerPerson Hours per Person
	*/
	public void setHoursPerPerson (BigDecimal HoursPerPerson)
	{
		set_Value (COLUMNNAME_HoursPerPerson, HoursPerPerson);
	}

	/** Get Hours per Person.
		@return Hours per Person	  */
	public BigDecimal getHoursPerPerson()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_HoursPerPerson);
		if (bd == null)
			 return Env.ZERO;
		return bd;
	}
}