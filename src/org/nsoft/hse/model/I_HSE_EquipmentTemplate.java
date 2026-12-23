/** Model interface untuk HSE_EquipmentTemplate (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_EquipmentTemplate
{
    /** TableName=HSE_EquipmentTemplate */
    public static final String Table_Name = "HSE_EquipmentTemplate";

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

    /** Column name HSE_EquipmentTemplate_ID */
    public static final String COLUMNNAME_HSE_EquipmentTemplate_ID = "HSE_EquipmentTemplate_ID";
	public void setHSE_EquipmentTemplate_ID (int HSE_EquipmentTemplate_ID);
	public int getHSE_EquipmentTemplate_ID();

    /** Column name HSE_EquipmentTemplate_UU */
    public static final String COLUMNNAME_HSE_EquipmentTemplate_UU = "HSE_EquipmentTemplate_UU";
	public void setHSE_EquipmentTemplate_UU (String HSE_EquipmentTemplate_UU);
	public String getHSE_EquipmentTemplate_UU();

    /** Column name PermitType */
    public static final String COLUMNNAME_PermitType = "PermitType";
	public void setPermitType (String PermitType);
	public String getPermitType();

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
}
