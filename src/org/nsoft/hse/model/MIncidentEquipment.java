package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Properties;

public class MIncidentEquipment extends MIncidentSnapshot {
	private static final long serialVersionUID = 1L;

	public MIncidentEquipment(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MIncidentEquipment(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MIncidentEquipment(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_IncidentEquipment"; }

	@Override public List<String> copiedColumns() { return List.of("SeqNo", "Name", "IsCertificateRequired", "IsCertified", "CertificateNo", "CertificateExpiry"); }
}
