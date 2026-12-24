/** Model PO untuk HSE_IncidentHIRAReview (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_IncidentHIRAReview extends PO implements I_HSE_IncidentHIRAReview, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_IncidentHIRAReview (Properties ctx, int HSE_IncidentHIRAReview_ID, String trxName)
	{
		super (ctx, HSE_IncidentHIRAReview_ID, trxName);
	}

	public X_HSE_IncidentHIRAReview (Properties ctx, String HSE_IncidentHIRAReview_UU, String trxName)
	{
		super (ctx, HSE_IncidentHIRAReview_UU, trxName);
	}

	public X_HSE_IncidentHIRAReview (Properties ctx, ResultSet rs, String trxName)
	{
		super (ctx, rs, trxName);
	}

	@Override
	protected int get_AccessLevel()
	{
		return accessLevel.intValue();
	}

	@Override
	protected POInfo initPO (Properties ctx)
	{
		return POInfo.getPOInfo (ctx, Table_ID, get_TrxName());
	}

	@Override
	public String toString()
	{
		return "X_HSE_IncidentHIRAReview[" + get_ID() + "]";
	}

	@Override
	public void setHSE_IncidentHIRAReview_ID (int HSE_IncidentHIRAReview_ID)
	{
		if (HSE_IncidentHIRAReview_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentHIRAReview_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentHIRAReview_ID, Integer.valueOf(HSE_IncidentHIRAReview_ID));
	}

	@Override
	public int getHSE_IncidentHIRAReview_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_IncidentHIRAReview_ID);
	}

	@Override
	public void setHSE_IncidentHIRAReview_UU (String HSE_IncidentHIRAReview_UU)
	{
		set_Value (COLUMNNAME_HSE_IncidentHIRAReview_UU, HSE_IncidentHIRAReview_UU);
	}

	@Override
	public String getHSE_IncidentHIRAReview_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_IncidentHIRAReview_UU);
	}

	@Override
	public void setHSE_Incident_ID (int HSE_Incident_ID)
	{
		if (HSE_Incident_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, Integer.valueOf(HSE_Incident_ID));
	}

	@Override
	public int getHSE_Incident_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_Incident_ID);
	}

	@Override
	public PO getHSE_Incident() throws RuntimeException
	{
		if (getHSE_Incident_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_Incident")
			.getPO(getHSE_Incident_ID(), get_TrxName());
	}

	@Override
	public void setSeqNo (int SeqNo)
	{
		set_Value (COLUMNNAME_SeqNo, Integer.valueOf(SeqNo));
	}

	@Override
	public int getSeqNo()
	{
		return get_ValueAsInt(COLUMNNAME_SeqNo);
	}

	@Override
	public void setWorkStep (String WorkStep)
	{
		set_Value (COLUMNNAME_WorkStep, WorkStep);
	}

	@Override
	public String getWorkStep()
	{
		return (String)get_Value(COLUMNNAME_WorkStep);
	}

	@Override
	public void setHazard (String Hazard)
	{
		set_Value (COLUMNNAME_Hazard, Hazard);
	}

	@Override
	public String getHazard()
	{
		return (String)get_Value(COLUMNNAME_Hazard);
	}

	@Override
	public void setExistingControl (String ExistingControl)
	{
		set_Value (COLUMNNAME_ExistingControl, ExistingControl);
	}

	@Override
	public String getExistingControl()
	{
		return (String)get_Value(COLUMNNAME_ExistingControl);
	}

	@Override
	public void setControlMeasure (String ControlMeasure)
	{
		set_Value (COLUMNNAME_ControlMeasure, ControlMeasure);
	}

	@Override
	public String getControlMeasure()
	{
		return (String)get_Value(COLUMNNAME_ControlMeasure);
	}

	// Reference list HSE_ReviewResult
	/** Tidak Relevan = NR */
	public static final String REVIEWRESULT_TidakRelevan = "NR";
	/** Diterapkan dan Efektif = OK */
	public static final String REVIEWRESULT_DiterapkanDanEfektif = "OK";
	/** Diterapkan, Tidak Efektif = IE */
	public static final String REVIEWRESULT_DiterapkanTidakEfektif = "IE";
	/** Tidak Diterapkan = NI */
	public static final String REVIEWRESULT_TidakDiterapkan = "NI";

	@Override
	public void setReviewResult (String ReviewResult)
	{
		set_Value (COLUMNNAME_ReviewResult, ReviewResult);
	}

	@Override
	public String getReviewResult()
	{
		return (String)get_Value(COLUMNNAME_ReviewResult);
	}

	@Override
	public void setNote (String Note)
	{
		set_Value (COLUMNNAME_Note, Note);
	}

	@Override
	public String getNote()
	{
		return (String)get_Value(COLUMNNAME_Note);
	}
}
