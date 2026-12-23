/** Model PO untuk HSE_Permit (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_Permit extends PO implements I_HSE_Permit, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_Permit (Properties ctx, int HSE_Permit_ID, String trxName)
	{
		super (ctx, HSE_Permit_ID, trxName);
	}

	public X_HSE_Permit (Properties ctx, String HSE_Permit_UU, String trxName)
	{
		super (ctx, HSE_Permit_UU, trxName);
	}

	public X_HSE_Permit (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_Permit[" + get_ID() + "]";
	}

	@Override
	public void setHSE_Permit_ID (int HSE_Permit_ID)
	{
		if (HSE_Permit_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Permit_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Permit_ID, Integer.valueOf(HSE_Permit_ID));
	}

	@Override
	public int getHSE_Permit_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_Permit_ID);
	}

	@Override
	public void setHSE_Permit_UU (String HSE_Permit_UU)
	{
		set_Value (COLUMNNAME_HSE_Permit_UU, HSE_Permit_UU);
	}

	@Override
	public String getHSE_Permit_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_Permit_UU);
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

	// Reference list HSE_PermitStatus
	/** Draft = DR */
	public static final String HSESTATUS_Draft = "DR";
	/** Menunggu Review HSE = SB */
	public static final String HSESTATUS_MenungguReviewHse = "SB";
	/** Menunggu Authorized Person = RV */
	public static final String HSESTATUS_MenungguAuthorizedPerson = "RV";
	/** Active = AC */
	public static final String HSESTATUS_Active = "AC";
	/** Suspended = SP */
	public static final String HSESTATUS_Suspended = "SP";
	/** Expired = EX */
	public static final String HSESTATUS_Expired = "EX";
	/** Closure Review = CR */
	public static final String HSESTATUS_ClosureReview = "CR";
	/** Closed = CL */
	public static final String HSESTATUS_Closed = "CL";
	/** Void = VO */
	public static final String HSESTATUS_Void = "VO";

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

	// Reference list HSE_PermitType
	/** Hot Work = HW */
	public static final String PERMITTYPE_HotWork = "HW";
	/** Cold Work = CW */
	public static final String PERMITTYPE_ColdWork = "CW";
	/** Work at Height = WH */
	public static final String PERMITTYPE_WorkatHeight = "WH";
	/** Confined Space = CS */
	public static final String PERMITTYPE_ConfinedSpace = "CS";
	/** Electrical / LOTO = EL */
	public static final String PERMITTYPE_ElectricalLOTO = "EL";
	/** Excavation = EX */
	public static final String PERMITTYPE_Excavation = "EX";
	/** Lifting Operation = LF */
	public static final String PERMITTYPE_LiftingOperation = "LF";
	/** General Work = GW */
	public static final String PERMITTYPE_GeneralWork = "GW";

	@Override
	public void setPermitType (String PermitType)
	{
		set_Value (COLUMNNAME_PermitType, PermitType);
	}

	@Override
	public String getPermitType()
	{
		return (String)get_Value(COLUMNNAME_PermitType);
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
	public void setHIRAExceptionReason (String HIRAExceptionReason)
	{
		set_Value (COLUMNNAME_HIRAExceptionReason, HIRAExceptionReason);
	}

	@Override
	public String getHIRAExceptionReason()
	{
		return (String)get_Value(COLUMNNAME_HIRAExceptionReason);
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
	public void setRequester_ID (int Requester_ID)
	{
		if (Requester_ID < 1)
			set_Value (COLUMNNAME_Requester_ID, null);
		else
			set_Value (COLUMNNAME_Requester_ID, Integer.valueOf(Requester_ID));
	}

	@Override
	public int getRequester_ID()
	{
		return get_ValueAsInt(COLUMNNAME_Requester_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getRequester() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getRequester_ID(), get_TrxName());
	}

	@Override
	public void setWorkSupervisor_ID (int WorkSupervisor_ID)
	{
		if (WorkSupervisor_ID < 1)
			set_Value (COLUMNNAME_WorkSupervisor_ID, null);
		else
			set_Value (COLUMNNAME_WorkSupervisor_ID, Integer.valueOf(WorkSupervisor_ID));
	}

	@Override
	public int getWorkSupervisor_ID()
	{
		return get_ValueAsInt(COLUMNNAME_WorkSupervisor_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getWorkSupervisor() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getWorkSupervisor_ID(), get_TrxName());
	}

	@Override
	public void setHSEOfficer_ID (int HSEOfficer_ID)
	{
		if (HSEOfficer_ID < 1)
			set_Value (COLUMNNAME_HSEOfficer_ID, null);
		else
			set_Value (COLUMNNAME_HSEOfficer_ID, Integer.valueOf(HSEOfficer_ID));
	}

	@Override
	public int getHSEOfficer_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSEOfficer_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getHSEOfficer() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getHSEOfficer_ID(), get_TrxName());
	}

	@Override
	public void setC_BPartner_ID (int C_BPartner_ID)
	{
		if (C_BPartner_ID < 1)
			set_Value (COLUMNNAME_C_BPartner_ID, null);
		else
			set_Value (COLUMNNAME_C_BPartner_ID, Integer.valueOf(C_BPartner_ID));
	}

	@Override
	public int getC_BPartner_ID()
	{
		return get_ValueAsInt(COLUMNNAME_C_BPartner_ID);
	}

	@Override
	public org.compiere.model.I_C_BPartner getC_BPartner() throws RuntimeException
	{
		return (org.compiere.model.I_C_BPartner)MTable.get(getCtx(), org.compiere.model.I_C_BPartner.Table_ID)
			.getPO(getC_BPartner_ID(), get_TrxName());
	}

	@Override
	public void setStartTime (Timestamp StartTime)
	{
		set_Value (COLUMNNAME_StartTime, StartTime);
	}

	@Override
	public Timestamp getStartTime()
	{
		return (Timestamp)get_Value(COLUMNNAME_StartTime);
	}

	@Override
	public void setEndTime (Timestamp EndTime)
	{
		set_Value (COLUMNNAME_EndTime, EndTime);
	}

	@Override
	public Timestamp getEndTime()
	{
		return (Timestamp)get_Value(COLUMNNAME_EndTime);
	}

	@Override
	public void setEquipment (String Equipment)
	{
		set_Value (COLUMNNAME_Equipment, Equipment);
	}

	@Override
	public String getEquipment()
	{
		return (String)get_Value(COLUMNNAME_Equipment);
	}

	@Override
	public void setPersonnel (String Personnel)
	{
		set_Value (COLUMNNAME_Personnel, Personnel);
	}

	@Override
	public String getPersonnel()
	{
		return (String)get_Value(COLUMNNAME_Personnel);
	}

	@Override
	public void setSimultaneousOps (String SimultaneousOps)
	{
		set_Value (COLUMNNAME_SimultaneousOps, SimultaneousOps);
	}

	@Override
	public String getSimultaneousOps()
	{
		return (String)get_Value(COLUMNNAME_SimultaneousOps);
	}

	@Override
	public void setPPE (String PPE)
	{
		set_Value (COLUMNNAME_PPE, PPE);
	}

	@Override
	public String getPPE()
	{
		return (String)get_Value(COLUMNNAME_PPE);
	}

	@Override
	public void setIsolation (String Isolation)
	{
		set_Value (COLUMNNAME_Isolation, Isolation);
	}

	@Override
	public String getIsolation()
	{
		return (String)get_Value(COLUMNNAME_Isolation);
	}

	@Override
	public void setGasTest (String GasTest)
	{
		set_Value (COLUMNNAME_GasTest, GasTest);
	}

	@Override
	public String getGasTest()
	{
		return (String)get_Value(COLUMNNAME_GasTest);
	}

	@Override
	public void setEmergencyPlan (String EmergencyPlan)
	{
		set_Value (COLUMNNAME_EmergencyPlan, EmergencyPlan);
	}

	@Override
	public String getEmergencyPlan()
	{
		return (String)get_Value(COLUMNNAME_EmergencyPlan);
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

	@Override
	public void setIsWorkAreaChecked (boolean IsWorkAreaChecked)
	{
		set_Value (COLUMNNAME_IsWorkAreaChecked, Boolean.valueOf(IsWorkAreaChecked));
	}

	@Override
	public boolean isWorkAreaChecked()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsWorkAreaChecked);
	}

	@Override
	public void setClosureNote (String ClosureNote)
	{
		set_Value (COLUMNNAME_ClosureNote, ClosureNote);
	}

	@Override
	public String getClosureNote()
	{
		return (String)get_Value(COLUMNNAME_ClosureNote);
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
}
