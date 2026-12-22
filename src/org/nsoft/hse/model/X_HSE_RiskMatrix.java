/** Model PO untuk HSE_RiskMatrix (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_RiskMatrix extends PO implements I_HSE_RiskMatrix, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_RiskMatrix (Properties ctx, int HSE_RiskMatrix_ID, String trxName)
	{
		super (ctx, HSE_RiskMatrix_ID, trxName);
	}

	public X_HSE_RiskMatrix (Properties ctx, String HSE_RiskMatrix_UU, String trxName)
	{
		super (ctx, HSE_RiskMatrix_UU, trxName);
	}

	public X_HSE_RiskMatrix (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_RiskMatrix[" + get_ID() + "]";
	}

	@Override
	public void setHSE_RiskMatrix_ID (int HSE_RiskMatrix_ID)
	{
		if (HSE_RiskMatrix_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_RiskMatrix_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_RiskMatrix_ID, Integer.valueOf(HSE_RiskMatrix_ID));
	}

	@Override
	public int getHSE_RiskMatrix_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_RiskMatrix_ID);
	}

	@Override
	public void setHSE_RiskMatrix_UU (String HSE_RiskMatrix_UU)
	{
		set_Value (COLUMNNAME_HSE_RiskMatrix_UU, HSE_RiskMatrix_UU);
	}

	@Override
	public String getHSE_RiskMatrix_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_RiskMatrix_UU);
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
	public static final String RISKLEVEL_Low = "L";
	/** Medium = M */
	public static final String RISKLEVEL_Medium = "M";
	/** High = H */
	public static final String RISKLEVEL_High = "H";
	/** Extreme = E */
	public static final String RISKLEVEL_Extreme = "E";

	@Override
	public void setRiskLevel (String RiskLevel)
	{
		set_Value (COLUMNNAME_RiskLevel, RiskLevel);
	}

	@Override
	public String getRiskLevel()
	{
		return (String)get_Value(COLUMNNAME_RiskLevel);
	}

	@Override
	public void setIsAcceptable (boolean IsAcceptable)
	{
		set_Value (COLUMNNAME_IsAcceptable, Boolean.valueOf(IsAcceptable));
	}

	@Override
	public boolean isAcceptable()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsAcceptable);
	}
}
