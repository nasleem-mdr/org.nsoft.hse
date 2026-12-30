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

/** Generated Interface for HSE_Permit
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_Permit 
{

    /** TableName=HSE_Permit */
    public static final String Table_Name = "HSE_Permit";

    /** AD_Table_ID=1000019 */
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

    /** Column name C_BPartner_ID */
    public static final String COLUMNNAME_C_BPartner_ID = "C_BPartner_ID";

	/** Set Business Partner.
	  * Identifies a Business Partner
	  */
	public void setC_BPartner_ID (int C_BPartner_ID);

	/** Get Business Partner.
	  * Identifies a Business Partner
	  */
	public int getC_BPartner_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_C_BPartner getC_BPartner() throws RuntimeException;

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

    /** Column name ClosureNote */
    public static final String COLUMNNAME_ClosureNote = "ClosureNote";

	/** Set Closure Note	  */
	public void setClosureNote (String ClosureNote);

	/** Get Closure Note	  */
	public String getClosureNote();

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

    /** Column name EmergencyPlan */
    public static final String COLUMNNAME_EmergencyPlan = "EmergencyPlan";

	/** Set Emergency Plan	  */
	public void setEmergencyPlan (String EmergencyPlan);

	/** Get Emergency Plan	  */
	public String getEmergencyPlan();

    /** Column name EndTime */
    public static final String COLUMNNAME_EndTime = "EndTime";

	/** Set End Time.
	  * End of the time span
	  */
	public void setEndTime (Timestamp EndTime);

	/** Get End Time.
	  * End of the time span
	  */
	public Timestamp getEndTime();

    /** Column name GasTest */
    public static final String COLUMNNAME_GasTest = "GasTest";

	/** Set Gas Test	  */
	public void setGasTest (String GasTest);

	/** Get Gas Test	  */
	public String getGasTest();

    /** Column name HIRAExceptionReason */
    public static final String COLUMNNAME_HIRAExceptionReason = "HIRAExceptionReason";

	/** Set HIRA Exception Reason	  */
	public void setHIRAExceptionReason (String HIRAExceptionReason);

	/** Get HIRA Exception Reason	  */
	public String getHIRAExceptionReason();

    /** Column name HSEOfficer_ID */
    public static final String COLUMNNAME_HSEOfficer_ID = "HSEOfficer_ID";

	/** Set HSE Officer	  */
	public void setHSEOfficer_ID (int HSEOfficer_ID);

	/** Get HSE Officer	  */
	public int getHSEOfficer_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getHSEOfficer() throws RuntimeException;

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

    /** Column name HSE_Permit_UU */
    public static final String COLUMNNAME_HSE_Permit_UU = "HSE_Permit_UU";

	/** Set HSE_Permit_UU	  */
	public void setHSE_Permit_UU (String HSE_Permit_UU);

	/** Get HSE_Permit_UU	  */
	public String getHSE_Permit_UU();

    /** Column name HSE_WorkReference_ID */
    public static final String COLUMNNAME_HSE_WorkReference_ID = "HSE_WorkReference_ID";

	/** Set Work Reference	  */
	public void setHSE_WorkReference_ID (int HSE_WorkReference_ID);

	/** Get Work Reference	  */
	public int getHSE_WorkReference_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_WorkReference getHSE_WorkReference() throws RuntimeException;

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

    /** Column name IsWorkAreaChecked */
    public static final String COLUMNNAME_IsWorkAreaChecked = "IsWorkAreaChecked";

	/** Set Work Area Checked	  */
	public void setIsWorkAreaChecked (boolean IsWorkAreaChecked);

	/** Get Work Area Checked	  */
	public boolean isWorkAreaChecked();

    /** Column name Isolation */
    public static final String COLUMNNAME_Isolation = "Isolation";

	/** Set Isolation / LOTO	  */
	public void setIsolation (String Isolation);

	/** Get Isolation / LOTO	  */
	public String getIsolation();

    /** Column name PPE */
    public static final String COLUMNNAME_PPE = "PPE";

	/** Set PPE	  */
	public void setPPE (String PPE);

	/** Get PPE	  */
	public String getPPE();

    /** Column name PermitType */
    public static final String COLUMNNAME_PermitType = "PermitType";

	/** Set Permit Type	  */
	public void setPermitType (String PermitType);

	/** Get Permit Type	  */
	public String getPermitType();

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

    /** Column name Requester_ID */
    public static final String COLUMNNAME_Requester_ID = "Requester_ID";

	/** Set Requester	  */
	public void setRequester_ID (int Requester_ID);

	/** Get Requester	  */
	public int getRequester_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getRequester() throws RuntimeException;

    /** Column name SimultaneousOps */
    public static final String COLUMNNAME_SimultaneousOps = "SimultaneousOps";

	/** Set Simultaneous Operations	  */
	public void setSimultaneousOps (String SimultaneousOps);

	/** Get Simultaneous Operations	  */
	public String getSimultaneousOps();

    /** Column name StartTime */
    public static final String COLUMNNAME_StartTime = "StartTime";

	/** Set Start Time.
	  * Time started
	  */
	public void setStartTime (Timestamp StartTime);

	/** Get Start Time.
	  * Time started
	  */
	public Timestamp getStartTime();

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

    /** Column name WorkSupervisor_ID */
    public static final String COLUMNNAME_WorkSupervisor_ID = "WorkSupervisor_ID";

	/** Set Work Supervisor	  */
	public void setWorkSupervisor_ID (int WorkSupervisor_ID);

	/** Get Work Supervisor	  */
	public int getWorkSupervisor_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getWorkSupervisor() throws RuntimeException;
}
