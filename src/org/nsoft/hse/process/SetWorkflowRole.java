package org.nsoft.hse.process;

import java.util.LinkedHashMap;
import java.util.Map;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.process.ProcessInfoParameter;
import org.compiere.process.SvrProcess;
import org.compiere.util.CacheMgt;
import org.compiere.util.DB;
import org.compiere.wf.MWFResponsible;

/** Per tenant: petakan responsible workflow ke role (Workflow Responsible override). */
public class SetWorkflowRole extends SvrProcess {
	private static final Map<String, String> PARAMS = Map.of("Officer_Role_ID", "HSE Officer",
			"Manager_Role_ID", "HSE Manager", "Authorized_Role_ID", "HSE Authorized Person",
			"QC_Role_ID", "HSE QC Reviewer");

	private final Map<String, Integer> roles = new LinkedHashMap<>();

	@Override
	protected void prepare() {
		for (ProcessInfoParameter p : getParameter()) {
			String responsible = PARAMS.get(p.getParameterName());
			if (responsible != null && p.getParameterAsInt() > 0)
				roles.put(responsible, p.getParameterAsInt());
		}
	}

	@Override
	protected String doIt() {
		if (getAD_Client_ID() == 0)
			throw new AdempiereException("Jalankan dari tenant, bukan System");
		if (roles.isEmpty())
			throw new AdempiereException("Pilih minimal satu role");
		for (Map.Entry<String, Integer> entry : roles.entrySet())
			save(entry.getKey(), entry.getValue());
		CacheMgt.get().reset();
		for (Map.Entry<String, Integer> entry : roles.entrySet())
			addLog(entry.getKey() + " = " + describe(entry.getValue()));
		return "Role workflow disimpan: " + roles.size();
	}

	/** "Nama Role (user1, user2)" untuk hasil proses. */
	private String describe(int roleId) {
		return DB.getSQLValueStringEx(get_TrxName(), "SELECT r.Name || ' (' || COALESCE((SELECT string_agg(u.Name, ', '"
				+ " ORDER BY u.Name) FROM AD_User_Roles ur JOIN AD_User u ON (u.AD_User_ID=ur.AD_User_ID)"
				+ " WHERE ur.AD_Role_ID=r.AD_Role_ID AND ur.IsActive='Y' AND u.IsActive='Y'), 'belum ada user') || ')'"
				+ " FROM AD_Role r WHERE r.AD_Role_ID=?", roleId);
	}

	private void save(String name, int roleId) {
		if (DB.getSQLValueEx(get_TrxName(), "SELECT COUNT(*) FROM AD_Role WHERE AD_Role_ID=? AND AD_Client_ID=?",
				roleId, getAD_Client_ID()) != 1)
			throw new AdempiereException("Role bukan milik tenant ini");
		int systemId = DB.getSQLValueEx(get_TrxName(),
				"SELECT MAX(AD_WF_Responsible_ID) FROM AD_WF_Responsible WHERE Name=? AND AD_Client_ID=0", name);
		if (systemId <= 0)
			throw new AdempiereException("Jalankan HSE_Setup dulu");
		int id = DB.getSQLValueEx(get_TrxName(),
				"SELECT MAX(AD_WF_Responsible_ID) FROM AD_WF_Responsible WHERE Override_ID=? AND AD_Client_ID=?",
				systemId, getAD_Client_ID());
		MWFResponsible resp = new MWFResponsible(getCtx(), Math.max(id, 0), get_TrxName());
		resp.setName(name + " (tenant)");
		resp.setResponsibleType("R");
		resp.setOverride_ID(systemId);
		resp.setAD_Role_ID(roleId);
		resp.saveEx();
	}
}
