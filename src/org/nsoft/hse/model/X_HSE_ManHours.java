/** Model PO untuk HSE_ManHours (iDempiere 13) */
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
public class X_HSE_ManHours extends PO implements I_HSE_ManHours, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_ManHours (Properties ctx, int HSE_ManHours_ID, String trxName)
	{
		super (ctx, HSE_ManHours_ID, trxName);
	}

	public X_HSE_ManHours (Properties ctx, String HSE_ManHours_UU, String trxName)
	{
		super (ctx, HSE_ManHours_UU, trxName);
	}

	public X_HSE_ManHours (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_ManHours[" + get_ID() + "]";
	}

	@Override
	public void setHSE_ManHours_ID (int HSE_ManHours_ID)
	{
		if (HSE_ManHours_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_ManHours_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_ManHours_ID, Integer.valueOf(HSE_ManHours_ID));
	}

	@Override
	public int getHSE_ManHours_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_ManHours_ID);
	}

	@Override
	public void setHSE_ManHours_UU (String HSE_ManHours_UU)
	{
		set_Value (COLUMNNAME_HSE_ManHours_UU, HSE_ManHours_UU);
	}

	@Override
	public String getHSE_ManHours_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_ManHours_UU);
	}

	@Override
	public void setDateDoc (Timestamp DateDoc)
	{
		set_Value (COLUMNNAME_DateDoc, DateDoc);
	}

	@Override
	public Timestamp getDateDoc()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateDoc);
	}

	@Override
	public void setManHours (BigDecimal ManHours)
	{
		set_Value (COLUMNNAME_ManHours, ManHours);
	}

	@Override
	public BigDecimal getManHours()
	{
		BigDecimal bd = (BigDecimal)get_Value(COLUMNNAME_ManHours);
		return bd == null ? Env.ZERO : bd;
	}

	@Override
	public void setDescription (String Description)
	{
		set_Value (COLUMNNAME_Description, Description);
	}

	@Override
	public String getDescription()
	{
		return (String)get_Value(COLUMNNAME_Description);
	}
}
