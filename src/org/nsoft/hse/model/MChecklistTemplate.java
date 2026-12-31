package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;

/** Item checklist per Permit Type; isian bahaya dan risikonya menjadi isian awal langkah JSA. */
public class MChecklistTemplate extends MHSE {
	private static final long serialVersionUID = 1L;

	public MChecklistTemplate(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MChecklistTemplate(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MChecklistTemplate(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_ChecklistTemplate"; }

	@Override
	protected boolean beforeSave(boolean newRecord) {
		// default Mandatory = Y; MHSE mengubah Y/N yang kosong menjadi N
		if (newRecord && get_Value("IsMandatory") == null)
			set("IsMandatory", true);
		super.beforeSave(newRecord);
		set("ResidualRisk", MJsaLine.residualFor(str("InitialRisk"), str("ControlMeasure"), str("ResidualRisk")));
		return true;
	}
}
