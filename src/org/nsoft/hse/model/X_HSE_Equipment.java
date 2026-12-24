/** Model PO untuk HSE_Equipment (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_Equipment extends PO implements I_HSE_Equipment, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_Equipment (Properties ctx, int HSE_Equipment_ID, String trxName)
	{
		super (ctx, HSE_Equipment_ID, trxName);
	}

	public X_HSE_Equipment (Properties ctx, String HSE_Equipment_UU, String trxName)
	{
		super (ctx, HSE_Equipment_UU, trxName);
	}

	public X_HSE_Equipment (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_Equipment[" + get_ID() + "]";
	}

	@Override
	public void setHSE_Equipment_ID (int HSE_Equipment_ID)
	{
		if (HSE_Equipment_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Equipment_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Equipment_ID, Integer.valueOf(HSE_Equipment_ID));
	}

	@Override
	public int getHSE_Equipment_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_Equipment_ID);
	}

	@Override
	public void setHSE_Equipment_UU (String HSE_Equipment_UU)
	{
		set_Value (COLUMNNAME_HSE_Equipment_UU, HSE_Equipment_UU);
	}

	@Override
	public String getHSE_Equipment_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_Equipment_UU);
	}

	@Override
	public void setValue (String Value)
	{
		set_Value (COLUMNNAME_Value, Value);
	}

	@Override
	public String getValue()
	{
		return (String)get_Value(COLUMNNAME_Value);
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
	public void setIsCertificateRequired (boolean IsCertificateRequired)
	{
		set_Value (COLUMNNAME_IsCertificateRequired, Boolean.valueOf(IsCertificateRequired));
	}

	@Override
	public boolean isCertificateRequired()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsCertificateRequired);
	}

	@Override
	public void setCertificateName (String CertificateName)
	{
		set_Value (COLUMNNAME_CertificateName, CertificateName);
	}

	@Override
	public String getCertificateName()
	{
		return (String)get_Value(COLUMNNAME_CertificateName);
	}

	@Override
	public void setCertificateNo (String CertificateNo)
	{
		set_Value (COLUMNNAME_CertificateNo, CertificateNo);
	}

	@Override
	public String getCertificateNo()
	{
		return (String)get_Value(COLUMNNAME_CertificateNo);
	}

	@Override
	public void setCertificateExpiry (Timestamp CertificateExpiry)
	{
		set_Value (COLUMNNAME_CertificateExpiry, CertificateExpiry);
	}

	@Override
	public Timestamp getCertificateExpiry()
	{
		return (Timestamp)get_Value(COLUMNNAME_CertificateExpiry);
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

	@Override
	public void setIsOutOfService (boolean IsOutOfService)
	{
		set_Value (COLUMNNAME_IsOutOfService, Boolean.valueOf(IsOutOfService));
	}

	@Override
	public boolean isOutOfService()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsOutOfService);
	}
}
