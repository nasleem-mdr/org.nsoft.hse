package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;

/** Sertifikat / peran milik satu Personil Terdaftar. */
public class MPersonnelDetail extends MHSE {
	private static final long serialVersionUID = 1L;

	/** Kolom yang disalin ke detail Personil pada Permit. */
	public static final String[] COPIED = { "PersonnelRole", "CertificateName", "CertificateNo", "CertificateExpiry" };

	public MPersonnelDetail(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPersonnelDetail(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPersonnelDetail(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_PersonnelDetail"; }

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		require("HSE_PersonnelTemplate_ID", "Personil");
		check(!str("PersonnelRole").isEmpty() || !str("CertificateName").isEmpty() || !str("CertificateNo").isEmpty(),
				"Isi Peran, Nama Sertifikat, atau No Sertifikat");
		check(!isActive() || count("SELECT COUNT(*) FROM HSE_PersonnelDetail WHERE HSE_PersonnelTemplate_ID=?"
				+ " AND HSE_PersonnelDetail_ID<>? AND IsActive='Y' AND COALESCE(CertificateName,'')=?"
				+ " AND COALESCE(CertificateNo,'')=?",
				num("HSE_PersonnelTemplate_ID"), get_ID(), str("CertificateName"), str("CertificateNo")) == 0,
				"Sertifikat yang sama sudah terdaftar untuk personil ini");
		return true;
	}
}
