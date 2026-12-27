package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.Properties;
import java.util.Set;

import org.compiere.util.DB;

public class MPermitPersonnel extends MHSEChild {
	private static final long serialVersionUID = 1L;

	public MPermitPersonnel(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPermitPersonnel(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPermitPersonnel(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_PermitPersonnel"; }

	@Override protected String parentTable() { return "HSE_Permit"; }
	/** Sama dengan checklist: HSE masih bisa memeriksa saat SB. */
	@Override protected Set<String> openStatuses() { return Set.of("DR", "SB"); }

	/** Diset hanya oleh MPermitChange setelah approval, untuk menembus kunci permit. */
	boolean byChange;

	@Override
	protected void checkParentOpen() {
		if (!byChange)
			super.checkParentOpen();
	}

	/** Nonaktifkan tanpa menyalin ulang master, agar history baris lama tidak berubah. */
	void retire() {
		byChange = true;
		set("IsActive", false);
		saveEx();
	}

	/** Peringatan bila sertifikat habis sebelum permit selesai; null bila berlaku atau tanpa tanggal. */
	public static String expiryWarning(Timestamp expiry, Timestamp permitEnd) {
		if (expiry == null)
			return null;
		LocalDate date = expiry.toLocalDateTime().toLocalDate();
		LocalDate limit = permitEnd == null ? LocalDate.now() : permitEnd.toLocalDateTime().toLocalDate();
		return date.isBefore(limit) ? "Sertifikat expired " + date + ", tidak mencakup masa permit" : null;
	}

	/**
	 * User internal wajib dari Personil Terdaftar, datanya disalin dari master.
	 * Orang luar diisi manual tanpa User.
	 */
	@Override
	protected boolean beforeSave(boolean newRecord) {
		if (byChange && !newRecord)
			return true;
		super.beforeSave(newRecord);
		int templateId = num("HSE_PersonnelTemplate_ID");
		boolean blockIfExpired = false;
		if (templateId > 0) {
			MPersonnelTemplate template = new MPersonnelTemplate(getCtx(), templateId, get_TrxName());
			check(template.get_ID() > 0 && template.isActive(), "Personil Terdaftar tidak aktif");
			template.values().forEach(this::set);
			int detailId = num("HSE_PersonnelDetail_ID");
			// ganti personil tanpa memilih ulang sertifikat: pilihan lama tidak berlaku
			if (!newRecord && is_ValueChanged("HSE_PersonnelTemplate_ID") && !is_ValueChanged("HSE_PersonnelDetail_ID"))
				detailId = 0;
			MPersonnelDetail detail = template.detail(detailId);
			blockIfExpired = detail != null && detail.yes("IsBlockIfExpired");
			for (String column : MPersonnelDetail.COPIED)
				set(column, detail == null ? null : detail.get_Value(column));
			set("HSE_PersonnelDetail_ID", detail == null ? null : detail.get_ID());
			check(count("SELECT COUNT(*) FROM HSE_PermitPersonnel WHERE HSE_Permit_ID=? AND HSE_PersonnelTemplate_ID=?"
					+ " AND COALESCE(HSE_PersonnelDetail_ID,0)=? AND HSE_PermitPersonnel_ID<>? AND IsActive='Y'",
					num("HSE_Permit_ID"), templateId, num("HSE_PersonnelDetail_ID"), get_ID()) == 0,
					"Personil ini sudah ada pada permit");
		} else {
			check(num("AD_User_ID") <= 0, "User internal harus dipilih lewat Personil Terdaftar");
			require("Name", "Nama personil");
			set("HSE_PersonnelDetail_ID", null);
		}
		String warning = expiryWarning(time("CertificateExpiry"), DB.getSQLValueTSEx(get_TrxName(),
				"SELECT EndTime FROM HSE_Permit WHERE HSE_Permit_ID=?", num("HSE_Permit_ID")));
		check(warning == null || !blockIfExpired, str("Name") + ": " + warning + ". Tidak dapat ditambahkan");
		set("CertificateWarning", warning);
		return true;
	}
}
