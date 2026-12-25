/** Model interface untuk HSE_WorkReference (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_WorkReference
{
    /** TableName=HSE_WorkReference */
    public static final String Table_Name = "HSE_WorkReference";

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

    /** Column name HSE_WorkReference_ID */
    public static final String COLUMNNAME_HSE_WorkReference_ID = "HSE_WorkReference_ID";
	public void setHSE_WorkReference_ID (int HSE_WorkReference_ID);
	public int getHSE_WorkReference_ID();

    /** Column name HSE_WorkReference_UU */
    public static final String COLUMNNAME_HSE_WorkReference_UU = "HSE_WorkReference_UU";
	public void setHSE_WorkReference_UU (String HSE_WorkReference_UU);
	public String getHSE_WorkReference_UU();

    /** Column name DocumentNo */
    public static final String COLUMNNAME_DocumentNo = "DocumentNo";
	public void setDocumentNo (String DocumentNo);
	public String getDocumentNo();

    /** Column name DateDoc */
    public static final String COLUMNNAME_DateDoc = "DateDoc";
	public void setDateDoc (Timestamp DateDoc);
	public Timestamp getDateDoc();

    /** Column name SourceType */
    public static final String COLUMNNAME_SourceType = "SourceType";
	public void setSourceType (String SourceType);
	public String getSourceType();

    /** Column name IsSOTrx */
    public static final String COLUMNNAME_IsSOTrx = "IsSOTrx";
	public void setIsSOTrx (boolean IsSOTrx);
	public boolean isSOTrx();

    /** Column name C_Order_ID */
    public static final String COLUMNNAME_C_Order_ID = "C_Order_ID";
	public void setC_Order_ID (int C_Order_ID);
	public int getC_Order_ID();
	public org.compiere.model.I_C_Order getC_Order() throws RuntimeException;

    /** Column name C_Project_ID */
    public static final String COLUMNNAME_C_Project_ID = "C_Project_ID";
	public void setC_Project_ID (int C_Project_ID);
	public int getC_Project_ID();
	public org.compiere.model.I_C_Project getC_Project() throws RuntimeException;

    /** Column name R_Request_ID */
    public static final String COLUMNNAME_R_Request_ID = "R_Request_ID";
	public void setR_Request_ID (int R_Request_ID);
	public int getR_Request_ID();
	public org.compiere.model.I_R_Request getR_Request() throws RuntimeException;

    /** Column name C_BPartner_ID */
    public static final String COLUMNNAME_C_BPartner_ID = "C_BPartner_ID";
	public void setC_BPartner_ID (int C_BPartner_ID);
	public int getC_BPartner_ID();
	public org.compiere.model.I_C_BPartner getC_BPartner() throws RuntimeException;

    /** Column name WorkLocation */
    public static final String COLUMNNAME_WorkLocation = "WorkLocation";
	public void setWorkLocation (String WorkLocation);
	public String getWorkLocation();

    /** Column name Description */
    public static final String COLUMNNAME_Description = "Description";
	public void setDescription (String Description);
	public String getDescription();

    /** Column name StartDate */
    public static final String COLUMNNAME_StartDate = "StartDate";
	public void setStartDate (Timestamp StartDate);
	public Timestamp getStartDate();

    /** Column name EndDate */
    public static final String COLUMNNAME_EndDate = "EndDate";
	public void setEndDate (Timestamp EndDate);
	public Timestamp getEndDate();

    /** Column name StatusNote */
    public static final String COLUMNNAME_StatusNote = "StatusNote";
	public void setStatusNote (String StatusNote);
	public String getStatusNote();

    /** Column name HSEStatus */
    public static final String COLUMNNAME_HSEStatus = "HSEStatus";
	public void setHSEStatus (String HSEStatus);
	public String getHSEStatus();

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

    /** Column name ClosedBy_ID */
    public static final String COLUMNNAME_ClosedBy_ID = "ClosedBy_ID";
	public void setClosedBy_ID (int ClosedBy_ID);
	public int getClosedBy_ID();
	public org.compiere.model.I_AD_User getClosedBy() throws RuntimeException;

    /** Column name DateClosed */
    public static final String COLUMNNAME_DateClosed = "DateClosed";
	public void setDateClosed (Timestamp DateClosed);
	public Timestamp getDateClosed();

    /** Column name DocAction */
    public static final String COLUMNNAME_DocAction = "DocAction";
	public void setDocAction (String DocAction);
	public String getDocAction();
}
