package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;

public class MPermitChangeLine extends MHSEChild {
	private static final long serialVersionUID = 1L;

	public MPermitChangeLine(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPermitChangeLine(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPermitChangeLine(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_PermitChangeLine"; }
	@Override protected String parentTable() { return "HSE_PermitChange"; }
	@Override protected Set<String> openStatuses() { return Set.of("DR"); }

	private boolean equipment() { return str("ChangeType").equals("EQ"); }
	private boolean removesOld() { return !str("ChangeAction").equals("AD"); }
	private boolean addsNew() { return !str("ChangeAction").equals("RM"); }
	private String oldColumn() { return equipment() ? "HSE_PermitEquipment_ID" : "HSE_PermitPersonnel_ID"; }
	private String masterColumn() { return equipment() ? "HSE_Equipment_ID" : "HSE_PersonnelTemplate_ID"; }

	/** Kunci untuk mencegah baris lama / master yang sama dipakai dua kali dalam satu dokumen. */
	List<String> keys() {
		List<String> keys = new ArrayList<>();
		if (removesOld())
			keys.add(oldColumn() + num(oldColumn()));
		if (addsNew() && num(masterColumn()) > 0)
			keys.add(masterColumn() + num(masterColumn()) + ":" + num("HSE_PersonnelDetail_ID"));
		return keys;
	}

	/** null bila baris masih sah terhadap kondisi permit saat ini. */
	String error(MPermit permit) {
		String table = equipment() ? "HSE_PermitEquipment" : "HSE_PermitPersonnel";
		if (removesOld() && count("SELECT COUNT(*) FROM " + table + " WHERE " + table + "_ID=? AND HSE_Permit_ID=?"
				+ " AND IsActive='Y'", num(oldColumn()), permit.get_ID()) != 1)
			return "baris lama wajib dipilih dan masih aktif pada permit ini";
		if (!addsNew())
			return null;

		int masterId = num(masterColumn());
		Timestamp expiry = time("CertificateExpiry");
		String certificateNo = str("CertificateNo");
		boolean required = equipment() && removesOld()
				&& new MPermitEquipment(getCtx(), num(oldColumn()), get_TrxName()).yes("IsCertificateRequired");
		if (masterId > 0) {
			MHSE master = equipment() ? new MEquipment(getCtx(), masterId, get_TrxName())
					: new MPersonnelTemplate(getCtx(), masterId, get_TrxName());
			if (master.get_ID() <= 0 || !master.isActive() || (equipment() && master.yes("IsOutOfService")))
				return "pengganti tidak aktif / rusak";
			if (equipment() && removesOld()) {
				int category = new MPermitEquipment(getCtx(), num(oldColumn()), get_TrxName()).num("HSE_EquipmentTemplate_ID");
				if (category > 0 && category != master.num("HSE_EquipmentTemplate_ID"))
					return "pengganti harus dari Equipment Template yang sama";
			}
			// equipment menyimpan sertifikat di master, personil di detail
			MHSE certificate = equipment() ? master
					: ((MPersonnelTemplate) master).detail(num("HSE_PersonnelDetail_ID"));
			expiry = certificate == null ? null : certificate.time("CertificateExpiry");
			certificateNo = certificate == null ? "" : certificate.str("CertificateNo");
			String sameDetail = equipment() ? ""
					: " AND COALESCE(HSE_PersonnelDetail_ID,0)=" + (certificate == null ? 0 : certificate.get_ID());
			required |= equipment() && master.yes("IsCertificateRequired");
			// master yang sudah aktif di permit tidak boleh dipilih lagi, kecuali ia yang diganti
			int oldId = removesOld() ? num(oldColumn()) : 0;
			if (count("SELECT COUNT(*) FROM " + table + " WHERE HSE_Permit_ID=? AND " + masterColumn() + "=?"
					+ " AND " + table + "_ID<>? AND IsActive='Y'" + sameDetail, permit.get_ID(), masterId, oldId) > 0)
				return "pengganti sudah ada pada permit";
		} else if (str("Name").isEmpty()) {
			return "pilih pengganti dari master atau isi nama";
		}
		if (required && (certificateNo.isEmpty() || expiry == null))
			return "sertifikat belum lengkap";
		// personil hanya ditolak bila sertifikatnya ditandai Block If Expired, selain itu cukup peringatan
		boolean block = equipment() || (masterId > 0 && blocksExpired(masterId));
		if (block && expiry != null && expiry.toLocalDateTime().toLocalDate()
				.isBefore(permit.time("EndTime").toLocalDateTime().toLocalDate()))
			return "sertifikat tidak berlaku sampai permit selesai";
		return null;
	}

	/** Sertifikat pilihan, atau satu-satunya yang aktif; null bila belum jelas / tidak ada. */
	private MPersonnelDetail certificateOf(int templateId) {
		int id = num("HSE_PersonnelDetail_ID");
		if (id <= 0)
			id = new MPersonnelTemplate(getCtx(), templateId, get_TrxName()).soleDetailId();
		return id > 0 ? new MPersonnelDetail(getCtx(), id, get_TrxName()) : null;
	}

	private boolean blocksExpired(int templateId) {
		MPersonnelDetail detail = certificateOf(templateId);
		return detail != null && detail.yes("IsBlockIfExpired");
	}

	/** Ditampilkan ke approver sebelum pengganti disetujui. */
	private String certificateWarning() {
		if (equipment() || !addsNew())
			return null;
		int templateId = num("HSE_PersonnelTemplate_ID");
		MPersonnelDetail detail = templateId > 0 ? certificateOf(templateId) : null;
		Timestamp expiry = templateId <= 0 ? time("CertificateExpiry")
				: detail == null ? null : detail.time("CertificateExpiry");
		return MPermitPersonnel.expiryWarning(expiry, org.compiere.util.DB.getSQLValueTSEx(get_TrxName(),
				"SELECT p.EndTime FROM HSE_Permit p JOIN HSE_PermitChange c ON (c.HSE_Permit_ID=p.HSE_Permit_ID)"
				+ " WHERE c.HSE_PermitChange_ID=?", num("HSE_PermitChange_ID")));
	}

	void retireOld() {
		if (!removesOld())
			return;
		if (equipment())
			new MPermitEquipment(getCtx(), num(oldColumn()), get_TrxName()).retire();
		else
			new MPermitPersonnel(getCtx(), num(oldColumn()), get_TrxName()).retire();
	}

	void addNew(int permitId) {
		if (!addsNew())
			return;
		MHSEChild old = null;
		if (removesOld())
			old = equipment() ? new MPermitEquipment(getCtx(), num(oldColumn()), get_TrxName())
					: new MPermitPersonnel(getCtx(), num(oldColumn()), get_TrxName());
		MHSEChild row;
		if (equipment()) {
			MPermitEquipment e = new MPermitEquipment(getCtx(), 0, get_TrxName());
			e.byChange = true;
			e.set("IsCertificateRequired", old != null && old.yes("IsCertificateRequired"));
			e.set("IsCertified", !str("CertificateNo").isEmpty());
			// pengganti manual mewarisi kategori; unit master mengisinya sendiri
			if (old != null && num(masterColumn()) <= 0 && old.num("HSE_EquipmentTemplate_ID") > 0)
				e.set("HSE_EquipmentTemplate_ID", old.num("HSE_EquipmentTemplate_ID"));
			row = e;
		} else {
			MPermitPersonnel p = new MPermitPersonnel(getCtx(), 0, get_TrxName());
			p.byChange = true;
			row = p;
		}
		row.setAD_Org_ID(getAD_Org_ID());
		row.set("HSE_Permit_ID", permitId);
		row.set("HSE_PermitChange_ID", num("HSE_PermitChange_ID"));
		row.set("SeqNo", old != null ? old.num("SeqNo") : num("SeqNo"));
		for (String column : new String[] { "Name", "CertificateNo", "CertificateExpiry", "Note" })
			row.set(column, get_Value(column));
		if (num(masterColumn()) > 0)
			row.set(masterColumn(), num(masterColumn()));
		if (!equipment() && num("HSE_PersonnelDetail_ID") > 0)
			row.set("HSE_PersonnelDetail_ID", num("HSE_PersonnelDetail_ID"));
		// beforeSave baris permit menyalin data master
		row.saveEx();
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		require("ChangeType", "Jenis");
		require("ChangeAction", "Aksi");
		set("CertificateWarning", certificateWarning());
		return true;
	}
}
