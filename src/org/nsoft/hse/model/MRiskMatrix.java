package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MRiskMatrix extends MHSE {
	private static final long serialVersionUID = 1L;

	public MRiskMatrix(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MRiskMatrix(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MRiskMatrix(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_RiskMatrix"; }

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		check(num("Likelihood") > 0 && num("Severity") > 0, "Likelihood dan Severity harus lebih dari 0");
		if (isActive() && (newRecord || is_ValueChanged("Likelihood") || is_ValueChanged("Severity")))
			check(count("SELECT COUNT(*) FROM HSE_RiskMatrix WHERE IsActive='Y' AND AD_Client_ID=? AND AD_Org_ID=?"
					+ " AND Likelihood=? AND Severity=? AND HSE_RiskMatrix_ID<>?", getAD_Client_ID(), getAD_Org_ID(),
					num("Likelihood"), num("Severity"), num("HSE_RiskMatrix_ID")) == 0,
					"Sel ini sudah ada; ubah Risk Level pada baris yang sudah ada");
		linkBand();
		return true;
	}

	/** RiskLevel menentukan induk: mengganti level pada satu sel memindahkannya ke Risk Level tersebut. */
	private void linkBand() {
		if (get_ColumnIndex("HSE_RiskBand_ID") < 0) // HSE_Setup versi ini belum dijalankan
			return;
		int bandId = count("SELECT HSE_RiskBand_ID FROM HSE_RiskBand WHERE IsActive='Y' AND AD_Client_ID=?"
				+ " AND AD_Org_ID IN (0,?) AND RiskLevel=? ORDER BY AD_Org_ID DESC",
				getAD_Client_ID(), getAD_Org_ID(), str("RiskLevel"));
		set("HSE_RiskBand_ID", bandId > 0 ? bandId : null);
		if (bandId > 0)
			set("IsAcceptable", "Y".equals(org.compiere.util.DB.getSQLValueStringEx(get_TrxName(),
					"SELECT IsAcceptable FROM HSE_RiskBand WHERE HSE_RiskBand_ID=?", bandId)));
	}

	/** Kembalikan {RiskLevel, IsAcceptable}; baris per-org diutamakan. */
	static String[] rate(MHSE line, int likelihood, int severity) {
		List<List<Object>> rows = org.compiere.util.DB.getSQLArrayObjectsEx(line.get_TrxName(),
				"SELECT RiskLevel, IsAcceptable FROM HSE_RiskMatrix WHERE IsActive='Y' AND AD_Client_ID=?"
				+ " AND AD_Org_ID IN (0,?) AND Likelihood=? AND Severity=? ORDER BY AD_Org_ID DESC",
				line.getAD_Client_ID(), line.getAD_Org_ID(), likelihood, severity);
		check(rows != null && !rows.isEmpty(),
				"Risk Matrix belum dikonfigurasi untuk likelihood " + likelihood + " x severity " + severity);
		return new String[] { rows.get(0).get(0).toString(), rows.get(0).get(1).toString() };
	}
}
