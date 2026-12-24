package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Properties;

public class MIncidentHIRAReview extends MIncidentSnapshot {
	private static final long serialVersionUID = 1L;

	public MIncidentHIRAReview(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MIncidentHIRAReview(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MIncidentHIRAReview(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_IncidentHIRAReview"; }

	@Override public List<String> copiedColumns() { return List.of("SeqNo", "WorkStep", "Hazard", "ExistingControl", "ControlMeasure"); }
}
