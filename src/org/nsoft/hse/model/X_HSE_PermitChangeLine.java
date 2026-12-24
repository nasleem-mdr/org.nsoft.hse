/** Model PO untuk HSE_PermitChangeLine (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_PermitChangeLine extends PO implements I_HSE_PermitChangeLine, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_PermitChangeLine (Properties ctx, int HSE_PermitChangeLine_ID, String trxName)
	{
		super (ctx, HSE_PermitChangeLine_ID, trxName);
	}

	public X_HSE_PermitChangeLine (Properties ctx, String HSE_PermitChangeLine_UU, String trxName)
	{
		super (ctx, HSE_PermitChangeLine_UU, trxName);
	}

	public X_HSE_PermitChangeLine (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_PermitChangeLine[" + get_ID() + "]";
	}

	@Override
	public void setHSE_PermitChangeLine_ID (int HSE_PermitChangeLine_ID)
	{
		if (HSE_PermitChangeLine_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PermitChangeLine_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PermitChangeLine_ID, Integer.valueOf(HSE_PermitChangeLine_ID));
	}

	@Override
	public int getHSE_PermitChangeLine_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_PermitChangeLine_ID);
	}

	@Override
	public void setHSE_PermitChangeLine_UU (String HSE_PermitChangeLine_UU)
	{
		set_Value (COLUMNNAME_HSE_PermitChangeLine_UU, HSE_PermitChangeLine_UU);
	}

	@Override
	public String getHSE_PermitChangeLine_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_PermitChangeLine_UU);
	}

	@Override
	public void setHSE_PermitChange_ID (int HSE_PermitChange_ID)
	{
		if (HSE_PermitChange_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PermitChange_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PermitChange_ID, Integer.valueOf(HSE_PermitChange_ID));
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
	public void setSeqNo (int SeqNo)
	{
		set_Value (COLUMNNAME_SeqNo, Integer.valueOf(SeqNo));
	}

	@Override
	public int getSeqNo()
	{
		return get_ValueAsInt(COLUMNNAME_SeqNo);
	}

	// Reference list HSE_ChangeType
	/** Equipment = EQ */
	public static final String CHANGETYPE_Equipment = "EQ";
	/** Personil = PS */
	public static final String CHANGETYPE_Personil = "PS";

	@Override
	public void setChangeType (String ChangeType)
	{
		set_Value (COLUMNNAME_ChangeType, ChangeType);
	}

	@Override
	public String getChangeType()
	{
		return (String)get_Value(COLUMNNAME_ChangeType);
	}

	// Reference list HSE_ChangeAction
	/** Ganti = RP */
	public static final String CHANGEACTION_Ganti = "RP";
	/** Tambah = AD */
	public static final String CHANGEACTION_Tambah = "AD";
	/** Keluarkan = RM */
	public static final String CHANGEACTION_Keluarkan = "RM";

	@Override
	public void setChangeAction (String ChangeAction)
	{
		set_Value (COLUMNNAME_ChangeAction, ChangeAction);
	}

	@Override
	public String getChangeAction()
	{
		return (String)get_Value(COLUMNNAME_ChangeAction);
	}

	@Override
	public void setHSE_PermitEquipment_ID (int HSE_PermitEquipment_ID)
	{
		if (HSE_PermitEquipment_ID < 1)
			set_Value (COLUMNNAME_HSE_PermitEquipment_ID, null);
		else
			set_Value (COLUMNNAME_HSE_PermitEquipment_ID, Integer.valueOf(HSE_PermitEquipment_ID));
	}

	@Override
	public int getHSE_PermitEquipment_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_PermitEquipment_ID);
	}

	@Override
	public PO getHSE_PermitEquipment() throws RuntimeException
	{
		if (getHSE_PermitEquipment_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_PermitEquipment")
			.getPO(getHSE_PermitEquipment_ID(), get_TrxName());
	}

	@Override
	public void setHSE_PermitPersonnel_ID (int HSE_PermitPersonnel_ID)
	{
		if (HSE_PermitPersonnel_ID < 1)
			set_Value (COLUMNNAME_HSE_PermitPersonnel_ID, null);
		else
			set_Value (COLUMNNAME_HSE_PermitPersonnel_ID, Integer.valueOf(HSE_PermitPersonnel_ID));
	}

	@Override
	public int getHSE_PermitPersonnel_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_PermitPersonnel_ID);
	}

	@Override
	public PO getHSE_PermitPersonnel() throws RuntimeException
	{
		if (getHSE_PermitPersonnel_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_PermitPersonnel")
			.getPO(getHSE_PermitPersonnel_ID(), get_TrxName());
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

	@Override
	public void setHSE_PersonnelTemplate_ID (int HSE_PersonnelTemplate_ID)
	{
		if (HSE_PersonnelTemplate_ID < 1)
			set_Value (COLUMNNAME_HSE_PersonnelTemplate_ID, null);
		else
			set_Value (COLUMNNAME_HSE_PersonnelTemplate_ID, Integer.valueOf(HSE_PersonnelTemplate_ID));
	}

	@Override
	public int getHSE_PersonnelTemplate_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_PersonnelTemplate_ID);
	}

	@Override
	public PO getHSE_PersonnelTemplate() throws RuntimeException
	{
		if (getHSE_PersonnelTemplate_ID() <= 0)
			return null;
		return MTable.get(getCtx(), "HSE_PersonnelTemplate")
			.getPO(getHSE_PersonnelTemplate_ID(), get_TrxName());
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
