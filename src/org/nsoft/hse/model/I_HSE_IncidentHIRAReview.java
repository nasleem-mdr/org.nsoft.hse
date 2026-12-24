/** Model interface untuk HSE_IncidentHIRAReview (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.KeyNamePair;

@SuppressWarnings("all")
public interface I_HSE_IncidentHIRAReview
{
    /** TableName=HSE_IncidentHIRAReview */
    public static final String Table_Name = "HSE_IncidentHIRAReview";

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

    /** Column name HSE_IncidentHIRAReview_ID */
    public static final String COLUMNNAME_HSE_IncidentHIRAReview_ID = "HSE_IncidentHIRAReview_ID";
	public void setHSE_IncidentHIRAReview_ID (int HSE_IncidentHIRAReview_ID);
	public int getHSE_IncidentHIRAReview_ID();

    /** Column name HSE_IncidentHIRAReview_UU */
    public static final String COLUMNNAME_HSE_IncidentHIRAReview_UU = "HSE_IncidentHIRAReview_UU";
	public void setHSE_IncidentHIRAReview_UU (String HSE_IncidentHIRAReview_UU);
	public String getHSE_IncidentHIRAReview_UU();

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

    /** Column name WorkStep */
    public static final String COLUMNNAME_WorkStep = "WorkStep";
	public void setWorkStep (String WorkStep);
	public String getWorkStep();

    /** Column name Hazard */
    public static final String COLUMNNAME_Hazard = "Hazard";
	public void setHazard (String Hazard);
	public String getHazard();

    /** Column name ExistingControl */
    public static final String COLUMNNAME_ExistingControl = "ExistingControl";
	public void setExistingControl (String ExistingControl);
	public String getExistingControl();

    /** Column name ControlMeasure */
    public static final String COLUMNNAME_ControlMeasure = "ControlMeasure";
	public void setControlMeasure (String ControlMeasure);
	public String getControlMeasure();

    /** Column name ReviewResult */
    public static final String COLUMNNAME_ReviewResult = "ReviewResult";
	public void setReviewResult (String ReviewResult);
	public String getReviewResult();

    /** Column name Note */
    public static final String COLUMNNAME_Note = "Note";
	public void setNote (String Note);
	public String getNote();
}
