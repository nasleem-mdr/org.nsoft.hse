/** Model PO untuk HSE_PermitMonitor (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_PermitMonitor extends PO implements I_HSE_PermitMonitor, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_PermitMonitor (Properties ctx, int HSE_PermitMonitor_ID, String trxName)
	{
		super (ctx, HSE_PermitMonitor_ID, trxName);
	}

	public X_HSE_PermitMonitor (Properties ctx, String HSE_PermitMonitor_UU, String trxName)
	{
		super (ctx, HSE_PermitMonitor_UU, trxName);
	}

	public X_HSE_PermitMonitor (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_PermitMonitor[" + get_ID() + "]";
	}

	@Override
	public void setHSE_PermitMonitor_ID (int HSE_PermitMonitor_ID)
	{
		if (HSE_PermitMonitor_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PermitMonitor_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PermitMonitor_ID, Integer.valueOf(HSE_PermitMonitor_ID));
	}

	@Override
	public int getHSE_PermitMonitor_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_PermitMonitor_ID);
	}

	@Override
	public void setHSE_PermitMonitor_UU (String HSE_PermitMonitor_UU)
	{
		set_Value (COLUMNNAME_HSE_PermitMonitor_UU, HSE_PermitMonitor_UU);
	}

	@Override
	public String getHSE_PermitMonitor_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_PermitMonitor_UU);
	}

	@Override
	public void setHSE_Permit_ID (int HSE_Permit_ID)
	{
		if (HSE_Permit_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Permit_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Permit_ID, Integer.valueOf(HSE_Permit_ID));
	}

	@Override
	public int getHSE_Permit_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_Permit_ID);
	}

	@Override
	public PO getHSE_Permit() throws RuntimeException
	{
		if (getHSE_Permit_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_Permit")
			.getPO(getHSE_Permit_ID(), get_TrxName());
	}

	@Override
	public void setDateTrx (Timestamp DateTrx)
	{
		set_Value (COLUMNNAME_DateTrx, DateTrx);
	}

	@Override
	public Timestamp getDateTrx()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateTrx);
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
