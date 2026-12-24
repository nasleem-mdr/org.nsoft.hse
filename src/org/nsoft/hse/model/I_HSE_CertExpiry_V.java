/** Model interface untuk HSE_CertExpiry_V (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_CertExpiry_V
{
    /** TableName=HSE_CertExpiry_V */
    public static final String Table_Name = "HSE_CertExpiry_V";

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

    /** Column name HSE_CertExpiry_V_ID */
    public static final String COLUMNNAME_HSE_CertExpiry_V_ID = "HSE_CertExpiry_V_ID";
	public void setHSE_CertExpiry_V_ID (int HSE_CertExpiry_V_ID);
	public int getHSE_CertExpiry_V_ID();

    /** Column name CertSource */
    public static final String COLUMNNAME_CertSource = "CertSource";
	public void setCertSource (String CertSource);
	public String getCertSource();

    /** Column name Record_ID */
    public static final String COLUMNNAME_Record_ID = "Record_ID";
	public void setRecord_ID (int Record_ID);
	public int getRecord_ID();

    /** Column name Name */
    public static final String COLUMNNAME_Name = "Name";
	public void setName (String Name);
	public String getName();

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

    /** Column name DaysRemaining */
    public static final String COLUMNNAME_DaysRemaining = "DaysRemaining";
	public void setDaysRemaining (int DaysRemaining);
	public int getDaysRemaining();

    /** Column name CertStatus */
    public static final String COLUMNNAME_CertStatus = "CertStatus";
	public void setCertStatus (String CertStatus);
	public String getCertStatus();

    /** Column name PermitType */
    public static final String COLUMNNAME_PermitType = "PermitType";
	public void setPermitType (String PermitType);
	public String getPermitType();

    /** Column name DocumentNo */
    public static final String COLUMNNAME_DocumentNo = "DocumentNo";
	public void setDocumentNo (String DocumentNo);
	public String getDocumentNo();
}
