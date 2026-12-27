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

/** Generated Interface for HSE_CAPA
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_CAPA 
{

    /** TableName=HSE_CAPA */
    public static final String Table_Name = "HSE_CAPA";

    /** AD_Table_ID=1000024 */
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

    /** Column name ActionPlan */
    public static final String COLUMNNAME_ActionPlan = "ActionPlan";

	/** Set Action Plan	  */
	public void setActionPlan (String ActionPlan);

	/** Get Action Plan	  */
	public String getActionPlan();

    /** Column name ActionType */
    public static final String COLUMNNAME_ActionType = "ActionType";

	/** Set Action Type	  */
	public void setActionType (String ActionType);

	/** Get Action Type	  */
	public String getActionType();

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

    /** Column name ClosedBy_ID */
    public static final String COLUMNNAME_ClosedBy_ID = "ClosedBy_ID";

	/** Set Closed By	  */
	public void setClosedBy_ID (int ClosedBy_ID);

	/** Get Closed By	  */
	public int getClosedBy_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getClosedBy() throws RuntimeException;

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

    /** Column name Effectiveness */
    public static final String COLUMNNAME_Effectiveness = "Effectiveness";

	/** Set Effectiveness	  */
	public void setEffectiveness (String Effectiveness);

	/** Get Effectiveness	  */
	public String getEffectiveness();

    /** Column name EvidenceNote */
    public static final String COLUMNNAME_EvidenceNote = "EvidenceNote";

	/** Set Evidence Note	  */
	public void setEvidenceNote (String EvidenceNote);

	/** Get Evidence Note	  */
	public String getEvidenceNote();

    /** Column name Finding */
    public static final String COLUMNNAME_Finding = "Finding";

	/** Set Problem / Finding	  */
	public void setFinding (String Finding);

	/** Get Problem / Finding	  */
	public String getFinding();

    /** Column name HSEStatus */
    public static final String COLUMNNAME_HSEStatus = "HSEStatus";

	/** Set HSE Status	  */
	public void setHSEStatus (String HSEStatus);

	/** Get HSE Status	  */
	public String getHSEStatus();

    /** Column name HSE_CAPA_ID */
    public static final String COLUMNNAME_HSE_CAPA_ID = "HSE_CAPA_ID";

	/** Set CAPA	  */
	public void setHSE_CAPA_ID (int HSE_CAPA_ID);

	/** Get CAPA	  */
	public int getHSE_CAPA_ID();

    /** Column name HSE_CAPA_UU */
    public static final String COLUMNNAME_HSE_CAPA_UU = "HSE_CAPA_UU";

	/** Set HSE_CAPA_UU	  */
	public void setHSE_CAPA_UU (String HSE_CAPA_UU);

	/** Get HSE_CAPA_UU	  */
	public String getHSE_CAPA_UU();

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

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_Incident getHSE_Incident() throws RuntimeException;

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

    /** Column name PIC_ID */
    public static final String COLUMNNAME_PIC_ID = "PIC_ID";

	/** Set PIC	  */
	public void setPIC_ID (int PIC_ID);

	/** Get PIC	  */
	public int getPIC_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getPIC() throws RuntimeException;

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

    /** Column name RootCause */
    public static final String COLUMNNAME_RootCause = "RootCause";

	/** Set Root Cause	  */
	public void setRootCause (String RootCause);

	/** Get Root Cause	  */
	public String getRootCause();

    /** Column name SourceType */
    public static final String COLUMNNAME_SourceType = "SourceType";

	/** Set Source Type	  */
	public void setSourceType (String SourceType);

	/** Get Source Type	  */
	public String getSourceType();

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

    /** Column name VerificationResult */
    public static final String COLUMNNAME_VerificationResult = "VerificationResult";

	/** Set Verification Result	  */
	public void setVerificationResult (String VerificationResult);

	/** Get Verification Result	  */
	public String getVerificationResult();
}
