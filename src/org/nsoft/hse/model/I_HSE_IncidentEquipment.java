/** Model interface untuk HSE_IncidentEquipment (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_IncidentEquipment
{
    /** TableName=HSE_IncidentEquipment */
    public static final String Table_Name = "HSE_IncidentEquipment";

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

    /** Column name HSE_IncidentEquipment_ID */
    public static final String COLUMNNAME_HSE_IncidentEquipment_ID = "HSE_IncidentEquipment_ID";
	public void setHSE_IncidentEquipment_ID (int HSE_IncidentEquipment_ID);
	public int getHSE_IncidentEquipment_ID();

    /** Column name HSE_IncidentEquipment_UU */
    public static final String COLUMNNAME_HSE_IncidentEquipment_UU = "HSE_IncidentEquipment_UU";
	public void setHSE_IncidentEquipment_UU (String HSE_IncidentEquipment_UU);
	public String getHSE_IncidentEquipment_UU();

    /** Column name HSE_Incident_ID */
    public static final String COLUMNNAME_HSE_Incident_ID = "HSE_Incident_ID";
	public void setHSE_Incident_ID (int HSE_Incident_ID);
	public int getHSE_Incident_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_Incident() throws RuntimeException;

    /** Column name SeqNo */
    public static final String COLUMNNAME_SeqNo = "SeqNo";
	public void setSeqNo (int SeqNo);
	public int getSeqNo();

    /** Column name Name */
    public static final String COLUMNNAME_Name = "Name";
	public void setName (String Name);
	public String getName();

    /** Column name IsCertificateRequired */
    public static final String COLUMNNAME_IsCertificateRequired = "IsCertificateRequired";
	public void setIsCertificateRequired (boolean IsCertificateRequired);
	public boolean isCertificateRequired();

    /** Column name IsCertified */
    public static final String COLUMNNAME_IsCertified = "IsCertified";
	public void setIsCertified (boolean IsCertified);
	public boolean isCertified();

    /** Column name CertificateNo */
    public static final String COLUMNNAME_CertificateNo = "CertificateNo";
	public void setCertificateNo (String CertificateNo);
	public String getCertificateNo();

    /** Column name CertificateExpiry */
    public static final String COLUMNNAME_CertificateExpiry = "CertificateExpiry";
	public void setCertificateExpiry (Timestamp CertificateExpiry);
	public Timestamp getCertificateExpiry();

    /** Column name IsInvolved */
    public static final String COLUMNNAME_IsInvolved = "IsInvolved";
	public void setIsInvolved (boolean IsInvolved);
	public boolean isInvolved();

    /** Column name Note */
    public static final String COLUMNNAME_Note = "Note";
	public void setNote (String Note);
	public String getNote();
}
