/** Model PO untuk HSE_CAPAAction (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_CAPAAction extends PO implements I_HSE_CAPAAction, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_CAPAAction (Properties ctx, int HSE_CAPAAction_ID, String trxName)
	{
		super (ctx, HSE_CAPAAction_ID, trxName);
	}

	public X_HSE_CAPAAction (Properties ctx, String HSE_CAPAAction_UU, String trxName)
	{
		super (ctx, HSE_CAPAAction_UU, trxName);
	}

	public X_HSE_CAPAAction (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_CAPAAction[" + get_ID() + "]";
	}

	@Override
	public void setHSE_CAPAAction_ID (int HSE_CAPAAction_ID)
	{
		if (HSE_CAPAAction_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_CAPAAction_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_CAPAAction_ID, Integer.valueOf(HSE_CAPAAction_ID));
	}

	@Override
	public int getHSE_CAPAAction_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_CAPAAction_ID);
	}

	@Override
	public void setHSE_CAPAAction_UU (String HSE_CAPAAction_UU)
	{
		set_Value (COLUMNNAME_HSE_CAPAAction_UU, HSE_CAPAAction_UU);
	}

	@Override
	public String getHSE_CAPAAction_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_CAPAAction_UU);
	}

	@Override
	public void setHSE_CAPA_ID (int HSE_CAPA_ID)
	{
		if (HSE_CAPA_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_CAPA_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_CAPA_ID, Integer.valueOf(HSE_CAPA_ID));
	}

	@Override
	public int getHSE_CAPA_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_CAPA_ID);
	}

	@Override
	public PO getHSE_CAPA() throws RuntimeException
	{
		if (getHSE_CAPA_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_CAPA")
			.getPO(getHSE_CAPA_ID(), get_TrxName());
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
	public void setIsDone (boolean IsDone)
	{
		set_Value (COLUMNNAME_IsDone, Boolean.valueOf(IsDone));
	}

	@Override
	public boolean isDone()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsDone);
	}
}
