package org.nsoft.hse.process;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.process.SvrProcess;
import org.compiere.util.DB;
import org.nsoft.hse.model.MRiskBand;

/** Contoh awal matriks 5x5; WAJIB ditinjau fungsi HSE. */
public class InitRiskMatrix extends SvrProcess {
	@Override
	protected void prepare() {}

	@Override
	protected String doIt() {
		if (getAD_Client_ID() == 0)
			throw new AdempiereException("Jalankan dari tenant, bukan System");
		MRiskBand.seedDefaults(getCtx(), getAD_Client_ID(), get_TrxName());
		if (DB.getSQLValueEx(get_TrxName(), "SELECT COUNT(*) FROM HSE_RiskMatrix WHERE AD_Client_ID=?",
				getAD_Client_ID()) > 0)
			return "Matriks sudah ada, tidak diubah";
		return MRiskBand.generate(getCtx(), getAD_Client_ID(), 5, 5, get_TrxName()) + ". Tinjau bersama tim HSE.";
	}
}
