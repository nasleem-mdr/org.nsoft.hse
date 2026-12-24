/** Model PO untuk HSE_IncidentEquipment (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_IncidentEquipment extends PO implements I_HSE_IncidentEquipment, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_IncidentEquipment (Properties ctx, int HSE_IncidentEquipment_ID, String trxName)
	{
		super (ctx, HSE_IncidentEquipment_ID, trxName);
	}

	public X_HSE_IncidentEquipment (Properties ctx, String HSE_IncidentEquipment_UU, String trxName)
	{
		super (ctx, HSE_IncidentEquipment_UU, trxName);
	}

	public X_HSE_IncidentEquipment (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_IncidentEquipment[" + get_ID() + "]";
	}

	@Override
	public void setHSE_IncidentEquipment_ID (int HSE_IncidentEquipment_ID)
	{
		if (HSE_IncidentEquipment_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentEquipment_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentEquipment_ID, Integer.valueOf(HSE_IncidentEquipment_ID));
	}

	@Override
	public int getHSE_IncidentEquipment_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_IncidentEquipment_ID);
	}

	@Override
	public void setHSE_IncidentEquipment_UU (String HSE_IncidentEquipment_UU)
	{
		set_Value (COLUMNNAME_HSE_IncidentEquipment_UU, HSE_IncidentEquipment_UU);
	}

	@Override
	public String getHSE_IncidentEquipment_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_IncidentEquipment_UU);
	}

	@Override
	public void setHSE_Incident_ID (int HSE_Incident_ID)
	{
		if (HSE_Incident_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, Integer.valueOf(HSE_Incident_ID));
	}

	@Override
	public int getHSE_Incident_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_Incident_ID);
	}

	@Override
	public PO getHSE_Incident() throws RuntimeException
	{
		if (getHSE_Incident_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_Incident")
			.getPO(getHSE_Incident_ID(), get_TrxName());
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
	public void setIsInvolved (boolean IsInvolved)
	{
		set_Value (COLUMNNAME_IsInvolved, Boolean.valueOf(IsInvolved));
	}

	@Override
	public boolean isInvolved()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsInvolved);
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
