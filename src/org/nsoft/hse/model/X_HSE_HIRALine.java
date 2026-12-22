/** Model PO untuk HSE_HIRALine (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_HIRALine extends PO implements I_HSE_HIRALine, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_HIRALine (Properties ctx, int HSE_HIRALine_ID, String trxName)
	{
		super (ctx, HSE_HIRALine_ID, trxName);
	}

	public X_HSE_HIRALine (Properties ctx, String HSE_HIRALine_UU, String trxName)
	{
		super (ctx, HSE_HIRALine_UU, trxName);
	}

	public X_HSE_HIRALine (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_HIRALine[" + get_ID() + "]";
	}

	@Override
	public void setHSE_HIRALine_ID (int HSE_HIRALine_ID)
	{
		if (HSE_HIRALine_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_HIRALine_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_HIRALine_ID, Integer.valueOf(HSE_HIRALine_ID));
	}

	@Override
	public int getHSE_HIRALine_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_HIRALine_ID);
	}

	@Override
	public void setHSE_HIRALine_UU (String HSE_HIRALine_UU)
	{
		set_Value (COLUMNNAME_HSE_HIRALine_UU, HSE_HIRALine_UU);
	}

	@Override
	public String getHSE_HIRALine_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_HIRALine_UU);
	}

	@Override
	public void setHSE_HIRA_ID (int HSE_HIRA_ID)
	{
		if (HSE_HIRA_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_HIRA_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_HIRA_ID, Integer.valueOf(HSE_HIRA_ID));
	}

	@Override
	public int getHSE_HIRA_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_HIRA_ID);
	}

	@Override
	public PO getHSE_HIRA() throws RuntimeException
	{
		if (getHSE_HIRA_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_HIRA")
			.getPO(getHSE_HIRA_ID(), get_TrxName());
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
	public void setConsequence (String Consequence)
	{
		set_Value (COLUMNNAME_Consequence, Consequence);
	}

	@Override
	public String getConsequence()
	{
		return (String)get_Value(COLUMNNAME_Consequence);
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
	public void setLikelihood (int Likelihood)
	{
		set_Value (COLUMNNAME_Likelihood, Integer.valueOf(Likelihood));
	}

	@Override
	public int getLikelihood()
	{
		return get_ValueAsInt(COLUMNNAME_Likelihood);
	}

	@Override
	public void setSeverity (int Severity)
	{
		set_Value (COLUMNNAME_Severity, Integer.valueOf(Severity));
	}

	@Override
	public int getSeverity()
	{
		return get_ValueAsInt(COLUMNNAME_Severity);
	}

	// Reference list HSE_RiskLevel
	/** Low = L */
	public static final String INITIALRISK_Low = "L";
	/** Medium = M */
	public static final String INITIALRISK_Medium = "M";
	/** High = H */
	public static final String INITIALRISK_High = "H";
	/** Extreme = E */
	public static final String INITIALRISK_Extreme = "E";

	@Override
	public void setInitialRisk (String InitialRisk)
	{
		set_Value (COLUMNNAME_InitialRisk, InitialRisk);
	}

	@Override
	public String getInitialRisk()
	{
		return (String)get_Value(COLUMNNAME_InitialRisk);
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

	// Reference list HSE_ControlType
	/** Elimination = EL */
	public static final String CONTROLTYPE_Elimination = "EL";
	/** Substitution = SU */
	public static final String CONTROLTYPE_Substitution = "SU";
	/** Engineering = EN */
	public static final String CONTROLTYPE_Engineering = "EN";
	/** Administrative = AD */
	public static final String CONTROLTYPE_Administrative = "AD";
	/** PPE = PP */
	public static final String CONTROLTYPE_PPE = "PP";

	@Override
	public void setControlType (String ControlType)
	{
		set_Value (COLUMNNAME_ControlType, ControlType);
	}

	@Override
	public String getControlType()
	{
		return (String)get_Value(COLUMNNAME_ControlType);
	}

	@Override
	public void setPIC_ID (int PIC_ID)
	{
		if (PIC_ID < 1)
			set_Value (COLUMNNAME_PIC_ID, null);
		else
			set_Value (COLUMNNAME_PIC_ID, Integer.valueOf(PIC_ID));
	}

	@Override
	public int getPIC_ID()
	{
		return get_ValueAsInt(COLUMNNAME_PIC_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getPIC() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getPIC_ID(), get_TrxName());
	}

	@Override
	public void setDueDate (Timestamp DueDate)
	{
		set_Value (COLUMNNAME_DueDate, DueDate);
	}

	@Override
	public Timestamp getDueDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_DueDate);
	}

	@Override
	public void setResidualLikelihood (int ResidualLikelihood)
	{
		set_Value (COLUMNNAME_ResidualLikelihood, Integer.valueOf(ResidualLikelihood));
	}

	@Override
	public int getResidualLikelihood()
	{
		return get_ValueAsInt(COLUMNNAME_ResidualLikelihood);
	}

	@Override
	public void setResidualSeverity (int ResidualSeverity)
	{
		set_Value (COLUMNNAME_ResidualSeverity, Integer.valueOf(ResidualSeverity));
	}

	@Override
	public int getResidualSeverity()
	{
		return get_ValueAsInt(COLUMNNAME_ResidualSeverity);
	}

	// Reference list HSE_RiskLevel
	/** Low = L */
	public static final String RESIDUALRISK_Low = "L";
	/** Medium = M */
	public static final String RESIDUALRISK_Medium = "M";
	/** High = H */
	public static final String RESIDUALRISK_High = "H";
	/** Extreme = E */
	public static final String RESIDUALRISK_Extreme = "E";

	@Override
	public void setResidualRisk (String ResidualRisk)
	{
		set_Value (COLUMNNAME_ResidualRisk, ResidualRisk);
	}

	@Override
	public String getResidualRisk()
	{
		return (String)get_Value(COLUMNNAME_ResidualRisk);
	}

	@Override
	public void setIsResidualAcceptable (boolean IsResidualAcceptable)
	{
		set_Value (COLUMNNAME_IsResidualAcceptable, Boolean.valueOf(IsResidualAcceptable));
	}

	@Override
	public boolean isResidualAcceptable()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsResidualAcceptable);
	}
}
