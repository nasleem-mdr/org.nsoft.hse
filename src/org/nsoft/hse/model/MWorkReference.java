package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.compiere.util.DB;
import org.compiere.util.Env;

public class MWorkReference extends MHSEWorkflowDoc {
	private static final long serialVersionUID = 1L;

	public MWorkReference(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MWorkReference(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MWorkReference(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_WorkReference"; }

	@Override public List<Step> steps() { return List.of(new Step("HSE Officer", "RV", null)); }
	@Override protected String initialStatus() { return "DR"; }
	@Override protected String completedStatus() { return "AP"; }
	@Override protected String closedStatus() { return "CL"; }
	@Override protected String approvalError(int step, int userId) {
		return userId == getCreatedBy() ? "Pembuat tidak boleh menyetujui sendiri" : null;
	}

	/** Kolom referensi untuk Source Type, atau null untuk Internal/Manual. */
	private static String referenceColumn(String sourceType) {
		return switch (sourceType) {
			case "SO", "PO" -> "C_Order_ID";
			case "PJ" -> "C_Project_ID";
			case "RQ" -> "R_Request_ID";
			default -> null;
		};
	}

	/** Dipakai JSA dan PTW: Work Reference Draft, Review, atau Closed ditolak. */
	static void checkApproved(int id, String trxName) {
		check(DB.getSQLValueEx(trxName, "SELECT COUNT(*) FROM HSE_WorkReference WHERE HSE_WorkReference_ID=?"
				+ " AND HSEStatus='AP' AND IsActive='Y'", id) == 1, "Work Reference harus Approved dan belum Closed");
	}

	/** Business Partner, uraian, dan lokasi kerja dari sumbernya; nilai null bila sumber tidak punya. */
	public record SourceData(Integer bpartnerId, String description, String workLocation) {}

	public static SourceData sourceData(String referenceColumn, int id, String trxName) {
		String sql = switch (referenceColumn) {
			case "C_Order_ID" -> "SELECT C_BPartner_ID, Description, NULL FROM C_Order WHERE C_Order_ID=?";
			case "C_Project_ID" -> "SELECT C_BPartner_ID, Description, NULL FROM C_Project WHERE C_Project_ID=?";
			case "R_Request_ID" -> "SELECT C_BPartner_ID, Summary, NULL FROM R_Request WHERE R_Request_ID=?";
			case "HSE_WorkReference_ID" ->
				"SELECT C_BPartner_ID, Description, WorkLocation FROM HSE_WorkReference WHERE HSE_WorkReference_ID=?";
			default -> null;
		};
		List<Object> row = sql == null || id <= 0 ? null : DB.getSQLValueObjectsEx(trxName, sql, id);
		if (row == null)
			return new SourceData(null, null, null);
		Integer bpartnerId = row.get(0) instanceof Number n && n.intValue() > 0 ? n.intValue() : null;
		String text = row.get(1) == null ? "" : row.get(1).toString().trim();
		String location = row.get(2) == null ? "" : row.get(2).toString().trim();
		// batas panjang Description HSE
		return new SourceData(bpartnerId, text.isEmpty() ? null : text.substring(0, Math.min(text.length(), 2000)),
				location.isEmpty() ? null : location);
	}

	/** Untuk REST/import: hanya mengisi yang masih kosong, isian user tidak ditimpa. */
	private void fillBlanksFromSource(String referenceColumn) {
		SourceData data = sourceData(referenceColumn, num(referenceColumn), get_TrxName());
		if (data.bpartnerId() != null && num("C_BPartner_ID") <= 0)
			set("C_BPartner_ID", data.bpartnerId());
		if (data.description() != null && str("Description").isBlank())
			set("Description", data.description());
	}

	/** Buang referensi yang tidak sesuai Source Type (field-nya tersembunyi di window). */
	private void clearOtherSources(String type) {
		boolean order = type.equals("SO") || type.equals("PO");
		set("IsSOTrx", type.equals("SO"));
		if (!order)
			set("C_Order_ID", null);
		// SO/PO boleh membawa Project milik order
		if (!order && !type.equals("PJ"))
			set("C_Project_ID", null);
		if (!type.equals("RQ"))
			set("R_Request_ID", null);
	}

	@Override
	protected void validateData() {
		checkSameClient("C_Order_ID", "C_Order");
		checkSameClient("C_Project_ID", "C_Project");
		checkSameClient("R_Request_ID", "R_Request");
		checkSameClient("C_BPartner_ID", "C_BPartner");
		String type = str("SourceType");
		if (get_ID() <= 0 || is_ValueChanged("SourceType"))
			clearOtherSources(type);
		String reference = referenceColumn(type);
		if (reference != null && (get_ID() <= 0 || is_ValueChanged("SourceType") || is_ValueChanged(reference)))
			fillBlanksFromSource(reference);
		if (type.equals("PO") || type.equals("SO")) {
			require("C_Order_ID", "Order");
			String isSOTrx = type.equals("SO") ? "Y" : "N";
			check(count("SELECT COUNT(*) FROM C_Order WHERE C_Order_ID=? AND IsSOTrx=? AND DocStatus IN ('CO','CL')",
					num("C_Order_ID"), isSOTrx) == 1, "Order harus " + type + " yang sudah Complete");
		}
		if (type.equals("PJ"))
			require("C_Project_ID", "Project");
		if (type.equals("RQ"))
			require("R_Request_ID", "Request");
		check(time("StartDate") == null || time("EndDate") == null || !time("EndDate").before(time("StartDate")),
				"Tanggal selesai sebelum tanggal mulai");
	}
}
