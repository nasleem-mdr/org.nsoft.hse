package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;
import java.util.Set;

/**
 * Langkah kerja JSA. Level risiko dipilih langsung (Low, Medium, High) tanpa Likelihood x Severity;
 * Control Measure tambahan harus menurunkan level.
 */
public class MJsaLine extends MHSEChild {
	private static final long serialVersionUID = 1L;
	/** Urutan naik: indeks dipakai membandingkan level. */
	private static final String LEVELS = "LMH";

	public MJsaLine(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MJsaLine(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MJsaLine(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_JSALine"; }
	@Override protected String parentTable() { return "HSE_JSA"; }
	@Override protected Set<String> openStatuses() { return Set.of("DR"); }

	/** Baris dari template yang belum dilengkapi sama sekali. */
	boolean isUntouched() {
		return str("Hazard").isEmpty() && str("InitialRisk").isEmpty() && str("ControlMeasure").isEmpty()
				&& str("ExistingControl").isEmpty();
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		String initial = str("InitialRisk");
		if (initial.isEmpty()) {
			set("ResidualRisk", null);
			set("IsResidualAcceptable", false);
			return true;
		}
		check(isLevel(initial), "Initial Risk harus Low, Medium, atau High");
		String residual = str("ResidualRisk");
		if (str("ControlMeasure").isEmpty())
			residual = initial; // tanpa kontrol tambahan level tidak turun
		else if (!initial.equals("H"))
			residual = "L"; // dari Medium atau Low hanya ada satu pilihan
		else
			check(residual.equals("M") || residual.equals("L"),
					"Dengan Control Measure, pilih Residual Risk Medium atau Low");
		set("ResidualRisk", residual);
		set("IsResidualAcceptable", isAcceptable(residual));
		return true;
	}

	private static boolean isLevel(String value) {
		return value.length() == 1 && LEVELS.contains(value);
	}

	/** Mengikuti HSE Risk Level tenant; tanpa pengaturan, High tidak dapat diterima. */
	private boolean isAcceptable(String level) {
		String value = org.compiere.util.DB.getSQLValueStringEx(get_TrxName(),
				"SELECT IsAcceptable FROM HSE_RiskBand WHERE IsActive='Y' AND AD_Client_ID=? AND AD_Org_ID IN (0,?)"
				+ " AND RiskLevel=? ORDER BY AD_Org_ID DESC", getAD_Client_ID(), getAD_Org_ID(), level);
		return value == null ? !level.equals("H") : value.equals("Y");
	}
}
