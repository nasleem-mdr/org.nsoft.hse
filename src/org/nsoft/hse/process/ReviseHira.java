package org.nsoft.hse.process;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.model.PO;
import org.compiere.model.Query;
import org.compiere.process.SvrProcess;
import org.compiere.util.DB;
import org.nsoft.hse.model.MHira;
import org.nsoft.hse.model.MHiraLine;

/** HIRA Approved tidak diedit; buat revisi Draft berisi salinan baris. */
public class ReviseHira extends SvrProcess {
	@Override
	protected void prepare() {}

	@Override
	protected String doIt() {
		MHira old = new MHira(getCtx(), getRecord_ID(), get_TrxName());
		if (!old.status().equals("AP"))
			throw new AdempiereException("Hanya HIRA Approved yang dapat direvisi");
		if (DB.getSQLValueEx(get_TrxName(),
				"SELECT COUNT(*) FROM HSE_HIRA WHERE PreviousHIRA_ID=? AND IsActive='Y'", old.get_ID()) > 0)
			throw new AdempiereException("Revisi untuk HIRA ini sudah ada");
		MHira rev = new MHira(getCtx(), 0, get_TrxName());
		rev.setAD_Org_ID(old.getAD_Org_ID());
		for (String c : new String[] { "C_DocType_ID", "Name", "Activity", "WorkLocation", "HSE_WorkReference_ID", "Owner_ID" })
			rev.set(c, old.get_Value(c));
		rev.set("DateDoc", new java.sql.Timestamp(System.currentTimeMillis()));
		rev.set("RevisionNo", old.num("RevisionNo") + 1);
		rev.set("PreviousHIRA_ID", old.get_ID());
		rev.saveEx();
		for (PO line : new Query(getCtx(), "HSE_HIRALine", "HSE_HIRA_ID=?", get_TrxName())
				.setParameters(old.get_ID()).setOnlyActiveRecords(true).setOrderBy("SeqNo").list()) {
			MHiraLine copy = new MHiraLine(getCtx(), 0, get_TrxName());
			for (String c : new String[] { "SeqNo", "WorkStep", "Hazard", "Consequence", "ExistingControl",
					"Likelihood", "Severity", "ControlMeasure", "ControlType", "PIC_ID", "DueDate",
					"ResidualLikelihood", "ResidualSeverity" })
				copy.set(c, line.get_Value(c));
			copy.setAD_Org_ID(rev.getAD_Org_ID());
			copy.set("HSE_HIRA_ID", rev.get_ID());
			copy.saveEx();
		}
		addBufferLog(rev.get_ID(), null, null, rev.str("DocumentNo"), rev.get_Table_ID(), rev.get_ID());
		return "Revisi dibuat: " + rev.str("DocumentNo");
	}
}
