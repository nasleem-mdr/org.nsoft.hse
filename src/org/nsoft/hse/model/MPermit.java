package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.compiere.util.Env;

public class MPermit extends MHSEWorkflowDoc {
	private static final long serialVersionUID = 1L;

	public MPermit(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPermit(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPermit(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_Permit"; }

	@Override
	public List<Step> steps() {
		return List.of(new Step("HSE Officer", "SB", null), new Step("HSE Authorized Person", "RV", null));
	}
	@Override protected String initialStatus() { return "DR"; }
	@Override protected String completedStatus() { return "AC"; }
	@Override protected String closedStatus() { return "CL"; }

	/** Setelah aktif: suspend, revalidasi, expired, closure review. */
	@Override
	protected Map<String, List<String>> manualFlow() {
		return Map.of("AC", List.of("SP", "EX", "CR"), "SP", List.of("AC", "EX", "CR"), "EX", List.of("CR"));
	}

	@Override
	protected Set<String> editableAfterSubmit() {
		return status().equals("CL") ? Set.of() : Set.of("IsWorkAreaChecked", "ClosureNote");
	}

	@Override
	protected void validateData() {
		check(time("StartTime") != null && time("EndTime") != null && time("EndTime").after(time("StartTime")),
				"Waktu selesai harus setelah waktu mulai");
		if (get_ID() <= 0 || is_ValueChanged("HSE_WorkReference_ID"))
			fillBlanksFromWorkReference();
	}

	/** Untuk REST/import: hanya mengisi yang masih kosong, isian user tidak ditimpa. */
	private void fillBlanksFromWorkReference() {
		MWorkReference.SourceData data = MWorkReference.sourceData("HSE_WorkReference_ID",
				num("HSE_WorkReference_ID"), get_TrxName());
		if (data.bpartnerId() != null && num("C_BPartner_ID") <= 0)
			set("C_BPartner_ID", data.bpartnerId());
		if (data.description() != null && str("Description").isBlank())
			set("Description", data.description());
		if (data.workLocation() != null && str("WorkLocation").isBlank())
			set("WorkLocation", data.workLocation());
	}

	private String prerequisiteError() {
		int hiraId = num("HSE_HIRA_ID");
		int jsaId = num("HSE_JSA_ID");
		if (hiraId <= 0 && jsaId <= 0)
			return "Pilih HIRA; bila tidak ada HIRA, buat JSA dan pilih setelah Approved";
		if (hiraId > 0 && count("SELECT COUNT(*) FROM HSE_HIRA WHERE HSE_HIRA_ID=? AND HSEStatus='AP' AND IsActive='Y'",
				hiraId) != 1)
			return "HIRA rujukan belum/tidak lagi Approved";
		if (jsaId > 0 && count("SELECT COUNT(*) FROM HSE_JSA WHERE HSE_JSA_ID=? AND HSEStatus='AP' AND IsActive='Y'"
				+ " AND HSE_WorkReference_ID=?", jsaId, num("HSE_WorkReference_ID")) != 1)
			return "JSA belum Approved atau bukan untuk Work Reference permit ini";
		if (count("SELECT COUNT(*) FROM HSE_WorkReference WHERE HSE_WorkReference_ID=? AND HSEStatus='AP'",
				num("HSE_WorkReference_ID")) != 1)
			return "Work Reference belum Approved";
		if (!time("EndTime").after(now()))
			return "Periode permit sudah lewat";
		return null;
	}

	private String checklistError() {
		if (count("SELECT COUNT(*) FROM HSE_PermitLine WHERE HSE_Permit_ID=? AND IsActive='Y'", get_ID()) == 0)
			return "Checklist permit masih kosong";
		return count("SELECT COUNT(*) FROM HSE_PermitLine WHERE HSE_Permit_ID=? AND IsActive='Y'"
				+ " AND IsMandatory='Y' AND IsChecked='N'", get_ID()) > 0 ? "Checklist wajib belum lengkap" : null;
	}

	private String damagedError() {
		return count("SELECT COUNT(*) FROM HSE_PermitEquipment e JOIN HSE_Equipment u ON (u.HSE_Equipment_ID=e.HSE_Equipment_ID)"
				+ " WHERE e.HSE_Permit_ID=? AND e.IsActive='Y' AND u.IsOutOfService='Y'", get_ID()) > 0
				? "Ada alat rusak pada permit, ganti lewat Permit Change" : null;
	}

	/** Alat wajib sertifikat harus bernomor dan masih berlaku sampai permit selesai. */
	private String equipmentError() {
		return count("SELECT COUNT(*) FROM HSE_PermitEquipment e JOIN HSE_Permit p ON (p.HSE_Permit_ID=e.HSE_Permit_ID)"
				+ " WHERE e.HSE_Permit_ID=? AND e.IsActive='Y' AND e.IsCertificateRequired='Y'"
				+ " AND (COALESCE(e.IsCertified,'N')='N' OR e.CertificateNo IS NULL"
				+ " OR e.CertificateExpiry < date_trunc('day', p.EndTime))", get_ID()) > 0
				? "Sertifikat alat belum lengkap atau tidak berlaku sampai permit selesai" : null;
	}

	/** Sertifikat personil bertanda Block If Expired harus berlaku sampai permit selesai. */
	private String personnelError() {
		String name = org.compiere.util.DB.getSQLValueStringEx(get_TrxName(),
				"SELECT MIN(x.Name) FROM HSE_PermitPersonnel x JOIN HSE_Permit p ON (p.HSE_Permit_ID=x.HSE_Permit_ID)"
				+ " JOIN HSE_PersonnelDetail d ON (d.HSE_PersonnelDetail_ID=x.HSE_PersonnelDetail_ID)"
				+ " WHERE x.HSE_Permit_ID=? AND x.IsActive='Y' AND d.IsBlockIfExpired='Y'"
				+ " AND x.CertificateExpiry < date_trunc('day', p.EndTime)", get_ID());
		return name == null ? null : "Sertifikat " + name + " expired dan tidak boleh dipakai, keluarkan dari permit";
	}

	/** EndTime bisa berubah setelah personil ditambahkan. */
	private void refreshCertificateWarnings() {
		org.compiere.util.DB.executeUpdateEx("UPDATE HSE_PermitPersonnel SET CertificateWarning="
				+ "(CASE WHEN CertificateExpiry < (SELECT date_trunc('day', p.EndTime) FROM HSE_Permit p"
				+ " WHERE p.HSE_Permit_ID=HSE_PermitPersonnel.HSE_Permit_ID)"
				+ " THEN 'Sertifikat expired ' || to_char(CertificateExpiry, 'YYYY-MM-DD') || ', tidak mencakup masa permit'"
				+ " ELSE NULL END) WHERE HSE_Permit_ID=?", new Object[] { get_ID() }, get_TrxName());
	}

	private String separationError(int userId) {
		return userId == getCreatedBy() || userId == num("Requester_ID")
				? "Pengaju tidak boleh menyetujui permit sendiri" : null;
	}

	@Override
	protected void validatePrepare() {
		String error = prerequisiteError();
		check(error == null, error);
		refreshCertificateWarnings();
	}

	@Override
	protected String completionError() {
		String error = prerequisiteError();
		if (error == null)
			error = checklistError();
		if (error == null)
			error = damagedError();
		if (error == null)
			error = personnelError();
		return error != null ? error : equipmentError();
	}

	@Override
	protected String approvalError(int step, int userId) {
		String error = separationError(userId);
		if (error == null)
			error = prerequisiteError();
		if (error == null)
			error = checklistError();
		if (error == null)
			error = damagedError();
		if (error == null)
			error = equipmentError();
		if (error == null)
			error = personnelError();
		return error;
	}

	@Override
	protected void validateManual(String from, String to) {
		if (to.equals("SP"))
			require("StatusNote", "Alasan");
		if (to.equals("EX"))
			check(!time("EndTime").after(now()), "Permit belum kedaluwarsa");
		if (to.equals("AC")) {
			// revalidasi: tetap harus orang berwenang
			require("StatusNote", "Catatan revalidasi");
			int user = Env.getAD_User_ID(getCtx());
			String error = separationError(user);
			check(error == null, error);
			error = prerequisiteError();
			check(error == null, error);
			error = damagedError();
			check(error == null, error);
			error = equipmentError();
			check(error == null, error);
			error = personnelError();
			check(error == null, error);
			check(count("SELECT COUNT(*) FROM HSE_ApprovalMatrix WHERE IsActive='Y' AND AD_Client_ID=?"
					+ " AND HSETable='HSE_Permit' AND ToStatus='AC' AND AD_Role_ID=?"
					+ " AND (PermitType IS NULL OR PermitType=?)", getAD_Client_ID(), Env.getAD_Role_ID(getCtx()),
					str("PermitType")) > 0, "Role Anda tidak ada di Approval Matrix untuk revalidasi permit");
		}
	}

	@Override
	protected void validateClose() {
		check(status().equals("CR"), "Ubah status ke Closure Review dulu");
		check(yes("IsWorkAreaChecked"), "Area kerja belum diverifikasi");
		require("ClosureNote", "Catatan penutupan");
	}

	@Override
	protected boolean afterSave(boolean newRecord, boolean success) {
		success = super.afterSave(newRecord, success);
		if (success && newRecord) {
			List<List<Object>> rows = org.compiere.util.DB.getSQLArrayObjectsEx(get_TrxName(),
					"SELECT SeqNo, Name, IsMandatory FROM HSE_ChecklistTemplate WHERE IsActive='Y' AND AD_Client_ID=?"
					+ " AND AD_Org_ID IN (0,?) AND PermitType=? ORDER BY SeqNo",
					getAD_Client_ID(), getAD_Org_ID(), str("PermitType"));
			if (rows != null) {
				for (List<Object> row : rows) {
					MPermitLine line = new MPermitLine(getCtx(), 0, get_TrxName());
					line.setAD_Org_ID(getAD_Org_ID());
					line.set("HSE_Permit_ID", get_ID());
					line.set("SeqNo", ((Number) row.get(0)).intValue());
					line.set("Name", row.get(1));
					line.set("IsMandatory", "Y".equals(row.get(2).toString()));
					line.set("IsChecked", false);
					line.saveEx();
				}
			}
			List<List<Object>> tools = org.compiere.util.DB.getSQLArrayObjectsEx(get_TrxName(),
					"SELECT SeqNo, Name, IsCertificateRequired, HSE_EquipmentTemplate_ID FROM HSE_EquipmentTemplate WHERE IsActive='Y' AND AD_Client_ID=?"
					+ " AND AD_Org_ID IN (0,?) AND PermitType=? ORDER BY SeqNo",
					getAD_Client_ID(), getAD_Org_ID(), str("PermitType"));
			if (tools != null) {
				for (List<Object> row : tools) {
					MPermitEquipment tool = new MPermitEquipment(getCtx(), 0, get_TrxName());
					tool.setAD_Org_ID(getAD_Org_ID());
					tool.set("HSE_Permit_ID", get_ID());
					tool.set("SeqNo", ((Number) row.get(0)).intValue());
					tool.set("Name", row.get(1));
					tool.set("IsCertificateRequired", "Y".equals(row.get(2).toString()));
					tool.set("HSE_EquipmentTemplate_ID", ((Number) row.get(3)).intValue());
					tool.set("IsCertified", false);
					tool.saveEx();
				}
			}
		}
		return success;
	}
}
