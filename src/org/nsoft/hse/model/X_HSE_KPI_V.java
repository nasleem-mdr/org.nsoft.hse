/** Model PO untuk HSE_KPI_V (iDempiere 13) */
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.PO;
import org.compiere.model.POInfo;
import org.compiere.util.Env;

@SuppressWarnings("all")
public class X_HSE_KPI_V extends PO implements I_HSE_KPI_V, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_KPI_V (Properties ctx, int HSE_KPI_V_ID, String trxName)
	{
		super (ctx, HSE_KPI_V_ID, trxName);
	}

	public X_HSE_KPI_V (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_KPI_V[" + get_ID() + "]";
	}

	@Override
	public void setHSE_KPI_V_ID (int HSE_KPI_V_ID)
	{
		if (HSE_KPI_V_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_KPI_V_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_KPI_V_ID, Integer.valueOf(HSE_KPI_V_ID));
	}

	@Override
	public int getHSE_KPI_V_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_KPI_V_ID);
	}

	@Override
	public void setDateDoc (Timestamp DateDoc)
	{
		set_ValueNoCheck (COLUMNNAME_DateDoc, DateDoc);
	}

	@Override
	public Timestamp getDateDoc()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateDoc);
	}

	@Override
	public void setIncidentCount (BigDecimal IncidentCount)
	{
		set_ValueNoCheck (COLUMNNAME_IncidentCount, IncidentCount);
	}

	@Override
	public BigDecimal getIncidentCount()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_IncidentCount);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setRecordableCount (BigDecimal RecordableCount)
	{
		set_ValueNoCheck (COLUMNNAME_RecordableCount, RecordableCount);
	}

	@Override
	public BigDecimal getRecordableCount()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_RecordableCount);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setLostTimeCount (BigDecimal LostTimeCount)
	{
		set_ValueNoCheck (COLUMNNAME_LostTimeCount, LostTimeCount);
	}

	@Override
	public BigDecimal getLostTimeCount()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_LostTimeCount);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setNearMissCount (BigDecimal NearMissCount)
	{
		set_ValueNoCheck (COLUMNNAME_NearMissCount, NearMissCount);
	}

	@Override
	public BigDecimal getNearMissCount()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_NearMissCount);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setSeoCount (BigDecimal SeoCount)
	{
		set_ValueNoCheck (COLUMNNAME_SeoCount, SeoCount);
	}

	@Override
	public BigDecimal getSeoCount()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_SeoCount);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setSeoReporterCount (BigDecimal SeoReporterCount)
	{
		set_ValueNoCheck (COLUMNNAME_SeoReporterCount, SeoReporterCount);
	}

	@Override
	public BigDecimal getSeoReporterCount()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_SeoReporterCount);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setSeoClosedCount (BigDecimal SeoClosedCount)
	{
		set_ValueNoCheck (COLUMNNAME_SeoClosedCount, SeoClosedCount);
	}

	@Override
	public BigDecimal getSeoClosedCount()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_SeoClosedCount);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setCapaCount (BigDecimal CapaCount)
	{
		set_ValueNoCheck (COLUMNNAME_CapaCount, CapaCount);
	}

	@Override
	public BigDecimal getCapaCount()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_CapaCount);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setCapaClosedCount (BigDecimal CapaClosedCount)
	{
		set_ValueNoCheck (COLUMNNAME_CapaClosedCount, CapaClosedCount);
	}

	@Override
	public BigDecimal getCapaClosedCount()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_CapaClosedCount);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setManHours (BigDecimal ManHours)
	{
		set_ValueNoCheck (COLUMNNAME_ManHours, ManHours);
	}

	@Override
	public BigDecimal getManHours()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_ManHours);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setTRIR (BigDecimal TRIR)
	{
		set_ValueNoCheck (COLUMNNAME_TRIR, TRIR);
	}

	@Override
	public BigDecimal getTRIR()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_TRIR);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setLTIFR (BigDecimal LTIFR)
	{
		set_ValueNoCheck (COLUMNNAME_LTIFR, LTIFR);
	}

	@Override
	public BigDecimal getLTIFR()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_LTIFR);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setSeoClosureRate (BigDecimal SeoClosureRate)
	{
		set_ValueNoCheck (COLUMNNAME_SeoClosureRate, SeoClosureRate);
	}

	@Override
	public BigDecimal getSeoClosureRate()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_SeoClosureRate);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setCapaClosureRate (BigDecimal CapaClosureRate)
	{
		set_ValueNoCheck (COLUMNNAME_CapaClosureRate, CapaClosureRate);
	}

	@Override
	public BigDecimal getCapaClosureRate()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_CapaClosureRate);
		return bd == null ? Env.ZERO : bd;
	}
}
