package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MPermitLine extends MHSEChild {
	private static final long serialVersionUID = 1L;
	/** Nilai ChecklistSource. */
	public static final String TEMPLATE = "TP", JSA = "JS", MANUAL = "MN";

	/** true saat baris dibuat/diubah oleh sistem (template atau sinkronisasi JSA). */
	private boolean bySystem;

	public MPermitLine(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPermitLine(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPermitLine(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_PermitLine"; }

	@Override protected String parentTable() { return "HSE_Permit"; }
	/** SB ikut terbuka agar HSE bisa memeriksa checklist. */
	@Override protected Set<String> openStatuses() { return Set.of("DR", "SB"); }

	void saveBySystem() {
		bySystem = true;
		saveEx();
		bySystem = false;
	}

	void deleteBySystem() {
		bySystem = true;
		deleteEx(true);
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		if (bySystem)
			return true;
		if (newRecord) {
			// UI / REST / import tidak boleh mengaku sebagai baris Template atau JSA
			set("ChecklistSource", MANUAL);
			set("Description", null);
			return true;
		}
		check(!is_ValueChanged("ChecklistSource") && !is_ValueChanged("Description"),
				"Sumber checklist tidak boleh diubah");
		if (JSA.equals(str("ChecklistSource")))
			for (String c : new String[] { "Name", "IsMandatory", "IsActive" })
				check(!is_ValueChanged(c), "Item dari JSA hanya boleh dicentang atau diberi catatan");
		return true;
	}

	@Override
	protected boolean beforeDelete() {
		super.beforeDelete();
		check(bySystem || !JSA.equals(str("ChecklistSource")), "Item dari JSA tidak boleh dihapus, ganti JSA pada PTW");
		return true;
	}
}
