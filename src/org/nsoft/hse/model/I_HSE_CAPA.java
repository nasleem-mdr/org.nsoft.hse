/** Model interface untuk HSE_CAPA (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_CAPA
{
    /** TableName=HSE_CAPA */
    public static final String Table_Name = "HSE_CAPA";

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

    /** Column name HSE_CAPA_ID */
    public static final String COLUMNNAME_HSE_CAPA_ID = "HSE_CAPA_ID";
	public void setHSE_CAPA_ID (int HSE_CAPA_ID);
	public int getHSE_CAPA_ID();

    /** Column name HSE_CAPA_UU */
    public static final String COLUMNNAME_HSE_CAPA_UU = "HSE_CAPA_UU";
	public void setHSE_CAPA_UU (String HSE_CAPA_UU);
	public String getHSE_CAPA_UU();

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

    /** Column name SourceType */
    public static final String COLUMNNAME_SourceType = "SourceType";
	public void setSourceType (String SourceType);
	public String getSourceType();

    /** Column name HSE_SEO_ID */
    public static final String COLUMNNAME_HSE_SEO_ID = "HSE_SEO_ID";
	public void setHSE_SEO_ID (int HSE_SEO_ID);
	public int getHSE_SEO_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_SEO() throws RuntimeException;

    /** Column name HSE_Incident_ID */
    public static final String COLUMNNAME_HSE_Incident_ID = "HSE_Incident_ID";
	public void setHSE_Incident_ID (int HSE_Incident_ID);
	public int getHSE_Incident_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_Incident() throws RuntimeException;

    /** Column name HSE_HIRA_ID */
    public static final String COLUMNNAME_HSE_HIRA_ID = "HSE_HIRA_ID";
	public void setHSE_HIRA_ID (int HSE_HIRA_ID);
	public int getHSE_HIRA_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_HIRA() throws RuntimeException;

    /** Column name HSE_Permit_ID */
    public static final String COLUMNNAME_HSE_Permit_ID = "HSE_Permit_ID";
	public void setHSE_Permit_ID (int HSE_Permit_ID);
	public int getHSE_Permit_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_Permit() throws RuntimeException;

    /** Column name ActionType */
    public static final String COLUMNNAME_ActionType = "ActionType";
	public void setActionType (String ActionType);
	public String getActionType();

    /** Column name Finding */
    public static final String COLUMNNAME_Finding = "Finding";
	public void setFinding (String Finding);
	public String getFinding();

    /** Column name RootCause */
    public static final String COLUMNNAME_RootCause = "RootCause";
	public void setRootCause (String RootCause);
	public String getRootCause();

    /** Column name ActionPlan */
    public static final String COLUMNNAME_ActionPlan = "ActionPlan";
	public void setActionPlan (String ActionPlan);
	public String getActionPlan();

    /** Column name PIC_ID */
    public static final String COLUMNNAME_PIC_ID = "PIC_ID";
	public void setPIC_ID (int PIC_ID);
	public int getPIC_ID();
	public org.compiere.model.I_AD_User getPIC() throws RuntimeException;

    /** Column name DueDate */
    public static final String COLUMNNAME_DueDate = "DueDate";
	public void setDueDate (Timestamp DueDate);
	public Timestamp getDueDate();

    /** Column name EvidenceNote */
    public static final String COLUMNNAME_EvidenceNote = "EvidenceNote";
	public void setEvidenceNote (String EvidenceNote);
	public String getEvidenceNote();

    /** Column name VerificationResult */
    public static final String COLUMNNAME_VerificationResult = "VerificationResult";
	public void setVerificationResult (String VerificationResult);
	public String getVerificationResult();

    /** Column name Effectiveness */
    public static final String COLUMNNAME_Effectiveness = "Effectiveness";
	public void setEffectiveness (String Effectiveness);
	public String getEffectiveness();

    /** Column name ClosedBy_ID */
    public static final String COLUMNNAME_ClosedBy_ID = "ClosedBy_ID";
	public void setClosedBy_ID (int ClosedBy_ID);
	public int getClosedBy_ID();
	public org.compiere.model.I_AD_User getClosedBy() throws RuntimeException;

    /** Column name DateClosed */
    public static final String COLUMNNAME_DateClosed = "DateClosed";
	public void setDateClosed (Timestamp DateClosed);
	public Timestamp getDateClosed();

    /** Column name StatusNote */
    public static final String COLUMNNAME_StatusNote = "StatusNote";
	public void setStatusNote (String StatusNote);
	public String getStatusNote();

    /** Column name Processing */
    public static final String COLUMNNAME_Processing = "Processing";
	public void setProcessing (String Processing);
	public String getProcessing();

    /** Column name DocStatus */
    public static final String COLUMNNAME_DocStatus = "DocStatus";
	public void setDocStatus (String DocStatus);
	public String getDocStatus();

    /** Column name ApprovalStep */
    public static final String COLUMNNAME_ApprovalStep = "ApprovalStep";
	public void setApprovalStep (int ApprovalStep);
	public int getApprovalStep();

    /** Column name IsApproved */
    public static final String COLUMNNAME_IsApproved = "IsApproved";
	public void setIsApproved (boolean IsApproved);
	public boolean isApproved();

    /** Column name Processed */
    public static final String COLUMNNAME_Processed = "Processed";
	public void setProcessed (boolean Processed);
	public boolean isProcessed();

    /** Column name ApprovedBy_ID */
    public static final String COLUMNNAME_ApprovedBy_ID = "ApprovedBy_ID";
	public void setApprovedBy_ID (int ApprovedBy_ID);
	public int getApprovedBy_ID();
	public org.compiere.model.I_AD_User getApprovedBy() throws RuntimeException;

    /** Column name DateApproved */
    public static final String COLUMNNAME_DateApproved = "DateApproved";
	public void setDateApproved (Timestamp DateApproved);
	public Timestamp getDateApproved();

    /** Column name DocAction */
    public static final String COLUMNNAME_DocAction = "DocAction";
	public void setDocAction (String DocAction);
	public String getDocAction();
}
