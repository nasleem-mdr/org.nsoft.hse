package org.nsoft.hse.setup;

import java.nio.charset.StandardCharsets;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.io.IOException;
import java.io.BufferedReader;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.model.*;
import org.compiere.process.SvrProcess;
import org.compiere.util.CacheMgt;
import org.compiere.util.DB;
import org.compiere.util.DisplayType;
import org.compiere.util.Trx;
import org.nsoft.hse.model.MHSEWorkflowDoc;
import org.nsoft.hse.model.MRiskBand;

/** Membuat kamus data HSE. Aman dijalankan ulang; jalankan sebagai System Administrator. */
public class HSESetup extends SvrProcess {
	private static final String ENTITY = "U";

	/** Urutan daftar = urutan menu. Window di luar ketiga daftar masuk Setup/Master. */
	private static final List<String> WORK_CONTROL_WINDOWS = List.of(
			"HSE Work Reference", "HSE HIRA", "HSE JSA", "HSE Permit to Work", "HSE Permit Change");
	private static final List<String> EVENT_WINDOWS = List.of("HSE SEO", "HSE Incident", "HSE CAPA");
	private static final Set<String> REPORT_WINDOWS = Set.of(
			"HSE KPI", "HSE CAPA Overdue", "HSE Active Permit", "HSE Status History",
			"HSE Certificate Expiry", "HSE Weather Report");

	private final Map<String, Integer> references = new HashMap<>();
	private final Map<String, Integer> processes = new HashMap<>();

	@Override
	protected void prepare() {}

	@Override
	protected String doIt() throws Exception {
		if (getAD_Client_ID() != 0)
			throw new AdempiereException("Jalankan setup dengan login System Administrator");
		Localization localization = new Localization(get_TrxName());
		localization.renameWindows(); // sebelum window dicari berdasarkan nama
		createLists();
		createProcesses();
		createSysConfig();
		Map<String, MTable> tables = new HashMap<>();
		for (Dictionary.Table def : Dictionary.TABLES)
			tables.put(def.name(), createTable(def));
		createLookups();
		List<MColumn> added = new ArrayList<>();
		for (Dictionary.Table def : Dictionary.TABLES)
			createColumns(def, tables.get(def.name()));
		for (Dictionary.Table def : Dictionary.TABLES)
			if (!def.view())
				added.addAll(syncDatabase(tables.get(def.name())));
		backfillChecklistSource();
		for (MColumn column : added)
			addForeignKey(column);
		for (String sql : Dictionary.VIEWS)
			executeRaw(sql);
		retireColumn("HSE_Permit", "Equipment"); // diganti tab Equipment
		movePersonnelText();
		retireColumn("HSE_Permit", "Personnel"); // diganti tab Personil
		retireJsaScoring(tables.get("HSE_JSALine"));
		retireColumn("HSE_SEO", "PIC_ID"); // diganti PIC Role
		filterCertificateLookup(tables);
		keepEditableAfterComplete();
		restrictIncidentPermit(tables.get("HSE_Incident"));
		createWindows(tables);
		arrangePersonnelTab();
		createHistoryTabs(tables);
		configureRiskSetup(tables);
		configureWorkReference(tables.get("HSE_WorkReference"));
		configureSequenceDefaults();
		createWorkflows(tables);
		createRoleProcess();
		removeRoleProcessMenu();
		configureWeatherTab(tables, "HSE Weather Location", "HSE_WeatherLocation", "HSE_WeatherLocationDetail");
		configureWeatherTab(tables, "HSE Permit to Work", "HSE_Permit", "HSE_WeatherSnapshot");
		configureWeatherTab(tables, "HSE Incident", "HSE_Incident", "HSE_WeatherSnapshot");
		configureApprovalWindow(tables.get("HSE_WorkflowRole_V"), tables.get("HSE_ApprovalMatrix"));
		createDocBaseTypes();
		createNumbering();
		configureDocTypeColumns(tables);
		createMessage();
		localization.syncNames(); // instalasi lama; layout mencocokkan nama tab yang baru
		applyLayout(); // paling akhir supaya tidak tertimpa langkah lain
		configureEquipmentCategory(tables); // setelah layout: mengatur posisi field baru
		configureJsa(tables); // setelah layout: field JSA belum ada di HSE_layout.sql
		configureChecklist(tables.get("HSE_PermitLine"));
		arrangeDocTypeField(); // setelah layout: posisinya mengikuti Document No
		if (!localization.translate("in_ID"))
			addLog("Terjemahan in_ID dilewati: aktifkan in_ID sebagai System Language lalu jalankan ulang");
		CacheMgt.get().reset();
		// setelah commit: model membaca kolom dan sequence tabel yang baru dibuat
		commitEx();
		// setelah commit: sequence HSE_PersonnelDetail yang baru dibuat sudah bisa dipakai
		splitPersonnelTemplate();
		for (String column : new String[] { "PersonnelRole", "CertificateName", "CertificateNo", "CertificateExpiry" })
			retireColumn("HSE_PersonnelTemplate", column); // pindah ke HSE_PersonnelDetail
		seedRiskLevels();
		return "Setup HSE selesai: " + tables.size() + " tabel, " + Dictionary.WINDOWS.size() + " window."
				+ " Logout lalu login kembali.";
	}

	/**
	 * JSA memilih level risiko langsung. Kolom skor lama dinonaktifkan; NOT NULL-nya (juga Hazard,
	 * yang kosong pada langkah dari template) dilepas agar baris baru bisa disimpan. Data lama tetap ada.
	 */
	private void retireJsaScoring(MTable table) throws SQLException {
		for (String column : new String[] { "Likelihood", "Severity", "ResidualLikelihood", "ResidualSeverity",
				"Hazard" }) {
			int id = columnId(table, column);
			if (id <= 0) // instalasi baru
				continue;
			DB.executeUpdateEx("UPDATE AD_Column SET IsMandatory='N' WHERE AD_Column_ID=?",
					new Object[] { id }, get_TrxName());
			executeRaw("ALTER TABLE HSE_JSALine ALTER COLUMN " + column + " DROP NOT NULL");
			if (!column.equals("Hazard"))
				retireColumn("HSE_JSALine", column);
		}
		// JSA hanya mengenal Low, Medium, High
		for (String column : new String[] { "InitialRisk", "ResidualRisk" })
			DB.executeUpdateEx("UPDATE HSE_JSALine SET " + column + "='H' WHERE " + column + "='E'", get_TrxName());
	}

	/** Level risiko JSA diisi user; pilihan residual mengikuti level awal. */
	private void configureJsaRisk(MTable table) {
		for (String column : new String[] { "InitialRisk", "ResidualRisk" }) {
			int id = columnId(table, column);
			DB.executeUpdateEx("UPDATE AD_Column SET AD_Reference_Value_ID=?, IsUpdateable='Y' WHERE AD_Column_ID=?",
					new Object[] { references.get("HSE_JsaRisk"), id }, get_TrxName());
			DB.executeUpdateEx("UPDATE AD_Field SET IsReadOnly='N' WHERE AD_Column_ID=?",
					new Object[] { id }, get_TrxName());
		}
		columnRule(table, "ResidualRisk", "HSE_JSA_ResidualRisk",
				"(AD_Ref_List.Value='L' OR (AD_Ref_List.Value='M' AND '@InitialRisk@'='H'))");
	}

	/** Incident hanya boleh merujuk permit yang sudah disetujui. */
	private void restrictIncidentPermit(MTable table) {
		int id = find("AD_Val_Rule", "Name=?", "HSE_Permit_Approved");
		if (id <= 0) {
			org.compiere.model.MValRule rule = new org.compiere.model.MValRule(getCtx(), 0, get_TrxName());
			rule.setName("HSE_Permit_Approved");
			rule.setType("S");
			rule.setCode("HSE_Permit.DocStatus IN ('CO','CL')");
			rule.setEntityType(ENTITY);
			rule.saveEx();
			id = rule.getAD_Val_Rule_ID();
		}
		DB.executeUpdateEx("UPDATE AD_Column SET AD_Val_Rule_ID=? WHERE AD_Column_ID=?",
				new Object[] { id, columnId(table, "HSE_Permit_ID") }, get_TrxName());
		// Work Reference mengikuti PTW; hanya bisa diisi manual bila Incident tanpa PTW
		DB.executeUpdateEx("UPDATE AD_Column SET ReadOnlyLogic='@HSE_Permit_ID:0@>0' WHERE AD_Column_ID=?",
				new Object[] { columnId(table, "HSE_WorkReference_ID") }, get_TrxName());
	}

	/** Field referensi mengikuti Source Type; aman dijalankan ulang. */
	private void configureWorkReference(MTable table) {
		int ruleId = find("AD_Val_Rule", "Name=?", "HSE_WR_Order");
		org.compiere.model.MValRule rule = new org.compiere.model.MValRule(getCtx(), Math.max(ruleId, 0), get_TrxName());
		rule.setName("HSE_WR_Order");
		rule.setType("S");
		rule.setCode("C_Order.IsSOTrx=(CASE WHEN '@SourceType@'='SO' THEN 'Y' ELSE 'N' END)"
				+ " AND C_Order.DocStatus IN ('CO','CL')");
		rule.setEntityType(ENTITY);
		rule.saveEx();

		sourceField(table, "C_Order_ID", DisplayType.Search, "@SourceType@='SO' | @SourceType@='PO'");
		sourceField(table, "C_Project_ID", DisplayType.TableDir, "@SourceType@='PJ'");
		sourceField(table, "R_Request_ID", DisplayType.Search, "@SourceType@='RQ'");
		DB.executeUpdateEx("UPDATE AD_Column SET AD_Val_Rule_ID=? WHERE AD_Column_ID=?",
				new Object[] { rule.getAD_Val_Rule_ID(), columnId(table, "C_Order_ID") }, get_TrxName());

		// tersembunyi: hanya mengisi konteks IsSOTrx untuk info window Order
		DB.executeUpdateEx("UPDATE AD_Field SET IsDisplayed='N', IsDisplayedGrid='N' WHERE AD_Column_ID=?",
				new Object[] { columnId(table, "IsSOTrx") }, get_TrxName());
		DB.executeUpdateEx("UPDATE HSE_WorkReference SET IsSOTrx=(CASE WHEN SourceType='SO' THEN 'Y' ELSE 'N' END)",
				get_TrxName());
	}

	private void sourceField(MTable table, String columnName, int reference, String logic) {
		int id = columnId(table, columnName);
		DB.executeUpdateEx("UPDATE AD_Column SET AD_Reference_ID=?, MandatoryLogic=? WHERE AD_Column_ID=?",
				new Object[] { reference, logic, id }, get_TrxName());
		DB.executeUpdateEx("UPDATE AD_Field SET DisplayLogic=? WHERE AD_Column_ID=?",
				new Object[] { logic, id }, get_TrxName());
	}

	/** Equipment Template menjadi kategori: unit alat jadi tab anaknya dan PTW difilter per kategori. */
	private void configureEquipmentCategory(Map<String, MTable> tables) {
		MTable category = tables.get("HSE_EquipmentTemplate");
		MTable unit = tables.get("HSE_Equipment");
		MTable line = tables.get("HSE_PermitEquipment");
		int windowId = find("AD_Window", "Name=?", "HSE Equipment Template");

		// Nama template bisa sama antar Permit Type, jadi keduanya tampil di lookup
		DB.executeUpdateEx("UPDATE AD_Column SET IsIdentifier='Y', SeqNo=1 WHERE AD_Column_ID=?",
				new Object[] { columnId(category, "Name") }, get_TrxName());
		DB.executeUpdateEx("UPDATE AD_Column SET IsIdentifier='Y', SeqNo=2 WHERE AD_Column_ID=?",
				new Object[] { columnId(category, "PermitType") }, get_TrxName());

		DB.executeUpdateEx("UPDATE AD_Tab SET AD_Column_ID=?, Parent_Column_ID=?, TabLevel=1, IsSingleRow='N'"
				+ " WHERE AD_Window_ID=? AND AD_Table_ID=?",
				new Object[] { columnId(unit, "HSE_EquipmentTemplate_ID"),
						columnId(category, "HSE_EquipmentTemplate_ID"), windowId, unit.getAD_Table_ID() },
				get_TrxName());
		DB.executeUpdateEx("UPDATE AD_Table SET AD_Window_ID=? WHERE AD_Table_ID=?",
				new Object[] { windowId, unit.getAD_Table_ID() }, get_TrxName());
		// link ke induk tidak perlu tampil di tab anak
		DB.executeUpdateEx("UPDATE AD_Field SET IsDisplayed='N', IsDisplayedGrid='N' WHERE AD_Column_ID=?"
				+ " AND AD_Tab_ID IN (SELECT AD_Tab_ID FROM AD_Tab WHERE AD_Window_ID=?)",
				new Object[] { columnId(unit, "HSE_EquipmentTemplate_ID"), windowId }, get_TrxName());

		columnRule(line, "HSE_EquipmentTemplate_ID", "HSE_EquipmentTemplate_PermitType",
				"HSE_EquipmentTemplate.PermitType='@PermitType@'");
		columnRule(line, "HSE_Equipment_ID", "HSE_Equipment_ByTemplate",
				"(@HSE_EquipmentTemplate_ID:0@=0 OR HSE_Equipment.HSE_EquipmentTemplate_ID=@HSE_EquipmentTemplate_ID:0@)");
		String old = "(SELECT x.HSE_EquipmentTemplate_ID FROM HSE_PermitEquipment x"
				+ " WHERE x.HSE_PermitEquipment_ID=@HSE_PermitEquipment_ID:0@)";
		columnRule(tables.get("HSE_PermitChangeLine"), "HSE_Equipment_ID", "HSE_Equipment_SameTemplate",
				"(COALESCE(" + old + ",0)=0 OR HSE_Equipment.HSE_EquipmentTemplate_ID=" + old + ")");

		// PTW: template dipilih dulu, lalu unitnya
		placeField("HSE Permit to Work", line, "HSE_EquipmentTemplate_ID", 45, 1);
		placeField("HSE Permit to Work", line, "HSE_Equipment_ID", 50, 4);

		retireEquipmentWindow(unit);
	}

	/**
	 * Window "HSE Equipment" versi lama tetap aktif selama masih ada unit tanpa template (tidak
	 * terlihat di tab anak). Setelah semua diisi, jalankan HSE_Setup lagi untuk menonaktifkannya.
	 */
	private void retireEquipmentWindow(MTable unit) {
		int oldId = find("AD_Window", "Name=?", "HSE Equipment");
		if (oldId <= 0)
			return;
		int orphans = DB.getSQLValueEx(get_TrxName(),
				"SELECT COUNT(*) FROM HSE_Equipment WHERE IsActive='Y' AND HSE_EquipmentTemplate_ID IS NULL");
		createTab(new MWindow(getCtx(), oldId, get_TrxName()), new Dictionary.Tab("HSE_Equipment", "Equipment", 0),
				unit, 10, false);
		placeField("HSE Equipment", unit, "HSE_EquipmentTemplate_ID", 25, 1);
		String active = orphans > 0 ? "Y" : "N";
		DB.executeUpdateEx("UPDATE AD_Window SET IsActive=? WHERE AD_Window_ID=?",
				new Object[] { active, oldId }, get_TrxName());
		DB.executeUpdateEx("UPDATE AD_Menu SET IsActive=? WHERE AD_Window_ID=?",
				new Object[] { active, oldId }, get_TrxName());
		if (orphans > 0)
			addLog(orphans + " unit alat belum punya Equipment Template: isi lewat window HSE Equipment,"
					+ " lalu jalankan HSE_Setup lagi");
	}

	/** Baris checklist lama: Template bila namanya ada di template jenis permitnya, selain itu Manual. */
	private void backfillChecklistSource() {
		DB.executeUpdateEx("UPDATE HSE_PermitLine SET ChecklistSource=(CASE WHEN EXISTS (SELECT 1 FROM HSE_Permit p"
				+ " JOIN HSE_ChecklistTemplate t ON (t.AD_Client_ID=p.AD_Client_ID AND t.PermitType=p.PermitType)"
				+ " WHERE p.HSE_Permit_ID=HSE_PermitLine.HSE_Permit_ID AND t.Name=HSE_PermitLine.Name)"
				+ " THEN 'TP' ELSE 'MN' END) WHERE ChecklistSource IS NULL", get_TrxName());
	}

	/** Tampilkan Source dan teks lengkap; isi item JSA tidak bisa diubah di window. */
	private void configureChecklist(MTable table) {
		placeField("HSE Permit to Work", table, "ChecklistSource", 45, 1);
		placeField("HSE Permit to Work", table, "Description", 55, 1);
		DB.executeUpdateEx("UPDATE AD_Field SET ColumnSpan=5, NumLines=3, IsDisplayedGrid='N' WHERE AD_Column_ID=?",
				new Object[] { columnId(table, "Description") }, get_TrxName());
		for (String column : new String[] { "Name", "IsMandatory", "IsActive" })
			DB.executeUpdateEx("UPDATE AD_Column SET ReadOnlyLogic='@ChecklistSource@=JS' WHERE AD_Column_ID=?",
					new Object[] { columnId(table, column) }, get_TrxName());
	}

	/** Lookup Work Reference dan JSA dibatasi, lalu atur posisi field JSA. */
	private void configureJsa(Map<String, MTable> tables) {
		MTable permit = tables.get("HSE_Permit");
		// JSA dan PTW hanya menawarkan Work Reference Approved; yang Closed (CL) tidak muncul
		String approvedWr = "HSE_WorkReference.HSEStatus='AP' AND HSE_WorkReference.IsActive='Y'";
		columnRule(permit, "HSE_WorkReference_ID", "HSE_WorkReference_Approved", approvedWr);
		columnRule(tables.get("HSE_JSA"), "HSE_WorkReference_ID", "HSE_WorkReference_Approved", approvedWr);
		// Satu arah saja: rule Work Reference tidak boleh merujuk @HSE_JSA_ID@, karena dua rule yang
		// saling merujuk membuat window mengosongkan kedua field bergantian. Arah JSA -> Work Reference
		// ditangani PermitJsaCallout.
		columnRule(permit, "HSE_JSA_ID", "HSE_JSA_Approved",
				"HSE_JSA.HSEStatus='AP' AND HSE_JSA.IsActive='Y'"
				+ " AND (@HSE_WorkReference_ID:0@=0 OR HSE_JSA.HSE_WorkReference_ID=@HSE_WorkReference_ID:0@)"
				+ " AND EXISTS (SELECT 1 FROM HSE_WorkReference w"
				+ " WHERE w.HSE_WorkReference_ID=HSE_JSA.HSE_WorkReference_ID AND w.HSEStatus='AP')");
		configureJsaRisk(tables.get("HSE_JSALine"));
		columnRule(tables.get("HSE_SEO"), "PIC_Role_ID", "HSE_Role_Tenant",
				"AD_Role.IsActive='Y' AND AD_Role.AD_Client_ID=@#AD_Client_ID@");
		placeField("HSE Permit to Work", permit, "HSE_JSA_ID", 135, 4);
		placeField("HSE Incident", tables.get("HSE_Incident"), "HSE_JSA_ID", 75, 4);
		MTable template = tables.get("HSE_ChecklistTemplate");
		configureJsaRisk(template);
		arrange("HSE Checklist Template", template, "AD_Client_ID:1:2", "AD_Org_ID:4:2", "PermitType:1:2",
				"SeqNo:4:2", "Name:1:5", "Hazard:1:5", "Consequence:1:5", "ExistingControl:1:5", "InitialRisk:1:2",
				"ControlMeasure:1:5", "ControlType:1:2", "ResidualRisk:4:2", "IsMandatory:2:2", "IsActive:5:2");
		arrange("HSE JSA", tables.get("HSE_JSA"), "AD_Client_ID:1:2", "AD_Org_ID:4:2", "DocumentNo:1:2", "DateDoc:4:2",
				"Name:1:5", "PermitType:1:2", "HSE_WorkReference_ID:1:2", "WorkSupervisor_ID:4:2", "WorkLocation:1:5",
				"Description:1:5", "PPE:1:5", "EmergencyPlan:1:5", "HSEStatus:1:2", "DocStatus:4:2",
				"ApprovedBy_ID:1:2", "DateApproved:4:2", "ClosedBy_ID:1:2", "DateClosed:4:2", "StatusNote:1:5",
				"DocAction:1:2", "IsActive:4:2", "ApprovalStep:1:2", "IsApproved:4:2", "Processed:1:2");
		arrange("HSE JSA", tables.get("HSE_JSALine"), "AD_Client_ID:1:2", "AD_Org_ID:4:2", "HSE_JSA_ID:1:2", "SeqNo:4:2",
				"WorkStep:1:5", "Hazard:1:5", "Consequence:1:5", "ExistingControl:1:5", "InitialRisk:1:2",
				"ControlMeasure:1:5", "ControlType:1:2", "ResidualRisk:4:2", "PIC_ID:1:2", "DueDate:4:2",
				"IsMandatory:2:2", "IsResidualAcceptable:5:2", "IsActive:2:2");
	}

	/** Tiap item "Kolom:XPosition:ColumnSpan", urutan item = urutan field di window. */
	private void arrange(String windowName, MTable table, String... items) {
		int seqNo = 0;
		for (String item : items) {
			String[] p = item.split(":");
			seqNo += 10;
			DB.executeUpdateEx("UPDATE AD_Field SET SeqNo=?, SeqNoGrid=?, XPosition=?, ColumnSpan=? WHERE AD_Column_ID=?"
					+ " AND AD_Tab_ID IN (SELECT t.AD_Tab_ID FROM AD_Tab t JOIN AD_Window w"
					+ " ON (w.AD_Window_ID=t.AD_Window_ID) WHERE w.Name=?)",
					new Object[] { seqNo, seqNo, Integer.parseInt(p[1]), Integer.parseInt(p[2]), columnId(table, p[0]),
							windowName },
					get_TrxName());
		}
	}

	private void columnRule(MTable table, String columnName, String ruleName, String code) {
		int id = find("AD_Val_Rule", "Name=?", ruleName);
		MValRule rule = new MValRule(getCtx(), Math.max(id, 0), get_TrxName());
		rule.setName(ruleName);
		rule.setType("S");
		rule.setCode(code);
		rule.setEntityType(ENTITY);
		rule.saveEx();
		DB.executeUpdateEx("UPDATE AD_Column SET AD_Val_Rule_ID=? WHERE AD_Column_ID=?",
				new Object[] { rule.getAD_Val_Rule_ID(), columnId(table, columnName) }, get_TrxName());
	}

	private void placeField(String windowName, MTable table, String columnName, int seqNo, int xPosition) {
		DB.executeUpdateEx("UPDATE AD_Field SET SeqNo=?, SeqNoGrid=?, XPosition=?, ColumnSpan=2, IsDisplayed='Y',"
				+ " IsDisplayedGrid='Y' WHERE AD_Column_ID=? AND AD_Tab_ID IN (SELECT t.AD_Tab_ID FROM AD_Tab t"
				+ " JOIN AD_Window w ON (w.AD_Window_ID=t.AD_Window_ID) WHERE w.Name=?)",
				new Object[] { seqNo, seqNo, xPosition, columnId(table, columnName), windowName }, get_TrxName());
	}

	/** Default SeqNo = nomor terakhir + 1 dalam induk yang sama; aman dijalankan ulang. */
	private void configureSequenceDefaults() {
		String[][] tables = {
				{ "HSE_HIRALine", "HSE_HIRA_ID" }, { "HSE_JSALine", "HSE_JSA_ID" }, { "HSE_PermitLine", "HSE_Permit_ID" },
				{ "HSE_PermitEquipment", "HSE_Permit_ID" }, { "HSE_PermitPersonnel", "HSE_Permit_ID" },
				{ "HSE_PermitChangeLine", "HSE_PermitChange_ID" }, { "HSE_IncidentEquipment", "HSE_Incident_ID" },
				{ "HSE_IncidentChecklist", "HSE_Incident_ID" }, { "HSE_IncidentHIRAReview", "HSE_Incident_ID" },
				{ "HSE_CAPAAction", "HSE_CAPA_ID" },
				// template tidak punya induk; per Permit Type diatur SequenceCallout
				{ "HSE_ChecklistTemplate", null }, { "HSE_EquipmentTemplate", null } };
		for (String[] def : tables) {
			String parent = def[1] == null ? "AD_Client_ID=@#AD_Client_ID@" : def[1] + "=@" + def[1] + "@";
			String logic = "@SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM " + def[0] + " WHERE " + parent;
			DB.executeUpdateEx("UPDATE AD_Column SET DefaultValue=? WHERE ColumnName='SeqNo' AND AD_Table_ID IN"
					+ " (SELECT AD_Table_ID FROM AD_Table WHERE TableName=?)", new Object[] { logic, def[0] },
					get_TrxName());
		}
	}

	/** Teks Personnel lama di header menjadi satu baris Personil; aman dijalankan ulang. */
	private void movePersonnelText() {
		// instalasi baru tidak punya kolom lama
		if (find("AD_Column", "ColumnName='Personnel' AND AD_Table_ID IN"
				+ " (SELECT AD_Table_ID FROM AD_Table WHERE TableName='HSE_Permit')") <= 0)
			return;
		List<List<Object>> rows = DB.getSQLArrayObjectsEx(get_TrxName(),
				"SELECT p.HSE_Permit_ID, p.AD_Client_ID, p.AD_Org_ID, p.Personnel FROM HSE_Permit p"
				+ " WHERE TRIM(p.Personnel)<>'' AND NOT EXISTS (SELECT 1 FROM HSE_PermitPersonnel x"
				+ " WHERE x.HSE_Permit_ID=p.HSE_Permit_ID)");
		if (rows == null)
			return;
		for (List<Object> row : rows) {
			int permitId = ((Number) row.get(0)).intValue();
			int clientId = ((Number) row.get(1)).intValue();
			String text = row.get(3).toString();
			// SQL langsung: permit yang sudah diajukan menolak baris baru lewat model
			DB.executeUpdateEx("INSERT INTO HSE_PermitPersonnel (HSE_PermitPersonnel_ID, HSE_PermitPersonnel_UU,"
					+ " AD_Client_ID, AD_Org_ID, IsActive, Created, CreatedBy, Updated, UpdatedBy,"
					+ " HSE_Permit_ID, SeqNo, Name, Note)"
					+ " VALUES (?, generate_uuid(), ?, ?, 'Y', getDate(), ?, getDate(), ?, ?, 10, ?, ?)",
					new Object[] { DB.getNextID(clientId, "HSE_PermitPersonnel", get_TrxName()), clientId,
							((Number) row.get(2)).intValue(), getAD_User_ID(), getAD_User_ID(), permitId,
							text.substring(0, Math.min(text.length(), 255)), text },
					get_TrxName());
		}
		addLog("Teks Personnel lama dipindahkan: " + rows.size() + " permit");
	}

	/**
	 * Struktur lama (satu baris per sertifikat) menjadi satu header per user + detail sertifikat.
	 * Hanya berjalan selama kolom lama masih aktif. Header ganda dinonaktifkan, tidak dihapus.
	 */
	private void splitPersonnelTemplate() {
		if (find("AD_Column", "ColumnName='CertificateNo' AND IsActive='Y' AND AD_Table_ID IN"
				+ " (SELECT AD_Table_ID FROM AD_Table WHERE TableName='HSE_PersonnelTemplate')") <= 0)
			return;
		List<List<Object>> rows = DB.getSQLArrayObjectsEx(get_TrxName(),
				"SELECT HSE_PersonnelTemplate_ID, AD_Client_ID, AD_User_ID FROM HSE_PersonnelTemplate"
				+ " ORDER BY AD_Client_ID, AD_User_ID, IsActive DESC, HSE_PersonnelTemplate_ID");
		if (rows == null)
			return;
		Map<String, Integer> headers = new HashMap<>();
		int merged = 0;
		for (List<Object> row : rows) {
			int oldId = ((Number) row.get(0)).intValue();
			int clientId = ((Number) row.get(1)).intValue();
			// baris pertama per user (aktif, ID terkecil) menjadi header
			int headerId = headers.computeIfAbsent(clientId + ":" + row.get(2), key -> oldId);
			int detailId = DB.getNextID(clientId, "HSE_PersonnelDetail", get_TrxName());
			int inserted = DB.executeUpdateEx("INSERT INTO HSE_PersonnelDetail (HSE_PersonnelDetail_ID,"
					+ " HSE_PersonnelDetail_UU, AD_Client_ID, AD_Org_ID, IsActive, Created, CreatedBy, Updated, UpdatedBy,"
					+ " HSE_PersonnelTemplate_ID, PersonnelRole, CertificateName, CertificateNo, CertificateExpiry)"
					+ " SELECT ?, generate_uuid(), AD_Client_ID, AD_Org_ID, IsActive, getDate(), ?, getDate(), ?,"
					+ " ?, PersonnelRole, CertificateName, CertificateNo, CertificateExpiry FROM HSE_PersonnelTemplate"
					+ " WHERE HSE_PersonnelTemplate_ID=? AND (PersonnelRole IS NOT NULL OR CertificateName IS NOT NULL"
					+ " OR CertificateNo IS NOT NULL OR CertificateExpiry IS NOT NULL)",
					new Object[] { detailId, getAD_User_ID(), getAD_User_ID(), headerId, oldId }, get_TrxName());
			for (String table : new String[] { "HSE_PermitPersonnel", "HSE_PermitChangeLine" })
				DB.executeUpdateEx("UPDATE " + table + " SET HSE_PersonnelTemplate_ID=?, HSE_PersonnelDetail_ID=?"
						+ " WHERE HSE_PersonnelTemplate_ID=?",
						new Object[] { headerId, inserted > 0 ? detailId : null, oldId }, get_TrxName());
			if (oldId == headerId)
				continue;
			DB.executeUpdateEx("UPDATE HSE_PersonnelTemplate SET CompanyName="
					+ "(SELECT CompanyName FROM HSE_PersonnelTemplate WHERE HSE_PersonnelTemplate_ID=?)"
					+ " WHERE HSE_PersonnelTemplate_ID=? AND CompanyName IS NULL",
					new Object[] { oldId, headerId }, get_TrxName());
			DB.executeUpdateEx("UPDATE HSE_PersonnelTemplate SET IsActive='N' WHERE HSE_PersonnelTemplate_ID=?",
					new Object[] { oldId }, get_TrxName());
			merged++;
		}
		addLog("Personnel Template dipecah: " + headers.size() + " header, " + merged + " baris ganda dinonaktifkan");
	}

	/** Pilihan sertifikat dibatasi pada personil yang dipilih. */
	private void filterCertificateLookup(Map<String, MTable> tables) {
		int id = find("AD_Val_Rule", "Name=?", "HSE_PersonnelDetail_Template");
		if (id <= 0) {
			MValRule rule = new MValRule(getCtx(), 0, get_TrxName());
			rule.setName("HSE_PersonnelDetail_Template");
			rule.setType("S");
			rule.setCode("HSE_PersonnelDetail.HSE_PersonnelTemplate_ID=@HSE_PersonnelTemplate_ID@");
			rule.setEntityType(ENTITY);
			rule.saveEx();
			id = rule.getAD_Val_Rule_ID();
		}
		for (String table : new String[] { "HSE_PermitPersonnel", "HSE_PermitChangeLine" })
			DB.executeUpdateEx("UPDATE AD_Column SET AD_Val_Rule_ID=? WHERE AD_Column_ID=?",
					new Object[] { id, columnId(tables.get(table), "HSE_PersonnelDetail_ID") }, get_TrxName());
	}

	/** Urutan field tab Personil; kolom baru jika tidak diatur akan jatuh di paling akhir. */
	private void arrangePersonnelTab() {
		String[] order = { "SeqNo", "HSE_PersonnelTemplate_ID", "HSE_PersonnelDetail_ID", "Name", "AD_User_ID", "PersonnelRole", "CompanyName",
				"CertificateName", "CertificateNo", "CertificateExpiry", "Note" };
		String where = " AND AD_Column_ID IN (SELECT c.AD_Column_ID FROM AD_Column c JOIN AD_Table t"
				+ " ON (t.AD_Table_ID=c.AD_Table_ID) WHERE t.TableName='HSE_PermitPersonnel' AND UPPER(c.ColumnName)=UPPER(?))";
		for (int i = 0; i < order.length; i++) {
			int seqNo = (i + 1) * 10;
			DB.executeUpdateEx("UPDATE AD_Field SET SeqNo=?, SeqNoGrid=? WHERE IsDisplayed='Y'" + where,
					new Object[] { seqNo, seqNo, order[i] }, get_TrxName());
		}
		// user internal hanya terisi lewat Personil Terdaftar
		DB.executeUpdateEx("UPDATE AD_Field SET IsReadOnly='Y' WHERE IsActive='Y'" + where,
				new Object[] { "AD_User_ID" }, get_TrxName());
	}

	/** Diisi setelah permit Complete (Processed=Y), jadi harus tetap bisa diubah di window. */
	private void keepEditableAfterComplete() {
		DB.executeUpdateEx("UPDATE AD_Column SET IsAlwaysUpdateable='Y'"
				+ " WHERE ColumnName IN ('StatusNote','ClosureNote','IsWorkAreaChecked')"
				+ " AND AD_Table_ID IN (SELECT AD_Table_ID FROM AD_Table WHERE TableName='HSE_Permit')",
				get_TrxName());
	}

	/** Nonaktifkan field dan kolom lama; kolom database dan isinya tidak dihapus. */
	private void retireColumn(String tableName, String columnName) {
		int id = find("AD_Column", "ColumnName=? AND AD_Table_ID IN (SELECT AD_Table_ID FROM AD_Table WHERE TableName=?)",
				columnName, tableName);
		if (id <= 0)
			return;
		DB.executeUpdateEx("UPDATE AD_Field SET IsActive='N' WHERE AD_Column_ID=?", new Object[] { id }, get_TrxName());
		DB.executeUpdateEx("UPDATE AD_Column SET IsActive='N', IsIdentifier='N' WHERE AD_Column_ID=?", new Object[] { id }, get_TrxName());
	}

	private int find(String table, String where, Object... params) {
		return DB.getSQLValueEx(get_TrxName(), "SELECT MAX(" + table + "_ID) FROM " + table + " WHERE " + where, params);
	}

	// ---------- references

	private MReference reference(String name, String validationType) {
		MReference ref = new MReference(getCtx(), 0, get_TrxName());
		ref.setName(name);
		ref.setValidationType(validationType);
		ref.setEntityType(ENTITY);
		ref.saveEx();
		references.put(name, ref.getAD_Reference_ID());
		return ref;
	}

	private void createLists() {
		for (String[] list : Dictionary.LISTS) {
			int id = find("AD_Reference", "Name=?", list[0]);
			MReference ref = id > 0 ? new MReference(getCtx(), id, get_TrxName()) : reference(list[0], "L");
			references.put(list[0], ref.getAD_Reference_ID());
			for (int i = 1; i < list.length; i++) {
				String[] item = list[i].split("=", 2);
				if (DB.getSQLValueEx(get_TrxName(), "SELECT COUNT(*) FROM AD_Ref_List WHERE AD_Reference_ID=? AND Value=?",
						ref.getAD_Reference_ID(), item[0]) > 0) {
					DB.executeUpdateEx("UPDATE AD_Ref_List SET Name=? WHERE AD_Reference_ID=? AND Value=?",
							new Object[] { item[1], ref.getAD_Reference_ID(), item[0] }, get_TrxName());
					continue;
				}
				MRefList entry = new MRefList(getCtx(), 0, get_TrxName());
				entry.setAD_Reference_ID(ref.getAD_Reference_ID());
				entry.setValue(item[0]);
				entry.setName(item[1]);
				entry.setEntityType(ENTITY);
				entry.saveEx();
			}
		}
	}

	private void createLookups() {
		for (String[] def : Dictionary.LOOKUPS) {
			int id = find("AD_Reference", "Name=?", def[0]);
			if (id > 0) {
				references.put(def[0], id);
				continue;
			}
			MReference ref = reference(def[0], "T");
			MTable table = MTable.get(getCtx(), def[1], get_TrxName());
			// HSE_HIRA.DocumentNo dibuat sebelum lookup karena kolom inti didahulukan
			int key = columnId(table, def[2]);
			int display = columnId(table, def[3]);
			if (key <= 0 || display <= 0)
				throw new AdempiereException("Kolom lookup tidak ditemukan: " + def[0]);
			MRefTable rt = new MRefTable(getCtx(), 0, get_TrxName());
			rt.setAD_Reference_ID(ref.getAD_Reference_ID());
			rt.setAD_Table_ID(table.getAD_Table_ID());
			rt.setAD_Key(key);
			rt.setAD_Display(display);
			rt.setEntityType(ENTITY);
			rt.saveEx();
		}
	}

	private int columnId(MTable table, String columnName) {
		// unique index AD_Column tidak membedakan huruf besar/kecil
		return find("AD_Column", "AD_Table_ID=? AND UPPER(ColumnName)=UPPER(?)", table.getAD_Table_ID(), columnName);
	}

	// ---------- processes

	private MProcess process(String value, String name, Class<?> clazz) {
		int id = find("AD_Process", "Value=?", value);
		MProcess p = new MProcess(getCtx(), Math.max(id, 0), get_TrxName());
		if (id <= 0) {
			p.setValue(value);
			p.setName(name);
			p.setClassname(clazz.getName());
			p.setEntityType(ENTITY);
			p.setAccessLevel(MProcess.ACCESSLEVEL_All);
			p.saveEx();
		}
		processes.put(value, p.getAD_Process_ID());
		return p;
	}

	private void parameter(MProcess process, int seqNo, String column, String label, int type, int referenceValue,
			boolean mandatory) {
		if (find("AD_Process_Para", "AD_Process_ID=? AND ColumnName=?", process.getAD_Process_ID(), column) > 0)
			return;
		MProcessPara para = new MProcessPara(process);
		para.setSeqNo(seqNo);
		para.setColumnName(column);
		para.setName(label);
		para.setAD_Reference_ID(type);
		if (referenceValue > 0)
			para.setAD_Reference_Value_ID(referenceValue);
		para.setFieldLength(type == DisplayType.Text ? 2000 : 10);
		para.setIsMandatory(mandatory);
		para.setEntityType(ENTITY);
		para.saveEx();
	}

	private void createProcesses() {
		String[][] statusProcesses = { { "HSE_Permit", "HSE_PermitAction" }, { "HSE_Incident", "HSE_IncidentAction" },
				{ "HSE_CAPA", "HSE_CapaAction" } };
		for (String[] s : statusProcesses) {
			MProcess p = process(s[0] + "_Status", "Change Status " + s[0].substring(4), org.nsoft.hse.process.ChangeStatus.class);
			parameter(p, 10, "ToStatus", "Target Status", DisplayType.List, references.get(s[1]), true);
			parameter(p, 20, "StatusNote", "Note", DisplayType.Text, 0, false);
			// instalasi lama memakai daftar status lengkap
			DB.executeUpdateEx("UPDATE AD_Process_Para SET AD_Reference_Value_ID=? WHERE AD_Process_ID=? AND ColumnName='ToStatus'",
					new Object[] { references.get(s[1]), p.getAD_Process_ID() }, get_TrxName());
		}
		process("HSE_ReviseHIRA", "Create HIRA Revision", org.nsoft.hse.process.ReviseHira.class);
		process("HSE_CreateCAPA", "Create CAPA", org.nsoft.hse.process.CreateCapa.class);
		process("HSE_SeoToIncident", "Create Incident", org.nsoft.hse.process.SeoToIncident.class);
		process("HSE_LoadPermitData", "Load PTW Data", org.nsoft.hse.process.LoadPermitData.class);
		process("HSE_InitRiskMatrix", "HSE - Initialize Risk Matrix", org.nsoft.hse.process.InitRiskMatrix.class);
		MProcess matrix = process("HSE_GenerateRiskMatrix", "HSE - Generate Risk Matrix",
				org.nsoft.hse.process.GenerateRiskMatrix.class);
		parameter(matrix, 10, "MaxLikelihood", "Max Likelihood", DisplayType.Integer, 0, true);
		parameter(matrix, 20, "MaxSeverity", "Max Severity", DisplayType.Integer, 0, true);
		DB.executeUpdateEx("UPDATE AD_Process_Para SET DefaultValue='5' WHERE AD_Process_ID=? AND DefaultValue IS NULL",
				new Object[] { matrix.getAD_Process_ID() }, get_TrxName());
		process("HSE_CheckExpiry", "HSE - Check Expired Permits and Overdue CAPA", org.nsoft.hse.process.CheckExpiry.class);
		process("HSE_FetchWeather", "HSE - Fetch BMKG Weather", org.nsoft.hse.process.FetchWeather.class);
		MProcess mh = process("HSE_GenerateManHours", "HSE - Generate Daily Man Hours",
				org.nsoft.hse.process.GenerateManHours.class);
		parameter(mh, 10, "DateFrom", "Date From", DisplayType.Date, 0, false);
		parameter(mh, 20, "DateTo", "Date To", DisplayType.Date, 0, false);
		for (Dictionary.Flow flow : Dictionary.FLOWS)
			workflowProcess(flow);
		MProcess wr = process("HSE_CreateWorkReference", "HSE - Create Work Reference from Order",
				org.nsoft.hse.process.CreateWorkReference.class);
		parameter(wr, 10, "C_Order_ID", "Order", DisplayType.Search, 0, true);
		parameter(wr, 20, "Description", "Work Description", DisplayType.Text, 0, true);
	}

	// ---------- workflow

	/** AD_Process tanpa classname yang dipasang pada tombol Document Action. */
	private void workflowProcess(Dictionary.Flow flow) {
		String value = flow.table() + "_Workflow";
		int id = find("AD_Process", "Value=?", value);
		MProcess p = new MProcess(getCtx(), Math.max(id, 0), get_TrxName());
		if (id <= 0) {
			p.setValue(value);
			p.setName("Process " + flow.table().substring(4));
			p.setEntityType(ENTITY);
			p.setAccessLevel(MProcess.ACCESSLEVEL_All);
			p.saveEx();
		}
		processes.put(value, p.getAD_Process_ID());
	}

	private void createWorkflows(Map<String, MTable> tables) {
		WorkflowBuilder builder = new WorkflowBuilder(getCtx(), get_TrxName());
		for (Dictionary.Flow flow : Dictionary.FLOWS) {
			MTable table = tables.get(flow.table());
			int skipColumn = flow.skipColumn() == null ? 0 : columnId(table, flow.skipColumn());
			int workflowId = builder.create(flow, table, columnId(table, "IsApproved"), skipColumn);
			MProcess p = new MProcess(getCtx(), processes.get(flow.table() + "_Workflow"), get_TrxName());
			p.setAD_Workflow_ID(workflowId);
			p.saveEx();
		}
		upgradeData();
	}

	/** Rapikan record dan field dari versi plugin sebelumnya (tanpa workflow). */
	private void upgradeData() {
		// tombol Ubah Status tidak dipakai lagi pada HIRA dan SEO
		DB.executeUpdateEx("UPDATE AD_Field SET IsActive='N' WHERE AD_Column_ID IN (SELECT c.AD_Column_ID FROM AD_Column c"
				+ " JOIN AD_Table t ON (t.AD_Table_ID=c.AD_Table_ID) WHERE c.ColumnName='Processing'"
				+ " AND t.TableName IN ('HSE_HIRA','HSE_SEO'))", get_TrxName());
		String[][] completed = { { "HSE_HIRA", "'AP'" }, { "HSE_Permit", "'AC','SP','EX','CR'" },
				{ "HSE_Incident", "'CL'" }, { "HSE_SEO", "'CL'" }, { "HSE_CAPA", "'CL'" } };
		for (String[] c : completed)
			DB.executeUpdateEx("UPDATE " + c[0] + " SET DocStatus='CO', DocAction='CL', Processed='Y'"
					+ " WHERE DocStatus='DR' AND HSEStatus IN (" + c[1] + ")", get_TrxName());
		// yang sedang menunggu approval versi lama harus diajukan ulang
		String[][] pending = { { "HSE_HIRA", "'IR'", "DR" }, { "HSE_Permit", "'SB','RV'", "DR" },
				{ "HSE_CAPA", "'PV'", "IP" }, { "HSE_SEO", "'RV','AS'", "SB" } };
		for (String[] p : pending)
			DB.executeUpdateEx("UPDATE " + p[0] + " SET HSEStatus='" + p[2] + "' WHERE DocStatus='DR' AND HSEStatus IN ("
					+ p[1] + ")", get_TrxName());
	}

	private void createRoleProcess() {
		MProcess p = process("HSE_SetWorkflowRole", "HSE - Set Role Workflow", org.nsoft.hse.process.SetWorkflowRole.class);
		p.setName("HSE - Set Role Workflow");
		p.saveEx();
		// parameter versi lama
		DB.executeUpdateEx("UPDATE AD_Process_Para SET IsActive='N', IsMandatory='N', SeqNo=900 WHERE AD_Process_ID=? AND ColumnName='AD_Role_ID'",
				new Object[] { p.getAD_Process_ID() }, get_TrxName());
		int roles = references.get("HSE_Role");
		int seq = 10;
		for (String[] r : Dictionary.ROLES) {
			parameter(p, seq, r[0], r[1], DisplayType.Search, roles, false);
			seq += 10;
		}
	}

	/** Set Role Workflow hanya dijalankan dari window HSE Approval Matrix. */
	private void removeRoleProcessMenu() {
		int menuId = find("AD_Menu", "AD_Process_ID=?", processes.get("HSE_SetWorkflowRole"));
		if (menuId > 0)
			new MMenu(getCtx(), menuId, get_TrxName()).deleteEx(true);
	}

	/**
	 * Window HSE Approval Matrix: tab utama Workflow Role (siapa yang berwenang), tab detail Approval
	 * Matrix. Web UI iDempiere tidak menampilkan tab level 0 kedua, jadi matriks harus level 1.
	 */
	private void configureApprovalWindow(MTable view, MTable matrix) {
		int windowId = find("AD_Window", "Name=?", "HSE Approval Matrix");
		removeTab(windowId, "AD_WF_Responsible"); // tab versi sebelumnya

		MTab detail = new MTab(getCtx(), find("AD_Tab", "AD_Window_ID=? AND AD_Table_ID=?", windowId,
				matrix.getAD_Table_ID()), get_TrxName());
		detail.setSeqNo(20);
		detail.setTabLevel(1);
		detail.setIsSingleRow(false);
		// semua baris matriks milik tenant yang sama dengan header
		detail.setAD_Column_ID(columnId(matrix, "AD_Client_ID"));
		detail.setParent_Column_ID(columnId(view, "AD_Client_ID"));
		detail.saveEx();

		createTab(new MWindow(getCtx(), windowId, get_TrxName()),
				new Dictionary.Tab("HSE_WorkflowRole_V", "Workflow Role", 0), view, 10, true);
		int tabId = find("AD_Tab", "AD_Window_ID=? AND AD_Table_ID=?", windowId, view.getAD_Table_ID());
		DB.executeUpdateEx("UPDATE AD_Tab SET IsSingleRow='N', IsInsertRecord='N', OrderByClause='HSE_WorkflowRole_V.Name'"
				+ " WHERE AD_Tab_ID=?", new Object[] { tabId }, get_TrxName());
		for (String column : new String[] { "AD_Org_ID", "IsActive" })
			DB.executeUpdateEx("UPDATE AD_Field SET IsDisplayed='N', IsDisplayedGrid='N' WHERE AD_Tab_ID=? AND AD_Column_ID=?",
					new Object[] { tabId, columnId(view, column) }, get_TrxName());
		DB.executeUpdateEx("UPDATE AD_Field SET ColumnSpan=5, NumLines=3 WHERE AD_Tab_ID=? AND AD_Column_ID=?",
				new Object[] { tabId, columnId(view, "AuthorizedUsers") }, get_TrxName());
		processButton(tabId, "HSE_SetWorkflowRole", "Set Role Workflow");
	}

	private void removeTab(int windowId, String tableName) {
		int tabId = find("AD_Tab", "AD_Window_ID=? AND AD_Table_ID=?", windowId,
				find("AD_Table", "TableName=?", tableName));
		if (tabId <= 0)
			return;
		DB.executeUpdateEx("DELETE FROM AD_ToolBarButton WHERE AD_Tab_ID=?", new Object[] { tabId }, get_TrxName());
		MTab tab = new MTab(getCtx(), tabId, get_TrxName());
		for (MField field : tab.getFields(true, get_TrxName()))
			field.deleteEx(true);
		tab.deleteEx(true);
	}

	/** Proses sebagai tombol toolbar (Action W) pada satu tab. */
	private void processButton(int tabId, String processValue, String name) {
		int processId = processes.get(processValue);
		if (find("AD_ToolBarButton", "AD_Tab_ID=? AND AD_Process_ID=?", tabId, processId) > 0)
			return;
		MToolBarButton button = new MToolBarButton(getCtx(), 0, get_TrxName());
		button.setName(name);
		button.setComponentName(processValue);
		button.setAction("W");
		button.setAD_Tab_ID(tabId);
		button.setAD_Process_ID(processId);
		button.setSeqNo(10);
		button.setEntityType(ENTITY);
		button.saveEx();
	}

	// ---------- tables & columns

	private MTable createTable(Dictionary.Table def) {
		int id = find("AD_Table", "TableName=?", def.name());
		MTable table = new MTable(getCtx(), Math.max(id, 0), get_TrxName());
		if (id <= 0) {
			table.setTableName(def.name());
			table.setName(def.label());
			table.setEntityType(ENTITY);
			table.setAccessLevel(MTable.ACCESSLEVEL_ClientPlusOrganization);
			table.setIsView(def.view());
			table.saveEx();
		}
		if (!MTable.ACCESSLEVEL_ClientPlusOrganization.equals(table.getAccessLevel())) {
			// tabel yang dibuat manual default-nya System only, tab-nya tersembunyi di tenant
			table.setAccessLevel(MTable.ACCESSLEVEL_ClientPlusOrganization);
			table.saveEx();
		}
		// kolom kunci & nomor dibuat lebih dulu agar lookup bisa merujuknya
		column(table, def.name() + "_ID|" + def.label() + "|id|MR", true);
		column(table, "AD_Client_ID|Client|fk|MR D=@#AD_Client_ID@", false);
		column(table, "AD_Org_ID|Organization|fk|M D=@#AD_Org_ID@", false);
		column(table, "IsActive|Active|y| D=Y", false);
		if (def.name().equals("HSE_HIRA"))
			column(table, "DocumentNo|Document No|s30|IR", false);
		return table;
	}

	/** Tab Weather: hanya baca, ditautkan lewat kolom ID dokumen induk. */
	private void configureWeatherTab(Map<String, MTable> tables, String window, String parent, String child) {
		MTable snapshot = tables.get(child);
		DB.executeUpdateEx("UPDATE AD_Tab SET AD_Column_ID=?, Parent_Column_ID=?, TabLevel=1, IsSingleRow='N',"
				+ " IsReadOnly='Y', IsInsertRecord='N' WHERE AD_Window_ID=? AND AD_Table_ID=?",
				new Object[] { columnId(snapshot, parent + "_ID"), columnId(tables.get(parent), parent + "_ID"),
						find("AD_Window", "Name=?", window), snapshot.getAD_Table_ID() },
				get_TrxName());
	}

	private void createColumns(Dictionary.Table def, MTable table) {
		for (String spec : def.columns())
			column(table, spec, false);
		if (def.view())
			return;
		column(table, def.name() + "_UU|" + def.name() + "_UU|s36|R", false);
		for (String std : new String[] { "Created|Created|dt|MR", "Updated|Updated|dt|MR",
				"CreatedBy|Created By|ref:HSE_User|MR", "UpdatedBy|Updated By|ref:HSE_User|MR" })
			column(table, std, false);
	}

	private void column(MTable table, String spec, boolean isKey) {
		String[] part = spec.split("\\|", 4);
		String name = part[0];
		if (columnId(table, name) > 0)
			return;
		String type = part[2];
		String flags = part.length > 3 ? part[3] : "";
		String defaultValue = null;
		int d = flags.indexOf("D=");
		if (d >= 0) {
			defaultValue = flags.substring(d + 2);
			flags = flags.substring(0, d);
		}

		M_Element element = M_Element.get(getCtx(), name, get_TrxName());
		if (element == null) {
			element = new M_Element(getCtx(), name, ENTITY, get_TrxName());
			element.setName(part[1]);
			element.setPrintName(part[1]);
			element.saveEx();
		}
		MColumn column = new MColumn(table);
		column.setColumnName(element.getColumnName());
		column.setAD_Element_ID(element.getAD_Element_ID());
		column.setName(element.getName());
		column.setEntityType(ENTITY);
		column.setIsKey(isKey);
		column.setIsMandatory(flags.contains("M"));
		column.setIsIdentifier(flags.contains("I"));
		column.setIsParent(flags.contains("P"));
		column.setIsUpdateable(!isKey && !flags.contains("P") && !name.startsWith("Created") && !name.equals("AD_Client_ID"));
		column.setIsSelectionColumn(name.equals("DocumentNo") || name.equals("HSEStatus") || name.equals("Name"));
		column.setDefaultValue(defaultValue);

		int length = 10;
		int reference;
		if (type.equals("id")) reference = DisplayType.ID;
		else if (type.equals("t")) { reference = DisplayType.Text; length = 2000; }
		else if (type.equals("i")) reference = DisplayType.Integer;
		else if (type.equals("n")) reference = DisplayType.Number;
		else if (type.equals("d")) { reference = DisplayType.Date; length = 7; }
		else if (type.equals("dt")) { reference = DisplayType.DateTime; length = 7; }
		else if (type.equals("y")) { reference = DisplayType.YesNo; length = 1; }
		else if (type.equals("fk")) reference = name.equals("C_Order_ID") || name.equals("C_BPartner_ID")
				|| name.equals("R_Request_ID") || name.equals("AD_User_ID") ? DisplayType.Search : DisplayType.TableDir;
		else if (type.startsWith("l:")) {
			reference = DisplayType.List;
			String key = type.substring(2);
			// "#131" = referensi bawaan iDempiere
			column.setAD_Reference_Value_ID(key.startsWith("#") ? Integer.parseInt(key.substring(1)) : references.get(key));
			length = name.equals("HSETable") ? 30 : name.equals("DocStatus") ? 2 : 3;
		} else if (type.startsWith("ref:")) {
			reference = DisplayType.Search;
			String key = type.substring(4);
			Integer id = references.get(key);
			if (id == null) {
				int found = find("AD_Reference", "Name=?", key);
				if (found <= 0)
					throw new AdempiereException("Referensi belum ada: " + key);
				id = found;
			}
			column.setAD_Reference_Value_ID(id);
		} else if (type.startsWith("btn:")) {
			reference = DisplayType.Button;
			column.setAD_Process_ID(processes.get(type.substring(4)));
			length = 1;
			column.setIsAlwaysUpdateable(true);
			if (name.equals("DocAction")) {
				column.setAD_Reference_Value_ID(135);
				length = 2;
			}
		} else if (type.startsWith("s")) {
			reference = DisplayType.String;
			length = Integer.parseInt(type.substring(1));
		} else
			throw new AdempiereException("Tipe tidak dikenal: " + type);
		column.setAD_Reference_ID(reference);
		column.setFieldLength(length);
		column.saveEx();
	}

	// ---------- database

	private List<MColumn> syncDatabase(MTable table) throws SQLException {
		List<String> existing = new ArrayList<>();
		DatabaseMetaData md = Trx.get(get_TrxName(), false).getConnection().getMetaData();
		try (ResultSet rs = md.getColumns(DB.getDatabase().getCatalog(), DB.getDatabase().getSchema(),
				table.getTableName().toLowerCase(), null)) {
			while (rs.next())
				existing.add(rs.getString("COLUMN_NAME").toLowerCase());
		}
		List<MColumn> added = new ArrayList<>();
		MColumn[] columns = table.getColumns(true);
		if (existing.isEmpty()) {
			run(table.getSQLCreate());
			executeRaw("CREATE UNIQUE INDEX " + table.getTableName() + "_uuidx ON " + table.getTableName()
					+ " (" + table.getTableName() + "_UU)");
			added.addAll(List.of(columns));
		} else {
			for (MColumn column : columns) {
				if (existing.contains(column.getColumnName().toLowerCase()))
					continue;
				run(column.getSQLAdd(table));
				added.add(column);
			}
		}
		return added;
	}

	private void addForeignKey(MColumn column) throws Exception {
		MTable table = MTable.get(getCtx(), column.getAD_Table_ID(), get_TrxName());
		DatabaseMetaData md = Trx.get(get_TrxName(), false).getConnection().getMetaData();
		String sql = MColumn.getForeignKeyConstraintSql(md, DB.getDatabase().getCatalog(), DB.getDatabase().getSchema(),
				table.getTableName().toLowerCase(), table, column, false);
		if (sql != null && !sql.isEmpty())
			run(sql);
	}

	private void run(String sql) {
		for (String statement : sql.split(DB.SQLSTATEMENT_SEPARATOR))
			if (!statement.isBlank())
				DB.executeUpdateEx(statement, get_TrxName());
	}

	/** SQL PostgreSQL apa adanya (tanpa konversi sintaks Oracle), dalam transaksi proses. */
	private void executeRaw(String sql) throws SQLException {
		try (Statement statement = Trx.get(get_TrxName(), false).getConnection().createStatement()) {
			statement.execute(sql);
		}
	}

	/** Posisi field dari META-INF/HSE_layout.sql; menimpa layout yang ada. */
	private void applyLayout() throws SQLException, IOException {
		int applied = 0;
		int missed = 0;
		try (InputStream in = HSESetup.class.getResourceAsStream("/META-INF/HSE_layout.sql")) {
			if (in == null)
				throw new AdempiereException("META-INF/HSE_layout.sql tidak ada di bundle");
			BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
			try (Statement statement = Trx.get(get_TrxName(), false).getConnection().createStatement()) {
				String line;
				while ((line = reader.readLine()) != null) {
					if (!line.startsWith("UPDATE "))
						continue;
					if (statement.executeUpdate(line) > 0)
						applied++;
					else {
						missed++;
						log.warning("Layout tidak menemukan field: " + line.substring(line.indexOf(" AND w.Name=") + 5));
					}
				}
			}
		}
		addLog("Layout diterapkan: " + applied + " field, tidak ditemukan: " + missed);
	}

	// ---------- windows & menu

	private void createWindows(Map<String, MTable> tables) {
		int folder = find("AD_Menu", "Name='HSE' AND IsSummary='Y'");
		if (folder <= 0) {
			MMenu menu = new MMenu(getCtx(), 0, get_TrxName());
			menu.setName("HSE");
			menu.setIsSummary(true);
			menu.setEntityType(ENTITY);
			menu.saveEx();
			folder = menu.getAD_Menu_ID();
		}
		int master = menuFolder("Setup/Master", folder, 10);
		int workControl = menuFolder("Work Control", folder, 20);
		int events = menuFolder("Events & Follow-up", folder, 30);
		int report = menuFolder("Report", folder, 40);
		int seq = 10;
		for (Dictionary.Window def : Dictionary.WINDOWS) {
			int id = find("AD_Window", "Name=?", def.name());
			MWindow window = new MWindow(getCtx(), Math.max(id, 0), get_TrxName());
			if (id <= 0) {
				window.setName(def.name());
				window.setWindowType(MWindow.WINDOWTYPE_Maintain);
				window.setEntityType(ENTITY);
				window.setIsSOTrx(true);
				window.saveEx();
			}
			int tabSeq = 10;
			for (Dictionary.Tab t : def.tabs()) {
				createTab(window, t, tables.get(t.table()), tabSeq, def.readOnly());
				tabSeq += 10;
			}
			for (Dictionary.Tab t : def.tabs()) {
				if (t.level() == 0) {
					MTable table = tables.get(t.table());
					if (table.getAD_Window_ID() <= 0) {
						table.setAD_Window_ID(window.getAD_Window_ID());
						table.saveEx();
					}
				}
			}
			int parent = master;
			int position = seq;
			if (WORK_CONTROL_WINDOWS.contains(def.name())) {
				parent = workControl;
				position = (WORK_CONTROL_WINDOWS.indexOf(def.name()) + 1) * 10;
			} else if (EVENT_WINDOWS.contains(def.name())) {
				parent = events;
				position = (EVENT_WINDOWS.indexOf(def.name()) + 1) * 10;
			} else if (REPORT_WINDOWS.contains(def.name()))
				parent = report;
			menuItem("W", def.name(), window.getAD_Window_ID(), parent, position);
			seq += 10;
		}
		for (String value : new String[] { "HSE_CreateWorkReference", "HSE_CheckExpiry",
				"HSE_GenerateManHours", "HSE_FetchWeather" }) {
			MProcess p = new MProcess(getCtx(), processes.get(value), get_TrxName());
			int parent = value.equals("HSE_CreateWorkReference") ? workControl
					: value.equals("HSE_CheckExpiry") ? events : master;
			menuItem("P", p.getName(), p.getAD_Process_ID(), parent, seq);
			seq += 10;
		}
		// menu "HSE Setup" (proses ini sendiri), kalau sudah ada
		int setupMenu = find("AD_Menu", "AD_Process_ID IN (SELECT AD_Process_ID FROM AD_Process WHERE Classname=?)",
				getClass().getName());
		if (setupMenu > 0)
			moveMenu(setupMenu, master, seq);
		retireTransactionFolder(folder);
	}

	private void createTab(MWindow window, Dictionary.Tab def, MTable table, int seqNo, boolean readOnly) {
		int id = find("AD_Tab", "AD_Window_ID=? AND AD_Table_ID=?", window.getAD_Window_ID(), table.getAD_Table_ID());
		MTab tab = id > 0 ? new MTab(getCtx(), id, get_TrxName()) : new MTab(window);
		if (id <= 0) {
			tab.setName(def.name());
			tab.setAD_Table_ID(table.getAD_Table_ID());
			tab.setSeqNo(seqNo);
			tab.setTabLevel(def.level());
			tab.setIsSingleRow(def.level() == 0);
			tab.setIsReadOnly(readOnly);
			tab.setEntityType(ENTITY);
			tab.saveEx();
		}
		int seq = DB.getSQLValueEx(get_TrxName(), "SELECT COALESCE(MAX(SeqNo),0) FROM AD_Field WHERE AD_Tab_ID=?",
				tab.getAD_Tab_ID());
		for (MColumn column : table.getColumns(true)) {
			String name = column.getColumnName();
			if (name.startsWith("Created") || name.startsWith("Updated")) {
				if (!table.getTableName().equals("HSE_StatusHistory") || name.startsWith("Updated"))
					continue;
			}
			if (find("AD_Field", "AD_Tab_ID=? AND AD_Column_ID=?", tab.getAD_Tab_ID(), column.getAD_Column_ID()) > 0)
				continue;
			boolean hidden = column.isKey() || name.endsWith("_UU");
			MField field = new MField(tab);
			field.setColumn(column);
			field.setEntityType(ENTITY);
			field.setIsDisplayed(!hidden);
			field.setIsDisplayedGrid(!hidden && column.getAD_Reference_ID() != DisplayType.Button);
			field.setIsReadOnly(readOnly || isSystemField(table.getTableName(), name));
			field.setColumnSpan(column.getFieldLength() >= 60 ? 5 : 2);
			if (name.equals("Processing")) {
				// elemen bawaan berlabel "Process Now"
				field.setIsCentrallyMaintained(false);
				field.setName("Change Status");
			}
			if (column.getAD_Reference_ID() == DisplayType.Text)
				field.setNumLines(3);
			if (!hidden) {
				seq += 10;
				field.setSeqNo(seq);
				field.setSeqNoGrid(seq);
			}
			field.saveEx();
		}
	}

	/**
	 * Tab "Status History" di tiap window dokumen. HSE_StatusHistory memakai AD_Table_ID + Record_ID,
	 * jadi link column = Record_ID, parent column = key dokumen, dan AD_Table_ID difilter di where clause.
	 */
	/** Instalasi lama: folder Transaction dinonaktifkan, kecuali masih berisi menu lain. */
	private void retireTransactionFolder(int hseFolder) {
		DB.executeUpdateEx("UPDATE AD_Menu SET IsActive='N' WHERE Name='Transaction' AND IsSummary='Y'"
				+ " AND AD_Menu_ID IN (SELECT Node_ID FROM AD_TreeNodeMM WHERE Parent_ID=?)"
				+ " AND NOT EXISTS (SELECT 1 FROM AD_TreeNodeMM n JOIN AD_Menu m ON (m.AD_Menu_ID=n.Node_ID)"
				+ " WHERE n.Parent_ID=AD_Menu.AD_Menu_ID AND m.IsActive='Y')",
				new Object[] { hseFolder }, get_TrxName());
	}

	/** Risk Matrix menjadi tab anak Risk Level; window dan menu lama dinonaktifkan. */
	private void configureRiskSetup(Map<String, MTable> tables) {
		MTable matrix = tables.get("HSE_RiskMatrix");
		int windowId = find("AD_Window", "Name=?", "HSE Risk Setup");
		DB.executeUpdateEx("UPDATE AD_Table SET AD_Window_ID=? WHERE AD_Table_ID=?",
				new Object[] { windowId, matrix.getAD_Table_ID() }, get_TrxName());
		// sel baru mengikuti level induknya
		DB.executeUpdateEx("UPDATE AD_Column SET DefaultValue='@RiskLevel@' WHERE AD_Column_ID=?",
				new Object[] { columnId(matrix, "RiskLevel") }, get_TrxName());
		DB.executeUpdateEx("UPDATE AD_Tab SET OrderByClause='HSE_RiskMatrix.Likelihood, HSE_RiskMatrix.Severity'"
				+ " WHERE AD_Window_ID=? AND AD_Table_ID=?",
				new Object[] { windowId, matrix.getAD_Table_ID() }, get_TrxName());
		DB.executeUpdateEx("UPDATE AD_Field SET IsReadOnly='Y' WHERE AD_Column_ID IN (?,?)",
				new Object[] { columnId(matrix, "IsAcceptable"), columnId(matrix, "HSE_RiskBand_ID") },
				get_TrxName());
		DB.executeUpdateEx("UPDATE AD_Window SET IsActive='N' WHERE Name='HSE Risk Matrix'", get_TrxName());
		DB.executeUpdateEx("UPDATE AD_Menu SET IsActive='N' WHERE AD_Window_ID IN"
				+ " (SELECT AD_Window_ID FROM AD_Window WHERE Name='HSE Risk Matrix')", get_TrxName());
		DB.executeUpdateEx("UPDATE AD_Menu SET IsActive='N' WHERE AD_Process_ID IN (SELECT AD_Process_ID FROM AD_Process"
				+ " WHERE Value IN ('HSE_InitRiskMatrix','HSE_GenerateRiskMatrix'))", get_TrxName());
	}

	/** Tenant tanpa Risk Level diberi empat level awal (window tidak kosong); matriks lama ditautkan. */
	private void seedRiskLevels() {
		for (int clientId : DB.getIDsEx(get_TrxName(),
				"SELECT AD_Client_ID FROM AD_Client WHERE AD_Client_ID>0 AND IsActive='Y'")) {
			Properties tenant = new Properties();
			tenant.setProperty("#AD_Client_ID", String.valueOf(clientId));
			tenant.setProperty("#AD_User_ID", String.valueOf(getAD_User_ID()));
			MRiskBand.seedDefaults(tenant, clientId, get_TrxName());
			MRiskBand.relink(clientId, get_TrxName());
		}
	}

	private void createHistoryTabs(Map<String, MTable> tables) {
		MTable history = tables.get("HSE_StatusHistory");
		for (Dictionary.Window def : Dictionary.WINDOWS) {
			String parentName = def.tabs().get(0).table();
			MTable parent = tables.get(parentName);
			if (def.readOnly() || find("AD_Column", "AD_Table_ID=? AND ColumnName='DocStatus'", parent.getAD_Table_ID()) <= 0)
				continue;
			MWindow window = new MWindow(getCtx(), find("AD_Window", "Name=?", def.name()), get_TrxName());
			createTab(window, new Dictionary.Tab("HSE_StatusHistory", "Status History", 1), history,
					(def.tabs().size() + 1) * 10, true);
			MTab tab = new MTab(getCtx(), find("AD_Tab", "AD_Window_ID=? AND AD_Table_ID=?",
					window.getAD_Window_ID(), history.getAD_Table_ID()), get_TrxName());
			tab.setAD_Column_ID(find("AD_Column", "AD_Table_ID=? AND ColumnName='Record_ID'", history.getAD_Table_ID()));
			tab.setParent_Column_ID(find("AD_Column", "AD_Table_ID=? AND ColumnName=?",
					parent.getAD_Table_ID(), parentName + "_ID"));
			tab.setWhereClause("HSE_StatusHistory.AD_Table_ID=" + "(SELECT AD_Table_ID FROM AD_Table WHERE TableName='"
					+ parentName + "')");
			tab.setOrderByClause("HSE_StatusHistory.Created, HSE_StatusHistory.HSE_StatusHistory_ID");
			tab.setIsReadOnly(true);
			tab.setIsInsertRecord(false);
			tab.setIsSingleRow(false);
			tab.saveEx();
			// kolom teknis tidak perlu tampil di dalam dokumennya sendiri
			DB.executeUpdateEx("UPDATE AD_Field SET IsDisplayed='N', IsDisplayedGrid='N' WHERE AD_Tab_ID=?"
					+ " AND AD_Column_ID IN (SELECT AD_Column_ID FROM AD_Column WHERE ColumnName IN"
					+ " ('AD_Client_ID','AD_Org_ID','AD_Table_ID','Record_ID','DocumentNo','IsActive'))",
					new Object[] { tab.getAD_Tab_ID() }, get_TrxName());
		}
	}

	private boolean isSystemField(String table, String column) {
		for (Dictionary.Table def : Dictionary.TABLES) {
			if (!def.name().equals(table))
				continue;
			for (String spec : def.columns()) {
				String[] part = spec.split("\\|", 4);
				if (part[0].equalsIgnoreCase(column))
					return part.length > 3 && part[3].split("D=")[0].contains("R");
			}
		}
		return false;
	}

	private void menuItem(String action, String name, int targetId, int parentId, int seqNo) {
		String target = action.equals("W") ? "AD_Window_ID" : "AD_Process_ID";
		int existing = find("AD_Menu", target + "=?", targetId);
		if (existing > 0) {
			moveMenu(existing, parentId, seqNo); // instalasi lama: pindahkan ke grupnya
			return;
		}
		MMenu menu = new MMenu(getCtx(), 0, get_TrxName());
		menu.setName(name);
		menu.setAction(action);
		if (action.equals("W"))
			menu.setAD_Window_ID(targetId);
		else
			menu.setAD_Process_ID(targetId);
		menu.setEntityType(ENTITY);
		menu.saveEx();
		moveMenu(menu.getAD_Menu_ID(), parentId, seqNo);
	}

	/** Folder dicari di bawah parent-nya, karena nama seperti "Report" bisa dipakai menu lain. */
	private int menuFolder(String name, int parentId, int seqNo) {
		int id = find("AD_Menu", "Name=? AND IsSummary='Y' AND AD_Menu_ID IN"
				+ " (SELECT Node_ID FROM AD_TreeNodeMM WHERE Parent_ID=?)", name, parentId);
		if (id <= 0) {
			MMenu menu = new MMenu(getCtx(), 0, get_TrxName());
			menu.setName(name);
			menu.setIsSummary(true);
			menu.setEntityType(ENTITY);
			menu.saveEx();
			id = menu.getAD_Menu_ID();
		}
		moveMenu(id, parentId, seqNo);
		return id;
	}

	private void moveMenu(int menuId, int parentId, int seqNo) {
		DB.executeUpdateEx("UPDATE AD_TreeNodeMM SET Parent_ID=?, SeqNo=? WHERE Node_ID=? AND AD_Tree_ID IN"
				+ " (SELECT AD_Tree_ID FROM AD_Tree WHERE TreeType='MM' AND AD_Client_ID=0)",
				new Object[] { parentId, seqNo, menuId }, get_TrxName());
	}

	// ---------- numbering & message

	/** Kode HSE pada referensi bawaan "C_DocType DocBaseType" (AD_Reference_ID=183). */
	private void createDocBaseTypes() {
		for (String[] n : Dictionary.NUMBERING) {
			String code = MHSEWorkflowDoc.DOC_BASE_TYPES.get(n[0]);
			if (DB.getSQLValueEx(get_TrxName(), "SELECT COUNT(*) FROM AD_Ref_List WHERE AD_Reference_ID=183 AND Value=?",
					code) > 0)
				continue;
			MRefList entry = new MRefList(getCtx(), 0, get_TrxName());
			entry.setAD_Reference_ID(183);
			entry.setValue(code);
			entry.setName(docTypeName(n[0]));
			entry.setEntityType(ENTITY);
			entry.saveEx();
		}
	}

	private String docTypeName(String tableName) {
		for (Dictionary.Table def : Dictionary.TABLES)
			if (def.name().equals(tableName))
				return def.label().startsWith("HSE ") ? def.label() : "HSE " + def.label();
		throw new AdempiereException("Tabel tidak dikenal: " + tableName);
	}

	/**
	 * Per tenant: sequence DocumentNo_&lt;tabel&gt; (cadangan) dan satu document type yang memakai sequence
	 * tersebut, sehingga nomor lama berlanjut. Data yang sudah ada tidak diubah.
	 */
	private void createNumbering() {
		for (int clientId : DB.getIDsEx(get_TrxName(), "SELECT AD_Client_ID FROM AD_Client WHERE AD_Client_ID>0 AND IsActive='Y'")) {
			for (String[] n : Dictionary.NUMBERING) {
				int sequenceId = DB.getSQLValueEx(get_TrxName(),
						"SELECT COALESCE(MAX(AD_Sequence_ID),0) FROM AD_Sequence WHERE AD_Client_ID=? AND Name=?",
						clientId, "DocumentNo_" + n[0]);
				if (sequenceId <= 0) {
					MSequence seq = new MSequence(getCtx(), clientId, "DocumentNo_" + n[0], 1, get_TrxName());
					seq.setPrefix(n[1] + "-@DateDoc<yyyy>@-");
					seq.setDecimalPattern("000000");
					seq.setIsAutoSequence(true);
					seq.setStartNewYear(true);
					seq.setDateColumn("DateDoc");
					seq.saveEx();
					sequenceId = seq.getAD_Sequence_ID();
				}
				createDocType(clientId, n[0], sequenceId);
			}
		}
	}

	private void createDocType(int clientId, String tableName, int sequenceId) {
		String baseType = MHSEWorkflowDoc.DOC_BASE_TYPES.get(tableName);
		if (DB.getSQLValueEx(get_TrxName(), "SELECT COUNT(*) FROM C_DocType WHERE AD_Client_ID=? AND DocBaseType=?",
				clientId, baseType) == 0) {
			if (DB.getSQLValueEx(get_TrxName(), "SELECT COUNT(*) FROM GL_Category WHERE AD_Client_ID=?", clientId) == 0) {
				addLog("Document type " + tableName + " dilewati: tenant " + clientId + " belum punya GL Category");
				return;
			}
			// context tenant: client, GL Category dan akses Document Action mengikuti tenant, bukan System
			Properties tenant = new Properties();
			tenant.setProperty("#AD_Client_ID", String.valueOf(clientId));
			tenant.setProperty("#AD_User_ID", String.valueOf(getAD_User_ID()));
			MDocType docType = new MDocType(tenant, baseType, docTypeName(tableName), get_TrxName());
			docType.setIsSOTrx(false);
			docType.setIsDefault(true);
			docType.setIsDocNoControlled(true);
			docType.setDocNoSequence_ID(sequenceId);
			docType.saveEx();
		}
		// dokumen lama belum punya document type; nomor yang sudah terbit tidak berubah
		DB.executeUpdateEx("UPDATE " + tableName + " SET C_DocType_ID=(SELECT C_DocType_ID FROM C_DocType"
				+ " WHERE AD_Client_ID=? AND DocBaseType=? AND IsActive='Y' AND AD_Org_ID=0"
				+ " ORDER BY IsDefault DESC, C_DocType_ID FETCH FIRST 1 ROWS ONLY)"
				+ " WHERE AD_Client_ID=? AND C_DocType_ID IS NULL",
				new Object[] { clientId, baseType, clientId }, get_TrxName());
	}

	/** Pilihan dibatasi per jenis dokumen, terisi default, dan tidak bisa diganti setelah nomor terbit. */
	private void configureDocTypeColumns(Map<String, MTable> tables) {
		for (String[] n : Dictionary.NUMBERING) {
			String baseType = MHSEWorkflowDoc.DOC_BASE_TYPES.get(n[0]);
			String ruleName = "HSE_DocType_" + baseType;
			int ruleId = find("AD_Val_Rule", "Name=?", ruleName);
			if (ruleId <= 0) {
				MValRule rule = new MValRule(getCtx(), 0, get_TrxName());
				rule.setName(ruleName);
				rule.setType("S");
				rule.setCode("C_DocType.DocBaseType='" + baseType + "'");
				rule.setEntityType(ENTITY);
				rule.saveEx();
				ruleId = rule.getAD_Val_Rule_ID();
			}
			String defaultLogic = "@SQL=SELECT C_DocType_ID AS DefaultValue FROM C_DocType WHERE DocBaseType='" + baseType
					+ "' AND IsActive='Y' AND AD_Client_ID=@#AD_Client_ID@ AND AD_Org_ID IN (0,@#AD_Org_ID@)"
					+ " ORDER BY IsDefault DESC, AD_Org_ID DESC, C_DocType_ID";
			DB.executeUpdateEx("UPDATE AD_Column SET AD_Val_Rule_ID=?, DefaultValue=?, IsUpdateable='N' WHERE AD_Column_ID=?",
					new Object[] { ruleId, defaultLogic, columnId(tables.get(n[0]), "C_DocType_ID") }, get_TrxName());
		}
	}

	/** Document Type berada di baris sendiri, tepat di atas Document No. */
	private void arrangeDocTypeField() {
		for (String[] n : Dictionary.NUMBERING) {
			String columnOf = "(SELECT c.AD_Column_ID FROM AD_Column c JOIN AD_Table t ON (t.AD_Table_ID=c.AD_Table_ID)"
					+ " WHERE t.TableName=? AND c.ColumnName=?)";
			String documentNo = " FROM AD_Field d WHERE d.AD_Tab_ID=f.AD_Tab_ID AND d.AD_Column_ID IN " + columnOf + ")";
			DB.executeUpdateEx("UPDATE AD_Field f SET XPosition=1, ColumnSpan=2, IsDisplayed='Y', IsDisplayedGrid='Y',"
					+ " SeqNo=COALESCE((SELECT MIN(d.SeqNo)-5" + documentNo + ", f.SeqNo),"
					+ " SeqNoGrid=COALESCE((SELECT MIN(d.SeqNoGrid)-5" + documentNo + ", f.SeqNoGrid)"
					+ " WHERE f.AD_Column_ID IN " + columnOf,
					new Object[] { n[0], "DocumentNo", n[0], "DocumentNo", n[0], "C_DocType_ID" }, get_TrxName());
		}
	}

	/** Pengali TRIR untuk view HSE_KPI_V. Nilai yang sudah diubah pengguna tidak ditimpa. */
	private void createSysConfig() {
		if (find("AD_SysConfig", "Name=? AND AD_Client_ID=0 AND AD_Org_ID=0", "HSE_TRIR_BASE") > 0)
			return;
		MSysConfig config = new MSysConfig(getCtx(), 0, get_TrxName());
		config.setName("HSE_TRIR_BASE");
		config.setValue("200000");
		config.setDescription("Pengali jam kerja TRIR: 200000 (OSHA) atau 1000000 (IOGP/migas). Angka tanpa titik/koma.");
		config.setConfigurationLevel(MSysConfig.CONFIGURATIONLEVEL_Organization);
		config.setEntityType(ENTITY);
		config.saveEx();
	}

	private void createMessage() {
		if (find("AD_Message", "Value=?", "HSE_Reminder") > 0)
			return;
		MMessage message = new MMessage(getCtx(), 0, get_TrxName());
		message.setValue("HSE_Reminder");
		message.setMsgText("HSE Reminder");
		message.setMsgType(MMessage.MSGTYPE_Information);
		message.setEntityType(ENTITY);
		message.saveEx();
	}
}
