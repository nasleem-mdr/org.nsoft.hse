/** Model PO untuk HSE_PermitEquipment (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_PermitEquipment extends PO implements I_HSE_PermitEquipment, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_PermitEquipment (Properties ctx, int HSE_PermitEquipment_ID, String trxName)
	{
		super (ctx, HSE_PermitEquipment_ID, trxName);
	}

	public X_HSE_PermitEquipment (Properties ctx, String HSE_PermitEquipment_UU, String trxName)
	{
		super (ctx, HSE_PermitEquipment_UU, trxName);
	}

	public X_HSE_PermitEquipment (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_PermitEquipment[" + get_ID() + "]";
	}

	@Override
	public void setHSE_PermitEquipment_ID (int HSE_PermitEquipment_ID)
	{
		if (HSE_PermitEquipment_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PermitEquipment_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PermitEquipment_ID, Integer.valueOf(HSE_PermitEquipment_ID));
	}

	@Override
	public int getHSE_PermitEquipment_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_PermitEquipment_ID);
	}

	@Override
	public void setHSE_PermitEquipment_UU (String HSE_PermitEquipment_UU)
	{
		set_Value (COLUMNNAME_HSE_PermitEquipment_UU, HSE_PermitEquipment_UU);
	}

	@Override
	public String getHSE_PermitEquipment_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_PermitEquipment_UU);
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
	public void setIsCertified (boolean IsCertified)
	{
		set_Value (COLUMNNAME_IsCertified, Boolean.valueOf(IsCertified));
	}

	@Override
	public boolean isCertified()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsCertified);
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
	public void setHSE_PermitChange_ID (int HSE_PermitChange_ID)
	{
		if (HSE_PermitChange_ID < 1)
			set_Value (COLUMNNAME_HSE_PermitChange_ID, null);
		else
			set_Value (COLUMNNAME_HSE_PermitChange_ID, Integer.valueOf(HSE_PermitChange_ID));
	}

	@Override
	public int getHSE_PermitChange_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_PermitChange_ID);
	}

	@Override
	public PO getHSE_PermitChange() throws RuntimeException
	{
		if (getHSE_PermitChange_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_PermitChange")
			.getPO(getHSE_PermitChange_ID(), get_TrxName());
	}

	@Override
	public void setHSE_Equipment_ID (int HSE_Equipment_ID)
	{
		if (HSE_Equipment_ID < 1)
			set_Value (COLUMNNAME_HSE_Equipment_ID, null);
		else
			set_Value (COLUMNNAME_HSE_Equipment_ID, Integer.valueOf(HSE_Equipment_ID));
	}

	@Override
	public int getHSE_Equipment_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_Equipment_ID);
	}

	@Override
	public PO getHSE_Equipment() throws RuntimeException
	{
		if (getHSE_Equipment_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_Equipment")
			.getPO(getHSE_Equipment_ID(), get_TrxName());
	}
}
