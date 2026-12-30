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
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.*;
import org.compiere.util.Env;

/** Generated Model for HSE_ManHours
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_ManHours")
public class X_HSE_ManHours extends PO implements I_HSE_ManHours, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_ManHours (Properties ctx, int HSE_ManHours_ID, String trxName)
    {
      super (ctx, HSE_ManHours_ID, trxName);
      /** if (HSE_ManHours_ID == 0)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
			setHSE_ManHours_ID (0);
			setIsReviewed (false);
// N
			setManHours (Env.ZERO);
        } */
    }

    /** Standard Constructor */
    public X_HSE_ManHours (Properties ctx, int HSE_ManHours_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_ManHours_ID, trxName, virtualColumns);
      /** if (HSE_ManHours_ID == 0)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
			setHSE_ManHours_ID (0);
			setIsReviewed (false);
// N
			setManHours (Env.ZERO);
        } */
    }

    /** Standard Constructor */
    public X_HSE_ManHours (Properties ctx, String HSE_ManHours_UU, String trxName)
    {
      super (ctx, HSE_ManHours_UU, trxName);
      /** if (HSE_ManHours_UU == null)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
			setHSE_ManHours_ID (0);
			setIsReviewed (false);
// N
			setManHours (Env.ZERO);
        } */
    }

    /** Standard Constructor */
    public X_HSE_ManHours (Properties ctx, String HSE_ManHours_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_ManHours_UU, trxName, virtualColumns);
      /** if (HSE_ManHours_UU == null)
        {
			setDateDoc (new Timestamp( System.currentTimeMillis() ));
			setHSE_ManHours_ID (0);
			setIsReviewed (false);
// N
			setManHours (Env.ZERO);
        } */
    }

    /** Load Constructor */
    public X_HSE_ManHours (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_ManHours[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Absent Hours.
		@param AbsentHours Absent Hours
	*/
	public void setAbsentHours (BigDecimal AbsentHours)
	{
		set_Value (COLUMNNAME_AbsentHours, AbsentHours);
	}

	/** Get Absent Hours.
		@return Absent Hours	  */
	public BigDecimal getAbsentHours()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_AbsentHours);
		if (bd == null)
			 return Env.ZERO;
		return bd;
	}

	/** Set Document Date.
		@param DateDoc Date of the Document
	*/
	public void setDateDoc (Timestamp DateDoc)
	{
		set_Value (COLUMNNAME_DateDoc, DateDoc);
	}

	/** Get Document Date.
		@return Date of the Document
	  */
	public Timestamp getDateDoc()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateDoc);
	}

	/** Set Date Reviewed.
		@param DateReviewed Date Reviewed
	*/
	public void setDateReviewed (Timestamp DateReviewed)
	{
		set_Value (COLUMNNAME_DateReviewed, DateReviewed);
	}

	/** Get Date Reviewed.
		@return Date Reviewed	  */
	public Timestamp getDateReviewed()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateReviewed);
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

	/** Set HSE Man Hours.
		@param HSE_ManHours_ID HSE Man Hours
	*/
	public void setHSE_ManHours_ID (int HSE_ManHours_ID)
	{
		if (HSE_ManHours_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_ManHours_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_ManHours_ID, Integer.valueOf(HSE_ManHours_ID));
	}

	/** Get HSE Man Hours.
		@return HSE Man Hours	  */
	public int getHSE_ManHours_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_ManHours_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_ManHours_UU.
		@param HSE_ManHours_UU HSE_ManHours_UU
	*/
	public void setHSE_ManHours_UU (String HSE_ManHours_UU)
	{
		set_Value (COLUMNNAME_HSE_ManHours_UU, HSE_ManHours_UU);
	}

	/** Get HSE_ManHours_UU.
		@return HSE_ManHours_UU	  */
	public String getHSE_ManHours_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_ManHours_UU);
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

	/** Set Reviewed.
		@param IsReviewed Reviewed
	*/
	public void setIsReviewed (boolean IsReviewed)
	{
		set_Value (COLUMNNAME_IsReviewed, Boolean.valueOf(IsReviewed));
	}

	/** Get Reviewed.
		@return Reviewed	  */
	public boolean isReviewed()
	{
		Object oo = get_Value(COLUMNNAME_IsReviewed);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Automatic = AU */
	public static final String MANHOURSOURCE_Automatic = "AU";
	/** Manual = MN */
	public static final String MANHOURSOURCE_Manual = "MN";
	/** Set Source.
		@param ManHourSource Source
	*/
	public void setManHourSource (String ManHourSource)
	{

		set_Value (COLUMNNAME_ManHourSource, ManHourSource);
	}

	/** Get Source.
		@return Source	  */
	public String getManHourSource()
	{
		return (String)get_Value(COLUMNNAME_ManHourSource);
	}

	/** Set Man Hours.
		@param ManHours Man Hours
	*/
	public void setManHours (BigDecimal ManHours)
	{
		set_Value (COLUMNNAME_ManHours, ManHours);
	}

	/** Get Man Hours.
		@return Man Hours	  */
	public BigDecimal getManHours()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_ManHours);
		if (bd == null)
			 return Env.ZERO;
		return bd;
	}

	/** Set Overtime Hours.
		@param OvertimeHours Overtime Hours
	*/
	public void setOvertimeHours (BigDecimal OvertimeHours)
	{
		set_Value (COLUMNNAME_OvertimeHours, OvertimeHours);
	}

	/** Get Overtime Hours.
		@return Overtime Hours	  */
	public BigDecimal getOvertimeHours()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_OvertimeHours);
		if (bd == null)
			 return Env.ZERO;
		return bd;
	}

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getReviewedBy() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getReviewedBy_ID(), get_TrxName());
	}

	/** Set Reviewed By.
		@param ReviewedBy_ID Reviewed By
	*/
	public void setReviewedBy_ID (int ReviewedBy_ID)
	{
		if (ReviewedBy_ID < 1)
			set_Value (COLUMNNAME_ReviewedBy_ID, null);
		else
			set_Value (COLUMNNAME_ReviewedBy_ID, Integer.valueOf(ReviewedBy_ID));
	}

	/** Get Reviewed By.
		@return Reviewed By	  */
	public int getReviewedBy_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ReviewedBy_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}
}