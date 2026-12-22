/** Model PO untuk HSE_Overdue_V (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_Overdue_V extends PO implements I_HSE_Overdue_V, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_Overdue_V (Properties ctx, int HSE_Overdue_V_ID, String trxName)
	{
		super (ctx, HSE_Overdue_V_ID, trxName);
	}

	public X_HSE_Overdue_V (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_Overdue_V[" + get_ID() + "]";
	}

	@Override
	public void setHSE_Overdue_V_ID (int HSE_Overdue_V_ID)
	{
		if (HSE_Overdue_V_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Overdue_V_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Overdue_V_ID, Integer.valueOf(HSE_Overdue_V_ID));
	}

	@Override
	public int getHSE_Overdue_V_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_Overdue_V_ID);
	}

	@Override
	public void setDocumentNo (String DocumentNo)
	{
		set_ValueNoCheck (COLUMNNAME_DocumentNo, DocumentNo);
	}

	@Override
	public String getDocumentNo()
	{
		return (String)get_Value(COLUMNNAME_DocumentNo);
	}

	@Override
	public void setFinding (String Finding)
	{
		set_ValueNoCheck (COLUMNNAME_Finding, Finding);
	}

	@Override
	public String getFinding()
	{
		return (String)get_Value(COLUMNNAME_Finding);
	}

	@Override
	public void setPIC_ID (int PIC_ID)
	{
		if (PIC_ID < 1)
			set_ValueNoCheck (COLUMNNAME_PIC_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_PIC_ID, Integer.valueOf(PIC_ID));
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
		set_ValueNoCheck (COLUMNNAME_DueDate, DueDate);
	}

	@Override
	public Timestamp getDueDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_DueDate);
	}

	@Override
	public void setDaysOverdue (int DaysOverdue)
	{
		set_ValueNoCheck (COLUMNNAME_DaysOverdue, Integer.valueOf(DaysOverdue));
	}

	@Override
	public int getDaysOverdue()
	{
		return get_ValueAsInt(COLUMNNAME_DaysOverdue);
	}

	// Reference list HSE_CapaStatus
	/** Open = OP */
	public static final String HSESTATUS_Open = "OP";
	/** Assigned = AS */
	public static final String HSESTATUS_Assigned = "AS";
	/** In Progress = IP */
	public static final String HSESTATUS_InProgress = "IP";
	/** Pending Verification = PV */
	public static final String HSESTATUS_PendingVerification = "PV";
	/** Closed = CL */
	public static final String HSESTATUS_Closed = "CL";
	/** Reopened = RO */
	public static final String HSESTATUS_Reopened = "RO";

	@Override
	public void setHSEStatus (String HSEStatus)
	{
		set_ValueNoCheck (COLUMNNAME_HSEStatus, HSEStatus);
	}

	@Override
	public String getHSEStatus()
	{
		return (String)get_Value(COLUMNNAME_HSEStatus);
	}
}
