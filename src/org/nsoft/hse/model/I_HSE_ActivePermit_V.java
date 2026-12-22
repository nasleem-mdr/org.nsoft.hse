/** Model interface untuk HSE_ActivePermit_V (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_ActivePermit_V
{
    /** TableName=HSE_ActivePermit_V */
    public static final String Table_Name = "HSE_ActivePermit_V";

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

    /** Column name HSE_ActivePermit_V_ID */
    public static final String COLUMNNAME_HSE_ActivePermit_V_ID = "HSE_ActivePermit_V_ID";
	public void setHSE_ActivePermit_V_ID (int HSE_ActivePermit_V_ID);
	public int getHSE_ActivePermit_V_ID();

    /** Column name DocumentNo */
    public static final String COLUMNNAME_DocumentNo = "DocumentNo";
	public void setDocumentNo (String DocumentNo);
	public String getDocumentNo();

    /** Column name PermitType */
    public static final String COLUMNNAME_PermitType = "PermitType";
	public void setPermitType (String PermitType);
	public String getPermitType();

    /** Column name WorkLocation */
    public static final String COLUMNNAME_WorkLocation = "WorkLocation";
	public void setWorkLocation (String WorkLocation);
	public String getWorkLocation();

    /** Column name WorkSupervisor_ID */
    public static final String COLUMNNAME_WorkSupervisor_ID = "WorkSupervisor_ID";
	public void setWorkSupervisor_ID (int WorkSupervisor_ID);
	public int getWorkSupervisor_ID();
	public org.compiere.model.I_AD_User getWorkSupervisor() throws RuntimeException;

    /** Column name StartTime */
    public static final String COLUMNNAME_StartTime = "StartTime";
	public void setStartTime (Timestamp StartTime);
	public Timestamp getStartTime();

    /** Column name EndTime */
    public static final String COLUMNNAME_EndTime = "EndTime";
	public void setEndTime (Timestamp EndTime);
	public Timestamp getEndTime();
}
