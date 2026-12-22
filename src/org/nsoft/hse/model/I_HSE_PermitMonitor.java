/** Model interface untuk HSE_PermitMonitor (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_PermitMonitor
{
    /** TableName=HSE_PermitMonitor */
    public static final String Table_Name = "HSE_PermitMonitor";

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

    /** Column name HSE_PermitMonitor_ID */
    public static final String COLUMNNAME_HSE_PermitMonitor_ID = "HSE_PermitMonitor_ID";
	public void setHSE_PermitMonitor_ID (int HSE_PermitMonitor_ID);
	public int getHSE_PermitMonitor_ID();

    /** Column name HSE_PermitMonitor_UU */
    public static final String COLUMNNAME_HSE_PermitMonitor_UU = "HSE_PermitMonitor_UU";
	public void setHSE_PermitMonitor_UU (String HSE_PermitMonitor_UU);
	public String getHSE_PermitMonitor_UU();

    /** Column name HSE_Permit_ID */
    public static final String COLUMNNAME_HSE_Permit_ID = "HSE_Permit_ID";
	public void setHSE_Permit_ID (int HSE_Permit_ID);
	public int getHSE_Permit_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_Permit() throws RuntimeException;

    /** Column name DateTrx */
    public static final String COLUMNNAME_DateTrx = "DateTrx";
	public void setDateTrx (Timestamp DateTrx);
	public Timestamp getDateTrx();

    /** Column name Note */
    public static final String COLUMNNAME_Note = "Note";
	public void setNote (String Note);
	public String getNote();
}
