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

/** Generated Interface for HSE_Incident
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_Incident 
{

    /** TableName=HSE_Incident */
    public static final String Table_Name = "HSE_Incident";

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

    /** Column name ActualImpact */
    public static final String COLUMNNAME_ActualImpact = "ActualImpact";

	/** Set Actual Impact	  */
	public void setActualImpact (String ActualImpact);

	/** Get Actual Impact	  */
	public String getActualImpact();

    /** Column name ApprovalStep */
    public static final String COLUMNNAME_ApprovalStep = "ApprovalStep";

	/** Set Approval Step	  */
	public void setApprovalStep (int ApprovalStep);

	/** Get Approval Step	  */
	public int getApprovalStep();

    /** Column name ApprovedBy_ID */
    public static final String COLUMNNAME_ApprovedBy_ID = "ApprovedBy_ID";

	/** Set Approved By	  */
	public void setApprovedBy_ID (int ApprovedBy_ID);

	/** Get Approved By	  */
	public int getApprovedBy_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getApprovedBy() throws RuntimeException;

    /** Column name C_DocType_ID */
    public static final String COLUMNNAME_C_DocType_ID = "C_DocType_ID";

	/** Set Document Type.
	  * Document type or rules
	  */
	public void setC_DocType_ID (int C_DocType_ID);

	/** Get Document Type.
	  * Document type or rules
	  */
	public int getC_DocType_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_C_DocType getC_DocType() throws RuntimeException;

    /** Column name Classification */
    public static final String COLUMNNAME_Classification = "Classification";

	/** Set Classification.
	  * Classification for grouping
	  */
	public void setClassification (String Classification);

	/** Get Classification.
	  * Classification for grouping
	  */
	public String getClassification();

    /** Column name ClosedBy_ID */
    public static final String COLUMNNAME_ClosedBy_ID = "ClosedBy_ID";

	/** Set Closed By	  */
	public void setClosedBy_ID (int ClosedBy_ID);

	/** Get Closed By	  */
	public int getClosedBy_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getClosedBy() throws RuntimeException;

    /** Column name CreateCAPA */
    public static final String COLUMNNAME_CreateCAPA = "CreateCAPA";

	/** Set Create CAPA	  */
	public void setCreateCAPA (String CreateCAPA);

	/** Get Create CAPA	  */
	public String getCreateCAPA();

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

    /** Column name DateApproved */
    public static final String COLUMNNAME_DateApproved = "DateApproved";

	/** Set Date Approved	  */
	public void setDateApproved (Timestamp DateApproved);

	/** Get Date Approved	  */
	public Timestamp getDateApproved();

    /** Column name DateClosed */
    public static final String COLUMNNAME_DateClosed = "DateClosed";

	/** Set Date Closed	  */
	public void setDateClosed (Timestamp DateClosed);

	/** Get Date Closed	  */
	public Timestamp getDateClosed();

    /** Column name DateDoc */
    public static final String COLUMNNAME_DateDoc = "DateDoc";

	/** Set Document Date.
	  * Date of the Document
	  */
	public void setDateDoc (Timestamp DateDoc);

	/** Get Document Date.
	  * Date of the Document
	  */
	public Timestamp getDateDoc();

    /** Column name Description */
    public static final String COLUMNNAME_Description = "Description";

	/** Set Description.
	  * Optional short description of the record
	  */
	public void setDescription (String Description);

	/** Get Description.
	  * Optional short description of the record
	  */
	public String getDescription();

    /** Column name DocAction */
    public static final String COLUMNNAME_DocAction = "DocAction";

	/** Set Document Action.
	  * The targeted status of the document
	  */
	public void setDocAction (String DocAction);

	/** Get Document Action.
	  * The targeted status of the document
	  */
	public String getDocAction();

    /** Column name DocStatus */
    public static final String COLUMNNAME_DocStatus = "DocStatus";

	/** Set Document Status.
	  * The current status of the document
	  */
	public void setDocStatus (String DocStatus);

	/** Get Document Status.
	  * The current status of the document
	  */
	public String getDocStatus();

    /** Column name DocumentNo */
    public static final String COLUMNNAME_DocumentNo = "DocumentNo";

	/** Set Document No.
	  * Document sequence number of the document
	  */
	public void setDocumentNo (String DocumentNo);

	/** Get Document No.
	  * Document sequence number of the document
	  */
	public String getDocumentNo();

    /** Column name EventDate */
    public static final String COLUMNNAME_EventDate = "EventDate";

	/** Set Event Date	  */
	public void setEventDate (Timestamp EventDate);

	/** Get Event Date	  */
	public Timestamp getEventDate();

    /** Column name HSEStatus */
    public static final String COLUMNNAME_HSEStatus = "HSEStatus";

	/** Set HSE Status	  */
	public void setHSEStatus (String HSEStatus);

	/** Get HSE Status	  */
	public String getHSEStatus();

    /** Column name HSE_HIRA_ID */
    public static final String COLUMNNAME_HSE_HIRA_ID = "HSE_HIRA_ID";

	/** Set HIRA	  */
	public void setHSE_HIRA_ID (int HSE_HIRA_ID);

	/** Get HIRA	  */
	public int getHSE_HIRA_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_HIRA getHSE_HIRA() throws RuntimeException;

    /** Column name HSE_Incident_ID */
    public static final String COLUMNNAME_HSE_Incident_ID = "HSE_Incident_ID";

	/** Set Incident	  */
	public void setHSE_Incident_ID (int HSE_Incident_ID);

	/** Get Incident	  */
	public int getHSE_Incident_ID();

    /** Column name HSE_Incident_UU */
    public static final String COLUMNNAME_HSE_Incident_UU = "HSE_Incident_UU";

	/** Set HSE_Incident_UU	  */
	public void setHSE_Incident_UU (String HSE_Incident_UU);

	/** Get HSE_Incident_UU	  */
	public String getHSE_Incident_UU();

    /** Column name HSE_JSA_ID */
    public static final String COLUMNNAME_HSE_JSA_ID = "HSE_JSA_ID";

	/** Set JSA	  */
	public void setHSE_JSA_ID (int HSE_JSA_ID);

	/** Get JSA	  */
	public int getHSE_JSA_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_JSA getHSE_JSA() throws RuntimeException;

    /** Column name HSE_Permit_ID */
    public static final String COLUMNNAME_HSE_Permit_ID = "HSE_Permit_ID";

	/** Set Permit	  */
	public void setHSE_Permit_ID (int HSE_Permit_ID);

	/** Get Permit	  */
	public int getHSE_Permit_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_Permit getHSE_Permit() throws RuntimeException;

    /** Column name HSE_SEO_ID */
    public static final String COLUMNNAME_HSE_SEO_ID = "HSE_SEO_ID";

	/** Set SEO	  */
	public void setHSE_SEO_ID (int HSE_SEO_ID);

	/** Get SEO	  */
	public int getHSE_SEO_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_SEO getHSE_SEO() throws RuntimeException;

    /** Column name HSE_WorkReference_ID */
    public static final String COLUMNNAME_HSE_WorkReference_ID = "HSE_WorkReference_ID";

	/** Set Work Reference	  */
	public void setHSE_WorkReference_ID (int HSE_WorkReference_ID);

	/** Get Work Reference	  */
	public int getHSE_WorkReference_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_WorkReference getHSE_WorkReference() throws RuntimeException;

    /** Column name ImmediateAction */
    public static final String COLUMNNAME_ImmediateAction = "ImmediateAction";

	/** Set Immediate Action	  */
	public void setImmediateAction (String ImmediateAction);

	/** Get Immediate Action	  */
	public String getImmediateAction();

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

    /** Column name IsApproved */
    public static final String COLUMNNAME_IsApproved = "IsApproved";

	/** Set Approved.
	  * Indicates if this document requires approval
	  */
	public void setIsApproved (boolean IsApproved);

	/** Get Approved.
	  * Indicates if this document requires approval
	  */
	public boolean isApproved();

    /** Column name IsHazardMissing */
    public static final String COLUMNNAME_IsHazardMissing = "IsHazardMissing";

	/** Set Hazard Not in HIRA	  */
	public void setIsHazardMissing (boolean IsHazardMissing);

	/** Get Hazard Not in HIRA	  */
	public boolean isHazardMissing();

    /** Column name IsLostTime */
    public static final String COLUMNNAME_IsLostTime = "IsLostTime";

	/** Set Lost Time Injury	  */
	public void setIsLostTime (boolean IsLostTime);

	/** Get Lost Time Injury	  */
	public boolean isLostTime();

    /** Column name IsRecordable */
    public static final String COLUMNNAME_IsRecordable = "IsRecordable";

	/** Set Recordable Case	  */
	public void setIsRecordable (boolean IsRecordable);

	/** Get Recordable Case	  */
	public boolean isRecordable();

    /** Column name LoadPermitData */
    public static final String COLUMNNAME_LoadPermitData = "LoadPermitData";

	/** Set Load PTW Data	  */
	public void setLoadPermitData (String LoadPermitData);

	/** Get Load PTW Data	  */
	public String getLoadPermitData();

    /** Column name MissingHazard */
    public static final String COLUMNNAME_MissingHazard = "MissingHazard";

	/** Set New Hazard Description	  */
	public void setMissingHazard (String MissingHazard);

	/** Get New Hazard Description	  */
	public String getMissingHazard();

    /** Column name PermitExceptionReason */
    public static final String COLUMNNAME_PermitExceptionReason = "PermitExceptionReason";

	/** Set Reason Without PTW	  */
	public void setPermitExceptionReason (String PermitExceptionReason);

	/** Get Reason Without PTW	  */
	public String getPermitExceptionReason();

    /** Column name PotentialImpact */
    public static final String COLUMNNAME_PotentialImpact = "PotentialImpact";

	/** Set Potential Impact	  */
	public void setPotentialImpact (String PotentialImpact);

	/** Get Potential Impact	  */
	public String getPotentialImpact();

    /** Column name Processed */
    public static final String COLUMNNAME_Processed = "Processed";

	/** Set Processed.
	  * The document has been processed
	  */
	public void setProcessed (boolean Processed);

	/** Get Processed.
	  * The document has been processed
	  */
	public boolean isProcessed();

    /** Column name Processing */
    public static final String COLUMNNAME_Processing = "Processing";

	/** Set Process Now	  */
	public void setProcessing (boolean Processing);

	/** Get Process Now	  */
	public boolean isProcessing();

    /** Column name StatusNote */
    public static final String COLUMNNAME_StatusNote = "StatusNote";

	/** Set Status Note	  */
	public void setStatusNote (String StatusNote);

	/** Get Status Note	  */
	public String getStatusNote();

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

    /** Column name WorkLocation */
    public static final String COLUMNNAME_WorkLocation = "WorkLocation";

	/** Set Work Location	  */
	public void setWorkLocation (String WorkLocation);

	/** Get Work Location	  */
	public String getWorkLocation();
}
