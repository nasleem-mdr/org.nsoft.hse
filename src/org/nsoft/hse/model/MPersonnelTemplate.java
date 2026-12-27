package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

import org.compiere.model.MUser;

/** Master user internal yang terlibat kegiatan HSE; satu per user, sertifikat di HSE_PersonnelDetail. */
public class MPersonnelTemplate extends MHSE {
	private static final long serialVersionUID = 1L;

	/** Kolom yang disalin ke detail Personil pada Permit. */
	public static final String[] COPIED = { "AD_User_ID", "Name", "CompanyName" };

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

	/** ID sertifikat bila personil hanya punya satu yang aktif; selain itu 0. */
	public int soleDetailId() {
		int id = count("SELECT CASE WHEN COUNT(*)=1 THEN MAX(HSE_PersonnelDetail_ID) ELSE 0 END"
				+ " FROM HSE_PersonnelDetail WHERE HSE_PersonnelTemplate_ID=? AND IsActive='Y'", get_ID());
		return Math.max(id, 0);
	}

	/** Sertifikat pilihan, atau satu-satunya yang aktif; null bila personil belum punya sertifikat. */
	public MPersonnelDetail detail(int detailId) {
		int id = detailId > 0 ? detailId : soleDetailId();
		if (id <= 0) {
			check(count("SELECT COUNT(*) FROM HSE_PersonnelDetail WHERE HSE_PersonnelTemplate_ID=? AND IsActive='Y'",
					get_ID()) == 0, "Pilih sertifikat untuk " + str("Name"));
			return null;
		}
		MPersonnelDetail detail = new MPersonnelDetail(getCtx(), id, get_TrxName());
		check(detail.get_ID() > 0 && detail.isActive() && detail.num("HSE_PersonnelTemplate_ID") == get_ID(),
				"Sertifikat tidak aktif atau bukan milik " + str("Name"));
		return detail;
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		require("AD_User_ID", "User");
		MUser user = MUser.get(getCtx(), num("AD_User_ID"));
		check(user != null && user.getAD_Client_ID() == getAD_Client_ID(), "User bukan milik tenant ini");
		if (str("Name").isEmpty())
			set("Name", user.getName());
		check(!isActive() || count("SELECT COUNT(*) FROM HSE_PersonnelTemplate WHERE AD_User_ID=?"
				+ " AND HSE_PersonnelTemplate_ID<>? AND IsActive='Y'", num("AD_User_ID"), get_ID()) == 0,
				"User sudah terdaftar; tambahkan sertifikatnya di tab Sertifikat");
		return true;
	}
}
