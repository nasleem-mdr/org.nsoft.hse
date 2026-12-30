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

/** Generated Model for HSE_WeatherSnapshot
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_WeatherSnapshot")
public class X_HSE_WeatherSnapshot extends PO implements I_HSE_WeatherSnapshot, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_WeatherSnapshot (Properties ctx, int HSE_WeatherSnapshot_ID, String trxName)
    {
      super (ctx, HSE_WeatherSnapshot_ID, trxName);
      /** if (HSE_WeatherSnapshot_ID == 0)
        {
			setHSE_WeatherSnapshot_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_WeatherSnapshot (Properties ctx, int HSE_WeatherSnapshot_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_WeatherSnapshot_ID, trxName, virtualColumns);
      /** if (HSE_WeatherSnapshot_ID == 0)
        {
			setHSE_WeatherSnapshot_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_WeatherSnapshot (Properties ctx, String HSE_WeatherSnapshot_UU, String trxName)
    {
      super (ctx, HSE_WeatherSnapshot_UU, trxName);
      /** if (HSE_WeatherSnapshot_UU == null)
        {
			setHSE_WeatherSnapshot_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_WeatherSnapshot (Properties ctx, String HSE_WeatherSnapshot_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_WeatherSnapshot_UU, trxName, virtualColumns);
      /** if (HSE_WeatherSnapshot_UU == null)
        {
			setHSE_WeatherSnapshot_ID (0);
        } */
    }

    /** Load Constructor */
    public X_HSE_WeatherSnapshot (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_WeatherSnapshot[")
        .append(get_ID()).append("]");
      return sb.toString();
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
			set_Value (COLUMNNAME_HSE_Incident_ID, null);
		else
			set_Value (COLUMNNAME_HSE_Incident_ID, Integer.valueOf(HSE_Incident_ID));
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
			set_Value (COLUMNNAME_HSE_Permit_ID, null);
		else
			set_Value (COLUMNNAME_HSE_Permit_ID, Integer.valueOf(HSE_Permit_ID));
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

	/** Set HSE Weather Snapshot.
		@param HSE_WeatherSnapshot_ID HSE Weather Snapshot
	*/
	public void setHSE_WeatherSnapshot_ID (int HSE_WeatherSnapshot_ID)
	{
		if (HSE_WeatherSnapshot_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_WeatherSnapshot_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_WeatherSnapshot_ID, Integer.valueOf(HSE_WeatherSnapshot_ID));
	}

	/** Get HSE Weather Snapshot.
		@return HSE Weather Snapshot	  */
	public int getHSE_WeatherSnapshot_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_WeatherSnapshot_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_WeatherSnapshot_UU.
		@param HSE_WeatherSnapshot_UU HSE_WeatherSnapshot_UU
	*/
	public void setHSE_WeatherSnapshot_UU (String HSE_WeatherSnapshot_UU)
	{
		set_Value (COLUMNNAME_HSE_WeatherSnapshot_UU, HSE_WeatherSnapshot_UU);
	}

	/** Get HSE_WeatherSnapshot_UU.
		@return HSE_WeatherSnapshot_UU	  */
	public String getHSE_WeatherSnapshot_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_WeatherSnapshot_UU);
	}

	/** Set Location Name.
		@param LocationName Location Name
	*/
	public void setLocationName (String LocationName)
	{
		set_Value (COLUMNNAME_LocationName, LocationName);
	}

	/** Get Location Name.
		@return Location Name	  */
	public String getLocationName()
	{
		return (String)get_Value(COLUMNNAME_LocationName);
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

	/** Active = AC */
	public static final String SNAPSHOTSTATUS_Active = "AC";
	/** Action Open = AO */
	public static final String SNAPSHOTSTATUS_ActionOpen = "AO";
	/** Approved = AP */
	public static final String SNAPSHOTSTATUS_Approved = "AP";
	/** Assigned / Assessment = AS */
	public static final String SNAPSHOTSTATUS_AssignedAssessment = "AS";
	/** Closed = CL */
	public static final String SNAPSHOTSTATUS_Closed = "CL";
	/** Closure Review = CR */
	public static final String SNAPSHOTSTATUS_ClosureReview = "CR";
	/** Draft = DR */
	public static final String SNAPSHOTSTATUS_Draft = "DR";
	/** Expired = EX */
	public static final String SNAPSHOTSTATUS_Expired = "EX";
	/** Investigation = IN */
	public static final String SNAPSHOTSTATUS_Investigation = "IN";
	/** In Progress = IP */
	public static final String SNAPSHOTSTATUS_InProgress = "IP";
	/** In Review = IR */
	public static final String SNAPSHOTSTATUS_InReview = "IR";
	/** Awaiting HSE Manager = MG */
	public static final String SNAPSHOTSTATUS_AwaitingHSEManager = "MG";
	/** Obsolete = OB */
	public static final String SNAPSHOTSTATUS_Obsolete = "OB";
	/** Open = OP */
	public static final String SNAPSHOTSTATUS_Open = "OP";
	/** Awaiting Approval = PA */
	public static final String SNAPSHOTSTATUS_AwaitingApproval = "PA";
	/** Pending Verification = PV */
	public static final String SNAPSHOTSTATUS_PendingVerification = "PV";
	/** Reopened = RO */
	public static final String SNAPSHOTSTATUS_Reopened = "RO";
	/** Reported = RP */
	public static final String SNAPSHOTSTATUS_Reported = "RP";
	/** Reviewed = RV */
	public static final String SNAPSHOTSTATUS_Reviewed = "RV";
	/** Submitted = SB */
	public static final String SNAPSHOTSTATUS_Submitted = "SB";
	/** Suspended = SP */
	public static final String SNAPSHOTSTATUS_Suspended = "SP";
	/** Verification = VF */
	public static final String SNAPSHOTSTATUS_Verification = "VF";
	/** Void = VO */
	public static final String SNAPSHOTSTATUS_Void = "VO";
	/** Set Status at Snapshot.
		@param SnapshotStatus Status at Snapshot
	*/
	public void setSnapshotStatus (String SnapshotStatus)
	{

		set_Value (COLUMNNAME_SnapshotStatus, SnapshotStatus);
	}

	/** Get Status at Snapshot.
		@return Status at Snapshot	  */
	public String getSnapshotStatus()
	{
		return (String)get_Value(COLUMNNAME_SnapshotStatus);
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