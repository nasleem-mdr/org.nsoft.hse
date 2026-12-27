package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MPermitEquipment extends MHSEChild {
	private static final long serialVersionUID = 1L;

	public MPermitEquipment(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPermitEquipment(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPermitEquipment(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_PermitEquipment"; }

	@Override protected String parentTable() { return "HSE_Permit"; }
	/** SB ikut terbuka agar HSE bisa memeriksa sertifikat. */
	@Override protected Set<String> openStatuses() { return Set.of("DR", "SB"); }

	/** Diset hanya oleh MPermitChange setelah approval, untuk menembus kunci permit. */
	boolean byChange;

	@Override
	protected void checkParentOpen() {
		if (!byChange)
			super.checkParentOpen();
	}

	/** Nonaktifkan tanpa menyalin ulang master, agar history baris lama tidak berubah. */
	void retire() {
		byChange = true;
		set("IsActive", false);
		saveEx();
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		if (byChange && !newRecord)
			return true;
		super.beforeSave(newRecord);
		int unitId = num("HSE_Equipment_ID");
		boolean unitChanged = newRecord || is_ValueChanged("HSE_Equipment_ID");
		if (unitId > 0) {
			// disalin di sini juga karena callout tidak jalan lewat REST API
			MEquipment unit = new MEquipment(getCtx(), unitId, get_TrxName());
			unit.values().forEach(this::set);
			int category = unit.num("HSE_EquipmentTemplate_ID");
			if (num("HSE_EquipmentTemplate_ID") <= 0) {
				if (category > 0)
					set("HSE_EquipmentTemplate_ID", category);
			} else if (unitChanged || is_ValueChanged("HSE_EquipmentTemplate_ID")) {
				check(num("HSE_EquipmentTemplate_ID") == category, "Unit alat bukan bagian dari Equipment Template ini");
			}
			if (unit.yes("IsCertificateRequired"))
				set("IsCertificateRequired", true);
			set("IsCertified", !unit.str("CertificateNo").isEmpty());
			if (unitChanged) {
				check(unit.get_ID() > 0 && unit.isActive() && !unit.yes("IsOutOfService"), "Unit alat tidak aktif / rusak");
				Timestamp expiry = unit.time("CertificateExpiry");
				check(expiry == null || !expiry.toLocalDateTime().toLocalDate().isBefore(LocalDate.now()),
						"Sertifikat unit alat sudah expired");
				check(count("SELECT COUNT(*) FROM HSE_PermitEquipment WHERE HSE_Permit_ID=? AND HSE_Equipment_ID=?"
						+ " AND HSE_PermitEquipment_ID<>? AND IsActive='Y'", num("HSE_Permit_ID"), unitId, get_ID()) == 0,
						"Unit alat ini sudah ada pada permit");
			}
		} else if (!newRecord && unitChanged) {
			set("CertificateNo", null);
			set("CertificateExpiry", null);
			set("IsCertified", false);
		}
		if (yes("IsCertified"))
			require("CertificateNo", "Nomor sertifikat");
		return true;
	}
}
