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

/** Generated Interface for HSE_SEO
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_SEO 
{

    /** TableName=HSE_SEO */
    public static final String Table_Name = "HSE_SEO";

    /** AD_Table_ID=1000023 */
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

    /** Column name ActionTaken */
    public static final String COLUMNNAME_ActionTaken = "ActionTaken";

	/** Set Action Taken	  */
	public void setActionTaken (String ActionTaken);

	/** Get Action Taken	  */
	public String getActionTaken();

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

    /** Column name Category */
    public static final String COLUMNNAME_Category = "Category";

	/** Set Category	  */
	public void setCategory (String Category);

	/** Get Category	  */
	public String getCategory();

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

    /** Column name CreateIncident */
    public static final String COLUMNNAME_CreateIncident = "CreateIncident";

	/** Set Create Incident	  */
	public void setCreateIncident (String CreateIncident);

	/** Get Create Incident	  */
	public String getCreateIncident();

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

    /** Column name DatePICAcknowledged */
    public static final String COLUMNNAME_DatePICAcknowledged = "DatePICAcknowledged";

	/** Set Date PIC Acknowledged	  */
	public void setDatePICAcknowledged (Timestamp DatePICAcknowledged);

	/** Get Date PIC Acknowledged	  */
	public Timestamp getDatePICAcknowledged();

    /** Column name DateQCReviewed */
    public static final String COLUMNNAME_DateQCReviewed = "DateQCReviewed";

	/** Set Date QC Reviewed	  */
	public void setDateQCReviewed (Timestamp DateQCReviewed);

	/** Get Date QC Reviewed	  */
	public Timestamp getDateQCReviewed();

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

    /** Column name HSE_SEO_ID */
    public static final String COLUMNNAME_HSE_SEO_ID = "HSE_SEO_ID";

	/** Set SEO	  */
	public void setHSE_SEO_ID (int HSE_SEO_ID);

	/** Get SEO	  */
	public int getHSE_SEO_ID();

    /** Column name HSE_SEO_UU */
    public static final String COLUMNNAME_HSE_SEO_UU = "HSE_SEO_UU";

	/** Set HSE_SEO_UU	  */
	public void setHSE_SEO_UU (String HSE_SEO_UU);

	/** Get HSE_SEO_UU	  */
	public String getHSE_SEO_UU();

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

    /** Column name IsPICAcknowledged */
    public static final String COLUMNNAME_IsPICAcknowledged = "IsPICAcknowledged";

	/** Set PIC Acknowledged	  */
	public void setIsPICAcknowledged (boolean IsPICAcknowledged);

	/** Get PIC Acknowledged	  */
	public boolean isPICAcknowledged();

    /** Column name IsQCReviewed */
    public static final String COLUMNNAME_IsQCReviewed = "IsQCReviewed";

	/** Set QC Reviewed	  */
	public void setIsQCReviewed (boolean IsQCReviewed);

	/** Get QC Reviewed	  */
	public boolean isQCReviewed();

    /** Column name ObservationType */
    public static final String COLUMNNAME_ObservationType = "ObservationType";

	/** Set Observation Type	  */
	public void setObservationType (String ObservationType);

	/** Get Observation Type	  */
	public String getObservationType();

    /** Column name ObservedPerson_ID */
    public static final String COLUMNNAME_ObservedPerson_ID = "ObservedPerson_ID";

	/** Set Related Person	  */
	public void setObservedPerson_ID (int ObservedPerson_ID);

	/** Get Related Person	  */
	public int getObservedPerson_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getObservedPerson() throws RuntimeException;

    /** Column name PIC_Role_ID */
    public static final String COLUMNNAME_PIC_Role_ID = "PIC_Role_ID";

	/** Set PIC Role	  */
	public void setPIC_Role_ID (int PIC_Role_ID);

	/** Get PIC Role	  */
	public int getPIC_Role_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_Role getPIC_Role() throws RuntimeException;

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

    /** Column name QCReviewedBy_ID */
    public static final String COLUMNNAME_QCReviewedBy_ID = "QCReviewedBy_ID";

	/** Set QC Reviewed By	  */
	public void setQCReviewedBy_ID (int QCReviewedBy_ID);

	/** Get QC Reviewed By	  */
	public int getQCReviewedBy_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getQCReviewedBy() throws RuntimeException;

    /** Column name Reporter_ID */
    public static final String COLUMNNAME_Reporter_ID = "Reporter_ID";

	/** Set Reporter	  */
	public void setReporter_ID (int Reporter_ID);

	/** Get Reporter	  */
	public int getReporter_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getReporter() throws RuntimeException;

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
