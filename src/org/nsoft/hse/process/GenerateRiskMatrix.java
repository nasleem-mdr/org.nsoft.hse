package org.nsoft.hse.process;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.process.ProcessInfoParameter;
import org.compiere.process.SvrProcess;
import org.nsoft.hse.model.MRiskBand;

/** Isi HSE_RiskMatrix dari rentang skor Risk Level. Perubahan manual pada sel akan tertimpa. */
public class GenerateRiskMatrix extends SvrProcess {
	private int maxLikelihood = 5;
	private int maxSeverity = 5;

	@Override
	protected void prepare() {
		for (ProcessInfoParameter p : getParameter()) {
			if (p.getParameter() == null)
				continue;
			if ("MaxLikelihood".equals(p.getParameterName()))
				maxLikelihood = p.getParameterAsInt();
			else if ("MaxSeverity".equals(p.getParameterName()))
				maxSeverity = p.getParameterAsInt();
		}
	}

	@Override
	protected String doIt() {
		if (getAD_Client_ID() == 0)
			throw new AdempiereException("Jalankan dari tenant, bukan System");
		return MRiskBand.generate(getCtx(), getAD_Client_ID(), maxLikelihood, maxSeverity, get_TrxName());
	}
}
