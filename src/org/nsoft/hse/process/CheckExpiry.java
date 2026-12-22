package org.nsoft.hse.process;

import java.util.List;

import org.compiere.model.MMessage;
import org.compiere.model.MNote;
import org.compiere.model.PO;
import org.compiere.model.Query;
import org.compiere.process.SvrProcess;
import org.nsoft.hse.model.MPermit;

/** Untuk Scheduler: expire permit dan ingatkan CAPA overdue. */
public class CheckExpiry extends SvrProcess {
	@Override
	protected void prepare() {}

	@Override
	protected String doIt() throws Exception {
		List<PO> permits = new Query(getCtx(), "HSE_Permit",
				"HSEStatus IN ('AC','SP') AND EndTime<getDate() AND AD_Client_ID=?", get_TrxName())
				.setParameters(getAD_Client_ID()).list();
		for (PO po : permits) {
			MPermit permit = (MPermit) po;
			permit.set("HSEStatus", "EX");
			permit.set("StatusNote", "Kedaluwarsa otomatis");
			permit.saveEx();
			notify(permit.num("WorkSupervisor_ID"), permit, "Permit kedaluwarsa: " + permit.str("DocumentNo"));
		}
		List<PO> overdue = new Query(getCtx(), "HSE_CAPA",
				"HSEStatus<>'CL' AND IsActive='Y' AND DueDate<trunc(getDate()) AND AD_Client_ID=?", get_TrxName())
				.setParameters(getAD_Client_ID()).list();
		for (PO po : overdue)
			notify(po.get_ValueAsInt("PIC_ID"), po, "CAPA overdue: " + po.get_ValueAsString("DocumentNo"));
		return "Permit expired: " + permits.size() + ", CAPA overdue: " + overdue.size();
	}

	private void notify(int userId, PO po, String text) {
		int messageId = MMessage.getAD_Message_ID(getCtx(), "HSE_Reminder");
		if (userId <= 0 || messageId <= 0)
			return;
		MNote note = new MNote(getCtx(), messageId, userId, po.get_Table_ID(), po.get_ID(), text, text, get_TrxName());
		note.setAD_Org_ID(po.getAD_Org_ID());
		note.saveEx();
	}
}
