package org.nsoft.hse.setup;

import java.util.Properties;

import org.compiere.model.MTable;
import org.compiere.util.DB;
import org.compiere.wf.MWFNextCondition;
import org.compiere.wf.MWFNode;
import org.compiere.wf.MWFNodeNext;
import org.compiere.wf.MWFResponsible;
import org.compiere.wf.MWorkflow;

/** Start -> Prepare -> Review QC -> Approval PIC -> Complete (positive observation melewati PIC). */
public class SeoWorkflow {
	public static final String WORKFLOW = "Process_HSE_SEO";
	public static final String NODE_PIC = "HSE_SEO_PIC";
	public static final String RESP_QC = "HSE QC Reviewer";
	private static final String RESP_PIC = "HSE PIC";

	private final Properties ctx;
	private final String trxName;

	SeoWorkflow(Properties ctx, String trxName) {
		this.ctx = ctx;
		this.trxName = trxName;
	}

	int create(MTable table, int isApprovedColumn, int typeColumn) {
		int id = DB.getSQLValueEx(trxName, "SELECT MAX(AD_Workflow_ID) FROM AD_Workflow WHERE Value=?", WORKFLOW);
		if (id > 0)
			return id;
		// QC: role diisi per tenant lewat responsible override. PIC: Manual, user diisi event handler.
		int qc = responsible(RESP_QC, "R");
		int pic = responsible(RESP_PIC, "M");

		MWorkflow wf = new MWorkflow(ctx, 0, trxName);
		wf.setValue(WORKFLOW);
		wf.setName(WORKFLOW);
		wf.setAD_Table_ID(table.getAD_Table_ID());
		wf.setWorkflowType("P");
		wf.setAccessLevel("3");
		wf.setEntityType("U");
		wf.setAuthor("nsoft");
		wf.setVersion(0);
		wf.setPublishStatus("R");
		wf.setDurationUnit("h");
		wf.saveEx();

		MWFNode start = node(wf, "HSE_SEO_Start", "(Start)", "Z", 40);
		start.saveEx();
		MWFNode prepare = node(wf, "HSE_SEO_Prepare", "Prepare", "D", 140);
		prepare.setDocAction("PR");
		prepare.saveEx();
		MWFNode review = node(wf, "HSE_SEO_QC", "Review QC", "C", 240);
		review.setAD_Column_ID(isApprovedColumn);
		review.setAD_WF_Responsible_ID(qc);
		review.saveEx();
		MWFNode approve = node(wf, NODE_PIC, "Approval PIC", "C", 340);
		approve.setAD_Column_ID(isApprovedColumn);
		approve.setAD_WF_Responsible_ID(pic);
		approve.saveEx();
		MWFNode complete = node(wf, "HSE_SEO_Complete", "Complete", "D", 440);
		complete.setDocAction("CO");
		complete.saveEx();

		next(start, prepare, 10);
		next(prepare, review, 10);
		condition(next(review, approve, 10), typeColumn, "!=");
		condition(next(review, complete, 20), typeColumn, "==");
		next(approve, complete, 10);

		wf.setAD_WF_Node_ID(start.getAD_WF_Node_ID());
		wf.saveEx();
		if (!wf.isValid())
			throw new org.adempiere.exceptions.AdempiereException("Workflow SEO tidak valid: " + wf.validate());
		return wf.getAD_Workflow_ID();
	}

	private int responsible(String name, String type) {
		int id = DB.getSQLValueEx(trxName,
				"SELECT MAX(AD_WF_Responsible_ID) FROM AD_WF_Responsible WHERE Name=? AND AD_Client_ID=0", name);
		if (id > 0)
			return id;
		MWFResponsible resp = new MWFResponsible(ctx, 0, trxName);
		resp.setName(name);
		resp.setResponsibleType(type);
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

	private void condition(MWFNodeNext next, int columnId, String operation) {
		MWFNextCondition c = new MWFNextCondition(ctx, 0, trxName);
		c.setAD_Org_ID(0);
		c.setAD_WF_NodeNext_ID(next.getAD_WF_NodeNext_ID());
		c.setSeqNo(10);
		c.setAD_Column_ID(columnId);
		c.setOperation(operation);
		c.setValue("PO");
		c.setAndOr("A");
		c.setEntityType("U");
		c.saveEx();
	}
}
