package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

import org.compiere.model.MUser;

/** Master user internal yang terlibat kegiatan HSE; satu baris per sertifikat. */
public class MPersonnelTemplate extends MHSE {
	private static final long serialVersionUID = 1L;

	/** Kolom yang disalin ke detail Personil pada Permit. */
	public static final String[] COPIED = { "AD_User_ID", "Name", "PersonnelRole", "CompanyName", "CertificateName",
			"CertificateNo", "CertificateExpiry" };

	public MPersonnelTemplate(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPersonnelTemplate(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPersonnelTemplate(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_PersonnelTemplate"; }

	public Map<String, Object> values() {
		Map<String, Object> values = new LinkedHashMap<>();
		for (String column : COPIED)
			values.put(column, get_Value(column));
		return values;
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		require("AD_User_ID", "User");
		MUser user = MUser.get(getCtx(), num("AD_User_ID"));
		check(user != null && user.getAD_Client_ID() == getAD_Client_ID(), "User bukan milik tenant ini");
		if (str("Name").isEmpty())
			set("Name", user.getName());
		check(count("SELECT COUNT(*) FROM HSE_PersonnelTemplate WHERE AD_User_ID=? AND HSE_PersonnelTemplate_ID<>?"
				+ " AND IsActive='Y' AND COALESCE(CertificateName,'')=? AND COALESCE(CertificateNo,'')=?",
				num("AD_User_ID"), get_ID(), str("CertificateName"), str("CertificateNo")) == 0,
				"User dengan sertifikat yang sama sudah terdaftar");
		return true;
	}
}
