/** Model PO untuk HSE_PermitPersonnel (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_PermitPersonnel extends PO implements I_HSE_PermitPersonnel, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_PermitPersonnel (Properties ctx, int HSE_PermitPersonnel_ID, String trxName)
	{
		super (ctx, HSE_PermitPersonnel_ID, trxName);
	}

	public X_HSE_PermitPersonnel (Properties ctx, String HSE_PermitPersonnel_UU, String trxName)
	{
		super (ctx, HSE_PermitPersonnel_UU, trxName);
	}

	public X_HSE_PermitPersonnel (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_PermitPersonnel[" + get_ID() + "]";
	}

	@Override
	public void setHSE_PermitPersonnel_ID (int HSE_PermitPersonnel_ID)
	{
		if (HSE_PermitPersonnel_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PermitPersonnel_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PermitPersonnel_ID, Integer.valueOf(HSE_PermitPersonnel_ID));
	}

	@Override
	public int getHSE_PermitPersonnel_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_PermitPersonnel_ID);
	}

	@Override
	public void setHSE_PermitPersonnel_UU (String HSE_PermitPersonnel_UU)
	{
		set_Value (COLUMNNAME_HSE_PermitPersonnel_UU, HSE_PermitPersonnel_UU);
	}

	@Override
	public String getHSE_PermitPersonnel_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_PermitPersonnel_UU);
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
	public void setAD_User_ID (int AD_User_ID)
	{
		if (AD_User_ID < 1)
			set_Value (COLUMNNAME_AD_User_ID, null);
		else
			set_Value (COLUMNNAME_AD_User_ID, Integer.valueOf(AD_User_ID));
	}

	@Override
	public int getAD_User_ID()
	{
		return get_ValueAsInt(COLUMNNAME_AD_User_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getAD_User() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getAD_User_ID(), get_TrxName());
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
	public void setPersonnelRole (String PersonnelRole)
	{
		set_Value (COLUMNNAME_PersonnelRole, PersonnelRole);
	}

	@Override
	public String getPersonnelRole()
	{
		return (String)get_Value(COLUMNNAME_PersonnelRole);
	}

	@Override
	public void setCompanyName (String CompanyName)
	{
		set_Value (COLUMNNAME_CompanyName, CompanyName);
	}

	@Override
	public String getCompanyName()
	{
		return (String)get_Value(COLUMNNAME_CompanyName);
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
