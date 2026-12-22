/** Model PO untuk HSE_PermitLine (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_PermitLine extends PO implements I_HSE_PermitLine, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_PermitLine (Properties ctx, int HSE_PermitLine_ID, String trxName)
	{
		super (ctx, HSE_PermitLine_ID, trxName);
	}

	public X_HSE_PermitLine (Properties ctx, String HSE_PermitLine_UU, String trxName)
	{
		super (ctx, HSE_PermitLine_UU, trxName);
	}

	public X_HSE_PermitLine (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_PermitLine[" + get_ID() + "]";
	}

	@Override
	public void setHSE_PermitLine_ID (int HSE_PermitLine_ID)
	{
		if (HSE_PermitLine_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PermitLine_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PermitLine_ID, Integer.valueOf(HSE_PermitLine_ID));
	}

	@Override
	public int getHSE_PermitLine_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_PermitLine_ID);
	}

	@Override
	public void setHSE_PermitLine_UU (String HSE_PermitLine_UU)
	{
		set_Value (COLUMNNAME_HSE_PermitLine_UU, HSE_PermitLine_UU);
	}

	@Override
	public String getHSE_PermitLine_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_PermitLine_UU);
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
	public void setName (String Name)
	{
		set_Value (COLUMNNAME_Name, Name);
	}

	@Override
	public String getName()
	{
		return (String)get_Value(COLUMNNAME_Name);
	}

	@Override
	public void setIsMandatory (boolean IsMandatory)
	{
		set_Value (COLUMNNAME_IsMandatory, Boolean.valueOf(IsMandatory));
	}

	@Override
	public boolean isMandatory()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsMandatory);
	}

	@Override
	public void setIsChecked (boolean IsChecked)
	{
		set_Value (COLUMNNAME_IsChecked, Boolean.valueOf(IsChecked));
	}

	@Override
	public boolean isChecked()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsChecked);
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
