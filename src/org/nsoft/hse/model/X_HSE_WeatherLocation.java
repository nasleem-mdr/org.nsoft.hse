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

/** Generated Model for HSE_WeatherLocation
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_WeatherLocation")
public class X_HSE_WeatherLocation extends PO implements I_HSE_WeatherLocation, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_WeatherLocation (Properties ctx, int HSE_WeatherLocation_ID, String trxName)
    {
      super (ctx, HSE_WeatherLocation_ID, trxName);
      /** if (HSE_WeatherLocation_ID == 0)
        {
			setAreaCode (null);
			setHSE_WeatherLocation_ID (0);
			setName (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_WeatherLocation (Properties ctx, int HSE_WeatherLocation_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_WeatherLocation_ID, trxName, virtualColumns);
      /** if (HSE_WeatherLocation_ID == 0)
        {
			setAreaCode (null);
			setHSE_WeatherLocation_ID (0);
			setName (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_WeatherLocation (Properties ctx, String HSE_WeatherLocation_UU, String trxName)
    {
      super (ctx, HSE_WeatherLocation_UU, trxName);
      /** if (HSE_WeatherLocation_UU == null)
        {
			setAreaCode (null);
			setHSE_WeatherLocation_ID (0);
			setName (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_WeatherLocation (Properties ctx, String HSE_WeatherLocation_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_WeatherLocation_UU, trxName, virtualColumns);
      /** if (HSE_WeatherLocation_UU == null)
        {
			setAreaCode (null);
			setHSE_WeatherLocation_ID (0);
			setName (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_WeatherLocation (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_WeatherLocation[")
        .append(get_ID()).append(",Name=").append(getName()).append("]");
      return sb.toString();
    }

	/** Set Area Code.
		@param AreaCode Phone Area Code
	*/
	public void setAreaCode (String AreaCode)
	{
		set_Value (COLUMNNAME_AreaCode, AreaCode);
	}

	/** Get Area Code.
		@return Phone Area Code
	  */
	public String getAreaCode()
	{
		return (String)get_Value(COLUMNNAME_AreaCode);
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

	/** Set Forecast Fetched At.
		@param FetchedAt Forecast Fetched At
	*/
	public void setFetchedAt (Timestamp FetchedAt)
	{
		set_Value (COLUMNNAME_FetchedAt, FetchedAt);
	}

	/** Get Forecast Fetched At.
		@return Forecast Fetched At	  */
	public Timestamp getFetchedAt()
	{
		return (Timestamp)get_Value(COLUMNNAME_FetchedAt);
	}

	/** Set Forecast.
		@param Forecast Indicated the % of participation this component into a of the BOM Planning
	*/
	public void setForecast (String Forecast)
	{
		set_Value (COLUMNNAME_Forecast, Forecast);
	}

	/** Get Forecast.
		@return Indicated the % of participation this component into a of the BOM Planning
	  */
	public String getForecast()
	{
		return (String)get_Value(COLUMNNAME_Forecast);
	}

	/** Set Forecast Time.
		@param ForecastTime Forecast Time
	*/
	public void setForecastTime (Timestamp ForecastTime)
	{
		set_Value (COLUMNNAME_ForecastTime, ForecastTime);
	}

	/** Get Forecast Time.
		@return Forecast Time	  */
	public Timestamp getForecastTime()
	{
		return (Timestamp)get_Value(COLUMNNAME_ForecastTime);
	}

	/** Set Weather Location.
		@param HSE_WeatherLocation_ID Weather Location
	*/
	public void setHSE_WeatherLocation_ID (int HSE_WeatherLocation_ID)
	{
		if (HSE_WeatherLocation_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_WeatherLocation_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_WeatherLocation_ID, Integer.valueOf(HSE_WeatherLocation_ID));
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

	/** Set HSE_WeatherLocation_UU.
		@param HSE_WeatherLocation_UU HSE_WeatherLocation_UU
	*/
	public void setHSE_WeatherLocation_UU (String HSE_WeatherLocation_UU)
	{
		set_Value (COLUMNNAME_HSE_WeatherLocation_UU, HSE_WeatherLocation_UU);
	}

	/** Get HSE_WeatherLocation_UU.
		@return HSE_WeatherLocation_UU	  */
	public String getHSE_WeatherLocation_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_WeatherLocation_UU);
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_WorkReference getHSE_WorkReference() throws RuntimeException
	{
		return (I_HSE_WorkReference)MTable.get(getCtx(), I_HSE_WorkReference.Table_ID)
			.getPO(getHSE_WorkReference_ID(), get_TrxName());
	}

	/** Set Work Reference.
		@param HSE_WorkReference_ID Work Reference
	*/
	public void setHSE_WorkReference_ID (int HSE_WorkReference_ID)
	{
		if (HSE_WorkReference_ID < 1)
			set_Value (COLUMNNAME_HSE_WorkReference_ID, null);
		else
			set_Value (COLUMNNAME_HSE_WorkReference_ID, Integer.valueOf(HSE_WorkReference_ID));
	}

	/** Get Work Reference.
		@return Work Reference	  */
	public int getHSE_WorkReference_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_WorkReference_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Latitude.
		@param Latitude Latitude
	*/
	public void setLatitude (BigDecimal Latitude)
	{
		set_Value (COLUMNNAME_Latitude, Latitude);
	}

	/** Get Latitude.
		@return Latitude	  */
	public BigDecimal getLatitude()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_Latitude);
		if (bd == null)
			 return Env.ZERO;
		return bd;
	}

	/** Set Longitude.
		@param Longitude Longitude
	*/
	public void setLongitude (BigDecimal Longitude)
	{
		set_Value (COLUMNNAME_Longitude, Longitude);
	}

	/** Get Longitude.
		@return Longitude	  */
	public BigDecimal getLongitude()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_Longitude);
		if (bd == null)
			 return Env.ZERO;
		return bd;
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

	/** Set Warning Checked At.
		@param WarningCheckedAt Warning Checked At
	*/
	public void setWarningCheckedAt (Timestamp WarningCheckedAt)
	{
		set_Value (COLUMNNAME_WarningCheckedAt, WarningCheckedAt);
	}

	/** Get Warning Checked At.
		@return Warning Checked At	  */
	public Timestamp getWarningCheckedAt()
	{
		return (Timestamp)get_Value(COLUMNNAME_WarningCheckedAt);
	}

	/** Set Warning Expires.
		@param WarningExpires Warning Expires
	*/
	public void setWarningExpires (Timestamp WarningExpires)
	{
		set_Value (COLUMNNAME_WarningExpires, WarningExpires);
	}

	/** Get Warning Expires.
		@return Warning Expires	  */
	public Timestamp getWarningExpires()
	{
		return (Timestamp)get_Value(COLUMNNAME_WarningExpires);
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