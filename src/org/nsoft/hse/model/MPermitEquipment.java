package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MPermitEquipment extends MHSEChild {
	private static final long serialVersionUID = 1L;

	public MPermitEquipment(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPermitEquipment(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPermitEquipment(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_PermitEquipment"; }

	@Override protected String parentTable() { return "HSE_Permit"; }
	/** SB ikut terbuka agar HSE bisa memeriksa sertifikat. */
	@Override protected Set<String> openStatuses() { return Set.of("DR", "SB"); }

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		if (yes("IsCertified"))
			require("CertificateNo", "Nomor sertifikat");
		return true;
	}
}
