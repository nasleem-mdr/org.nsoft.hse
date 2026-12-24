/** Model interface untuk HSE_PermitPersonnel (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_PermitPersonnel
{
    /** TableName=HSE_PermitPersonnel */
    public static final String Table_Name = "HSE_PermitPersonnel";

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

    /** Column name HSE_PermitPersonnel_ID */
    public static final String COLUMNNAME_HSE_PermitPersonnel_ID = "HSE_PermitPersonnel_ID";
	public void setHSE_PermitPersonnel_ID (int HSE_PermitPersonnel_ID);
	public int getHSE_PermitPersonnel_ID();

    /** Column name HSE_PermitPersonnel_UU */
    public static final String COLUMNNAME_HSE_PermitPersonnel_UU = "HSE_PermitPersonnel_UU";
	public void setHSE_PermitPersonnel_UU (String HSE_PermitPersonnel_UU);
	public String getHSE_PermitPersonnel_UU();

    /** Column name HSE_PermitChange_ID */
    public static final String COLUMNNAME_HSE_PermitChange_ID = "HSE_PermitChange_ID";
	public void setHSE_PermitChange_ID (int HSE_PermitChange_ID);
	public int getHSE_PermitChange_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_PermitChange() throws RuntimeException;

    /** Column name HSE_Permit_ID */
    public static final String COLUMNNAME_HSE_Permit_ID = "HSE_Permit_ID";
	public void setHSE_Permit_ID (int HSE_Permit_ID);
	public int getHSE_Permit_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_Permit() throws RuntimeException;

    /** Column name SeqNo */
    public static final String COLUMNNAME_SeqNo = "SeqNo";
	public void setSeqNo (int SeqNo);
	public int getSeqNo();

    /** Column name HSE_PersonnelTemplate_ID */
    public static final String COLUMNNAME_HSE_PersonnelTemplate_ID = "HSE_PersonnelTemplate_ID";
	public void setHSE_PersonnelTemplate_ID (int HSE_PersonnelTemplate_ID);
	public int getHSE_PersonnelTemplate_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_PersonnelTemplate() throws RuntimeException;

    /** Column name Name */
    public static final String COLUMNNAME_Name = "Name";
	public void setName (String Name);
	public String getName();

    /** Column name AD_User_ID */
    public static final String COLUMNNAME_AD_User_ID = "AD_User_ID";
	public void setAD_User_ID (int AD_User_ID);
	public int getAD_User_ID();
	public org.compiere.model.I_AD_User getAD_User() throws RuntimeException;

    /** Column name CertificateName */
    public static final String COLUMNNAME_CertificateName = "CertificateName";
	public void setCertificateName (String CertificateName);
	public String getCertificateName();

    /** Column name PersonnelRole */
    public static final String COLUMNNAME_PersonnelRole = "PersonnelRole";
	public void setPersonnelRole (String PersonnelRole);
	public String getPersonnelRole();

    /** Column name CompanyName */
    public static final String COLUMNNAME_CompanyName = "CompanyName";
	public void setCompanyName (String CompanyName);
	public String getCompanyName();

    /** Column name CertificateNo */
    public static final String COLUMNNAME_CertificateNo = "CertificateNo";
	public void setCertificateNo (String CertificateNo);
	public String getCertificateNo();

    /** Column name CertificateExpiry */
    public static final String COLUMNNAME_CertificateExpiry = "CertificateExpiry";
	public void setCertificateExpiry (Timestamp CertificateExpiry);
	public Timestamp getCertificateExpiry();

    /** Column name Note */
    public static final String COLUMNNAME_Note = "Note";
	public void setNote (String Note);
	public String getNote();
}
