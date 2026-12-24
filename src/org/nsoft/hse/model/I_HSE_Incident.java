/** Model interface untuk HSE_Incident (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_Incident
{
    /** TableName=HSE_Incident */
    public static final String Table_Name = "HSE_Incident";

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

    /** Column name HSE_Incident_ID */
    public static final String COLUMNNAME_HSE_Incident_ID = "HSE_Incident_ID";
	public void setHSE_Incident_ID (int HSE_Incident_ID);
	public int getHSE_Incident_ID();

    /** Column name HSE_Incident_UU */
    public static final String COLUMNNAME_HSE_Incident_UU = "HSE_Incident_UU";
	public void setHSE_Incident_UU (String HSE_Incident_UU);
	public String getHSE_Incident_UU();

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

    /** Column name EventDate */
    public static final String COLUMNNAME_EventDate = "EventDate";
	public void setEventDate (Timestamp EventDate);
	public Timestamp getEventDate();

    /** Column name Classification */
    public static final String COLUMNNAME_Classification = "Classification";
	public void setClassification (String Classification);
	public String getClassification();

    /** Column name IsRecordable */
    public static final String COLUMNNAME_IsRecordable = "IsRecordable";
	public void setIsRecordable (boolean IsRecordable);
	public boolean isRecordable();

    /** Column name IsLostTime */
    public static final String COLUMNNAME_IsLostTime = "IsLostTime";
	public void setIsLostTime (boolean IsLostTime);
	public boolean isLostTime();

    /** Column name WorkLocation */
    public static final String COLUMNNAME_WorkLocation = "WorkLocation";
	public void setWorkLocation (String WorkLocation);
	public String getWorkLocation();

    /** Column name HSE_WorkReference_ID */
    public static final String COLUMNNAME_HSE_WorkReference_ID = "HSE_WorkReference_ID";
	public void setHSE_WorkReference_ID (int HSE_WorkReference_ID);
	public int getHSE_WorkReference_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_WorkReference() throws RuntimeException;

    /** Column name HSE_SEO_ID */
    public static final String COLUMNNAME_HSE_SEO_ID = "HSE_SEO_ID";
	public void setHSE_SEO_ID (int HSE_SEO_ID);
	public int getHSE_SEO_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_SEO() throws RuntimeException;

    /** Column name Description */
    public static final String COLUMNNAME_Description = "Description";
	public void setDescription (String Description);
	public String getDescription();

    /** Column name ImmediateAction */
    public static final String COLUMNNAME_ImmediateAction = "ImmediateAction";
	public void setImmediateAction (String ImmediateAction);
	public String getImmediateAction();

    /** Column name ActualImpact */
    public static final String COLUMNNAME_ActualImpact = "ActualImpact";
	public void setActualImpact (String ActualImpact);
	public String getActualImpact();

    /** Column name PotentialImpact */
    public static final String COLUMNNAME_PotentialImpact = "PotentialImpact";
	public void setPotentialImpact (String PotentialImpact);
	public String getPotentialImpact();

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

    /** Column name HSE_Permit_ID */
    public static final String COLUMNNAME_HSE_Permit_ID = "HSE_Permit_ID";
	public void setHSE_Permit_ID (int HSE_Permit_ID);
	public int getHSE_Permit_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_Permit() throws RuntimeException;

    /** Column name PermitExceptionReason */
    public static final String COLUMNNAME_PermitExceptionReason = "PermitExceptionReason";
	public void setPermitExceptionReason (String PermitExceptionReason);
	public String getPermitExceptionReason();

    /** Column name LoadPermitData */
    public static final String COLUMNNAME_LoadPermitData = "LoadPermitData";
	public void setLoadPermitData (String LoadPermitData);
	public String getLoadPermitData();

    /** Column name HSE_HIRA_ID */
    public static final String COLUMNNAME_HSE_HIRA_ID = "HSE_HIRA_ID";
	public void setHSE_HIRA_ID (int HSE_HIRA_ID);
	public int getHSE_HIRA_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_HIRA() throws RuntimeException;

    /** Column name IsHazardMissing */
    public static final String COLUMNNAME_IsHazardMissing = "IsHazardMissing";
	public void setIsHazardMissing (boolean IsHazardMissing);
	public boolean isHazardMissing();

    /** Column name MissingHazard */
    public static final String COLUMNNAME_MissingHazard = "MissingHazard";
	public void setMissingHazard (String MissingHazard);
	public String getMissingHazard();
}
