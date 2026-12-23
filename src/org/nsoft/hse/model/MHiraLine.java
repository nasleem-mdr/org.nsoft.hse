package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MHiraLine extends MHSEChild {
	private static final long serialVersionUID = 1L;

	public MHiraLine(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MHiraLine(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MHiraLine(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_HIRALine"; }

	@Override protected String parentTable() { return "HSE_HIRA"; }
	@Override protected Set<String> openStatuses() { return Set.of("DR"); }

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		set("InitialRisk", MRiskMatrix.rate(this, num("Likelihood"), num("Severity"))[0]);
		String[] residual = MRiskMatrix.rate(this, num("ResidualLikelihood"), num("ResidualSeverity"));
		set("ResidualRisk", residual[0]);
		set("IsResidualAcceptable", "Y".equals(residual[1]));
		return true;
	}
}
