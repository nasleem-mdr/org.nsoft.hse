package org.nsoft.hse.process;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.process.ProcessInfoParameter;
import org.compiere.process.SvrProcess;
import org.nsoft.hse.model.MHSEWorkflowDoc;

/** Tombol Ubah Status; aturan divalidasi di model. */
public class ChangeStatus extends SvrProcess {
	private String toStatus;
	private String note;

	@Override
	protected void prepare() {
		for (ProcessInfoParameter p : getParameter()) {
			if (p.getParameterName().equals("ToStatus")) toStatus = p.getParameterAsString();
			else if (p.getParameterName().equals("StatusNote")) note = p.getParameterAsString();
		}
	}

	@Override
	protected String doIt() {
		PO po = MTable.get(getCtx(), getTable_ID()).getPO(getRecord_ID(), get_TrxName());
		if (!(po instanceof MHSEWorkflowDoc doc))
			throw new AdempiereException("Jalankan dari dokumen HSE");
		doc.set(MHSEWorkflowDoc.STATUS, toStatus);
		doc.set("StatusNote", note);
		doc.saveEx();
		return "Status diubah menjadi " + toStatus;
	}
}
