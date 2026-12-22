package org.nsoft.hse.process;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.process.SvrProcess;
import org.compiere.util.DB;
import org.nsoft.hse.model.MIncident;
import org.nsoft.hse.model.MSeo;

public class SeoToIncident extends SvrProcess {
	@Override
	protected void prepare() {}

	@Override
	protected String doIt() {
		MSeo seo = new MSeo(getCtx(), getRecord_ID(), get_TrxName());
		if (DB.getSQLValueEx(get_TrxName(), "SELECT COUNT(*) FROM HSE_Incident WHERE HSE_SEO_ID=?", seo.get_ID()) > 0)
			throw new AdempiereException("SEO ini sudah pernah dijadikan Incident");
		MIncident incident = new MIncident(getCtx(), 0, get_TrxName());
		incident.setAD_Org_ID(seo.getAD_Org_ID());
		incident.set("DateDoc", new java.sql.Timestamp(System.currentTimeMillis()));
		incident.set("HSE_SEO_ID", seo.get_ID());
		incident.set("EventDate", seo.time("EventDate"));
		incident.set("WorkLocation", seo.str("WorkLocation"));
		incident.set("Description", seo.str("Description"));
		incident.set("ImmediateAction", seo.str("ImmediateAction"));
		incident.saveEx();
		addBufferLog(incident.get_ID(), null, null, incident.str("DocumentNo"), incident.get_Table_ID(), incident.get_ID());
		return "Incident dibuat: " + incident.str("DocumentNo");
	}
}
