package org.nsoft.hse.process;

import java.util.Set;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.process.SvrProcess;
import org.nsoft.hse.model.MIncident;

/** Muat ulang data PTW ke Incident (mis. setelah Permit Change atau waktu kejadian diubah). */
public class LoadPermitData extends SvrProcess {
	@Override
	protected void prepare() {}

	@Override
	protected String doIt() {
		MIncident incident = new MIncident(getCtx(), getRecord_ID(), get_TrxName());
		if (!Set.of("RP", "AS", "IN").contains(incident.status()))
			throw new AdempiereException("Data PTW hanya bisa diambil sampai tahap Investigation");
		incident.clearPermitSnapshot();
		incident.saveEx(); // menyegarkan Work Reference, HIRA dan JSA
		MIncident.LoadResult result = incident.loadPermitData();
		result.warnings().forEach(this::addLog);
		return result.summary();
	}
}
