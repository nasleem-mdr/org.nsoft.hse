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

/** Generated Model for HSE_WeatherLocationDetail
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_WeatherLocationDetail")
public class X_HSE_WeatherLocationDetail extends PO implements I_HSE_WeatherLocationDetail, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_WeatherLocationDetail (Properties ctx, int HSE_WeatherLocationDetail_ID, String trxName)
    {
      super (ctx, HSE_WeatherLocationDetail_ID, trxName);
      /** if (HSE_WeatherLocationDetail_ID == 0)
        {
			setHSE_WeatherLocationDetail_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_WeatherLocationDetail (Properties ctx, int HSE_WeatherLocationDetail_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_WeatherLocationDetail_ID, trxName, virtualColumns);
      /** if (HSE_WeatherLocationDetail_ID == 0)
        {
			setHSE_WeatherLocationDetail_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_WeatherLocationDetail (Properties ctx, String HSE_WeatherLocationDetail_UU, String trxName)
    {
      super (ctx, HSE_WeatherLocationDetail_UU, trxName);
      /** if (HSE_WeatherLocationDetail_UU == null)
        {
			setHSE_WeatherLocationDetail_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_WeatherLocationDetail (Properties ctx, String HSE_WeatherLocationDetail_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_WeatherLocationDetail_UU, trxName, virtualColumns);
      /** if (HSE_WeatherLocationDetail_UU == null)
        {
			setHSE_WeatherLocationDetail_ID (0);
        } */
    }

    /** Load Constructor */
    public X_HSE_WeatherLocationDetail (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_WeatherLocationDetail[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Checked At.
		@param CheckedAt Checked At
	*/
	public void setCheckedAt (Timestamp CheckedAt)
	{
		set_Value (COLUMNNAME_CheckedAt, CheckedAt);
	}

	/** Get Checked At.
		@return Checked At	  */
	public Timestamp getCheckedAt()
	{
		return (Timestamp)get_Value(COLUMNNAME_CheckedAt);
	}

	/** Set Fetch Error.
		@param FetchError Fetch Error
	*/
	public void setFetchError (String FetchError)
	{
		set_Value (COLUMNNAME_FetchError, FetchError);
	}

	/** Get Fetch Error.
		@return Fetch Error	  */
	public String getFetchError()
	{
		return (String)get_Value(COLUMNNAME_FetchError);
	}

	/** Set HSE Weather History.
		@param HSE_WeatherLocationDetail_ID HSE Weather History
	*/
	public void setHSE_WeatherLocationDetail_ID (int HSE_WeatherLocationDetail_ID)
	{
		if (HSE_WeatherLocationDetail_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_WeatherLocationDetail_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_WeatherLocationDetail_ID, Integer.valueOf(HSE_WeatherLocationDetail_ID));
	}

	/** Get HSE Weather History.
		@return HSE Weather History	  */
	public int getHSE_WeatherLocationDetail_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_WeatherLocationDetail_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_WeatherLocationDetail_UU.
		@param HSE_WeatherLocationDetail_UU HSE_WeatherLocationDetail_UU
	*/
	public void setHSE_WeatherLocationDetail_UU (String HSE_WeatherLocationDetail_UU)
	{
		set_Value (COLUMNNAME_HSE_WeatherLocationDetail_UU, HSE_WeatherLocationDetail_UU);
	}

	/** Get HSE_WeatherLocationDetail_UU.
		@return HSE_WeatherLocationDetail_UU	  */
	public String getHSE_WeatherLocationDetail_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_WeatherLocationDetail_UU);
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_WeatherLocation getHSE_WeatherLocation() throws RuntimeException
	{
		return (I_HSE_WeatherLocation)MTable.get(getCtx(), I_HSE_WeatherLocation.Table_ID)
			.getPO(getHSE_WeatherLocation_ID(), get_TrxName());
	}

	/** Set Weather Location.
		@param HSE_WeatherLocation_ID Weather Location
	*/
	public void setHSE_WeatherLocation_ID (int HSE_WeatherLocation_ID)
	{
		if (HSE_WeatherLocation_ID < 1)
			set_Value (COLUMNNAME_HSE_WeatherLocation_ID, null);
		else
			set_Value (COLUMNNAME_HSE_WeatherLocation_ID, Integer.valueOf(HSE_WeatherLocation_ID));
	}

	/** Get Weather Location.
		@return Weather Location	  */
	public int getHSE_WeatherLocation_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_WeatherLocation_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Temperature.
		@param Temperature Temperature
	*/
	public void setTemperature (BigDecimal Temperature)
	{
		set_Value (COLUMNNAME_Temperature, Temperature);
	}

	/** Get Temperature.
		@return Temperature	  */
	public BigDecimal getTemperature()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_Temperature);
		if (bd == null)
			 return Env.ZERO;
		return bd;
	}

	/** Set Early Warning.
		@param WarningText Early Warning
	*/
	public void setWarningText (String WarningText)
	{
		set_Value (COLUMNNAME_WarningText, WarningText);
	}

	/** Get Early Warning.
		@return Early Warning	  */
	public String getWarningText()
	{
		return (String)get_Value(COLUMNNAME_WarningText);
	}

	/** Set Weather.
		@param WeatherDesc Weather
	*/
	public void setWeatherDesc (String WeatherDesc)
	{
		set_Value (COLUMNNAME_WeatherDesc, WeatherDesc);
	}

	/** Get Weather.
		@return Weather	  */
	public String getWeatherDesc()
	{
		return (String)get_Value(COLUMNNAME_WeatherDesc);
	}

	/** No Active Warning = NW */
	public static final String WEATHERSTATUS_NoActiveWarning = "NW";
	/** Unknown / Outdated = UK */
	public static final String WEATHERSTATUS_UnknownOutdated = "UK";
	/** Early Warning = WR */
	public static final String WEATHERSTATUS_EarlyWarning = "WR";
	/** Set Weather Status.
		@param WeatherStatus Weather Status
	*/
	public void setWeatherStatus (String WeatherStatus)
	{

		set_Value (COLUMNNAME_WeatherStatus, WeatherStatus);
	}

	/** Get Weather Status.
		@return Weather Status	  */
	public String getWeatherStatus()
	{
		return (String)get_Value(COLUMNNAME_WeatherStatus);
	}

	/** Set Wind Speed km/h.
		@param WindSpeed Wind Speed km/h
	*/
	public void setWindSpeed (BigDecimal WindSpeed)
	{
		set_Value (COLUMNNAME_WindSpeed, WindSpeed);
	}

	/** Get Wind Speed km/h.
		@return Wind Speed km/h	  */
	public BigDecimal getWindSpeed()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_WindSpeed);
		if (bd == null)
			 return Env.ZERO;
		return bd;
	}
}