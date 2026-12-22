/** Model interface untuk HSE_StatusHistory (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_StatusHistory
{
    /** TableName=HSE_StatusHistory */
    public static final String Table_Name = "HSE_StatusHistory";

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

    /** Column name HSE_StatusHistory_ID */
    public static final String COLUMNNAME_HSE_StatusHistory_ID = "HSE_StatusHistory_ID";
	public void setHSE_StatusHistory_ID (int HSE_StatusHistory_ID);
	public int getHSE_StatusHistory_ID();

    /** Column name HSE_StatusHistory_UU */
    public static final String COLUMNNAME_HSE_StatusHistory_UU = "HSE_StatusHistory_UU";
	public void setHSE_StatusHistory_UU (String HSE_StatusHistory_UU);
	public String getHSE_StatusHistory_UU();

    /** Column name AD_Table_ID */
    public static final String COLUMNNAME_AD_Table_ID = "AD_Table_ID";
	public void setAD_Table_ID (int AD_Table_ID);
	public int getAD_Table_ID();
	public org.compiere.model.I_AD_Table getAD_Table() throws RuntimeException;

    /** Column name Record_ID */
    public static final String COLUMNNAME_Record_ID = "Record_ID";
	public void setRecord_ID (int Record_ID);
	public int getRecord_ID();

    /** Column name DocumentNo */
    public static final String COLUMNNAME_DocumentNo = "DocumentNo";
	public void setDocumentNo (String DocumentNo);
	public String getDocumentNo();

    /** Column name FromStatus */
    public static final String COLUMNNAME_FromStatus = "FromStatus";
	public void setFromStatus (String FromStatus);
	public String getFromStatus();

    /** Column name ToStatus */
    public static final String COLUMNNAME_ToStatus = "ToStatus";
	public void setToStatus (String ToStatus);
	public String getToStatus();

    /** Column name StatusNote */
    public static final String COLUMNNAME_StatusNote = "StatusNote";
	public void setStatusNote (String StatusNote);
	public String getStatusNote();
}
