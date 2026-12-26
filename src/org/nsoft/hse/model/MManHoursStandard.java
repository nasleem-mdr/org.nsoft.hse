package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.util.Properties;

/** Angka standar per organisasi, dipakai proses Generate Daily Man Hours. */
public class MManHoursStandard extends MHSE {
	private static final long serialVersionUID = 1L;

	public MManHoursStandard(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MManHoursStandard(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MManHoursStandard(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_ManHoursStandard"; }

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		check(getAD_Org_ID() > 0, "Organisasi wajib dipilih (bukan *)");
		check(num("Headcount") > 0, "Jumlah orang harus lebih dari 0");
		Object value = get_Value("HoursPerPerson");
		BigDecimal hours = value == null ? BigDecimal.ZERO : new BigDecimal(value.toString());
		check(hours.signum() > 0 && hours.compareTo(BigDecimal.valueOf(24)) <= 0, "Jam per orang harus 0-24");
		check(!isActive() || count("SELECT COUNT(*) FROM HSE_ManHoursStandard WHERE AD_Client_ID=? AND AD_Org_ID=?"
				+ " AND IsActive='Y' AND HSE_ManHoursStandard_ID<>?", getAD_Client_ID(), getAD_Org_ID(), get_ID()) == 0,
				"Organisasi ini sudah punya angka standar aktif");
		return true;
	}
}
