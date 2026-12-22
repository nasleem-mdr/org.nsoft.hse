package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class MPermit extends MHSEDoc {
	private static final long serialVersionUID = 1L;

	public MPermit(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPermit(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPermit(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_Permit"; }

	@Override public String initialStatus() { return "DR"; }

	@Override
	public Map<String, List<String>> flow() {
		return Map.of(
				"DR", List.of("SB", "VO"),
				"SB", List.of("RV", "DR", "VO"),
				"RV", List.of("AC", "DR", "VO"),
				"AC", List.of("SP", "EX", "CR"),
				"SP", List.of("AC", "EX", "CR"),
				"EX", List.of("CR"),
				"CR", List.of("CL"));
	}

	@Override
	protected Set<String> lockedStatuses() { return Set.of("SB", "RV", "AC", "SP", "EX", "CR", "CL", "VO"); }

	@Override
	protected Set<String> editableWhenLocked() {
		Set<String> system = Set.of("ApprovedBy_ID", "DateApproved", "ClosedBy_ID", "DateClosed");
		if (Set.of("CL", "VO").contains(status()) && !is_ValueChanged(STATUS))
			return system;
		return Set.of("ApprovedBy_ID", "DateApproved", "ClosedBy_ID", "DateClosed", "IsWorkAreaChecked", "ClosureNote");
	}

	@Override
	protected void validateData() {
		check(time("StartTime") != null && time("EndTime") != null && time("EndTime").after(time("StartTime")),
				"Waktu selesai harus setelah waktu mulai");
	}

	@Override
	protected void validateTransition(String from, String to) {
		int user = org.compiere.util.Env.getAD_User_ID(getCtx());
		if (Set.of("SB", "RV", "AC").contains(to)) {
			if (num("HSE_HIRA_ID") > 0)
				check(count("SELECT COUNT(*) FROM HSE_HIRA WHERE HSE_HIRA_ID=? AND HSEStatus='AP' AND IsActive='Y'",
						num("HSE_HIRA_ID")) == 1, "HIRA rujukan belum/tidak lagi Approved");
			else
				require("HIRAExceptionReason", "HIRA atau alasan pengecualian HIRA");
			check(time("EndTime").after(now()), "Periode permit sudah lewat");
		}
		if (to.equals("RV") || to.equals("AC")) {
			check(count("SELECT COUNT(*) FROM HSE_PermitLine WHERE HSE_Permit_ID=? AND IsActive='Y'", get_ID()) > 0,
					"Checklist permit masih kosong");
			check(count("SELECT COUNT(*) FROM HSE_PermitLine WHERE HSE_Permit_ID=? AND IsActive='Y'"
					+ " AND IsMandatory='Y' AND IsChecked='N'", get_ID()) == 0, "Checklist wajib belum lengkap");
		}
		if (to.equals("AC")) {
			check(user != getCreatedBy() && user != num("Requester_ID"), "Pengaju tidak boleh menyetujui permit sendiri");
			if (from.equals("SP"))
				require("StatusNote", "Catatan revalidasi");
			stampApproval();
		}
		if (to.equals("SP") || to.equals("VO") || to.equals("DR"))
			require("StatusNote", "Alasan");
		if (to.equals("EX"))
			check(!time("EndTime").after(now()), "Permit belum kedaluwarsa");
		if (to.equals("CL")) {
			check(yes("IsWorkAreaChecked"), "Area kerja belum diverifikasi");
			stampClose();
		}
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
		}
		return success;
	}
}
