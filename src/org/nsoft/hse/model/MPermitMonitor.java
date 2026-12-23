package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MPermitMonitor extends MHSEChild {
	private static final long serialVersionUID = 1L;

	public MPermitMonitor(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPermitMonitor(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPermitMonitor(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_PermitMonitor"; }

	@Override protected String parentTable() { return "HSE_Permit"; }
	@Override protected Set<String> openStatuses() { return Set.of("AC", "SP", "EX", "CR"); }

	@Override
	protected boolean beforeDelete() {
		check(false, "Catatan monitoring tidak boleh dihapus");
		return false;
	}
}
