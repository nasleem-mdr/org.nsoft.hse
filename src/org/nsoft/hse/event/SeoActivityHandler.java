package org.nsoft.hse.event;

import org.adempiere.base.event.AbstractEventHandler;
import org.adempiere.base.event.IEventTopics;
import org.adempiere.exceptions.AdempiereException;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.util.DB;
import org.compiere.wf.MWFActivity;
import org.compiere.wf.MWFNode;
import org.nsoft.hse.setup.SeoWorkflow;
import org.osgi.service.event.Event;

/** Saat activity "Approval PIC" mulai menunggu, tugaskan ke PIC_ID milik SEO tersebut. */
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
		if (!SeoWorkflow.NODE_PIC.equals(node.getValue()))
			return;
		int pic = DB.getSQLValueEx(activity.get_TrxName(), "SELECT PIC_ID FROM HSE_SEO WHERE HSE_SEO_ID=?",
				activity.getRecord_ID());
		if (pic <= 0)
			throw new AdempiereException("PIC belum diisi pada SEO");
		activity.setAD_User_ID(pic);
	}
}
