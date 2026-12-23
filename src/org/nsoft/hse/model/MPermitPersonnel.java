package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;
import java.util.Set;

public class MPermitPersonnel extends MHSEChild {
	private static final long serialVersionUID = 1L;

	public MPermitPersonnel(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPermitPersonnel(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPermitPersonnel(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_PermitPersonnel"; }

	@Override protected String parentTable() { return "HSE_Permit"; }
	/** Sama dengan checklist: HSE masih bisa memeriksa saat SB. */
	@Override protected Set<String> openStatuses() { return Set.of("DR", "SB"); }
}
