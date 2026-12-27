package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

/** Master unit alat; satu baris per unit beserta sertifikatnya. */
public class MEquipment extends MHSE {
	private static final long serialVersionUID = 1L;

	public MEquipment(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MEquipment(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MEquipment(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_Equipment"; }

	/** Nilai yang disalin ke detail Equipment pada Permit. */
	public Map<String, Object> values() {
		Map<String, Object> values = new LinkedHashMap<>();
		for (String column : new String[] { "Name", "CertificateNo", "CertificateExpiry" })
			values.put(column, get_Value(column));
		return values;
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		require("Value", "Kode");
		require("Name", "Nama alat");
		// unit lama tanpa template masih boleh diubah (mis. ditandai rusak)
		check(num("HSE_EquipmentTemplate_ID") > 0 || (!newRecord && !is_ValueChanged("HSE_EquipmentTemplate_ID")),
				"Equipment Template wajib dipilih");
		check(count("SELECT COUNT(*) FROM HSE_Equipment WHERE AD_Client_ID=? AND Value=? AND HSE_Equipment_ID<>?",
				getAD_Client_ID(), str("Value"), get_ID()) == 0, "Kode alat sudah dipakai");
		return true;
	}
}
