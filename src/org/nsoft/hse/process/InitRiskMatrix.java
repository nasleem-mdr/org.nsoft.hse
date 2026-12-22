package org.nsoft.hse.process;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.process.SvrProcess;
import org.compiere.util.DB;
import org.nsoft.hse.model.MRiskMatrix;

/** Contoh awal matriks 5x5; WAJIB ditinjau fungsi HSE. */
public class InitRiskMatrix extends SvrProcess {
	@Override
	protected void prepare() {}

	@Override
	protected String doIt() {
		if (getAD_Client_ID() == 0)
			throw new AdempiereException("Jalankan dari tenant, bukan System");
		if (DB.getSQLValueEx(get_TrxName(), "SELECT COUNT(*) FROM HSE_RiskMatrix WHERE AD_Client_ID=?",
				getAD_Client_ID()) > 0)
			return "Matriks sudah ada, tidak diubah";
		for (int l = 1; l <= 5; l++) {
			for (int s = 1; s <= 5; s++) {
				int score = l * s;
				MRiskMatrix m = new MRiskMatrix(getCtx(), 0, get_TrxName());
				m.setAD_Org_ID(0);
				m.set("Likelihood", l);
				m.set("Severity", s);
				m.set("RiskLevel", score <= 4 ? "L" : score <= 9 ? "M" : score <= 16 ? "H" : "E");
				m.set("IsAcceptable", score <= 9);
				m.saveEx();
			}
		}
		return "25 baris matriks dibuat. Tinjau bersama tim HSE.";
	}
}
