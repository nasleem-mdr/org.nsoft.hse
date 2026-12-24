/** Model interface untuk HSE_Equipment (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_Equipment
{
    /** TableName=HSE_Equipment */
    public static final String Table_Name = "HSE_Equipment";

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

    /** Column name HSE_Equipment_ID */
    public static final String COLUMNNAME_HSE_Equipment_ID = "HSE_Equipment_ID";
	public void setHSE_Equipment_ID (int HSE_Equipment_ID);
	public int getHSE_Equipment_ID();

    /** Column name HSE_Equipment_UU */
    public static final String COLUMNNAME_HSE_Equipment_UU = "HSE_Equipment_UU";
	public void setHSE_Equipment_UU (String HSE_Equipment_UU);
	public String getHSE_Equipment_UU();

    /** Column name Value */
    public static final String COLUMNNAME_Value = "Value";
	public void setValue (String Value);
	public String getValue();

    /** Column name Name */
    public static final String COLUMNNAME_Name = "Name";
	public void setName (String Name);
	public String getName();

    /** Column name IsCertificateRequired */
    public static final String COLUMNNAME_IsCertificateRequired = "IsCertificateRequired";
	public void setIsCertificateRequired (boolean IsCertificateRequired);
	public boolean isCertificateRequired();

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

    /** Column name Description */
    public static final String COLUMNNAME_Description = "Description";
	public void setDescription (String Description);
	public String getDescription();

    /** Column name IsOutOfService */
    public static final String COLUMNNAME_IsOutOfService = "IsOutOfService";
	public void setIsOutOfService (boolean IsOutOfService);
	public boolean isOutOfService();
}
