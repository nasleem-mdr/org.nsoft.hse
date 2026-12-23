package org.nsoft.hse.process;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.process.ProcessInfoParameter;
import org.compiere.process.SvrProcess;
import org.compiere.util.CacheMgt;
import org.compiere.util.DB;
import org.compiere.wf.MWFResponsible;
import org.nsoft.hse.setup.SeoWorkflow;

/** Per tenant: tentukan role QC lewat Workflow Responsible override. */
public class SetWorkflowRole extends SvrProcess {
	private int roleId;

	@Override
	protected void prepare() {
		for (ProcessInfoParameter p : getParameter())
			if (p.getParameterName().equals("AD_Role_ID")) roleId = p.getParameterAsInt();
	}

	@Override
	protected String doIt() {
		if (getAD_Client_ID() == 0)
			throw new AdempiereException("Jalankan dari tenant, bukan System");
		if (DB.getSQLValueEx(get_TrxName(), "SELECT COUNT(*) FROM AD_Role WHERE AD_Role_ID=? AND AD_Client_ID=?",
				roleId, getAD_Client_ID()) != 1)
			throw new AdempiereException("Role bukan milik tenant ini");
		int systemId = DB.getSQLValueEx(get_TrxName(),
				"SELECT MAX(AD_WF_Responsible_ID) FROM AD_WF_Responsible WHERE Name=? AND AD_Client_ID=0", SeoWorkflow.RESP_QC);
		if (systemId <= 0)
			throw new AdempiereException("Jalankan HSE_Setup dulu");
		int id = DB.getSQLValueEx(get_TrxName(),
				"SELECT MAX(AD_WF_Responsible_ID) FROM AD_WF_Responsible WHERE Override_ID=? AND AD_Client_ID=?",
				systemId, getAD_Client_ID());
		MWFResponsible resp = new MWFResponsible(getCtx(), Math.max(id, 0), get_TrxName());
		resp.setName(SeoWorkflow.RESP_QC + " (tenant)");
		resp.setResponsibleType("R");
		resp.setOverride_ID(systemId);
		resp.setAD_Role_ID(roleId);
		resp.saveEx();
		CacheMgt.get().reset();
		return "Role QC reviewer SEO disimpan";
	}
}
