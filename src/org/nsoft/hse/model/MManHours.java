package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Objects;
import java.util.Properties;

import org.compiere.util.DB;
import org.compiere.util.Env;
import org.compiere.util.TimeUtil;

/**
 * Jam kerja harian per organisasi. Bila Headcount diisi:
 * ManHours = Headcount x HoursPerPerson + OvertimeHours - AbsentHours.
 * Tanpa Headcount, ManHours diisi langsung (mis. total dari kontraktor).
 */
public class MManHours extends MHSE {
	private static final long serialVersionUID = 1L;
	public static final String SOURCE_AUTO = "AU";
	public static final String SOURCE_MANUAL = "MN";

	public MManHours(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MManHours(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MManHours(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_ManHours"; }

	private static BigDecimal decimal(Object value) {
		return value == null ? BigDecimal.ZERO : new BigDecimal(value.toString());
	}
	private BigDecimal decimal(String column, boolean old) {
		return decimal(old ? get_ValueOld(column) : get_Value(column));
	}

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		check(getAD_Org_ID() > 0, "Organisasi Man Hours wajib dipilih (bukan *)");
		set("DateDoc", TimeUtil.getDay(time("DateDoc")));
		if (str("ManHourSource").isEmpty())
			set("ManHourSource", SOURCE_MANUAL);
		calculate();
		if (SOURCE_AUTO.equals(str("ManHourSource")) && (newRecord || is_ValueChanged("DateDoc")
				|| is_ValueChanged("AD_Org_ID") || is_ValueChanged("ManHourSource")))
			checkDuplicate();
		review(newRecord);
		return true;
	}

	private void calculate() {
		int people = num("Headcount");
		BigDecimal hours = decimal("HoursPerPerson", false);
		BigDecimal overtime = decimal("OvertimeHours", false);
		BigDecimal absent = decimal("AbsentHours", false);
		check(people >= 0 && overtime.signum() >= 0 && absent.signum() >= 0,
				"Jumlah orang, lembur, dan absen tidak boleh negatif");
		if (people > 0) {
			check(hours.signum() > 0 && hours.compareTo(BigDecimal.valueOf(24)) <= 0, "Jam per orang harus 0-24");
			BigDecimal total = hours.multiply(BigDecimal.valueOf(people)).add(overtime).subtract(absent);
			if (get_Value("ManHours") == null || total.compareTo(decimal("ManHours", false)) != 0)
				set("ManHours", total);
		} else {
			check(overtime.signum() == 0 && absent.signum() == 0,
					"Lembur dan absen dipakai bersama Jumlah Orang; tanpa itu isi Man Hours langsung");
		}
		check(decimal("ManHours", false).signum() >= 0, "Man Hours tidak boleh negatif");
	}

	private void checkDuplicate() {
		Timestamp day = time("DateDoc");
		check(count("SELECT COUNT(*) FROM HSE_ManHours WHERE AD_Client_ID=? AND AD_Org_ID=? AND ManHourSource='AU'"
				+ " AND DateDoc>=? AND DateDoc<? AND HSE_ManHours_ID<>?",
				getAD_Client_ID(), getAD_Org_ID(), day, TimeUtil.addDays(day, 1), get_ID()) == 0,
				"Man Hours otomatis untuk organisasi dan tanggal ini sudah ada");
	}

	private boolean valuesChanged() {
		for (String column : new String[] { "ManHours", "Headcount", "HoursPerPerson", "OvertimeHours", "AbsentHours" })
			if (decimal(column, false).compareTo(decimal(column, true)) != 0)
				return true;
		return is_ValueChanged("DateDoc") || is_ValueChanged("AD_Org_ID") || is_ValueChanged("IsActive");
	}

	/** Menandai review, atau mengubah data yang sudah direview, hanya oleh HSE Officer. */
	private void review(boolean newRecord) {
		boolean reviewed = yes("IsReviewed");
		boolean stamp = newRecord ? reviewed : is_ValueChanged("IsReviewed") || (reviewed && valuesChanged());
		if (stamp) {
			checkOfficer();
			set("ReviewedBy_ID", reviewed ? Env.getAD_User_ID(getCtx()) : null);
			set("DateReviewed", reviewed ? new Timestamp(System.currentTimeMillis()) : null);
		} else if (newRecord) {
			set("ReviewedBy_ID", null);
			set("DateReviewed", null);
		} else {
			check(Objects.equals(get_Value("ReviewedBy_ID"), get_ValueOld("ReviewedBy_ID"))
					&& Objects.equals(get_Value("DateReviewed"), get_ValueOld("DateReviewed")),
					"Jejak review diisi otomatis oleh sistem");
		}
	}

	private void checkOfficer() {
		int role = DB.getSQLValueEx(get_TrxName(), "SELECT COALESCE(MAX(o.AD_Role_ID),0) FROM AD_WF_Responsible o"
				+ " JOIN AD_WF_Responsible s ON (s.AD_WF_Responsible_ID=o.Override_ID)"
				+ " WHERE s.Name='HSE Officer' AND s.AD_Client_ID=0 AND o.AD_Client_ID=? AND o.IsActive='Y'",
				getAD_Client_ID());
		check(role > 0, "Role HSE Officer belum diatur (window HSE Approval Matrix, tombol Set Role Workflow)");
		check(count("SELECT COUNT(*) FROM AD_User_Roles WHERE AD_User_ID=? AND AD_Role_ID=? AND IsActive='Y'",
				Env.getAD_User_ID(getCtx()), role) > 0, "Hanya HSE Officer yang dapat mereview Man Hours");
	}

	@Override
	protected boolean beforeDelete() {
		if (yes("IsReviewed"))
			checkOfficer();
		return true;
	}
}
