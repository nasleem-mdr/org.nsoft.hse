package org.nsoft.hse.setup;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.model.MTable;
import org.compiere.util.DB;
import org.compiere.wf.MWFNextCondition;
import org.compiere.wf.MWFNode;
import org.compiere.wf.MWFNodeNext;
import org.compiere.wf.MWFResponsible;
import org.compiere.wf.MWorkflow;

/** Start -> Prepare -> approval 1..n -> Complete. Workflow yang sudah ada tidak diubah. */
class WorkflowBuilder {
	private static final String RESP_USER = "HSE PIC";

	private final Properties ctx;
	private final String trxName;

	WorkflowBuilder(Properties ctx, String trxName) {
		this.ctx = ctx;
		this.trxName = trxName;
	}

	int create(Dictionary.Flow flow, MTable table, int isApprovedColumn, int skipColumn) {
		String name = "Process_" + flow.table();
		int id = DB.getSQLValueEx(trxName, "SELECT MAX(AD_Workflow_ID) FROM AD_Workflow WHERE Value=?", name);
		if (id > 0)
			return id;

		MWorkflow wf = new MWorkflow(ctx, 0, trxName);
		wf.setValue(name);
		wf.setName(name);
		wf.setAD_Table_ID(table.getAD_Table_ID());
		wf.setWorkflowType("P");
		wf.setAccessLevel("3");
		wf.setEntityType("U");
		wf.setAuthor("nsoft");
		wf.setVersion(0);
		wf.setPublishStatus("R");
		wf.setDurationUnit("h");
		wf.saveEx();

		int y = 40;
		MWFNode start = node(wf, flow.table() + "_Start", "(Start)", "Z", y);
		start.saveEx();
		MWFNode prepare = node(wf, flow.table() + "_Prepare", "Prepare", "D", y += 100);
		prepare.setDocAction("PR");
		prepare.saveEx();
		List<MWFNode> approvals = new ArrayList<>();
		for (Dictionary.Node def : flow.approvals()) {
			MWFNode approval = node(wf, def.value(), def.name(), "C", y += 100);
			approval.setAD_Column_ID(isApprovedColumn);
			// role diisi per tenant lewat override; PIC: Manual, user diisi event handler
			approval.setAD_WF_Responsible_ID(responsible(def.responsible()));
			approval.saveEx();
			approvals.add(approval);
		}
		MWFNode complete = node(wf, flow.table() + "_Complete", "Complete", "D", y += 100);
		complete.setDocAction("CO");
		complete.saveEx();

		next(start, prepare, 10);
		next(prepare, approvals.get(0), 10);
		for (int i = 0; i < approvals.size(); i++) {
			MWFNode from = approvals.get(i);
			MWFNode to = i + 1 < approvals.size() ? approvals.get(i + 1) : complete;
			if (flow.skipColumn() != null && i == approvals.size() - 2) {
				condition(next(from, to, 10), skipColumn, "!=", flow.skipValue());
				condition(next(from, complete, 20), skipColumn, "==", flow.skipValue());
			} else
				next(from, to, 10);
		}

		wf.setAD_WF_Node_ID(start.getAD_WF_Node_ID());
		wf.saveEx();
		if (!wf.isValid())
			throw new AdempiereException("Workflow tidak valid: " + name + wf.validate());
		return wf.getAD_Workflow_ID();
	}

	private int responsible(String name) {
		int id = DB.getSQLValueEx(trxName,
				"SELECT MAX(AD_WF_Responsible_ID) FROM AD_WF_Responsible WHERE Name=? AND AD_Client_ID=0", name);
		if (id > 0)
			return id;
		MWFResponsible resp = new MWFResponsible(ctx, 0, trxName);
		resp.setName(name);
		resp.setResponsibleType(RESP_USER.equals(name) ? "M" : "R");
		resp.setEntityType("U");
		resp.saveEx();
		return resp.getAD_WF_Responsible_ID();
	}

	private MWFNode node(MWorkflow wf, String value, String name, String action, int y) {
		MWFNode node = new MWFNode(wf, value, name);
		node.setAction(action);
		node.setEntityType("U");
		node.setXPosition(100);
		node.setYPosition(y);
		return node;
	}

	private MWFNodeNext next(MWFNode from, MWFNode to, int seqNo) {
		MWFNodeNext next = new MWFNodeNext(from, to.getAD_WF_Node_ID());
		next.setSeqNo(seqNo);
		next.saveEx();
		return next;
	}

	private void condition(MWFNodeNext next, int columnId, String operation, String value) {
		MWFNextCondition c = new MWFNextCondition(ctx, 0, trxName);
		c.setAD_Org_ID(0);
		c.setAD_WF_NodeNext_ID(next.getAD_WF_NodeNext_ID());
		c.setSeqNo(10);
		c.setAD_Column_ID(columnId);
		c.setOperation(operation);
		c.setValue(value);
		c.setAndOr("A");
		c.setEntityType("U");
		c.saveEx();
	}
}
