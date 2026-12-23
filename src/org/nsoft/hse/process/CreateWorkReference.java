package org.nsoft.hse.process;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.model.MOrder;
import org.compiere.process.ProcessInfoParameter;
import org.compiere.process.SvrProcess;
import org.nsoft.hse.model.MWorkReference;

/** Buat HSE Work Reference dari PO/SO yang sudah Complete. */
public class CreateWorkReference extends SvrProcess {
	private int orderId;
	private String description;

	@Override
	protected void prepare() {
		for (ProcessInfoParameter p : getParameter()) {
			if (p.getParameterName().equals("C_Order_ID")) orderId = p.getParameterAsInt();
			else if (p.getParameterName().equals("Description")) description = p.getParameterAsString();
		}
	}

	@Override
	protected String doIt() {
		MOrder order = new MOrder(getCtx(), orderId, get_TrxName());
		if (order.get_ID() == 0 || order.getAD_Client_ID() != getAD_Client_ID())
			throw new AdempiereException("Order tidak ditemukan");
		MWorkReference ref = new MWorkReference(getCtx(), 0, get_TrxName());
		ref.setAD_Org_ID(order.getAD_Org_ID());
		ref.set("DateDoc", new java.sql.Timestamp(System.currentTimeMillis()));
		ref.set("SourceType", order.isSOTrx() ? "SO" : "PO");
		ref.set("C_Order_ID", order.get_ID());
		ref.set("C_BPartner_ID", order.getC_BPartner_ID());
		if (order.getC_Project_ID() > 0)
			ref.set("C_Project_ID", order.getC_Project_ID());
		ref.set("Description", description);
		ref.saveEx();
		addBufferLog(ref.get_ID(), null, null, ref.str("DocumentNo"), ref.get_Table_ID(), ref.get_ID());
		return "Work Reference dibuat: " + ref.str("DocumentNo");
	}
}
