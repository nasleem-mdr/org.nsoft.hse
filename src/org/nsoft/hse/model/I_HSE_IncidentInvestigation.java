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

/** Generated Interface for HSE_IncidentInvestigation
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_IncidentInvestigation 
{

    /** TableName=HSE_IncidentInvestigation */
    public static final String Table_Name = "HSE_IncidentInvestigation";

    /** AD_Table_ID=1000022 */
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

    /** Column name Chronology */
    public static final String COLUMNNAME_Chronology = "Chronology";

	/** Set Chronology	  */
	public void setChronology (String Chronology);

	/** Get Chronology	  */
	public String getChronology();

    /** Column name ContributingFactor */
    public static final String COLUMNNAME_ContributingFactor = "ContributingFactor";

	/** Set Contributing Factor	  */
	public void setContributingFactor (String ContributingFactor);

	/** Get Contributing Factor	  */
	public String getContributingFactor();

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

    /** Column name DirectCause */
    public static final String COLUMNNAME_DirectCause = "DirectCause";

	/** Set Direct Cause	  */
	public void setDirectCause (String DirectCause);

	/** Get Direct Cause	  */
	public String getDirectCause();

    /** Column name HSE_IncidentInvestigation_ID */
    public static final String COLUMNNAME_HSE_IncidentInvestigation_ID = "HSE_IncidentInvestigation_ID";

	/** Set Incident Investigation	  */
	public void setHSE_IncidentInvestigation_ID (int HSE_IncidentInvestigation_ID);

	/** Get Incident Investigation	  */
	public int getHSE_IncidentInvestigation_ID();

    /** Column name HSE_IncidentInvestigation_UU */
    public static final String COLUMNNAME_HSE_IncidentInvestigation_UU = "HSE_IncidentInvestigation_UU";

	/** Set HSE_IncidentInvestigation_UU	  */
	public void setHSE_IncidentInvestigation_UU (String HSE_IncidentInvestigation_UU);

	/** Get HSE_IncidentInvestigation_UU	  */
	public String getHSE_IncidentInvestigation_UU();

    /** Column name HSE_Incident_ID */
    public static final String COLUMNNAME_HSE_Incident_ID = "HSE_Incident_ID";

	/** Set Incident	  */
	public void setHSE_Incident_ID (int HSE_Incident_ID);

	/** Get Incident	  */
	public int getHSE_Incident_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_Incident getHSE_Incident() throws RuntimeException;

    /** Column name Investigator_ID */
    public static final String COLUMNNAME_Investigator_ID = "Investigator_ID";

	/** Set Investigator	  */
	public void setInvestigator_ID (int Investigator_ID);

	/** Get Investigator	  */
	public int getInvestigator_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getInvestigator() throws RuntimeException;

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

    /** Column name Method */
    public static final String COLUMNNAME_Method = "Method";

	/** Set Method	  */
	public void setMethod (String Method);

	/** Get Method	  */
	public String getMethod();

    /** Column name RootCause */
    public static final String COLUMNNAME_RootCause = "RootCause";

	/** Set Root Cause	  */
	public void setRootCause (String RootCause);

	/** Get Root Cause	  */
	public String getRootCause();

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
}
