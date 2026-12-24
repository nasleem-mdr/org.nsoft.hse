/** Model interface untuk HSE_IncidentPerson (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_IncidentPerson
{
    /** TableName=HSE_IncidentPerson */
    public static final String Table_Name = "HSE_IncidentPerson";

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

    /** Column name HSE_IncidentPerson_ID */
    public static final String COLUMNNAME_HSE_IncidentPerson_ID = "HSE_IncidentPerson_ID";
	public void setHSE_IncidentPerson_ID (int HSE_IncidentPerson_ID);
	public int getHSE_IncidentPerson_ID();

    /** Column name HSE_IncidentPerson_UU */
    public static final String COLUMNNAME_HSE_IncidentPerson_UU = "HSE_IncidentPerson_UU";
	public void setHSE_IncidentPerson_UU (String HSE_IncidentPerson_UU);
	public String getHSE_IncidentPerson_UU();

    /** Column name HSE_Incident_ID */
    public static final String COLUMNNAME_HSE_Incident_ID = "HSE_Incident_ID";
	public void setHSE_Incident_ID (int HSE_Incident_ID);
	public int getHSE_Incident_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_Incident() throws RuntimeException;

    /** Column name Name */
    public static final String COLUMNNAME_Name = "Name";
	public void setName (String Name);
	public String getName();

    /** Column name AD_User_ID */
    public static final String COLUMNNAME_AD_User_ID = "AD_User_ID";
	public void setAD_User_ID (int AD_User_ID);
	public int getAD_User_ID();
	public org.compiere.model.I_AD_User getAD_User() throws RuntimeException;

    /** Column name PersonRole */
    public static final String COLUMNNAME_PersonRole = "PersonRole";
	public void setPersonRole (String PersonRole);
	public String getPersonRole();

    /** Column name Note */
    public static final String COLUMNNAME_Note = "Note";
	public void setNote (String Note);
	public String getNote();

    /** Column name PersonnelRole */
    public static final String COLUMNNAME_PersonnelRole = "PersonnelRole";
	public void setPersonnelRole (String PersonnelRole);
	public String getPersonnelRole();

    /** Column name CompanyName */
    public static final String COLUMNNAME_CompanyName = "CompanyName";
	public void setCompanyName (String CompanyName);
	public String getCompanyName();

    /** Column name CertificateName */
    public static final String COLUMNNAME_CertificateName = "CertificateName";
	public void setCertificateName (String CertificateName);
	public String getCertificateName();

    /** Column name CertificateNo */
    public static final String COLUMNNAME_CertificateNo = "CertificateNo";
	public void setCertificateNo (String CertificateNo);
	public String getCertificateNo();

    /** Column name CertificateExpiry */
    public static final String COLUMNNAME_CertificateExpiry = "CertificateExpiry";
	public void setCertificateExpiry (Timestamp CertificateExpiry);
	public Timestamp getCertificateExpiry();

    /** Column name IsFromPermit */
    public static final String COLUMNNAME_IsFromPermit = "IsFromPermit";
	public void setIsFromPermit (boolean IsFromPermit);
	public boolean isFromPermit();
}
