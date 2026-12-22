/** Model interface untuk HSE_HIRALine (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_HIRALine
{
    /** TableName=HSE_HIRALine */
    public static final String Table_Name = "HSE_HIRALine";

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

    /** Column name HSE_HIRALine_ID */
    public static final String COLUMNNAME_HSE_HIRALine_ID = "HSE_HIRALine_ID";
	public void setHSE_HIRALine_ID (int HSE_HIRALine_ID);
	public int getHSE_HIRALine_ID();

    /** Column name HSE_HIRALine_UU */
    public static final String COLUMNNAME_HSE_HIRALine_UU = "HSE_HIRALine_UU";
	public void setHSE_HIRALine_UU (String HSE_HIRALine_UU);
	public String getHSE_HIRALine_UU();

    /** Column name HSE_HIRA_ID */
    public static final String COLUMNNAME_HSE_HIRA_ID = "HSE_HIRA_ID";
	public void setHSE_HIRA_ID (int HSE_HIRA_ID);
	public int getHSE_HIRA_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_HIRA() throws RuntimeException;

    /** Column name SeqNo */
    public static final String COLUMNNAME_SeqNo = "SeqNo";
	public void setSeqNo (int SeqNo);
	public int getSeqNo();

    /** Column name WorkStep */
    public static final String COLUMNNAME_WorkStep = "WorkStep";
	public void setWorkStep (String WorkStep);
	public String getWorkStep();

    /** Column name Hazard */
    public static final String COLUMNNAME_Hazard = "Hazard";
	public void setHazard (String Hazard);
	public String getHazard();

    /** Column name Consequence */
    public static final String COLUMNNAME_Consequence = "Consequence";
	public void setConsequence (String Consequence);
	public String getConsequence();

    /** Column name ExistingControl */
    public static final String COLUMNNAME_ExistingControl = "ExistingControl";
	public void setExistingControl (String ExistingControl);
	public String getExistingControl();

    /** Column name Likelihood */
    public static final String COLUMNNAME_Likelihood = "Likelihood";
	public void setLikelihood (int Likelihood);
	public int getLikelihood();

    /** Column name Severity */
    public static final String COLUMNNAME_Severity = "Severity";
	public void setSeverity (int Severity);
	public int getSeverity();

    /** Column name InitialRisk */
    public static final String COLUMNNAME_InitialRisk = "InitialRisk";
	public void setInitialRisk (String InitialRisk);
	public String getInitialRisk();

    /** Column name ControlMeasure */
    public static final String COLUMNNAME_ControlMeasure = "ControlMeasure";
	public void setControlMeasure (String ControlMeasure);
	public String getControlMeasure();

    /** Column name ControlType */
    public static final String COLUMNNAME_ControlType = "ControlType";
	public void setControlType (String ControlType);
	public String getControlType();

    /** Column name PIC_ID */
    public static final String COLUMNNAME_PIC_ID = "PIC_ID";
	public void setPIC_ID (int PIC_ID);
	public int getPIC_ID();
	public org.compiere.model.I_AD_User getPIC() throws RuntimeException;

    /** Column name DueDate */
    public static final String COLUMNNAME_DueDate = "DueDate";
	public void setDueDate (Timestamp DueDate);
	public Timestamp getDueDate();

    /** Column name ResidualLikelihood */
    public static final String COLUMNNAME_ResidualLikelihood = "ResidualLikelihood";
	public void setResidualLikelihood (int ResidualLikelihood);
	public int getResidualLikelihood();

    /** Column name ResidualSeverity */
    public static final String COLUMNNAME_ResidualSeverity = "ResidualSeverity";
	public void setResidualSeverity (int ResidualSeverity);
	public int getResidualSeverity();

    /** Column name ResidualRisk */
    public static final String COLUMNNAME_ResidualRisk = "ResidualRisk";
	public void setResidualRisk (String ResidualRisk);
	public String getResidualRisk();

    /** Column name IsResidualAcceptable */
    public static final String COLUMNNAME_IsResidualAcceptable = "IsResidualAcceptable";
	public void setIsResidualAcceptable (boolean IsResidualAcceptable);
	public boolean isResidualAcceptable();
}
