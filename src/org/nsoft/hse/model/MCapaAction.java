package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MCapaAction extends MHSEChild {
	private static final long serialVersionUID = 1L;

	public MCapaAction(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MCapaAction(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MCapaAction(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_CAPAAction"; }

	@Override protected String parentTable() { return "HSE_CAPA"; }
	@Override protected Set<String> openStatuses() { return Set.of("OP", "AS", "IP", "RO"); }
}
