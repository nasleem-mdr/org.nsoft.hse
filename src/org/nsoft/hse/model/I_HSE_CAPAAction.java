/** Model interface untuk HSE_CAPAAction (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_CAPAAction
{
    /** TableName=HSE_CAPAAction */
    public static final String Table_Name = "HSE_CAPAAction";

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

    /** Column name HSE_CAPAAction_ID */
    public static final String COLUMNNAME_HSE_CAPAAction_ID = "HSE_CAPAAction_ID";
	public void setHSE_CAPAAction_ID (int HSE_CAPAAction_ID);
	public int getHSE_CAPAAction_ID();

    /** Column name HSE_CAPAAction_UU */
    public static final String COLUMNNAME_HSE_CAPAAction_UU = "HSE_CAPAAction_UU";
	public void setHSE_CAPAAction_UU (String HSE_CAPAAction_UU);
	public String getHSE_CAPAAction_UU();

    /** Column name HSE_CAPA_ID */
    public static final String COLUMNNAME_HSE_CAPA_ID = "HSE_CAPA_ID";
	public void setHSE_CAPA_ID (int HSE_CAPA_ID);
	public int getHSE_CAPA_ID();
	/** Mengembalikan instance M* (lewat HSEModelFactory). */
	public PO getHSE_CAPA() throws RuntimeException;

    /** Column name SeqNo */
    public static final String COLUMNNAME_SeqNo = "SeqNo";
	public void setSeqNo (int SeqNo);
	public int getSeqNo();

    /** Column name Name */
    public static final String COLUMNNAME_Name = "Name";
	public void setName (String Name);
	public String getName();

    /** Column name DueDate */
    public static final String COLUMNNAME_DueDate = "DueDate";
	public void setDueDate (Timestamp DueDate);
	public Timestamp getDueDate();

    /** Column name IsDone */
    public static final String COLUMNNAME_IsDone = "IsDone";
	public void setIsDone (boolean IsDone);
	public boolean isDone();
}
