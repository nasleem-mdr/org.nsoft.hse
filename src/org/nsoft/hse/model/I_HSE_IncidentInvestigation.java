/** Model interface untuk HSE_IncidentInvestigation (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_IncidentInvestigation
{
    /** TableName=HSE_IncidentInvestigation */
    public static final String Table_Name = "HSE_IncidentInvestigation";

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

    /** Column name HSE_IncidentInvestigation_ID */
    public static final String COLUMNNAME_HSE_IncidentInvestigation_ID = "HSE_IncidentInvestigation_ID";
	public void setHSE_IncidentInvestigation_ID (int HSE_IncidentInvestigation_ID);
	public int getHSE_IncidentInvestigation_ID();

    /** Column name HSE_IncidentInvestigation_UU */
    public static final String COLUMNNAME_HSE_IncidentInvestigation_UU = "HSE_IncidentInvestigation_UU";
	public void setHSE_IncidentInvestigation_UU (String HSE_IncidentInvestigation_UU);
	public String getHSE_IncidentInvestigation_UU();

    /** Column name HSE_Incident_ID */
    public static final String COLUMNNAME_HSE_Incident_ID = "HSE_Incident_ID";
	public void setHSE_Incident_ID (int HSE_Incident_ID);
	public int getHSE_Incident_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_Incident() throws RuntimeException;

    /** Column name Chronology */
    public static final String COLUMNNAME_Chronology = "Chronology";
	public void setChronology (String Chronology);
	public String getChronology();

    /** Column name DirectCause */
    public static final String COLUMNNAME_DirectCause = "DirectCause";
	public void setDirectCause (String DirectCause);
	public String getDirectCause();

    /** Column name ContributingFactor */
    public static final String COLUMNNAME_ContributingFactor = "ContributingFactor";
	public void setContributingFactor (String ContributingFactor);
	public String getContributingFactor();

    /** Column name RootCause */
    public static final String COLUMNNAME_RootCause = "RootCause";
	public void setRootCause (String RootCause);
	public String getRootCause();

    /** Column name Method */
    public static final String COLUMNNAME_Method = "Method";
	public void setMethod (String Method);
	public String getMethod();

    /** Column name Investigator_ID */
    public static final String COLUMNNAME_Investigator_ID = "Investigator_ID";
	public void setInvestigator_ID (int Investigator_ID);
	public int getInvestigator_ID();
	public org.compiere.model.I_AD_User getInvestigator() throws RuntimeException;
}
