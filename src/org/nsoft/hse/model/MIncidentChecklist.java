package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Properties;

public class MIncidentChecklist extends MIncidentSnapshot {
	private static final long serialVersionUID = 1L;

	public MIncidentChecklist(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MIncidentChecklist(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MIncidentChecklist(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_IncidentChecklist"; }

	@Override public List<String> copiedColumns() { return List.of("SeqNo", "Name", "IsMandatory", "IsChecked"); }
}
