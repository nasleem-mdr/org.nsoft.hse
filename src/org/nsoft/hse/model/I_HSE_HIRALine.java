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

/** Generated Interface for HSE_HIRALine
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_HIRALine 
{

    /** TableName=HSE_HIRALine */
    public static final String Table_Name = "HSE_HIRALine";

    /** AD_Table_ID=1000009 */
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

    /** Column name Consequence */
    public static final String COLUMNNAME_Consequence = "Consequence";

	/** Set Consequence	  */
	public void setConsequence (String Consequence);

	/** Get Consequence	  */
	public String getConsequence();

    /** Column name ControlMeasure */
    public static final String COLUMNNAME_ControlMeasure = "ControlMeasure";

	/** Set Control Measure	  */
	public void setControlMeasure (String ControlMeasure);

	/** Get Control Measure	  */
	public String getControlMeasure();

    /** Column name ControlType */
    public static final String COLUMNNAME_ControlType = "ControlType";

	/** Set Hierarchy of Control	  */
	public void setControlType (String ControlType);

	/** Get Hierarchy of Control	  */
	public String getControlType();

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

    /** Column name DueDate */
    public static final String COLUMNNAME_DueDate = "DueDate";

	/** Set Due Date.
	  * Date when the payment is due
	  */
	public void setDueDate (Timestamp DueDate);

	/** Get Due Date.
	  * Date when the payment is due
	  */
	public Timestamp getDueDate();

    /** Column name ExistingControl */
    public static final String COLUMNNAME_ExistingControl = "ExistingControl";

	/** Set Existing Control	  */
	public void setExistingControl (String ExistingControl);

	/** Get Existing Control	  */
	public String getExistingControl();

    /** Column name HSE_HIRALine_ID */
    public static final String COLUMNNAME_HSE_HIRALine_ID = "HSE_HIRALine_ID";

	/** Set HIRA Line	  */
	public void setHSE_HIRALine_ID (int HSE_HIRALine_ID);

	/** Get HIRA Line	  */
	public int getHSE_HIRALine_ID();

    /** Column name HSE_HIRALine_UU */
    public static final String COLUMNNAME_HSE_HIRALine_UU = "HSE_HIRALine_UU";

	/** Set HSE_HIRALine_UU	  */
	public void setHSE_HIRALine_UU (String HSE_HIRALine_UU);

	/** Get HSE_HIRALine_UU	  */
	public String getHSE_HIRALine_UU();

    /** Column name HSE_HIRA_ID */
    public static final String COLUMNNAME_HSE_HIRA_ID = "HSE_HIRA_ID";

	/** Set HIRA	  */
	public void setHSE_HIRA_ID (int HSE_HIRA_ID);

	/** Get HIRA	  */
	public int getHSE_HIRA_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_HIRA getHSE_HIRA() throws RuntimeException;

    /** Column name Hazard */
    public static final String COLUMNNAME_Hazard = "Hazard";

	/** Set Hazard	  */
	public void setHazard (String Hazard);

	/** Get Hazard	  */
	public String getHazard();

    /** Column name InitialRisk */
    public static final String COLUMNNAME_InitialRisk = "InitialRisk";

	/** Set Initial Risk	  */
	public void setInitialRisk (String InitialRisk);

	/** Get Initial Risk	  */
	public String getInitialRisk();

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

    /** Column name IsResidualAcceptable */
    public static final String COLUMNNAME_IsResidualAcceptable = "IsResidualAcceptable";

	/** Set Residual Acceptable	  */
	public void setIsResidualAcceptable (boolean IsResidualAcceptable);

	/** Get Residual Acceptable	  */
	public boolean isResidualAcceptable();

    /** Column name Likelihood */
    public static final String COLUMNNAME_Likelihood = "Likelihood";

	/** Set Likelihood	  */
	public void setLikelihood (int Likelihood);

	/** Get Likelihood	  */
	public int getLikelihood();

    /** Column name PIC_ID */
    public static final String COLUMNNAME_PIC_ID = "PIC_ID";

	/** Set PIC	  */
	public void setPIC_ID (int PIC_ID);

	/** Get PIC	  */
	public int getPIC_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getPIC() throws RuntimeException;

    /** Column name ResidualLikelihood */
    public static final String COLUMNNAME_ResidualLikelihood = "ResidualLikelihood";

	/** Set Residual Likelihood	  */
	public void setResidualLikelihood (int ResidualLikelihood);

	/** Get Residual Likelihood	  */
	public int getResidualLikelihood();

    /** Column name ResidualRisk */
    public static final String COLUMNNAME_ResidualRisk = "ResidualRisk";

	/** Set Residual Risk	  */
	public void setResidualRisk (String ResidualRisk);

	/** Get Residual Risk	  */
	public String getResidualRisk();

    /** Column name ResidualSeverity */
    public static final String COLUMNNAME_ResidualSeverity = "ResidualSeverity";

	/** Set Residual Severity	  */
	public void setResidualSeverity (int ResidualSeverity);

	/** Get Residual Severity	  */
	public int getResidualSeverity();

    /** Column name SeqNo */
    public static final String COLUMNNAME_SeqNo = "SeqNo";

	/** Set Sequence.
	  * Method of ordering records;
 lowest number comes first
	  */
	public void setSeqNo (int SeqNo);

	/** Get Sequence.
	  * Method of ordering records;
 lowest number comes first
	  */
	public int getSeqNo();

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

    /** Column name WorkStep */
    public static final String COLUMNNAME_WorkStep = "WorkStep";

	/** Set Work Step	  */
	public void setWorkStep (String WorkStep);

	/** Get Work Step	  */
	public String getWorkStep();
}
