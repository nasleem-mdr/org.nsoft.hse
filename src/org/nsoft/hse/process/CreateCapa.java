package org.nsoft.hse.process;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.model.MTable;
import org.compiere.process.SvrProcess;
import org.nsoft.hse.model.MCapa;
import org.nsoft.hse.model.MHSE;

/** Konversi temuan SEO / Incident menjadi CAPA tanpa input ulang. */
public class CreateCapa extends SvrProcess {
	@Override
	protected void prepare() {}

	@Override
	protected String doIt() {
		MTable table = MTable.get(getCtx(), getTable_ID());
		String name = table.getTableName();
		if (!name.equals("HSE_SEO") && !name.equals("HSE_Incident"))
			throw new AdempiereException("Jalankan dari SEO atau Incident");
		MHSE source = (MHSE) table.getPO(getRecord_ID(), get_TrxName());
		MCapa capa = new MCapa(getCtx(), 0, get_TrxName());
		capa.setAD_Org_ID(source.getAD_Org_ID());
		capa.set("DateDoc", new java.sql.Timestamp(System.currentTimeMillis()));
		capa.set("SourceType", name.equals("HSE_SEO") ? "SEO" : "INC");
		capa.set(name + "_ID", source.get_ID());
		capa.set("ActionType", "C");
		if (name.equals("HSE_Incident") && source.num("HSE_Permit_ID") > 0) {
			capa.set("HSE_Permit_ID", source.num("HSE_Permit_ID"));
			if (source.num("HSE_HIRA_ID") > 0)
				capa.set("HSE_HIRA_ID", source.num("HSE_HIRA_ID"));
		}
		capa.set("Finding", source.str("Description"));
		capa.saveEx();
		addBufferLog(capa.get_ID(), null, null, capa.str("DocumentNo"), capa.get_Table_ID(), capa.get_ID());
		return "CAPA dibuat: " + capa.str("DocumentNo");
	}
}
