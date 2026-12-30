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

/** Generated Interface for HSE_RiskBand
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_RiskBand 
{

    /** TableName=HSE_RiskBand */
    public static final String Table_Name = "HSE_RiskBand";

    /** AD_Table_ID=1000034 */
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

    /** Column name GenerateMatrix */
    public static final String COLUMNNAME_GenerateMatrix = "GenerateMatrix";

	/** Set Generate Matrix	  */
	public void setGenerateMatrix (String GenerateMatrix);

	/** Get Generate Matrix	  */
	public String getGenerateMatrix();

    /** Column name HSE_RiskBand_ID */
    public static final String COLUMNNAME_HSE_RiskBand_ID = "HSE_RiskBand_ID";

	/** Set Risk Level Setup	  */
	public void setHSE_RiskBand_ID (int HSE_RiskBand_ID);

	/** Get Risk Level Setup	  */
	public int getHSE_RiskBand_ID();

    /** Column name HSE_RiskBand_UU */
    public static final String COLUMNNAME_HSE_RiskBand_UU = "HSE_RiskBand_UU";

	/** Set HSE_RiskBand_UU	  */
	public void setHSE_RiskBand_UU (String HSE_RiskBand_UU);

	/** Get HSE_RiskBand_UU	  */
	public String getHSE_RiskBand_UU();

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

    /** Column name MaxScore */
    public static final String COLUMNNAME_MaxScore = "MaxScore";

	/** Set Maximum Score	  */
	public void setMaxScore (int MaxScore);

	/** Get Maximum Score	  */
	public int getMaxScore();

    /** Column name MinScore */
    public static final String COLUMNNAME_MinScore = "MinScore";

	/** Set Minimum Score	  */
	public void setMinScore (int MinScore);

	/** Get Minimum Score	  */
	public int getMinScore();

    /** Column name RequiredAction */
    public static final String COLUMNNAME_RequiredAction = "RequiredAction";

	/** Set Required Action	  */
	public void setRequiredAction (String RequiredAction);

	/** Get Required Action	  */
	public String getRequiredAction();

    /** Column name RiskLevel */
    public static final String COLUMNNAME_RiskLevel = "RiskLevel";

	/** Set Risk Level	  */
	public void setRiskLevel (String RiskLevel);

	/** Get Risk Level	  */
	public String getRiskLevel();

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
