package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;

/** Langkah kerja JSA; penilaian risiko sama persis dengan baris HIRA. */
public class MJsaLine extends MHiraLine {
	private static final long serialVersionUID = 1L;

	public MJsaLine(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MJsaLine(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MJsaLine(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_JSALine"; }
	@Override protected String parentTable() { return "HSE_JSA"; }
}
