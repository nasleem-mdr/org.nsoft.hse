/** Model interface untuk HSE_Permit (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_Permit
{
    /** TableName=HSE_Permit */
    public static final String Table_Name = "HSE_Permit";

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

    /** Column name HSE_Permit_ID */
    public static final String COLUMNNAME_HSE_Permit_ID = "HSE_Permit_ID";
	public void setHSE_Permit_ID (int HSE_Permit_ID);
	public int getHSE_Permit_ID();

    /** Column name HSE_Permit_UU */
    public static final String COLUMNNAME_HSE_Permit_UU = "HSE_Permit_UU";
	public void setHSE_Permit_UU (String HSE_Permit_UU);
	public String getHSE_Permit_UU();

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

    /** Column name PermitType */
    public static final String COLUMNNAME_PermitType = "PermitType";
	public void setPermitType (String PermitType);
	public String getPermitType();

    /** Column name HSE_WorkReference_ID */
    public static final String COLUMNNAME_HSE_WorkReference_ID = "HSE_WorkReference_ID";
	public void setHSE_WorkReference_ID (int HSE_WorkReference_ID);
	public int getHSE_WorkReference_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_WorkReference() throws RuntimeException;

    /** Column name HSE_HIRA_ID */
    public static final String COLUMNNAME_HSE_HIRA_ID = "HSE_HIRA_ID";
	public void setHSE_HIRA_ID (int HSE_HIRA_ID);
	public int getHSE_HIRA_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_HIRA() throws RuntimeException;

    /** Column name HIRAExceptionReason */
    public static final String COLUMNNAME_HIRAExceptionReason = "HIRAExceptionReason";
	public void setHIRAExceptionReason (String HIRAExceptionReason);
	public String getHIRAExceptionReason();

    /** Column name Description */
    public static final String COLUMNNAME_Description = "Description";
	public void setDescription (String Description);
	public String getDescription();

    /** Column name WorkLocation */
    public static final String COLUMNNAME_WorkLocation = "WorkLocation";
	public void setWorkLocation (String WorkLocation);
	public String getWorkLocation();

    /** Column name Requester_ID */
    public static final String COLUMNNAME_Requester_ID = "Requester_ID";
	public void setRequester_ID (int Requester_ID);
	public int getRequester_ID();
	public org.compiere.model.I_AD_User getRequester() throws RuntimeException;

    /** Column name WorkSupervisor_ID */
    public static final String COLUMNNAME_WorkSupervisor_ID = "WorkSupervisor_ID";
	public void setWorkSupervisor_ID (int WorkSupervisor_ID);
	public int getWorkSupervisor_ID();
	public org.compiere.model.I_AD_User getWorkSupervisor() throws RuntimeException;

    /** Column name HSEOfficer_ID */
    public static final String COLUMNNAME_HSEOfficer_ID = "HSEOfficer_ID";
	public void setHSEOfficer_ID (int HSEOfficer_ID);
	public int getHSEOfficer_ID();
	public org.compiere.model.I_AD_User getHSEOfficer() throws RuntimeException;

    /** Column name C_BPartner_ID */
    public static final String COLUMNNAME_C_BPartner_ID = "C_BPartner_ID";
	public void setC_BPartner_ID (int C_BPartner_ID);
	public int getC_BPartner_ID();
	public org.compiere.model.I_C_BPartner getC_BPartner() throws RuntimeException;

    /** Column name StartTime */
    public static final String COLUMNNAME_StartTime = "StartTime";
	public void setStartTime (Timestamp StartTime);
	public Timestamp getStartTime();

    /** Column name EndTime */
    public static final String COLUMNNAME_EndTime = "EndTime";
	public void setEndTime (Timestamp EndTime);
	public Timestamp getEndTime();

    /** Column name Equipment */
    public static final String COLUMNNAME_Equipment = "Equipment";
	public void setEquipment (String Equipment);
	public String getEquipment();

    /** Column name Personnel */
    public static final String COLUMNNAME_Personnel = "Personnel";
	public void setPersonnel (String Personnel);
	public String getPersonnel();

    /** Column name SimultaneousOps */
    public static final String COLUMNNAME_SimultaneousOps = "SimultaneousOps";
	public void setSimultaneousOps (String SimultaneousOps);
	public String getSimultaneousOps();

    /** Column name PPE */
    public static final String COLUMNNAME_PPE = "PPE";
	public void setPPE (String PPE);
	public String getPPE();

    /** Column name Isolation */
    public static final String COLUMNNAME_Isolation = "Isolation";
	public void setIsolation (String Isolation);
	public String getIsolation();

    /** Column name GasTest */
    public static final String COLUMNNAME_GasTest = "GasTest";
	public void setGasTest (String GasTest);
	public String getGasTest();

    /** Column name EmergencyPlan */
    public static final String COLUMNNAME_EmergencyPlan = "EmergencyPlan";
	public void setEmergencyPlan (String EmergencyPlan);
	public String getEmergencyPlan();

    /** Column name ApprovedBy_ID */
    public static final String COLUMNNAME_ApprovedBy_ID = "ApprovedBy_ID";
	public void setApprovedBy_ID (int ApprovedBy_ID);
	public int getApprovedBy_ID();
	public org.compiere.model.I_AD_User getApprovedBy() throws RuntimeException;

    /** Column name DateApproved */
    public static final String COLUMNNAME_DateApproved = "DateApproved";
	public void setDateApproved (Timestamp DateApproved);
	public Timestamp getDateApproved();

    /** Column name IsWorkAreaChecked */
    public static final String COLUMNNAME_IsWorkAreaChecked = "IsWorkAreaChecked";
	public void setIsWorkAreaChecked (boolean IsWorkAreaChecked);
	public boolean isWorkAreaChecked();

    /** Column name ClosureNote */
    public static final String COLUMNNAME_ClosureNote = "ClosureNote";
	public void setClosureNote (String ClosureNote);
	public String getClosureNote();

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

    /** Column name DocAction */
    public static final String COLUMNNAME_DocAction = "DocAction";
	public void setDocAction (String DocAction);
	public String getDocAction();
}
