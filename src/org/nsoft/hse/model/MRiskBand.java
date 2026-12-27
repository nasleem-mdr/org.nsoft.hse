package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.compiere.model.Query;
import org.compiere.util.DB;

/** Satu risk level beserta rentang skor (Likelihood x Severity); sumber untuk mengisi HSE_RiskMatrix. */
public class MRiskBand extends MHSE {
	private static final long serialVersionUID = 1L;

	public MRiskBand(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MRiskBand(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MRiskBand(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_RiskBand"; }

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		check(newRecord || !is_ValueChanged("RiskLevel"),
				"Risk Level tidak bisa diganti; ubah rentang skornya atau buat baris baru");
		int min = num("MinScore"), max = num("MaxScore");
		check(min > 0 && max >= min, "Skor minimum harus lebih dari 0 dan tidak melebihi skor maksimum");
		if (isActive()) {
			String same = "SELECT COUNT(*) FROM HSE_RiskBand WHERE IsActive='Y' AND AD_Client_ID=? AND AD_Org_ID=?"
					+ " AND HSE_RiskBand_ID<>?";
			int id = num("HSE_RiskBand_ID");
			check(count(same + " AND RiskLevel=?", getAD_Client_ID(), getAD_Org_ID(), id, str("RiskLevel")) == 0,
					"Risk Level ini sudah diatur");
			check(count(same + " AND MinScore<=? AND MaxScore>=?", getAD_Client_ID(), getAD_Org_ID(), id, max, min) == 0,
					"Rentang skor tumpang tindih dengan Risk Level lain");
		}
		return true;
	}

	@Override
	protected boolean afterSave(boolean newRecord, boolean success) {
		if (success)
			relink(getAD_Client_ID(), get_TrxName());
		return success;
	}

	/** Tautkan tiap sel ke Risk Level berkode sama (milik organisasinya diutamakan) dan samakan Acceptable. */
	public static void relink(int clientId, String trxName) {
		DB.executeUpdateEx("UPDATE HSE_RiskMatrix m SET HSE_RiskBand_ID=(SELECT b.HSE_RiskBand_ID FROM HSE_RiskBand b"
				+ " WHERE b.IsActive='Y' AND b.AD_Client_ID=m.AD_Client_ID AND b.RiskLevel=m.RiskLevel"
				+ " AND b.AD_Org_ID IN (0,m.AD_Org_ID) ORDER BY b.AD_Org_ID DESC FETCH FIRST 1 ROWS ONLY)"
				+ " WHERE m.AD_Client_ID=?", new Object[] { clientId }, trxName);
		DB.executeUpdateEx("UPDATE HSE_RiskMatrix m SET IsAcceptable=(SELECT b.IsAcceptable FROM HSE_RiskBand b"
				+ " WHERE b.HSE_RiskBand_ID=m.HSE_RiskBand_ID) WHERE m.AD_Client_ID=? AND m.HSE_RiskBand_ID IS NOT NULL",
				new Object[] { clientId }, trxName);
	}

	/** Empat level awal untuk tenant yang belum punya; WAJIB ditinjau fungsi HSE. */
	public static void seedDefaults(Properties ctx, int clientId, String trxName) {
		if (DB.getSQLValueEx(trxName, "SELECT COUNT(*) FROM HSE_RiskBand WHERE AD_Client_ID=?", clientId) > 0)
			return;
		Object[][] defaults = { { "L", 1, 4, true }, { "M", 5, 9, true }, { "H", 10, 16, false },
				{ "E", 17, 25, false } };
		for (Object[] d : defaults) {
			MRiskBand band = new MRiskBand(ctx, 0, trxName);
			band.setAD_Org_ID(0);
			band.set("RiskLevel", d[0]);
			band.set("MinScore", d[1]);
			band.set("MaxScore", d[2]);
			band.set("IsAcceptable", d[3]);
			band.saveEx();
		}
	}

	/** Buat atau perbarui sel matriks dari rentang skor, per organisasi yang punya pengaturan. */
	public static String generate(Properties ctx, int clientId, int maxLikelihood, int maxSeverity, String trxName) {
		check(maxLikelihood > 0 && maxSeverity > 0 && maxLikelihood <= 10 && maxSeverity <= 10,
				"Ukuran matriks harus 1 sampai 10");
		List<MRiskBand> bands = new Query(ctx, "HSE_RiskBand", "AD_Client_ID=?", trxName)
				.setParameters(clientId).setOnlyActiveRecords(true).setOrderBy("AD_Org_ID, MinScore").list();
		check(!bands.isEmpty(), "Isi dulu Risk Level beserta rentang skornya");
		int created = 0, updated = 0;
		for (int orgId : bands.stream().mapToInt(MRiskBand::getAD_Org_ID).distinct().toArray()) {
			List<MRiskBand> own = bands.stream().filter(b -> b.getAD_Org_ID() == orgId).toList();
			// periksa semua skor dulu supaya matriks tidak terisi sebagian
			List<Integer> missing = new ArrayList<>();
			for (int l = 1; l <= maxLikelihood; l++)
				for (int s = 1; s <= maxSeverity; s++)
					if (find(own, l * s) == null && !missing.contains(l * s))
						missing.add(l * s);
			check(missing.isEmpty(), "Skor belum masuk Risk Level mana pun: " + missing);
			for (int l = 1; l <= maxLikelihood; l++) {
				for (int s = 1; s <= maxSeverity; s++) {
					MRiskBand band = find(own, l * s);
					List<MRiskMatrix> cells = new Query(ctx, "HSE_RiskMatrix",
							"AD_Client_ID=? AND AD_Org_ID=? AND Likelihood=? AND Severity=?", trxName)
							.setParameters(clientId, orgId, l, s).list();
					if (cells.isEmpty()) {
						MRiskMatrix cell = new MRiskMatrix(ctx, 0, trxName);
						cell.setAD_Org_ID(orgId);
						cell.set("Likelihood", l);
						cell.set("Severity", s);
						cells = List.of(cell);
						created++;
					} else
						updated++;
					for (MRiskMatrix cell : cells) {
						cell.setIsActive(true);
						cell.set("RiskLevel", band.str("RiskLevel"));
						cell.set("IsAcceptable", band.yes("IsAcceptable"));
						cell.saveEx();
					}
				}
			}
		}
		return "Matriks " + maxLikelihood + "x" + maxSeverity + ": " + created + " sel dibuat, " + updated
				+ " sel diperbarui";
	}

	private static MRiskBand find(List<MRiskBand> bands, int score) {
		return bands.stream().filter(b -> score >= b.num("MinScore") && score <= b.num("MaxScore"))
				.findFirst().orElse(null);
	}
}
