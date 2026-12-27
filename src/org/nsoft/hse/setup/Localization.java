package org.nsoft.hse.setup;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.util.DB;

/** Nama dasar berbahasa Inggris (juga untuk instalasi lama) dan terjemahannya. */
class Localization {
	private static final String HSE_TABLES = "(SELECT AD_Table_ID FROM AD_Table WHERE TableName LIKE 'HSE%')";
	private static final String HSE_WINDOWS = "(SELECT AD_Window_ID FROM AD_Window WHERE Name LIKE 'HSE%')";

	/** Tabel AD -> filter agar hanya objek HSE yang diterjemahkan (alias b). */
	private static final String[][] SCOPE = {
		{ "AD_Element", "b.AD_Element_ID IN (SELECT AD_Element_ID FROM AD_Column WHERE AD_Table_ID IN " + HSE_TABLES + ") AND b.EntityType='U'" },
		{ "AD_Table", "b.TableName LIKE 'HSE%'" },
		{ "AD_Column", "b.AD_Table_ID IN " + HSE_TABLES },
		{ "AD_Window", "b.Name LIKE 'HSE%'" },
		{ "AD_Tab", "b.AD_Window_ID IN " + HSE_WINDOWS },
		{ "AD_Field", "b.AD_Tab_ID IN (SELECT AD_Tab_ID FROM AD_Tab WHERE AD_Window_ID IN " + HSE_WINDOWS + ")" },
		{ "AD_Menu", "b.EntityType='U'" },
		{ "AD_Process", "b.Value LIKE 'HSE%'" },
		{ "AD_Process_Para", "b.AD_Process_ID IN (SELECT AD_Process_ID FROM AD_Process WHERE Value LIKE 'HSE%')" },
		{ "AD_Ref_List", "b.AD_Reference_ID IN (SELECT AD_Reference_ID FROM AD_Reference WHERE Name LIKE 'HSE%')" },
		{ "AD_WF_Node", "b.Value LIKE 'HSE%'" } };

	private final String trxName;

	Localization(String trxName) {
		this.trxName = trxName;
	}

	private void run(String sql, Object... params) {
		DB.executeUpdateEx(sql, params, trxName);
	}

	void renameWindows() {
		String[][] renamed = { { "HSE Permit Aktif", "HSE Active Permit" },
				{ "HSE Sertifikat Expired", "HSE Certificate Expiry" },
				{ "HSE Risk Level", "HSE Risk Setup" } };
		for (String[] r : renamed) {
			run("UPDATE AD_Menu SET Name=? WHERE AD_Window_ID IN (SELECT AD_Window_ID FROM AD_Window WHERE Name=?)", r[1], r[0]);
			run("UPDATE AD_Window SET Name=? WHERE Name=?", r[1], r[0]);
		}
	}

	/** HSE_Setup hanya memberi nama saat objek dibuat; di sini nama lama ditimpa. */
	void syncNames() {
		Set<String> done = new HashSet<>();
		for (Dictionary.Table table : Dictionary.TABLES) {
			run("UPDATE AD_Table SET Name=? WHERE TableName=?", table.label(), table.name());
			for (String spec : table.columns()) {
				String[] part = spec.split("\\|", 3);
				if (done.add(part[0].toUpperCase()))
					run("UPDATE AD_Element SET Name=?, PrintName=? WHERE UPPER(ColumnName)=UPPER(?) AND EntityType='U'",
							part[1], part[1], part[0]);
			}
		}
		run("UPDATE AD_Column c SET Name=(SELECT e.Name FROM AD_Element e WHERE e.AD_Element_ID=c.AD_Element_ID)"
				+ " WHERE c.AD_Table_ID IN " + HSE_TABLES);
		run("UPDATE AD_Field f SET Name=(SELECT c.Name FROM AD_Column c WHERE c.AD_Column_ID=f.AD_Column_ID)"
				+ " WHERE f.IsCentrallyMaintained='Y' AND f.AD_Column_ID IN"
				+ " (SELECT AD_Column_ID FROM AD_Column WHERE AD_Table_ID IN " + HSE_TABLES + ")");
		run("UPDATE AD_Field SET Name='Change Status' WHERE Name='Ubah Status' AND AD_Column_ID IN"
				+ " (SELECT AD_Column_ID FROM AD_Column WHERE AD_Table_ID IN " + HSE_TABLES + ")");

		for (Dictionary.Window w : Dictionary.WINDOWS)
			for (Dictionary.Tab t : w.tabs())
				run("UPDATE AD_Tab SET Name=? WHERE AD_Window_ID IN (SELECT AD_Window_ID FROM AD_Window WHERE Name=?)"
						+ " AND AD_Table_ID IN (SELECT AD_Table_ID FROM AD_Table WHERE TableName=?)",
						t.name(), w.name(), t.table());
		run("UPDATE AD_Tab SET Name='Status History' WHERE Name='Riwayat Status' AND AD_Window_ID IN " + HSE_WINDOWS);

		for (Dictionary.Flow flow : Dictionary.FLOWS) {
			for (Dictionary.Node node : flow.approvals())
				run("UPDATE AD_WF_Node SET Name=? WHERE Value=?", node.name(), node.value());
			process(flow.table() + "_Workflow", "Process " + flow.table().substring(4));
		}
		for (String t : new String[] { "HSE_Permit", "HSE_Incident", "HSE_CAPA" }) {
			process(t + "_Status", "Change Status " + t.substring(4));
			parameter(t + "_Status", "ToStatus", "Target Status");
			parameter(t + "_Status", "StatusNote", "Note");
		}
		process("HSE_ReviseHIRA", "Create HIRA Revision");
		process("HSE_CreateCAPA", "Create CAPA");
		process("HSE_SeoToIncident", "Create Incident");
		process("HSE_LoadPermitData", "Load PTW Data");
		process("HSE_InitRiskMatrix", "HSE - Initialize Risk Matrix");
		process("HSE_GenerateRiskMatrix", "HSE - Generate Risk Matrix");
		process("HSE_CheckExpiry", "HSE - Check Expired Permits and Overdue CAPA");
		process("HSE_CreateWorkReference", "HSE - Create Work Reference from Order");
		parameter("HSE_CreateWorkReference", "Description", "Work Description");
		run("UPDATE AD_Message SET MsgText='HSE Reminder' WHERE Value='HSE_Reminder'");
	}

	private void process(String value, String name) {
		run("UPDATE AD_Process SET Name=? WHERE Value=?", name, value);
		run("UPDATE AD_Menu SET Name=? WHERE AD_Process_ID IN (SELECT AD_Process_ID FROM AD_Process WHERE Value=?)", name, value);
	}

	private void parameter(String process, String column, String name) {
		run("UPDATE AD_Process_Para SET Name=? WHERE ColumnName=? AND AD_Process_ID IN"
				+ " (SELECT AD_Process_ID FROM AD_Process WHERE Value=?)", name, column, process);
	}

	/** Terjemahan dari META-INF/HSE_<bahasa>.properties (Inggris=terjemahan). */
	boolean translate(String language) throws IOException {
		if (DB.getSQLValueEx(trxName,
				"SELECT COUNT(*) FROM AD_Language WHERE AD_Language=? AND IsSystemLanguage='Y'", language) == 0)
			return false;
		String file = "/META-INF/HSE_" + language + ".properties";
		try (InputStream in = Localization.class.getResourceAsStream(file)) {
			if (in == null)
				throw new AdempiereException(file + " tidak ada di bundle");
			BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
			String line;
			while ((line = reader.readLine()) != null) {
				int i = line.indexOf('=');
				if (i <= 0 || line.startsWith("#"))
					continue;
				String en = line.substring(0, i), local = line.substring(i + 1);
				for (String[] s : SCOPE) {
					update(language, s, "Name", en, local);
					if (s[0].equals("AD_Element"))
						update(language, s, "PrintName", en, local);
				}
				run("UPDATE AD_Message_Trl t SET MsgText=?, IsTranslated='Y' WHERE t.AD_Language=? AND t.AD_Message_ID IN"
						+ " (SELECT AD_Message_ID FROM AD_Message WHERE Value LIKE 'HSE%' AND MsgText=?)", local, language, en);
			}
		}
		return true;
	}

	private void update(String language, String[] scope, String column, String en, String local) {
		String table = scope[0];
		run("UPDATE " + table + "_Trl t SET " + column + "=?, IsTranslated='Y' WHERE t.AD_Language=? AND t."
				+ table + "_ID IN (SELECT b." + table + "_ID FROM " + table + " b WHERE b." + column + "=? AND "
				+ scope[1] + ")", local, language, en);
	}
}
