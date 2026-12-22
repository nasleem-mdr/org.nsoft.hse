/** Model interface untuk HSE_Overdue_V (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_Overdue_V
{
    /** TableName=HSE_Overdue_V */
    public static final String Table_Name = "HSE_Overdue_V";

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

    /** Column name HSE_Overdue_V_ID */
    public static final String COLUMNNAME_HSE_Overdue_V_ID = "HSE_Overdue_V_ID";
	public void setHSE_Overdue_V_ID (int HSE_Overdue_V_ID);
	public int getHSE_Overdue_V_ID();

    /** Column name DocumentNo */
    public static final String COLUMNNAME_DocumentNo = "DocumentNo";
	public void setDocumentNo (String DocumentNo);
	public String getDocumentNo();

    /** Column name Finding */
    public static final String COLUMNNAME_Finding = "Finding";
	public void setFinding (String Finding);
	public String getFinding();

    /** Column name PIC_ID */
    public static final String COLUMNNAME_PIC_ID = "PIC_ID";
	public void setPIC_ID (int PIC_ID);
	public int getPIC_ID();
	public org.compiere.model.I_AD_User getPIC() throws RuntimeException;

    /** Column name DueDate */
    public static final String COLUMNNAME_DueDate = "DueDate";
	public void setDueDate (Timestamp DueDate);
	public Timestamp getDueDate();

    /** Column name DaysOverdue */
    public static final String COLUMNNAME_DaysOverdue = "DaysOverdue";
	public void setDaysOverdue (int DaysOverdue);
	public int getDaysOverdue();

    /** Column name HSEStatus */
    public static final String COLUMNNAME_HSEStatus = "HSEStatus";
	public void setHSEStatus (String HSEStatus);
	public String getHSEStatus();
}
