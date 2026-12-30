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

/** Generated Interface for HSE_RiskMatrix
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_RiskMatrix 
{

    /** TableName=HSE_RiskMatrix */
    public static final String Table_Name = "HSE_RiskMatrix";

    /** AD_Table_ID=1000013 */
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

    /** Column name HSE_RiskBand_ID */
    public static final String COLUMNNAME_HSE_RiskBand_ID = "HSE_RiskBand_ID";

	/** Set Risk Level Setup	  */
	public void setHSE_RiskBand_ID (int HSE_RiskBand_ID);

	/** Get Risk Level Setup	  */
	public int getHSE_RiskBand_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_RiskBand getHSE_RiskBand() throws RuntimeException;

    /** Column name HSE_RiskMatrix_ID */
    public static final String COLUMNNAME_HSE_RiskMatrix_ID = "HSE_RiskMatrix_ID";

	/** Set HSE Risk Matrix	  */
	public void setHSE_RiskMatrix_ID (int HSE_RiskMatrix_ID);

	/** Get HSE Risk Matrix	  */
	public int getHSE_RiskMatrix_ID();

    /** Column name HSE_RiskMatrix_UU */
    public static final String COLUMNNAME_HSE_RiskMatrix_UU = "HSE_RiskMatrix_UU";

	/** Set HSE_RiskMatrix_UU	  */
	public void setHSE_RiskMatrix_UU (String HSE_RiskMatrix_UU);

	/** Get HSE_RiskMatrix_UU	  */
	public String getHSE_RiskMatrix_UU();

    /** Column name IsAcceptable */
    public static final String COLUMNNAME_IsAcceptable = "IsAcceptable";

	/** Set Acceptable	  */
	public void setIsAcceptable (boolean IsAcceptable);

	/** Get Acceptable	  */
	public boolean isAcceptable();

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

    /** Column name Likelihood */
    public static final String COLUMNNAME_Likelihood = "Likelihood";

	/** Set Likelihood	  */
	public void setLikelihood (int Likelihood);

	/** Get Likelihood	  */
	public int getLikelihood();

    /** Column name RiskLevel */
    public static final String COLUMNNAME_RiskLevel = "RiskLevel";

	/** Set Risk Level	  */
	public void setRiskLevel (String RiskLevel);

	/** Get Risk Level	  */
	public String getRiskLevel();

    /** Column name Severity */
    public static final String COLUMNNAME_Severity = "Severity";

	/** Set Severity	  */
	public void setSeverity (int Severity);

	/** Get Severity	  */
	public int getSeverity();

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
