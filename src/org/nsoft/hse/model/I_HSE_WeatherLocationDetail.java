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
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.*;
import org.compiere.util.KeyNamePair;

/** Generated Interface for HSE_WeatherLocationDetail
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_WeatherLocationDetail 
{

    /** TableName=HSE_WeatherLocationDetail */
    public static final String Table_Name = "HSE_WeatherLocationDetail";

    /** AD_Table_ID=1000049 */
    public static final int Table_ID = MTable.getTable_ID(Table_Name);

    KeyNamePair Model = new KeyNamePair(Table_ID, Table_Name);

    /** AccessLevel = 3 - Client - Org 
     */
    BigDecimal accessLevel = BigDecimal.valueOf(3);

    /** Load Meta Data */

    /** Column name AD_Client_ID */
    public static final String COLUMNNAME_AD_Client_ID = "AD_Client_ID";

	/** Get Tenant.
	  * Tenant for this installation.
	  */
	public int getAD_Client_ID();

    /** Column name AD_Org_ID */
    public static final String COLUMNNAME_AD_Org_ID = "AD_Org_ID";

	/** Set Organization.
	  * Organizational entity within tenant
	  */
	public void setAD_Org_ID (int AD_Org_ID);

	/** Get Organization.
	  * Organizational entity within tenant
	  */
	public int getAD_Org_ID();

    /** Column name CheckedAt */
    public static final String COLUMNNAME_CheckedAt = "CheckedAt";

	/** Set Checked At	  */
	public void setCheckedAt (Timestamp CheckedAt);

	/** Get Checked At	  */
	public Timestamp getCheckedAt();

    /** Column name Created */
    public static final String COLUMNNAME_Created = "Created";

	/** Get Created.
	  * Date this record was created
	  */
	public Timestamp getCreated();

    /** Column name CreatedBy */
    public static final String COLUMNNAME_CreatedBy = "CreatedBy";

	/** Get Created By.
	  * User who created this records
	  */
	public int getCreatedBy();

    /** Column name FetchError */
    public static final String COLUMNNAME_FetchError = "FetchError";

	/** Set Fetch Error	  */
	public void setFetchError (String FetchError);

	/** Get Fetch Error	  */
	public String getFetchError();

    /** Column name HSE_WeatherLocationDetail_ID */
    public static final String COLUMNNAME_HSE_WeatherLocationDetail_ID = "HSE_WeatherLocationDetail_ID";

	/** Set HSE Weather History	  */
	public void setHSE_WeatherLocationDetail_ID (int HSE_WeatherLocationDetail_ID);

	/** Get HSE Weather History	  */
	public int getHSE_WeatherLocationDetail_ID();

    /** Column name HSE_WeatherLocationDetail_UU */
    public static final String COLUMNNAME_HSE_WeatherLocationDetail_UU = "HSE_WeatherLocationDetail_UU";

	/** Set HSE_WeatherLocationDetail_UU	  */
	public void setHSE_WeatherLocationDetail_UU (String HSE_WeatherLocationDetail_UU);

	/** Get HSE_WeatherLocationDetail_UU	  */
	public String getHSE_WeatherLocationDetail_UU();

    /** Column name HSE_WeatherLocation_ID */
    public static final String COLUMNNAME_HSE_WeatherLocation_ID = "HSE_WeatherLocation_ID";

	/** Set Weather Location	  */
	public void setHSE_WeatherLocation_ID (int HSE_WeatherLocation_ID);

	/** Get Weather Location	  */
	public int getHSE_WeatherLocation_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_WeatherLocation getHSE_WeatherLocation() throws RuntimeException;

    /** Column name IsActive */
    public static final String COLUMNNAME_IsActive = "IsActive";

	/** Set Active.
	  * The record is active in the system
	  */
	public void setIsActive (boolean IsActive);

	/** Get Active.
	  * The record is active in the system
	  */
	public boolean isActive();

    /** Column name Temperature */
    public static final String COLUMNNAME_Temperature = "Temperature";

	/** Set Temperature	  */
	public void setTemperature (BigDecimal Temperature);

	/** Get Temperature	  */
	public BigDecimal getTemperature();

    /** Column name Updated */
    public static final String COLUMNNAME_Updated = "Updated";

	/** Get Updated.
	  * Date this record was updated
	  */
	public Timestamp getUpdated();

    /** Column name UpdatedBy */
    public static final String COLUMNNAME_UpdatedBy = "UpdatedBy";

	/** Get Updated By.
	  * User who updated this records
	  */
	public int getUpdatedBy();

    /** Column name WarningText */
    public static final String COLUMNNAME_WarningText = "WarningText";

	/** Set Early Warning	  */
	public void setWarningText (String WarningText);

	/** Get Early Warning	  */
	public String getWarningText();

    /** Column name WeatherDesc */
    public static final String COLUMNNAME_WeatherDesc = "WeatherDesc";

	/** Set Weather	  */
	public void setWeatherDesc (String WeatherDesc);

	/** Get Weather	  */
	public String getWeatherDesc();

    /** Column name WeatherStatus */
    public static final String COLUMNNAME_WeatherStatus = "WeatherStatus";

	/** Set Weather Status	  */
	public void setWeatherStatus (String WeatherStatus);

	/** Get Weather Status	  */
	public String getWeatherStatus();

    /** Column name WindSpeed */
    public static final String COLUMNNAME_WindSpeed = "WindSpeed";

	/** Set Wind Speed km/h	  */
	public void setWindSpeed (BigDecimal WindSpeed);

	/** Get Wind Speed km/h	  */
	public BigDecimal getWindSpeed();
}
