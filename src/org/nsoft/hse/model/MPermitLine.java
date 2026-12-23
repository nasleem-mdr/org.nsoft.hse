package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MPermitLine extends MHSEChild {
	private static final long serialVersionUID = 1L;

	public MPermitLine(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPermitLine(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPermitLine(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_PermitLine"; }

	@Override protected String parentTable() { return "HSE_Permit"; }
	/** SB ikut terbuka agar HSE bisa memeriksa checklist. */
	@Override protected Set<String> openStatuses() { return Set.of("DR", "SB"); }
}
