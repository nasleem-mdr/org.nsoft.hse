/** Model interface untuk HSE_ManHours (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_ManHours
{
    /** TableName=HSE_ManHours */
    public static final String Table_Name = "HSE_ManHours";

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

    /** Column name HSE_ManHours_ID */
    public static final String COLUMNNAME_HSE_ManHours_ID = "HSE_ManHours_ID";
	public void setHSE_ManHours_ID (int HSE_ManHours_ID);
	public int getHSE_ManHours_ID();

    /** Column name HSE_ManHours_UU */
    public static final String COLUMNNAME_HSE_ManHours_UU = "HSE_ManHours_UU";
	public void setHSE_ManHours_UU (String HSE_ManHours_UU);
	public String getHSE_ManHours_UU();

    /** Column name DateDoc */
    public static final String COLUMNNAME_DateDoc = "DateDoc";
	public void setDateDoc (Timestamp DateDoc);
	public Timestamp getDateDoc();

    /** Column name ManHours */
    public static final String COLUMNNAME_ManHours = "ManHours";
	public void setManHours (BigDecimal ManHours);
	public BigDecimal getManHours();

    /** Column name Description */
    public static final String COLUMNNAME_Description = "Description";
	public void setDescription (String Description);
	public String getDescription();
}
