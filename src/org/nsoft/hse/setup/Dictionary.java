package org.nsoft.hse.setup;

import java.util.ArrayList;
import java.util.List;

/**
 * Definisi data HSE. Format kolom: Nama|Label|tipe[|flag]
 * tipe: sN string, t teks, i integer, n angka, d tanggal, dt tanggal-jam, y ya/tidak,
 *       l:Ref list, fk (TableDir, nama = <Tabel>_ID), ref:Ref (lookup dengan nama bebas), btn:ProcessValue
 * flag: M wajib, I identifier, R read-only, P parent link, D default (D=nilai)
 */
final class Dictionary {
	private Dictionary() {}

	record Table(String name, String label, boolean view, List<String> columns) {}
	record Tab(String table, String name, int level) {}
	record Window(String name, boolean readOnly, List<Tab> tabs) {}

	record Node(String value, String name, String responsible) {}
	/** skipColumn/skipValue: approval terakhir dilewati bila kolom bernilai tsb. */
	record Flow(String table, List<Node> approvals, String skipColumn, String skipValue) {}

	static final List<Flow> FLOWS = List.of(
		new Flow("HSE_WorkReference", List.of(new Node("HSE_WR_Review", "HSE Review", "HSE Officer")), null, null),
		new Flow("HSE_HIRA", List.of(new Node("HSE_HIRA_Review", "HSE Review", "HSE Officer"),
				new Node("HSE_HIRA_Manager", "HSE Manager Approval", "HSE Manager")), null, null),
		new Flow("HSE_JSA", List.of(new Node("HSE_JSA_Review", "HSE Review", "HSE Officer")), null, null),
		new Flow("HSE_Permit", List.of(new Node("HSE_PTW_Review", "HSE Review", "HSE Officer"),
				new Node("HSE_PTW_Authorize", "Authorized Person", "HSE Authorized Person")), null, null),
		new Flow("HSE_PermitChange", List.of(new Node("HSE_PTC_Review", "HSE Review", "HSE Officer"),
				new Node("HSE_PTC_Authorize", "Authorized Person", "HSE Authorized Person")), null, null),
		new Flow("HSE_Incident", List.of(new Node("HSE_INC_Close", "Closure Approval", "HSE Manager")), null, null),
		new Flow("HSE_CAPA", List.of(new Node("HSE_CAPA_Verify", "Verification", "HSE Officer")), null, null),
		new Flow("HSE_SEO", List.of(new Node("HSE_SEO_QC", "QC Review", "HSE QC Reviewer"),
				new Node("HSE_SEO_PIC", "PIC Approval", "HSE PIC")), "ObservationType", "PO"));

	/** Parameter proses Set Role: nama parameter, label = nama responsible. */
	static final String[][] ROLES = {
		{ "Officer_Role_ID", "HSE Officer" }, { "Manager_Role_ID", "HSE Manager" },
		{ "Authorized_Role_ID", "HSE Authorized Person" }, { "QC_Role_ID", "HSE QC Reviewer" } };

	/** Ref list: nama, lalu pasangan kode=label. */
	static final String[][] LISTS = {
		{ "HSE_SourceType", "PO=Purchase Order", "SO=Sales Order", "PJ=Project", "RQ=Request / Work Order", "IN=Internal", "MN=Manual" },
		{ "HSE_RiskLevel", "L=Low", "M=Medium", "H=High", "E=Extreme" },
		{ "HSE_JsaRisk", "L=Low", "M=Medium", "H=High" },
		{ "HSE_ControlType", "EL=Elimination", "SU=Substitution", "EN=Engineering", "AD=Administrative", "PP=PPE" },
		{ "HSE_PermitType", "HW=Hot Work", "CW=Cold Work", "WH=Work at Height", "CS=Confined Space", "EL=Electrical / LOTO",
				"EX=Excavation", "LF=Lifting Operation", "GW=General Work" },
		{ "HSE_Classification", "IJ=Injury / Illness", "NM=Near Miss", "PD=Property Damage", "EN=Environmental", "UA=Unsafe Act / Condition" },
		{ "HSE_PersonRole", "VI=Victim", "WT=Witness", "IV=Involved", "PT=PTW Personnel" },
		{ "HSE_ReviewResult", "NR=Not Relevant", "OK=Applied and Effective", "IE=Applied, Not Effective", "NI=Not Applied" },
		{ "HSE_ObservationType", "UA=Unsafe Act", "UC=Unsafe Condition", "PO=Positive Observation", "IM=Improvement", "NM=Near Miss" },
		{ "HSE_Category", "PP=PPE", "HK=Housekeeping", "EL=Electrical", "WH=Work at Height", "FR=Fire", "MC=Machine", "EV=Environment", "OT=Other" },
		{ "HSE_CapaSource", "SEO=SEO", "HIR=HIRA", "PTW=Permit", "INC=Incident", "AUD=Audit / Inspection" },
		{ "HSE_ActionType", "C=Corrective", "P=Preventive" },
		{ "HSE_ManHourSource", "AU=Automatic", "MN=Manual" },
		{ "HSE_Effectiveness", "EF=Effective", "PA=Partial", "NE=Not Effective" },
		{ "HSE_WrStatus", "DR=Draft", "RV=Awaiting HSE Review", "AP=Approved", "CL=Closed" },
		{ "HSE_HiraStatus", "DR=Draft", "IR=Awaiting HSE Review", "MG=Awaiting HSE Manager", "AP=Approved / Active", "OB=Obsolete" },
		{ "HSE_ChecklistSource", "TP=Template", "JS=JSA", "MN=Manual" },
		{ "HSE_JsaStatus", "DR=Draft", "RV=Awaiting HSE Review", "AP=Approved", "CL=Closed" },
		{ "HSE_PermitStatus", "DR=Draft", "SB=Awaiting HSE Review", "RV=Awaiting Authorized Person", "AC=Active",
				"SP=Suspended", "EX=Expired", "CR=Closure Review", "CL=Closed", "VO=Void" },
		{ "HSE_WeatherStatus", "WR=Early Warning", "UK=Unknown / Outdated", "NW=No Active Warning" },
		{ "HSE_IncidentStatus", "RP=Reported", "AS=Initial Assessment", "IN=Investigation", "AO=Action Open", "VF=Verification",
				"PA=Awaiting Approval", "CL=Closed" },
		{ "HSE_SeoStatus", "SB=Draft", "RV=Awaiting QC Review", "AS=Awaiting PIC", "IP=Follow Up", "CL=Closed" },
		{ "HSE_CapaStatus", "OP=Open", "AS=Assigned", "IP=In Progress", "PV=Pending Verification", "CL=Closed", "RO=Reopened" },
		// pilihan tombol Ubah Status
		{ "HSE_ChangeStatus", "DR=Draft", "SB=Awaiting HSE Review", "RV=Awaiting Authorized Person", "AP=Approved",
				"VO=Void" },
		{ "HSE_ChangeType", "EQ=Equipment", "PS=Personnel" },
		{ "HSE_ChangeAction", "RP=Replace", "AD=Add", "RM=Remove" },
		{ "HSE_CertSource", "PS=Personnel", "EQ=Equipment Master", "PE=Permit Equipment (Manual)" },
		{ "HSE_CertStatus", "NC=No Certificate", "ND=No Expiry Date", "EX=Expired", "C30=Expiring <= 30 Days",
				"C90=Expiring <= 90 Days", "OK=Valid" },
		{ "HSE_PermitAction", "SP=Suspend", "AC=Reactivate", "EX=Expired", "CR=Closure Review" },
		{ "HSE_IncidentAction", "AS=Initial Assessment", "IN=Investigation", "AO=Action Open", "VF=Verification" },
		{ "HSE_CapaAction", "AS=Assigned", "IP=In Progress" },
		{ "HSE_TableList", "HSE_HIRA=HIRA", "HSE_JSA=JSA", "HSE_Permit=Permit to Work", "HSE_Incident=Incident", "HSE_SEO=SEO", "HSE_CAPA=CAPA" },
		{ "HSE_AllStatus", "DR=Draft", "IR=In Review", "AP=Approved", "OB=Obsolete", "SB=Submitted", "RV=Reviewed", "AC=Active",
				"SP=Suspended", "EX=Expired", "CR=Closure Review", "CL=Closed", "VO=Void", "RP=Reported", "AS=Assigned / Assessment",
				"IN=Investigation", "AO=Action Open", "VF=Verification", "IP=In Progress", "PV=Pending Verification", "OP=Open", "RO=Reopened",
				"MG=Awaiting HSE Manager", "PA=Awaiting Approval" },
	};

	/** Referensi lookup: nama, tabel, kolom key, kolom tampil. */
	static final String[][] LOOKUPS = {
		{ "HSE_User", "AD_User", "AD_User_ID", "Name" },
		{ "HSE_Role", "AD_Role", "AD_Role_ID", "Name" },
		{ "HSE_HIRA_Ref", "HSE_HIRA", "HSE_HIRA_ID", "DocumentNo" },
	};

	private static Table table(String name, String label, String... columns) {
		return new Table(name, label, false, List.of(columns));
	}

	private static Table view(String name, String label, String... columns) {
		return new Table(name, label, true, List.of(columns));
	}

	/** Kolom standar dokumen ber-workflow. */
	private static List<String> workflowColumns(String name, String statusList, String initial) {
		return List.of("HSEStatus|HSE Status|l:" + statusList + "|MR D=" + initial,
				"DocStatus|Document Status|l:#131|MR D=DR", "ApprovalStep|Approval Step|i|R D=0",
				"IsApproved|Approved|y|R D=N", "Processed|Processed|y|R D=N",
				"ApprovedBy_ID|Approved By|ref:HSE_User|R", "DateApproved|Date Approved|dt|R",
				"ClosedBy_ID|Closed By|ref:HSE_User|R", "DateClosed|Date Closed|dt|R",
				"DocAction|Document Action|btn:" + name + "_Workflow|M D=CO");
	}

	/** Header dokumen: nomor, tanggal, kolom khusus, workflow. */
	private static Table doc(String name, String label, String statusList, String initial, String... columns) {
		List<String> all = new ArrayList<>();
		all.add("C_DocType_ID|Document Type|fk");
		all.add("DocumentNo|Document No|s30|IR");
		all.add("DateDoc|Document Date|d|M D=@#Date@");
		all.addAll(List.of(columns));
		all.add("StatusNote|Status Note|t");
		all.addAll(workflowColumns(name, statusList, initial));
		return new Table(name, label, false, all);
	}

	/** Tombol perubahan status manual (bukan approval). */
	private static final String CHANGE = "Processing|Change Status|btn:";

	static final List<Table> TABLES = List.of(
		doc("HSE_WorkReference", "HSE Work Reference", "HSE_WrStatus", "DR",
			"SourceType|Source Type|l:HSE_SourceType|M", "IsSOTrx|Sales Transaction|y|R",
			"C_Order_ID|Order|fk", "C_Project_ID|Project|fk", "R_Request_ID|Request|fk", "C_BPartner_ID|Business Partner|fk",
			"WorkLocation|Work Location|s255", "Description|Description|t|MI", "StartDate|Start Date|d", "EndDate|End Date|d"),
		table("HSE_RiskBand", "HSE Risk Level",
			"RiskLevel|Risk Level|l:HSE_RiskLevel|MI", "MinScore|Minimum Score|i|M", "MaxScore|Maximum Score|i|M",
			"IsAcceptable|Acceptable|y", "RequiredAction|Required Action|t",
			"GenerateMatrix|Generate Matrix|btn:HSE_GenerateRiskMatrix"),
		table("HSE_RiskMatrix", "HSE Risk Matrix",
			"HSE_RiskBand_ID|Risk Level Setup|fk|P",
			"Likelihood|Likelihood|i|MI", "Severity|Severity|i|MI", "RiskLevel|Risk Level|l:HSE_RiskLevel|M",
			"IsAcceptable|Acceptable|y"),
		table("HSE_ApprovalMatrix", "HSE Approval Matrix",
			"HSETable|HSE Document|l:HSE_TableList|MI", "ToStatus|To Status|l:HSE_AllStatus|MI",
			"PermitType|Permit Type|l:HSE_PermitType", "AD_Role_ID|Role|ref:HSE_Role|MI"),
		// Cuaca terkini per lokasi (sumber: BMKG), ditimpa tiap pengambilan
		table("HSE_WeatherLocation", "HSE Weather Location",
			"Name|Name|s60|MI", "AreaCode|BMKG Area Code|s20|M", "HSE_WorkReference_ID|Work Reference|fk",
			"Latitude|Latitude|n", "Longitude|Longitude|n", "WeatherDesc|Weather|s255|R",
			"Temperature|Temperature|n|R", "WindSpeed|Wind Speed km/h|n|R", "ForecastTime|Forecast Time|dt|R",
			"Forecast|Next 24 Hours|t|R", "WarningText|Early Warning|t|R", "WarningExpires|Warning Expires|dt|R",
			"FetchedAt|Forecast Fetched At|dt|R", "WarningCheckedAt|Warning Checked At|dt|R",
			"FetchError|Fetch Error|t|R"),
		// Bukti cuaca saat status transaksi berubah; diisi sistem
		table("HSE_WeatherSnapshot", "HSE Weather Snapshot",
			"HSE_Permit_ID|Permit|fk", "HSE_Incident_ID|Incident|fk", "SnapshotStatus|Status at Snapshot|l:HSE_AllStatus|I",
			"LocationName|Location Name|s60|I", "WeatherStatus|Weather Status|l:HSE_WeatherStatus",
			"WeatherDesc|Weather|s255", "Temperature|Temperature|n", "WindSpeed|Wind Speed km/h|n",
			"ForecastTime|Forecast Time|dt", "WarningText|Early Warning|t", "WarningCheckedAt|Warning Checked At|dt",
			"FetchedAt|Forecast Fetched At|dt", "Note|Note|t"),
		// Riwayat cuaca: baris baru hanya bila kondisi berubah
		table("HSE_WeatherLocationDetail", "HSE Weather History",
			"HSE_WeatherLocation_ID|Weather Location|fk", "CheckedAt|Checked At|dt|I",
			"WeatherStatus|Weather Status|l:HSE_WeatherStatus|I", "WeatherDesc|Weather|s255",
			"Temperature|Temperature|n", "WindSpeed|Wind Speed km/h|n", "WarningText|Early Warning|t",
			"FetchError|Fetch Error|t"),
		table("HSE_ChecklistTemplate", "HSE Checklist Template",
			"PermitType|Permit Type|l:HSE_PermitType|M", "SeqNo|Sequence|i|M", "Name|Name|s255|MI",
			// isian awal langkah JSA; kosong = dilengkapi user di JSA
			"Hazard|Hazard|t", "Consequence|Consequence|t", "ExistingControl|Existing Control|t",
			"InitialRisk|Initial Risk|l:HSE_JsaRisk", "ControlMeasure|Control Measure|t",
			"ControlType|Hierarchy of Control|l:HSE_ControlType", "ResidualRisk|Residual Risk|l:HSE_JsaRisk",
			"IsMandatory|Mandatory|y| D=Y"),
		table("HSE_EquipmentTemplate", "HSE Equipment Template",
			"PermitType|Permit Type|l:HSE_PermitType|M", "SeqNo|Sequence|i|M", "Name|Name|s255|MI",
			"IsCertificateRequired|Certificate Required|y| D=Y"),
		table("HSE_Equipment", "HSE Equipment",
			"HSE_EquipmentTemplate_ID|Equipment Template|fk",
			"Value|Code|s40|MI", "Name|Name|s255|MI", "IsCertificateRequired|Certificate Required|y| D=Y",
			"CertificateName|Certificate Name|s120", "CertificateNo|Certificate No|s60",
			"CertificateExpiry|Valid Until|d", "Description|Description|s255",
			"IsOutOfService|Out of Service|y| D=N"),
		table("HSE_PersonnelTemplate", "HSE Personnel Template",
			"AD_User_ID|User|fk|M", "Name|Name|s255|MI", "CompanyName|Company|s120"),
		table("HSE_PersonnelDetail", "HSE Personnel Detail",
			"HSE_PersonnelTemplate_ID|Registered Personnel|fk|MP", "PersonnelRole|Role in Work|s60|I",
			"CertificateName|Certificate Name|s120|I", "CertificateNo|Certificate No|s60|I",
			"CertificateExpiry|Valid Until|d", "IsBlockIfExpired|Block If Expired|y| D=N"),
		table("HSE_ManHours", "HSE Man Hours",
			"DateDoc|Document Date|d|MI", "ManHours|Man Hours|n|M", "Description|Description|s255",
			"Headcount|Headcount|i", "HoursPerPerson|Hours per Person|n", "OvertimeHours|Overtime Hours|n",
			"AbsentHours|Absent Hours|n", "ManHourSource|Source|l:HSE_ManHourSource|D=MN", "IsReviewed|Reviewed|y| D=N",
			"ReviewedBy_ID|Reviewed By|ref:HSE_User|R", "DateReviewed|Date Reviewed|dt|R"),
		table("HSE_ManHoursStandard", "HSE Man Hours Standard",
			"Headcount|Headcount|i|M", "HoursPerPerson|Hours per Person|n|M D=8", "Description|Description|s255"),
		doc("HSE_HIRA", "HIRA", "HSE_HiraStatus", "DR",
			"Name|Name|s255|MI", "Activity|Activity|t", "WorkLocation|Work Location|s255", "HSE_WorkReference_ID|Work Reference|fk",
			"Owner_ID|Owner|ref:HSE_User", "RevisionNo|Revision|i|R D=0", "PreviousHIRA_ID|Previous HIRA|ref:HSE_HIRA_Ref|R",
			"ReviseHIRA|Create Revision|btn:HSE_ReviseHIRA"),
		table("HSE_HIRALine", "HIRA Line",
			"HSE_HIRA_ID|HIRA|fk|MP", "SeqNo|Sequence|i|M", "WorkStep|Work Step|s255|MI", "Hazard|Hazard|t|M",
			"Consequence|Consequence|t", "ExistingControl|Existing Control|t", "Likelihood|Likelihood|i|M",
			"Severity|Severity|i|M", "InitialRisk|Initial Risk|l:HSE_RiskLevel|R", "ControlMeasure|Control Measure|t",
			"ControlType|Hierarchy of Control|l:HSE_ControlType", "PIC_ID|PIC|ref:HSE_User", "DueDate|Due Date|d",
			"ResidualLikelihood|Residual Likelihood|i|M", "ResidualSeverity|Residual Severity|i|M",
			"ResidualRisk|Residual Risk|l:HSE_RiskLevel|R", "IsResidualAcceptable|Residual Acceptable|y|R"),
		doc("HSE_JSA", "JSA", "HSE_JsaStatus", "DR",
			"Name|Name|s255|MI", "PermitType|Permit Type|l:HSE_PermitType",
			"HSE_WorkReference_ID|Work Reference|fk|M", "WorkLocation|Work Location|s255|M",
			"WorkSupervisor_ID|Work Supervisor|ref:HSE_User|M", "Description|Description|t", "PPE|PPE|t",
			"EmergencyPlan|Emergency Plan|t"),
		table("HSE_JSALine", "JSA Line",
			"HSE_JSA_ID|JSA|fk|MP", "SeqNo|Sequence|i|M", "WorkStep|Work Step|s255|MI", "Hazard|Hazard|t",
			"Consequence|Consequence|t", "ExistingControl|Existing Control|t", "InitialRisk|Initial Risk|l:HSE_JsaRisk",
			"ControlMeasure|Control Measure|t", "ControlType|Hierarchy of Control|l:HSE_ControlType",
			"PIC_ID|PIC|ref:HSE_User", "DueDate|Due Date|d", "ResidualRisk|Residual Risk|l:HSE_JsaRisk",
			"IsResidualAcceptable|Residual Acceptable|y|R", "IsMandatory|Mandatory|y| D=N"),
		doc("HSE_Permit", "Permit to Work", "HSE_PermitStatus", "DR",
			"PermitType|Permit Type|l:HSE_PermitType|M", "HSE_WorkReference_ID|Work Reference|fk|M", "HSE_HIRA_ID|HIRA|fk", "HSE_JSA_ID|JSA|fk",
			"HIRAExceptionReason|HIRA Exception Reason|t", "Description|Description|t|MI", "WorkLocation|Work Location|s255|M",
			"Requester_ID|Requester|ref:HSE_User|M D=@#AD_User_ID@", "WorkSupervisor_ID|Work Supervisor|ref:HSE_User|M",
			"HSEOfficer_ID|HSE Officer|ref:HSE_User", "C_BPartner_ID|Contractor|fk", "StartTime|Start Time|dt|M",
			"EndTime|End Time|dt|M", "SimultaneousOps|Simultaneous Operations|t",
			"PPE|PPE|t", "Isolation|Isolation / LOTO|t", "GasTest|Gas Test|t", "EmergencyPlan|Emergency Plan|t",
			"IsWorkAreaChecked|Work Area Checked|y", "ClosureNote|Closure Note|t", CHANGE + "HSE_Permit_Status"),
		table("HSE_PermitLine", "Permit Checklist",
			"HSE_Permit_ID|Permit|fk|MP", "SeqNo|Sequence|i|M", "Name|Name|s255|MI", "IsMandatory|Mandatory|y",
			"IsChecked|Checked|y", "Note|Note|t", "ChecklistSource|Source|l:HSE_ChecklistSource|R",
			"Description|Description|s2300|R"),
		doc("HSE_PermitChange", "Permit Change", "HSE_ChangeStatus", "DR",
			"HSE_Permit_ID|Permit|fk|MI", "Description|Change Reason|t|M"),
		table("HSE_PermitChangeLine", "Permit Change Line",
			"HSE_PermitChange_ID|Permit Change|fk|MP", "SeqNo|Sequence|i|M", "ChangeType|Change Type|l:HSE_ChangeType|M",
			"ChangeAction|Action|l:HSE_ChangeAction|M", "HSE_PermitEquipment_ID|Old Equipment|fk",
			"HSE_PermitPersonnel_ID|Old Personnel|fk", "HSE_Equipment_ID|Replacement Unit|fk",
			"HSE_PersonnelTemplate_ID|Replacement Personnel|fk",
			"HSE_PersonnelDetail_ID|Registered Certificate|fk", "Name|Name (Manual)|s255", "CertificateNo|Certificate No|s60",
			"CertificateExpiry|Valid Until|d", "CertificateWarning|Certificate Warning|s255|R", "Note|Note|t"),
		table("HSE_PermitEquipment", "Permit Equipment",
			"HSE_PermitChange_ID|Permit Change|fk|R",
			"HSE_Permit_ID|Permit|fk|MP", "SeqNo|Sequence|i|M", "HSE_EquipmentTemplate_ID|Equipment Template|fk",
			"HSE_Equipment_ID|Equipment Unit|fk", "Name|Equipment Name|s255|MI",
			"IsCertificateRequired|Certificate Required|y", "IsCertified|Certified|y",
			"CertificateNo|Certificate No|s60", "CertificateExpiry|Valid Until|d", "Note|Note|t"),
		table("HSE_PermitPersonnel", "Permit Personnel",
			"HSE_PermitChange_ID|Permit Change|fk|R",
			"HSE_Permit_ID|Permit|fk|MP", "SeqNo|Sequence|i|M", "HSE_PersonnelTemplate_ID|Registered Personnel|fk",
			"HSE_PersonnelDetail_ID|Registered Certificate|fk",
			"Name|Name|s255|MI", "AD_User_ID|User|fk|R", "CertificateName|Certificate Name|s120",
			"PersonnelRole|Role in Work|s60", "CompanyName|Company|s120", "CertificateNo|Certificate No|s60",
			"CertificateExpiry|Valid Until|d", "CertificateWarning|Certificate Warning|s255|R", "Note|Note|t"),
		table("HSE_PermitMonitor", "Permit Monitoring",
			"HSE_Permit_ID|Permit|fk|MP", "DateTrx|Transaction Date|dt|MI D=@#Date@", "Note|Note|t|M"),
		doc("HSE_Incident", "Incident", "HSE_IncidentStatus", "RP",
			"EventDate|Event Date|dt|M", "Classification|Classification|l:HSE_Classification", "IsRecordable|Recordable Case|y",
			"IsLostTime|Lost Time Injury|y", "WorkLocation|Work Location|s255|M", "HSE_WorkReference_ID|Work Reference|fk",
			"HSE_SEO_ID|SEO|fk|R", "HSE_Permit_ID|Permit to Work|fk", "PermitExceptionReason|Reason Without PTW|t",
			"LoadPermitData|Load PTW Data|btn:HSE_LoadPermitData", "HSE_HIRA_ID|HIRA|fk|R", "HSE_JSA_ID|JSA|fk|R",
			"IsHazardMissing|Hazard Not in HIRA|y", "MissingHazard|New Hazard Description|t", "Description|Description|t|MI", "ImmediateAction|Immediate Action|t",
			"ActualImpact|Actual Impact|t", "PotentialImpact|Potential Impact|t",
			"CreateCAPA|Create CAPA|btn:HSE_CreateCAPA", CHANGE + "HSE_Incident_Status"),
		table("HSE_IncidentPerson", "Incident Person",
			"HSE_Incident_ID|Incident|fk|MP", "Name|Name|s255|MI", "AD_User_ID|User|fk", "PersonRole|Person Role|l:HSE_PersonRole|M",
			"PersonnelRole|Role in Work|s60|R", "CompanyName|Company|s120|R", "CertificateName|Certificate Name|s120|R",
			"CertificateNo|Certificate No|s60|R", "CertificateExpiry|Valid Until|d|R", "IsFromPermit|From PTW|y|R D=N",
			"Note|Note|t"),
		table("HSE_IncidentEquipment", "Incident Equipment",
			"HSE_Incident_ID|Incident|fk|MP", "SeqNo|Sequence|i|R", "Name|Equipment Name|s255|MIR",
			"IsCertificateRequired|Certificate Required|y|R", "IsCertified|Certified|y|R",
			"CertificateNo|Certificate No|s60|R", "CertificateExpiry|Valid Until|d|R",
			"IsInvolved|Involved in Incident|y", "Note|Note|t"),
		table("HSE_IncidentChecklist", "Incident Checklist PTW",
			"HSE_Incident_ID|Incident|fk|MP", "SeqNo|Sequence|i|R", "Name|Name|s255|MIR", "IsMandatory|Mandatory|y|R",
			"IsChecked|Checked|y|R", "Note|Note|t"),
		table("HSE_IncidentHIRAReview", "Incident HIRA Review",
			"HSE_Incident_ID|Incident|fk|MP", "SeqNo|Sequence|i|R", "WorkStep|Work Step|s255|MIR", "Hazard|Hazard|t|R",
			"ExistingControl|Existing Control|t|R", "ControlMeasure|Control Measure|t|R",
			"ReviewResult|Review Result|l:HSE_ReviewResult", "Note|Evidence / Note|t"),
		table("HSE_IncidentInvestigation", "Incident Investigation",
			"HSE_Incident_ID|Incident|fk|MP", "Chronology|Chronology|t|M", "DirectCause|Direct Cause|t",
			"ContributingFactor|Contributing Factor|t", "RootCause|Root Cause|t", "Method|Analysis Method|s255",
			"Investigator_ID|Investigator|ref:HSE_User|I"),
		doc("HSE_SEO", "SEO", "HSE_SeoStatus", "SB",
			"Reporter_ID|Reporter|ref:HSE_User|R", "EventDate|Event Date|dt|M D=@#Date@", "ObservationType|Observation Type|l:HSE_ObservationType|M",
			"Category|Category|l:HSE_Category|M", "WorkLocation|Work Location|s255|M", "Description|Description|t|MI",
			"ImmediateAction|Immediate Action|t", "ObservedPerson_ID|Related Person|ref:HSE_User", "PIC_Role_ID|PIC Role|ref:HSE_Role",
			"DueDate|Due Date|d", "ActionTaken|Action Taken|t",
			"IsQCReviewed|QC Reviewed|y|R D=N", "QCReviewedBy_ID|QC Reviewed By|ref:HSE_User|R", "DateQCReviewed|Date QC Reviewed|dt|R",
			"IsPICAcknowledged|PIC Acknowledged|y|R D=N", "DatePICAcknowledged|Date PIC Acknowledged|dt|R",
			"CreateCAPA|Create CAPA|btn:HSE_CreateCAPA", "CreateIncident|Create Incident|btn:HSE_SeoToIncident"),
		doc("HSE_CAPA", "CAPA", "HSE_CapaStatus", "OP",
			"SourceType|CAPA Source|l:HSE_CapaSource|M", "HSE_SEO_ID|SEO|fk", "HSE_Incident_ID|Incident|fk", "HSE_HIRA_ID|HIRA|fk",
			"HSE_Permit_ID|Permit|fk", "ActionType|Action Type|l:HSE_ActionType|M", "Finding|Problem / Finding|t|MI",
			"RootCause|Root Cause|t", "ActionPlan|Action Plan|t", "PIC_ID|PIC|ref:HSE_User", "DueDate|Due Date|d",
			"EvidenceNote|Evidence Note|t", "VerificationResult|Verification Result|t", "Effectiveness|Effectiveness|l:HSE_Effectiveness",
			CHANGE + "HSE_CAPA_Status"),
		table("HSE_CAPAAction", "CAPA Action",
			"HSE_CAPA_ID|CAPA|fk|MP", "SeqNo|Sequence|i|M", "Name|Name|s255|MI", "DueDate|Due Date|d", "IsDone|Done|y"),
		table("HSE_StatusHistory", "HSE Status History",
			"AD_Table_ID|Table|fk|MR", "Record_ID|Record ID|i|MR", "DocumentNo|Document No|s30|IR",
			"FromStatus|From Status|l:HSE_AllStatus|R", "ToStatus|To Status|l:HSE_AllStatus|MR", "StatusNote|Status Note|t|R",
			"Created|Created|dt|R", "CreatedBy|Created By|ref:HSE_User|R"),
		view("HSE_WorkflowRole_V", "HSE Workflow Role", "Name|Name|s60|I", "AD_Role_ID|Role|ref:HSE_Role",
			"AuthorizedUsers|Authorized Users|s2000"),
		view("HSE_KPI_V", "HSE Monthly KPI",
			"DateDoc|Document Date|d|I", "IncidentCount|Incidents|n", "RecordableCount|Recordable|n", "LostTimeCount|LTI|n",
			"NearMissCount|Near Miss|n", "SeoCount|SEO|n", "SeoReporterCount|SEO Reporters|n", "SeoClosedCount|SEO Closed|n",
			"CapaCount|CAPA|n", "CapaClosedCount|CAPA Closed|n", "ManHours|Man Hours|n", "TRIR|TRIR|n", "LTIFR|LTIFR|n",
			"SeoClosureRate|SEO Closure %|n", "CapaClosureRate|CAPA Closure %|n"),
		view("HSE_Weather_V", "HSE Weather Report",
			"Name|Name|s60|I", "WeatherStatus|Weather Status|l:HSE_WeatherStatus|I", "HSE_WorkReference_ID|Work Reference|fk",
			"WeatherDesc|Weather|s255", "Temperature|Temperature|n", "WindSpeed|Wind Speed km/h|n",
			"ForecastTime|Forecast Time|dt", "WarningText|Early Warning|t", "WarningExpires|Warning Expires|dt",
			"WarningCheckedAt|Warning Checked At|dt", "FetchedAt|Forecast Fetched At|dt",
			"Forecast|Next 24 Hours|t", "AreaCode|BMKG Area Code|s20", "FetchError|Fetch Error|t"),
		view("HSE_Overdue_V", "HSE CAPA Overdue",
			"DocumentNo|Document No|s30|I", "Finding|Problem / Finding|t", "PIC_ID|PIC|ref:HSE_User", "DueDate|Due Date|d",
			"DaysOverdue|Days Overdue|i", "HSEStatus|HSE Status|l:HSE_CapaStatus"),
		view("HSE_ActivePermit_V", "HSE Active Permit",
			"DocumentNo|Document No|s30|I", "PermitType|Permit Type|l:HSE_PermitType", "WorkLocation|Work Location|s255",
			"WorkSupervisor_ID|Work Supervisor|ref:HSE_User", "StartTime|Start Time|dt", "EndTime|End Time|dt"),
		view("HSE_CertExpiry_V", "HSE Certificate Validity",
			"CertSource|Source|l:HSE_CertSource", "Record_ID|Record ID|i", "Name|Name|s255|I",
			"CertificateName|Certificate Name|s120", "CertificateNo|Certificate No|s60", "CertificateExpiry|Valid Until|d",
			"DaysRemaining|Days Remaining|i", "CertStatus|Certificate Status|l:HSE_CertStatus",
			"PermitType|Permit Type|l:HSE_PermitType", "DocumentNo|Document No|s30"));

	private static Window w(String name, boolean readOnly, Object... tableAndName) {
		List<Tab> tabs = new ArrayList<>();
		for (int i = 0; i < tableAndName.length; i += 2)
			tabs.add(new Tab((String) tableAndName[i], (String) tableAndName[i + 1], i == 0 ? 0 : 1));
		return new Window(name, readOnly, tabs);
	}

	static final List<Window> WINDOWS = List.of(
		w("HSE Work Reference", false, "HSE_WorkReference", "Work Reference"),
		w("HSE HIRA", false, "HSE_HIRA", "HIRA", "HSE_HIRALine", "Hazard Details"),
		w("HSE JSA", false, "HSE_JSA", "JSA", "HSE_JSALine", "Job Steps"),
		w("HSE Permit to Work", false, "HSE_Permit", "Permit", "HSE_PermitLine", "Checklist", "HSE_PermitMonitor", "Monitoring",
				"HSE_PermitEquipment", "Equipment", "HSE_PermitPersonnel", "Personnel",
				"HSE_WeatherSnapshot", "Weather"),
		w("HSE Permit Change", false, "HSE_PermitChange", "Change", "HSE_PermitChangeLine", "Detail"),
		w("HSE Incident", false, "HSE_Incident", "Incident", "HSE_IncidentPerson", "Persons", "HSE_IncidentInvestigation", "Investigation",
			"HSE_IncidentEquipment", "Equipment", "HSE_IncidentChecklist", "Checklist PTW", "HSE_IncidentHIRAReview", "HIRA Review",
			"HSE_WeatherSnapshot", "Weather"),
		w("HSE SEO", false, "HSE_SEO", "SEO"),
		w("HSE CAPA", false, "HSE_CAPA", "CAPA", "HSE_CAPAAction", "Activities"),
		w("HSE KPI", true, "HSE_KPI_V", "KPI"),
		w("HSE Weather Report", true, "HSE_Weather_V", "Weather"),
		w("HSE CAPA Overdue", true, "HSE_Overdue_V", "Overdue"),
		w("HSE Active Permit", true, "HSE_ActivePermit_V", "Active Permit"),
		w("HSE Certificate Expiry", true, "HSE_CertExpiry_V", "Certificate"),
		w("HSE Status History", true, "HSE_StatusHistory", "History"),
		w("HSE Risk Setup", false, "HSE_RiskBand", "Risk Level", "HSE_RiskMatrix", "Risk Matrix"),
		w("HSE Weather Location", false, "HSE_WeatherLocation", "Location",
			"HSE_WeatherLocationDetail", "History"),
		w("HSE Approval Matrix", false, "HSE_ApprovalMatrix", "Approval Matrix"),
		w("HSE Checklist Template", false, "HSE_ChecklistTemplate", "Template"),
		w("HSE Equipment Template", false, "HSE_EquipmentTemplate", "Template", "HSE_Equipment", "Equipment"),
		w("HSE Personnel Template", false, "HSE_PersonnelTemplate", "Personnel", "HSE_PersonnelDetail", "Certificate"),
		w("HSE Man Hours", false, "HSE_ManHours", "Man Hours"),
		w("HSE Man Hours Standard", false, "HSE_ManHoursStandard", "Standard"));

	/** Tabel bernomor dokumen -> prefix. Nama & DocBaseType document type: lihat MHSEWorkflowDoc.DOC_BASE_TYPES. */
	static final String[][] NUMBERING = {
		{ "HSE_WorkReference", "WR" }, { "HSE_HIRA", "HIRA" }, { "HSE_JSA", "JSA" }, { "HSE_Permit", "PTW" },
		{ "HSE_PermitChange", "PTC" }, { "HSE_Incident", "INC" }, { "HSE_SEO", "SEO" }, { "HSE_CAPA", "CAPA" } };

	static final String[] VIEWS = {
		// satu baris per tenant per responsible HSE, termasuk yang belum dipetakan; role dipilih sama
		// seperti MHSEWorkflowDoc.roleOf
		"""
		CREATE OR REPLACE VIEW HSE_WorkflowRole_V AS
		SELECT CAST(ROW_NUMBER() OVER (ORDER BY c.AD_Client_ID, s.AD_WF_Responsible_ID) AS numeric(10)) AS HSE_WorkflowRole_V_ID,
		  c.AD_Client_ID, CAST(0 AS numeric(10)) AS AD_Org_ID, CAST('Y' AS char(1)) AS IsActive,
		  CAST(s.Name AS varchar(60)) AS Name, r.AD_Role_ID,
		  CAST((SELECT string_agg(u.Name, ', ' ORDER BY u.Name) FROM AD_User_Roles ur
		    JOIN AD_User u ON (u.AD_User_ID=ur.AD_User_ID)
		    WHERE ur.AD_Role_ID=r.AD_Role_ID AND ur.IsActive='Y' AND u.IsActive='Y') AS varchar(2000)) AS AuthorizedUsers,
		  -- kolom standar wajib ada: GridTab iDempiere selalu ikut men-SELECT-nya
		  CAST(c.Created AS timestamp) AS Created, c.CreatedBy, CAST(c.Updated AS timestamp) AS Updated, c.UpdatedBy
		FROM AD_Client c
		CROSS JOIN AD_WF_Responsible s
		LEFT JOIN AD_Role r ON (r.AD_Role_ID=(SELECT MAX(o.AD_Role_ID) FROM AD_WF_Responsible o
		  WHERE o.Override_ID=s.AD_WF_Responsible_ID AND o.AD_Client_ID=c.AD_Client_ID AND o.IsActive='Y'))
		WHERE c.AD_Client_ID>0 AND c.IsActive='Y' AND s.AD_Client_ID=0
		  AND s.Name IN ('HSE Officer','HSE Manager','HSE Authorized Person','HSE QC Reviewer')
		""",
		"""
		CREATE OR REPLACE VIEW HSE_KPI_V AS
		WITH e AS (
		  SELECT AD_Client_ID, AD_Org_ID, date_trunc('month', EventDate) AS m, 1 AS inc,
		    CASE WHEN IsRecordable='Y' THEN 1 ELSE 0 END AS rec, CASE WHEN IsLostTime='Y' THEN 1 ELSE 0 END AS lti,
		    CASE WHEN Classification='NM' THEN 1 ELSE 0 END AS nm, 0 AS seo, NULL::numeric AS rep, 0 AS seocl,
		    0 AS capa, 0 AS capacl, 0::numeric AS mh
		  FROM HSE_Incident WHERE IsActive='Y'
		  UNION ALL
		  SELECT AD_Client_ID, AD_Org_ID, date_trunc('month', EventDate), 0, 0, 0,
		    CASE WHEN ObservationType='NM' THEN 1 ELSE 0 END, 1, Reporter_ID, CASE WHEN HSEStatus='CL' THEN 1 ELSE 0 END, 0, 0, 0
		  FROM HSE_SEO WHERE IsActive='Y'
		  UNION ALL
		  SELECT AD_Client_ID, AD_Org_ID, date_trunc('month', DateDoc), 0, 0, 0, 0, 0, NULL, 0, 1,
		    CASE WHEN HSEStatus='CL' THEN 1 ELSE 0 END, 0
		  FROM HSE_CAPA WHERE IsActive='Y'
		  UNION ALL
		  SELECT AD_Client_ID, AD_Org_ID, date_trunc('month', DateDoc), 0, 0, 0, 0, 0, NULL, 0, 0, 0, ManHours
		  FROM HSE_ManHours WHERE IsActive='Y'
		), s AS (
		  SELECT AD_Client_ID, AD_Org_ID, m, SUM(inc) inc, SUM(rec) rec, SUM(lti) lti, SUM(nm) nm, SUM(seo) seo,
		    COUNT(DISTINCT rep) rep, SUM(seocl) seocl, SUM(capa) capa, SUM(capacl) capacl, SUM(mh) mh
		  FROM e GROUP BY AD_Client_ID, AD_Org_ID, m
		)
		SELECT (row_number() OVER (ORDER BY AD_Client_ID, AD_Org_ID, m))::numeric(10) AS HSE_KPI_V_ID,
		  AD_Client_ID, AD_Org_ID, 'Y'::char(1) AS IsActive, m::timestamp AS DateDoc,
		  inc AS IncidentCount, rec AS RecordableCount, lti AS LostTimeCount, nm AS NearMissCount,
		  seo AS SeoCount, rep AS SeoReporterCount, seocl AS SeoClosedCount, capa AS CapaCount, capacl AS CapaClosedCount,
		  mh AS ManHours, ROUND(rec * COALESCE((
		    SELECT CASE WHEN trim(sc.Value) ~ '^[1-9][0-9]*$' THEN trim(sc.Value)::numeric END
		    FROM AD_SysConfig sc
		    WHERE sc.Name='HSE_TRIR_BASE' AND sc.IsActive='Y'
		      AND sc.AD_Client_ID IN (0, s.AD_Client_ID) AND sc.AD_Org_ID IN (0, s.AD_Org_ID)
		    ORDER BY sc.AD_Client_ID DESC, sc.AD_Org_ID DESC LIMIT 1
		  ), 200000) / NULLIF(mh, 0), 2) AS TRIR, ROUND(lti * 1000000.0 / NULLIF(mh, 0), 2) AS LTIFR,
		  ROUND(seocl * 100.0 / NULLIF(seo, 0), 1) AS SeoClosureRate, ROUND(capacl * 100.0 / NULLIF(capa, 0), 1) AS CapaClosureRate,
		  m::timestamp AS Created, 0::numeric(10) AS CreatedBy, m::timestamp AS Updated, 0::numeric(10) AS UpdatedBy
		FROM s
		""",
		"""
		CREATE OR REPLACE VIEW HSE_Weather_V AS
		SELECT HSE_WeatherLocation_ID AS HSE_Weather_V_ID, AD_Client_ID, AD_Org_ID, IsActive,
		  Created, CreatedBy, Updated, UpdatedBy, Name, AreaCode, HSE_WorkReference_ID,
		  (CASE WHEN WarningText IS NOT NULL AND (WarningExpires IS NULL OR WarningExpires > localtimestamp) THEN 'WR'
		        WHEN WarningCheckedAt IS NULL OR WarningCheckedAt < localtimestamp - interval '1 hour' THEN 'UK'
		        ELSE 'NW' END)::varchar(2) AS WeatherStatus,
		  WeatherDesc, Temperature, WindSpeed, ForecastTime, Forecast,
		  WarningText, WarningExpires, WarningCheckedAt, FetchedAt, FetchError
		FROM HSE_WeatherLocation
		""",
		"""
		CREATE OR REPLACE VIEW HSE_Overdue_V AS
		SELECT HSE_CAPA_ID AS HSE_Overdue_V_ID, AD_Client_ID, AD_Org_ID, IsActive, DocumentNo, Finding, PIC_ID, DueDate,
		  (current_date - DueDate::date)::numeric(10) AS DaysOverdue, HSEStatus,
		  Created, CreatedBy, Updated, UpdatedBy
		FROM HSE_CAPA WHERE IsActive='Y' AND HSEStatus<>'CL' AND DueDate::date < current_date
		""",
		"""
		CREATE OR REPLACE VIEW HSE_ActivePermit_V AS
		SELECT HSE_Permit_ID AS HSE_ActivePermit_V_ID, AD_Client_ID, AD_Org_ID, IsActive, DocumentNo, PermitType,
		  WorkLocation, WorkSupervisor_ID, StartTime, EndTime,
		  Created, CreatedBy, Updated, UpdatedBy
		FROM HSE_Permit WHERE IsActive='Y' AND HSEStatus='AC' AND localtimestamp BETWEEN StartTime AND EndTime
		""",
		"""
		CREATE OR REPLACE VIEW HSE_CertExpiry_V AS
		WITH c AS (
		  SELECT d.HSE_PersonnelDetail_ID*10+1 AS id, d.AD_Client_ID, d.AD_Org_ID, 'PS' AS src, t.HSE_PersonnelTemplate_ID AS rid,
		    t.Name, d.CertificateName, d.CertificateNo, d.CertificateExpiry, NULL::varchar AS PermitType, NULL::varchar AS DocumentNo
		  FROM HSE_PersonnelDetail d JOIN HSE_PersonnelTemplate t ON t.HSE_PersonnelTemplate_ID=d.HSE_PersonnelTemplate_ID
		  WHERE d.IsActive='Y' AND t.IsActive='Y'
		  UNION ALL
		  SELECT HSE_Equipment_ID*10+2, AD_Client_ID, AD_Org_ID, 'EQ', HSE_Equipment_ID,
		    Name, CertificateName, CertificateNo, CertificateExpiry, NULL, Value
		  FROM HSE_Equipment
		  WHERE IsActive='Y' AND (IsCertificateRequired='Y' OR CertificateNo IS NOT NULL)
		  UNION ALL
		  SELECT e.HSE_PermitEquipment_ID*10+3, e.AD_Client_ID, e.AD_Org_ID, 'PE', e.HSE_PermitEquipment_ID,
		    e.Name, NULL, e.CertificateNo, e.CertificateExpiry, p.PermitType, p.DocumentNo
		  FROM HSE_PermitEquipment e JOIN HSE_Permit p ON p.HSE_Permit_ID=e.HSE_Permit_ID
		  WHERE e.IsActive='Y' AND p.IsActive='Y' AND p.HSEStatus NOT IN ('CL','VO','EX') AND e.HSE_Equipment_ID IS NULL
		    AND (e.IsCertificateRequired='Y' OR e.CertificateNo IS NOT NULL)
		)
		SELECT id::numeric(10) AS HSE_CertExpiry_V_ID, AD_Client_ID, AD_Org_ID, 'Y'::char(1) AS IsActive,
		  src::varchar(3) AS CertSource, rid::numeric(10) AS Record_ID, Name, CertificateName, CertificateNo,
		  CertificateExpiry, (CertificateExpiry::date - current_date)::numeric(10) AS DaysRemaining,
		  (CASE WHEN COALESCE(trim(CertificateNo),'')='' THEN 'NC'
		        WHEN CertificateExpiry IS NULL THEN 'ND'
		        WHEN CertificateExpiry::date < current_date THEN 'EX'
		        WHEN CertificateExpiry::date <= current_date+30 THEN 'C30'
		        WHEN CertificateExpiry::date <= current_date+90 THEN 'C90'
		        ELSE 'OK' END)::varchar(3) AS CertStatus,
		  PermitType, DocumentNo,
		  current_date::timestamp AS Created, 0::numeric(10) AS CreatedBy,
		  current_date::timestamp AS Updated, 0::numeric(10) AS UpdatedBy
		FROM c
		""" };
}
