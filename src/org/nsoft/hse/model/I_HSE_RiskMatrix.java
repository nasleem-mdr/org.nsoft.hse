/** Model interface untuk HSE_RiskMatrix (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_RiskMatrix
{
    /** TableName=HSE_RiskMatrix */
    public static final String Table_Name = "HSE_RiskMatrix";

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

    /** Column name HSE_RiskMatrix_ID */
    public static final String COLUMNNAME_HSE_RiskMatrix_ID = "HSE_RiskMatrix_ID";
	public void setHSE_RiskMatrix_ID (int HSE_RiskMatrix_ID);
	public int getHSE_RiskMatrix_ID();

    /** Column name HSE_RiskMatrix_UU */
    public static final String COLUMNNAME_HSE_RiskMatrix_UU = "HSE_RiskMatrix_UU";
	public void setHSE_RiskMatrix_UU (String HSE_RiskMatrix_UU);
	public String getHSE_RiskMatrix_UU();

    /** Column name Likelihood */
    public static final String COLUMNNAME_Likelihood = "Likelihood";
	public void setLikelihood (int Likelihood);
	public int getLikelihood();

    /** Column name Severity */
    public static final String COLUMNNAME_Severity = "Severity";
	public void setSeverity (int Severity);
	public int getSeverity();

    /** Column name RiskLevel */
    public static final String COLUMNNAME_RiskLevel = "RiskLevel";
	public void setRiskLevel (String RiskLevel);
	public String getRiskLevel();

    /** Column name IsAcceptable */
    public static final String COLUMNNAME_IsAcceptable = "IsAcceptable";
	public void setIsAcceptable (boolean IsAcceptable);
	public boolean isAcceptable();
}
