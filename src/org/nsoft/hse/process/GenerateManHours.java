package org.nsoft.hse.process;

import java.sql.Timestamp;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.model.PO;
import org.compiere.model.Query;
import org.compiere.process.ProcessInfoParameter;
import org.compiere.process.SvrProcess;
import org.compiere.util.DB;
import org.nsoft.hse.model.MManHours;

/**
 * Untuk Scheduler: membuat Man Hours dari angka standar tiap organisasi, Senin-Jumat,
 * melewati hari libur (C_NonBusinessDay). Aman diulang: tanggal yang sudah ada dilewati,
 * termasuk yang dinonaktifkan, sehingga koreksi HSE Officer tidak tertimpa.
 */
public class GenerateManHours extends SvrProcess {
	private Timestamp dateFrom;
	private Timestamp dateTo;

	@Override
	protected void prepare() {
		for (ProcessInfoParameter p : getParameter()) {
			if (p.getParameterName().equals("DateFrom")) dateFrom = (Timestamp) p.getParameter();
			else if (p.getParameterName().equals("DateTo")) dateTo = (Timestamp) p.getParameter();
		}
	}

	@Override
	protected String doIt() {
		if (getAD_Client_ID() <= 0)
			throw new AdempiereException("Jalankan dari tenant, bukan System");
		LocalDate today = LocalDate.now();
		LocalDate from = dateFrom == null ? today : dateFrom.toLocalDateTime().toLocalDate();
		LocalDate to = dateTo == null ? from : dateTo.toLocalDateTime().toLocalDate();
		if (to.isBefore(from) || to.isAfter(today) || from.isBefore(to.minusYears(1)))
			throw new AdempiereException("Rentang tanggal tidak valid: maksimal 1 tahun dan tidak boleh di masa depan");
		List<PO> standards = new Query(getCtx(), "HSE_ManHoursStandard", "AD_Client_ID=? AND IsActive='Y'", get_TrxName())
				.setParameters(getAD_Client_ID()).list();
		if (standards.isEmpty())
			throw new AdempiereException("Isi HSE Man Hours Standard terlebih dahulu");

		int created = 0;
		int skipped = 0;
		for (LocalDate day = from; !day.isAfter(to); day = day.plusDays(1)) {
			if (day.getDayOfWeek() == DayOfWeek.SATURDAY || day.getDayOfWeek() == DayOfWeek.SUNDAY)
				continue;
			Timestamp start = Timestamp.valueOf(day.atStartOfDay());
			Timestamp end = Timestamp.valueOf(day.plusDays(1).atStartOfDay());
			for (PO standard : standards) {
				int orgId = standard.getAD_Org_ID();
				if (count("SELECT COUNT(*) FROM C_NonBusinessDay WHERE IsActive='Y' AND AD_Client_ID IN (0,?)"
						+ " AND AD_Org_ID IN (0,?) AND Date1>=? AND Date1<?", getAD_Client_ID(), orgId, start, end) > 0
						|| count("SELECT COUNT(*) FROM HSE_ManHours WHERE AD_Client_ID=? AND AD_Org_ID=?"
								+ " AND ManHourSource='AU' AND DateDoc>=? AND DateDoc<?",
								getAD_Client_ID(), orgId, start, end) > 0) {
					skipped++;
					continue;
				}
				MManHours row = new MManHours(getCtx(), 0, get_TrxName());
				row.setAD_Org_ID(orgId);
				row.set("DateDoc", start);
				row.set("Headcount", standard.get_ValueAsInt("Headcount"));
				row.set("HoursPerPerson", standard.get_Value("HoursPerPerson"));
				row.set("ManHourSource", MManHours.SOURCE_AUTO);
				row.set("IsReviewed", false);
				row.saveEx();
				created++;
			}
		}
		return "Man Hours dibuat: " + created + ", dilewati (libur / sudah ada): " + skipped;
	}

	private int count(String sql, Object... params) {
		return DB.getSQLValueEx(get_TrxName(), sql, params);
	}
}
