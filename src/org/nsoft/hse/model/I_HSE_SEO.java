/** Model interface untuk HSE_SEO (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_SEO
{
    /** TableName=HSE_SEO */
    public static final String Table_Name = "HSE_SEO";

    /** AD_Table_ID */
    public static final int Table_ID = MTable.getTable_ID(Table_Name);

    KeyNamePair Model = new KeyNamePair(Table_ID, Table_Name);

    /** AccessLevel = 3 - Client - Org */
    BigDecimal accessLevel = BigDecimal.valueOf(3);

    /** Column name AD_Client_ID */
    public static final String COLUMNNAME_AD_Client_ID = "AD_Client_ID";
	public int getAD_Client_ID();

    /** Column name AD_Org_ID */
    public static final String COLUMNNAME_AD_Org_ID = "AD_Org_ID";
	public int getAD_Org_ID();
	public void setAD_Org_ID(int AD_Org_ID);

    /** Column name IsActive */
    public static final String COLUMNNAME_IsActive = "IsActive";
	public boolean isActive();
	public void setIsActive(boolean IsActive);

    /** Column name Created */
    public static final String COLUMNNAME_Created = "Created";
	public Timestamp getCreated();

    /** Column name CreatedBy */
    public static final String COLUMNNAME_CreatedBy = "CreatedBy";
	public int getCreatedBy();

    /** Column name Updated */
    public static final String COLUMNNAME_Updated = "Updated";
	public Timestamp getUpdated();

    /** Column name UpdatedBy */
    public static final String COLUMNNAME_UpdatedBy = "UpdatedBy";
	public int getUpdatedBy();

    /** Column name HSE_SEO_ID */
    public static final String COLUMNNAME_HSE_SEO_ID = "HSE_SEO_ID";
	public void setHSE_SEO_ID (int HSE_SEO_ID);
	public int getHSE_SEO_ID();

    /** Column name HSE_SEO_UU */
    public static final String COLUMNNAME_HSE_SEO_UU = "HSE_SEO_UU";
	public void setHSE_SEO_UU (String HSE_SEO_UU);
	public String getHSE_SEO_UU();

    /** Column name DocumentNo */
    public static final String COLUMNNAME_DocumentNo = "DocumentNo";
	public void setDocumentNo (String DocumentNo);
	public String getDocumentNo();

    /** Column name DateDoc */
    public static final String COLUMNNAME_DateDoc = "DateDoc";
	public void setDateDoc (Timestamp DateDoc);
	public Timestamp getDateDoc();

    /** Column name HSEStatus */
    public static final String COLUMNNAME_HSEStatus = "HSEStatus";
	public void setHSEStatus (String HSEStatus);
	public String getHSEStatus();

    /** Column name Reporter_ID */
    public static final String COLUMNNAME_Reporter_ID = "Reporter_ID";
	public void setReporter_ID (int Reporter_ID);
	public int getReporter_ID();
	public org.compiere.model.I_AD_User getReporter() throws RuntimeException;

    /** Column name EventDate */
    public static final String COLUMNNAME_EventDate = "EventDate";
	public void setEventDate (Timestamp EventDate);
	public Timestamp getEventDate();

    /** Column name ObservationType */
    public static final String COLUMNNAME_ObservationType = "ObservationType";
	public void setObservationType (String ObservationType);
	public String getObservationType();

    /** Column name Category */
    public static final String COLUMNNAME_Category = "Category";
	public void setCategory (String Category);
	public String getCategory();

    /** Column name WorkLocation */
    public static final String COLUMNNAME_WorkLocation = "WorkLocation";
	public void setWorkLocation (String WorkLocation);
	public String getWorkLocation();

    /** Column name Description */
    public static final String COLUMNNAME_Description = "Description";
	public void setDescription (String Description);
	public String getDescription();

    /** Column name ImmediateAction */
    public static final String COLUMNNAME_ImmediateAction = "ImmediateAction";
	public void setImmediateAction (String ImmediateAction);
	public String getImmediateAction();

    /** Column name PIC_ID */
    public static final String COLUMNNAME_PIC_ID = "PIC_ID";
	public void setPIC_ID (int PIC_ID);
	public int getPIC_ID();
	public org.compiere.model.I_AD_User getPIC() throws RuntimeException;

    /** Column name DueDate */
    public static final String COLUMNNAME_DueDate = "DueDate";
	public void setDueDate (Timestamp DueDate);
	public Timestamp getDueDate();

    /** Column name ActionTaken */
    public static final String COLUMNNAME_ActionTaken = "ActionTaken";
	public void setActionTaken (String ActionTaken);
	public String getActionTaken();

    /** Column name ClosedBy_ID */
    public static final String COLUMNNAME_ClosedBy_ID = "ClosedBy_ID";
	public void setClosedBy_ID (int ClosedBy_ID);
	public int getClosedBy_ID();
	public org.compiere.model.I_AD_User getClosedBy() throws RuntimeException;

    /** Column name DateClosed */
    public static final String COLUMNNAME_DateClosed = "DateClosed";
	public void setDateClosed (Timestamp DateClosed);
	public Timestamp getDateClosed();

    /** Column name CreateCAPA */
    public static final String COLUMNNAME_CreateCAPA = "CreateCAPA";
	public void setCreateCAPA (String CreateCAPA);
	public String getCreateCAPA();

    /** Column name CreateIncident */
    public static final String COLUMNNAME_CreateIncident = "CreateIncident";
	public void setCreateIncident (String CreateIncident);
	public String getCreateIncident();

    /** Column name StatusNote */
    public static final String COLUMNNAME_StatusNote = "StatusNote";
	public void setStatusNote (String StatusNote);
	public String getStatusNote();

    /** Column name DocStatus */
    public static final String COLUMNNAME_DocStatus = "DocStatus";
	public void setDocStatus (String DocStatus);
	public String getDocStatus();

    /** Column name ObservedPerson_ID */
    public static final String COLUMNNAME_ObservedPerson_ID = "ObservedPerson_ID";
	public void setObservedPerson_ID (int ObservedPerson_ID);
	public int getObservedPerson_ID();
	public org.compiere.model.I_AD_User getObservedPerson() throws RuntimeException;

    /** Column name IsQCReviewed */
    public static final String COLUMNNAME_IsQCReviewed = "IsQCReviewed";
	public void setIsQCReviewed (boolean IsQCReviewed);
	public boolean isQCReviewed();

    /** Column name QCReviewedBy_ID */
    public static final String COLUMNNAME_QCReviewedBy_ID = "QCReviewedBy_ID";
	public void setQCReviewedBy_ID (int QCReviewedBy_ID);
	public int getQCReviewedBy_ID();
	public org.compiere.model.I_AD_User getQCReviewedBy() throws RuntimeException;

    /** Column name DateQCReviewed */
    public static final String COLUMNNAME_DateQCReviewed = "DateQCReviewed";
	public void setDateQCReviewed (Timestamp DateQCReviewed);
	public Timestamp getDateQCReviewed();

    /** Column name IsPICAcknowledged */
    public static final String COLUMNNAME_IsPICAcknowledged = "IsPICAcknowledged";
	public void setIsPICAcknowledged (boolean IsPICAcknowledged);
	public boolean isPICAcknowledged();

    /** Column name DatePICAcknowledged */
    public static final String COLUMNNAME_DatePICAcknowledged = "DatePICAcknowledged";
	public void setDatePICAcknowledged (Timestamp DatePICAcknowledged);
	public Timestamp getDatePICAcknowledged();

    /** Column name IsApproved */
    public static final String COLUMNNAME_IsApproved = "IsApproved";
	public void setIsApproved (boolean IsApproved);
	public boolean isApproved();

    /** Column name Processed */
    public static final String COLUMNNAME_Processed = "Processed";
	public void setProcessed (boolean Processed);
	public boolean isProcessed();

    /** Column name DocAction */
    public static final String COLUMNNAME_DocAction = "DocAction";
	public void setDocAction (String DocAction);
	public String getDocAction();

    /** Column name ApprovalStep */
    public static final String COLUMNNAME_ApprovalStep = "ApprovalStep";
	public void setApprovalStep (int ApprovalStep);
	public int getApprovalStep();

    /** Column name ApprovedBy_ID */
    public static final String COLUMNNAME_ApprovedBy_ID = "ApprovedBy_ID";
	public void setApprovedBy_ID (int ApprovedBy_ID);
	public int getApprovedBy_ID();
	public org.compiere.model.I_AD_User getApprovedBy() throws RuntimeException;

    /** Column name DateApproved */
    public static final String COLUMNNAME_DateApproved = "DateApproved";
	public void setDateApproved (Timestamp DateApproved);
	public Timestamp getDateApproved();
}
