package org.nsoft.hse.event;

import org.adempiere.base.event.AbstractEventHandler;
import org.adempiere.base.event.IEventTopics;
import org.adempiere.exceptions.AdempiereException;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.DB;
import org.compiere.wf.MWFActivity;
import org.compiere.wf.MWFNode;
import org.compiere.wf.MWFResponsible;
import org.osgi.service.event.Event;

/** Saat activity "Approval PIC" mulai menunggu, tugaskan ke PIC_Role_ID milik SEO tersebut. */
public class SeoActivityHandler extends AbstractEventHandler {
	@Override
	protected void initialize() {
		registerTableEvent(IEventTopics.PO_BEFORE_NEW, "AD_WF_Activity");
		registerTableEvent(IEventTopics.PO_BEFORE_CHANGE, "AD_WF_Activity");
	}

	@Override
	protected void doHandleEvent(Event event) {
		PO po = getPO(event);
		if (!(po instanceof MWFActivity activity))
			return;
		// hanya saat menjadi Suspended; saat user memberi keputusan AD_User_ID tidak disentuh
		if (!"OS".equals(activity.getWFState()) || !activity.is_ValueChanged("WFState")
				|| activity.getAD_Table_ID() != MTable.getTable_ID("HSE_SEO"))
			return;
		MWFNode node = MWFNode.get(activity.getCtx(), activity.getAD_WF_Node_ID());
		if (!"HSE_SEO_PIC".equals(node.getValue()))
			return;
		int role = DB.getSQLValueEx(activity.get_TrxName(), "SELECT PIC_Role_ID FROM HSE_SEO WHERE HSE_SEO_ID=?",
				activity.getRecord_ID());
		if (role <= 0)
			throw new AdempiereException("PIC Role belum diisi pada SEO");
		// semua user role tersebut melihat activity ini, termasuk yang ditambahkan belakangan
		activity.set_ValueNoCheck("AD_WF_Responsible_ID", responsibleFor(activity, role));
		activity.set_ValueNoCheck("AD_User_ID", null);
	}

	/**
	 * Workflow Responsible bertipe Role, satu per role tenant. Disimpan di luar transaksi workflow
	 * karena iDempiere membaca Responsible dari cache tanpa transaksi.
	 */
	private static int responsibleFor(MWFActivity activity, int roleId) {
		String name = "HSE PIC Role " + roleId;
		int id = DB.getSQLValueEx(null, "SELECT MAX(AD_WF_Responsible_ID) FROM AD_WF_Responsible"
				+ " WHERE AD_Client_ID=? AND Name=? AND AD_Role_ID=? AND IsActive='Y'",
				activity.getAD_Client_ID(), name, roleId);
		if (id > 0)
			return id;
		MWFResponsible responsible = new MWFResponsible(activity.getCtx(), 0, null);
		responsible.setAD_Org_ID(0);
		responsible.setName(name);
		responsible.setResponsibleType(MWFResponsible.RESPONSIBLETYPE_Role);
		responsible.setAD_Role_ID(roleId);
		responsible.setEntityType("U");
		responsible.saveEx();
		return responsible.getAD_WF_Responsible_ID();
	}
}
