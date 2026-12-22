/** Model interface untuk HSE_KPI_V (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_KPI_V
{
    /** TableName=HSE_KPI_V */
    public static final String Table_Name = "HSE_KPI_V";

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

    /** Column name HSE_KPI_V_ID */
    public static final String COLUMNNAME_HSE_KPI_V_ID = "HSE_KPI_V_ID";
	public void setHSE_KPI_V_ID (int HSE_KPI_V_ID);
	public int getHSE_KPI_V_ID();

    /** Column name DateDoc */
    public static final String COLUMNNAME_DateDoc = "DateDoc";
	public void setDateDoc (Timestamp DateDoc);
	public Timestamp getDateDoc();

    /** Column name IncidentCount */
    public static final String COLUMNNAME_IncidentCount = "IncidentCount";
	public void setIncidentCount (BigDecimal IncidentCount);
	public BigDecimal getIncidentCount();

    /** Column name RecordableCount */
    public static final String COLUMNNAME_RecordableCount = "RecordableCount";
	public void setRecordableCount (BigDecimal RecordableCount);
	public BigDecimal getRecordableCount();

    /** Column name LostTimeCount */
    public static final String COLUMNNAME_LostTimeCount = "LostTimeCount";
	public void setLostTimeCount (BigDecimal LostTimeCount);
	public BigDecimal getLostTimeCount();

    /** Column name NearMissCount */
    public static final String COLUMNNAME_NearMissCount = "NearMissCount";
	public void setNearMissCount (BigDecimal NearMissCount);
	public BigDecimal getNearMissCount();

    /** Column name SeoCount */
    public static final String COLUMNNAME_SeoCount = "SeoCount";
	public void setSeoCount (BigDecimal SeoCount);
	public BigDecimal getSeoCount();

    /** Column name SeoReporterCount */
    public static final String COLUMNNAME_SeoReporterCount = "SeoReporterCount";
	public void setSeoReporterCount (BigDecimal SeoReporterCount);
	public BigDecimal getSeoReporterCount();

    /** Column name SeoClosedCount */
    public static final String COLUMNNAME_SeoClosedCount = "SeoClosedCount";
	public void setSeoClosedCount (BigDecimal SeoClosedCount);
	public BigDecimal getSeoClosedCount();

    /** Column name CapaCount */
    public static final String COLUMNNAME_CapaCount = "CapaCount";
	public void setCapaCount (BigDecimal CapaCount);
	public BigDecimal getCapaCount();

    /** Column name CapaClosedCount */
    public static final String COLUMNNAME_CapaClosedCount = "CapaClosedCount";
	public void setCapaClosedCount (BigDecimal CapaClosedCount);
	public BigDecimal getCapaClosedCount();

    /** Column name ManHours */
    public static final String COLUMNNAME_ManHours = "ManHours";
	public void setManHours (BigDecimal ManHours);
	public BigDecimal getManHours();

    /** Column name TRIR */
    public static final String COLUMNNAME_TRIR = "TRIR";
	public void setTRIR (BigDecimal TRIR);
	public BigDecimal getTRIR();

    /** Column name LTIFR */
    public static final String COLUMNNAME_LTIFR = "LTIFR";
	public void setLTIFR (BigDecimal LTIFR);
	public BigDecimal getLTIFR();

    /** Column name SeoClosureRate */
    public static final String COLUMNNAME_SeoClosureRate = "SeoClosureRate";
	public void setSeoClosureRate (BigDecimal SeoClosureRate);
	public BigDecimal getSeoClosureRate();

    /** Column name CapaClosureRate */
    public static final String COLUMNNAME_CapaClosureRate = "CapaClosureRate";
	public void setCapaClosureRate (BigDecimal CapaClosureRate);
	public BigDecimal getCapaClosureRate();
}
