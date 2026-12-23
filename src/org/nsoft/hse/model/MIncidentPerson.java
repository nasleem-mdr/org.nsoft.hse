package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MIncidentPerson extends MHSEChild {
	private static final long serialVersionUID = 1L;

	public MIncidentPerson(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MIncidentPerson(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MIncidentPerson(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_IncidentPerson"; }

	@Override protected String parentTable() { return "HSE_Incident"; }
	@Override protected Set<String> openStatuses() { return Set.of("RP", "AS", "IN", "AO", "VF"); }
}
