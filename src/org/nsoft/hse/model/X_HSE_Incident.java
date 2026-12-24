/** Model PO untuk HSE_Incident (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_Incident extends PO implements I_HSE_Incident, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_Incident (Properties ctx, int HSE_Incident_ID, String trxName)
	{
		super (ctx, HSE_Incident_ID, trxName);
	}

	public X_HSE_Incident (Properties ctx, String HSE_Incident_UU, String trxName)
	{
		super (ctx, HSE_Incident_UU, trxName);
	}

	public X_HSE_Incident (Properties ctx, ResultSet rs, String trxName)
	{
		super (ctx, rs, trxName);
	}

	@Override
	protected int get_AccessLevel()
	{
		return accessLevel.intValue();
	}

	@Override
	protected POInfo initPO (Properties ctx)
	{
		return POInfo.getPOInfo (ctx, Table_ID, get_TrxName());
	}

	@Override
	public String toString()
	{
		return "X_HSE_Incident[" + get_ID() + "]";
	}

	@Override
	public void setHSE_Incident_ID (int HSE_Incident_ID)
	{
		if (HSE_Incident_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, Integer.valueOf(HSE_Incident_ID));
	}

	@Override
	public int getHSE_Incident_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_Incident_ID);
	}

	@Override
	public void setHSE_Incident_UU (String HSE_Incident_UU)
	{
		set_Value (COLUMNNAME_HSE_Incident_UU, HSE_Incident_UU);
	}

	@Override
	public String getHSE_Incident_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_Incident_UU);
	}

	@Override
	public void setDocumentNo (String DocumentNo)
	{
		set_Value (COLUMNNAME_DocumentNo, DocumentNo);
	}

	@Override
	public String getDocumentNo()
	{
		return (String)get_Value(COLUMNNAME_DocumentNo);
	}

	@Override
	public void setDateDoc (Timestamp DateDoc)
	{
		set_Value (COLUMNNAME_DateDoc, DateDoc);
	}

	@Override
	public Timestamp getDateDoc()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateDoc);
	}

	// Reference list HSE_IncidentStatus
	/** Reported = RP */
	public static final String HSESTATUS_Reported = "RP";
	/** Initial Assessment = AS */
	public static final String HSESTATUS_InitialAssessment = "AS";
	/** Investigation = IN */
	public static final String HSESTATUS_Investigation = "IN";
	/** Action Open = AO */
	public static final String HSESTATUS_ActionOpen = "AO";
	/** Verification = VF */
	public static final String HSESTATUS_Verification = "VF";
	/** Menunggu Approval = PA */
	public static final String HSESTATUS_MenungguApproval = "PA";
	/** Closed = CL */
	public static final String HSESTATUS_Closed = "CL";

	@Override
	public void setHSEStatus (String HSEStatus)
	{
		set_Value (COLUMNNAME_HSEStatus, HSEStatus);
	}

	@Override
	public String getHSEStatus()
	{
		return (String)get_Value(COLUMNNAME_HSEStatus);
	}

	@Override
	public void setEventDate (Timestamp EventDate)
	{
		set_Value (COLUMNNAME_EventDate, EventDate);
	}

	@Override
	public Timestamp getEventDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_EventDate);
	}

	// Reference list HSE_Classification
	/** Injury / Illness = IJ */
	public static final String CLASSIFICATION_InjuryIllness = "IJ";
	/** Near Miss = NM */
	public static final String CLASSIFICATION_NearMiss = "NM";
	/** Property Damage = PD */
	public static final String CLASSIFICATION_PropertyDamage = "PD";
	/** Environmental = EN */
	public static final String CLASSIFICATION_Environmental = "EN";
	/** Unsafe Act / Condition = UA */
	public static final String CLASSIFICATION_UnsafeActCondition = "UA";

	@Override
	public void setClassification (String Classification)
	{
		set_Value (COLUMNNAME_Classification, Classification);
	}

	@Override
	public String getClassification()
	{
		return (String)get_Value(COLUMNNAME_Classification);
	}

	@Override
	public void setIsRecordable (boolean IsRecordable)
	{
		set_Value (COLUMNNAME_IsRecordable, Boolean.valueOf(IsRecordable));
	}

	@Override
	public boolean isRecordable()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsRecordable);
	}

	@Override
	public void setIsLostTime (boolean IsLostTime)
	{
		set_Value (COLUMNNAME_IsLostTime, Boolean.valueOf(IsLostTime));
	}

	@Override
	public boolean isLostTime()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsLostTime);
	}

	@Override
	public void setWorkLocation (String WorkLocation)
	{
		set_Value (COLUMNNAME_WorkLocation, WorkLocation);
	}

	@Override
	public String getWorkLocation()
	{
		return (String)get_Value(COLUMNNAME_WorkLocation);
	}

	@Override
	public void setHSE_WorkReference_ID (int HSE_WorkReference_ID)
	{
		if (HSE_WorkReference_ID < 1)
			set_Value (COLUMNNAME_HSE_WorkReference_ID, null);
		else
			set_Value (COLUMNNAME_HSE_WorkReference_ID, Integer.valueOf(HSE_WorkReference_ID));
	}

	@Override
	public int getHSE_WorkReference_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_WorkReference_ID);
	}

	@Override
	public PO getHSE_WorkReference() throws RuntimeException
	{
		if (getHSE_WorkReference_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_WorkReference")
			.getPO(getHSE_WorkReference_ID(), get_TrxName());
	}

	@Override
	public void setHSE_SEO_ID (int HSE_SEO_ID)
	{
		if (HSE_SEO_ID < 1)
			set_Value (COLUMNNAME_HSE_SEO_ID, null);
		else
			set_Value (COLUMNNAME_HSE_SEO_ID, Integer.valueOf(HSE_SEO_ID));
	}

	@Override
	public int getHSE_SEO_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_SEO_ID);
	}

	@Override
	public PO getHSE_SEO() throws RuntimeException
	{
		if (getHSE_SEO_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_SEO")
			.getPO(getHSE_SEO_ID(), get_TrxName());
	}

	@Override
	public void setDescription (String Description)
	{
		set_Value (COLUMNNAME_Description, Description);
	}

	@Override
	public String getDescription()
	{
		return (String)get_Value(COLUMNNAME_Description);
	}

	@Override
	public void setImmediateAction (String ImmediateAction)
	{
		set_Value (COLUMNNAME_ImmediateAction, ImmediateAction);
	}

	@Override
	public String getImmediateAction()
	{
		return (String)get_Value(COLUMNNAME_ImmediateAction);
	}

	@Override
	public void setActualImpact (String ActualImpact)
	{
		set_Value (COLUMNNAME_ActualImpact, ActualImpact);
	}

	@Override
	public String getActualImpact()
	{
		return (String)get_Value(COLUMNNAME_ActualImpact);
	}

	@Override
	public void setPotentialImpact (String PotentialImpact)
	{
		set_Value (COLUMNNAME_PotentialImpact, PotentialImpact);
	}

	@Override
	public String getPotentialImpact()
	{
		return (String)get_Value(COLUMNNAME_PotentialImpact);
	}

	@Override
	public void setClosedBy_ID (int ClosedBy_ID)
	{
		if (ClosedBy_ID < 1)
			set_Value (COLUMNNAME_ClosedBy_ID, null);
		else
			set_Value (COLUMNNAME_ClosedBy_ID, Integer.valueOf(ClosedBy_ID));
	}

	@Override
	public int getClosedBy_ID()
	{
		return get_ValueAsInt(COLUMNNAME_ClosedBy_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getClosedBy() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getClosedBy_ID(), get_TrxName());
	}

	@Override
	public void setDateClosed (Timestamp DateClosed)
	{
		set_Value (COLUMNNAME_DateClosed, DateClosed);
	}

	@Override
	public Timestamp getDateClosed()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateClosed);
	}

	@Override
	public void setCreateCAPA (String CreateCAPA)
	{
		set_Value (COLUMNNAME_CreateCAPA, CreateCAPA);
	}

	@Override
	public String getCreateCAPA()
	{
		return (String)get_Value(COLUMNNAME_CreateCAPA);
	}

	@Override
	public void setStatusNote (String StatusNote)
	{
		set_Value (COLUMNNAME_StatusNote, StatusNote);
	}

	@Override
	public String getStatusNote()
	{
		return (String)get_Value(COLUMNNAME_StatusNote);
	}

	@Override
	public void setProcessing (String Processing)
	{
		set_Value (COLUMNNAME_Processing, Processing);
	}

	@Override
	public String getProcessing()
	{
		return (String)get_Value(COLUMNNAME_Processing);
	}

	/** Drafted = DR */
	public static final String DOCSTATUS_Drafted = "DR";
	/** InProgress = IP */
	public static final String DOCSTATUS_Inprogress = "IP";
	/** Completed = CO */
	public static final String DOCSTATUS_Completed = "CO";
	/** NotApproved = NA */
	public static final String DOCSTATUS_Notapproved = "NA";
	/** Invalid = IN */
	public static final String DOCSTATUS_Invalid = "IN";
	/** Voided = VO */
	public static final String DOCSTATUS_Voided = "VO";
	/** Closed = CL */
	public static final String DOCSTATUS_Closed = "CL";

	@Override
	public void setDocStatus (String DocStatus)
	{
		set_Value (COLUMNNAME_DocStatus, DocStatus);
	}

	@Override
	public String getDocStatus()
	{
		return (String)get_Value(COLUMNNAME_DocStatus);
	}

	@Override
	public void setApprovalStep (int ApprovalStep)
	{
		set_Value (COLUMNNAME_ApprovalStep, Integer.valueOf(ApprovalStep));
	}

	@Override
	public int getApprovalStep()
	{
		return get_ValueAsInt(COLUMNNAME_ApprovalStep);
	}

	@Override
	public void setIsApproved (boolean IsApproved)
	{
		set_Value (COLUMNNAME_IsApproved, Boolean.valueOf(IsApproved));
	}

	@Override
	public boolean isApproved()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsApproved);
	}

	@Override
	public void setProcessed (boolean Processed)
	{
		set_Value (COLUMNNAME_Processed, Boolean.valueOf(Processed));
	}

	@Override
	public boolean isProcessed()
	{
		return get_ValueAsBoolean(COLUMNNAME_Processed);
	}

	@Override
	public void setApprovedBy_ID (int ApprovedBy_ID)
	{
		if (ApprovedBy_ID < 1)
			set_Value (COLUMNNAME_ApprovedBy_ID, null);
		else
			set_Value (COLUMNNAME_ApprovedBy_ID, Integer.valueOf(ApprovedBy_ID));
	}

	@Override
	public int getApprovedBy_ID()
	{
		return get_ValueAsInt(COLUMNNAME_ApprovedBy_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getApprovedBy() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getApprovedBy_ID(), get_TrxName());
	}

	@Override
	public void setDateApproved (Timestamp DateApproved)
	{
		set_Value (COLUMNNAME_DateApproved, DateApproved);
	}

	@Override
	public Timestamp getDateApproved()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateApproved);
	}

	/** Complete = CO */
	public static final String DOCACTION_Complete = "CO";
	/** Prepare = PR */
	public static final String DOCACTION_Prepare = "PR";
	/** Close = CL */
	public static final String DOCACTION_Close = "CL";
	/** Void = VO */
	public static final String DOCACTION_Void = "VO";
	/** None = -- */
	public static final String DOCACTION_None = "--";

	@Override
	public void setDocAction (String DocAction)
	{
		set_Value (COLUMNNAME_DocAction, DocAction);
	}

	@Override
	public String getDocAction()
	{
		return (String)get_Value(COLUMNNAME_DocAction);
	}

	@Override
	public void setHSE_Permit_ID (int HSE_Permit_ID)
	{
		if (HSE_Permit_ID < 1)
			set_Value (COLUMNNAME_HSE_Permit_ID, null);
		else
			set_Value (COLUMNNAME_HSE_Permit_ID, Integer.valueOf(HSE_Permit_ID));
	}

	@Override
	public int getHSE_Permit_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_Permit_ID);
	}

	@Override
	public PO getHSE_Permit() throws RuntimeException
	{
		if (getHSE_Permit_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_Permit")
			.getPO(getHSE_Permit_ID(), get_TrxName());
	}

	@Override
	public void setPermitExceptionReason (String PermitExceptionReason)
	{
		set_Value (COLUMNNAME_PermitExceptionReason, PermitExceptionReason);
	}

	@Override
	public String getPermitExceptionReason()
	{
		return (String)get_Value(COLUMNNAME_PermitExceptionReason);
	}

	@Override
	public void setLoadPermitData (String LoadPermitData)
	{
		set_Value (COLUMNNAME_LoadPermitData, LoadPermitData);
	}

	@Override
	public String getLoadPermitData()
	{
		return (String)get_Value(COLUMNNAME_LoadPermitData);
	}

	@Override
	public void setHSE_HIRA_ID (int HSE_HIRA_ID)
	{
		if (HSE_HIRA_ID < 1)
			set_Value (COLUMNNAME_HSE_HIRA_ID, null);
		else
			set_Value (COLUMNNAME_HSE_HIRA_ID, Integer.valueOf(HSE_HIRA_ID));
	}

	@Override
	public int getHSE_HIRA_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_HIRA_ID);
	}

	@Override
	public PO getHSE_HIRA() throws RuntimeException
	{
		if (getHSE_HIRA_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_HIRA")
			.getPO(getHSE_HIRA_ID(), get_TrxName());
	}

	@Override
	public void setIsHazardMissing (boolean IsHazardMissing)
	{
		set_Value (COLUMNNAME_IsHazardMissing, Boolean.valueOf(IsHazardMissing));
	}

	@Override
	public boolean isHazardMissing()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsHazardMissing);
	}

	@Override
	public void setMissingHazard (String MissingHazard)
	{
		set_Value (COLUMNNAME_MissingHazard, MissingHazard);
	}

	@Override
	public String getMissingHazard()
	{
		return (String)get_Value(COLUMNNAME_MissingHazard);
	}
}
