/** Model interface untuk HSE_ApprovalMatrix (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_ApprovalMatrix
{
    /** TableName=HSE_ApprovalMatrix */
    public static final String Table_Name = "HSE_ApprovalMatrix";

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

    /** Column name HSE_ApprovalMatrix_ID */
    public static final String COLUMNNAME_HSE_ApprovalMatrix_ID = "HSE_ApprovalMatrix_ID";
	public void setHSE_ApprovalMatrix_ID (int HSE_ApprovalMatrix_ID);
	public int getHSE_ApprovalMatrix_ID();

    /** Column name HSE_ApprovalMatrix_UU */
    public static final String COLUMNNAME_HSE_ApprovalMatrix_UU = "HSE_ApprovalMatrix_UU";
	public void setHSE_ApprovalMatrix_UU (String HSE_ApprovalMatrix_UU);
	public String getHSE_ApprovalMatrix_UU();

    /** Column name HSETable */
    public static final String COLUMNNAME_HSETable = "HSETable";
	public void setHSETable (String HSETable);
	public String getHSETable();

    /** Column name ToStatus */
    public static final String COLUMNNAME_ToStatus = "ToStatus";
	public void setToStatus (String ToStatus);
	public String getToStatus();

    /** Column name PermitType */
    public static final String COLUMNNAME_PermitType = "PermitType";
	public void setPermitType (String PermitType);
	public String getPermitType();

    /** Column name AD_Role_ID */
    public static final String COLUMNNAME_AD_Role_ID = "AD_Role_ID";
	public void setAD_Role_ID (int AD_Role_ID);
	public int getAD_Role_ID();
	public org.compiere.model.I_AD_Role getAD_Role() throws RuntimeException;
}
