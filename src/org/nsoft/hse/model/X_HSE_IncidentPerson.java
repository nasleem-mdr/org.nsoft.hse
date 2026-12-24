/** Model PO untuk HSE_IncidentPerson (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.Timestamp;
import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_IncidentPerson extends PO implements I_HSE_IncidentPerson, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_IncidentPerson (Properties ctx, int HSE_IncidentPerson_ID, String trxName)
	{
		super (ctx, HSE_IncidentPerson_ID, trxName);
	}

	public X_HSE_IncidentPerson (Properties ctx, String HSE_IncidentPerson_UU, String trxName)
	{
		super (ctx, HSE_IncidentPerson_UU, trxName);
	}

	public X_HSE_IncidentPerson (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_IncidentPerson[" + get_ID() + "]";
	}

	@Override
	public void setHSE_IncidentPerson_ID (int HSE_IncidentPerson_ID)
	{
		if (HSE_IncidentPerson_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentPerson_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentPerson_ID, Integer.valueOf(HSE_IncidentPerson_ID));
	}

	@Override
	public int getHSE_IncidentPerson_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_IncidentPerson_ID);
	}

	@Override
	public void setHSE_IncidentPerson_UU (String HSE_IncidentPerson_UU)
	{
		set_Value (COLUMNNAME_HSE_IncidentPerson_UU, HSE_IncidentPerson_UU);
	}

	@Override
	public String getHSE_IncidentPerson_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_IncidentPerson_UU);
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

	// Reference list HSE_PersonRole
	/** Korban = VI */
	public static final String PERSONROLE_Korban = "VI";
	/** Saksi = WT */
	public static final String PERSONROLE_Saksi = "WT";
	/** Terlibat = IV */
	public static final String PERSONROLE_Terlibat = "IV";

	@Override
	public void setPersonRole (String PersonRole)
	{
		set_Value (COLUMNNAME_PersonRole, PersonRole);
	}

	@Override
	public String getPersonRole()
	{
		return (String)get_Value(COLUMNNAME_PersonRole);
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
	public void setIsFromPermit (boolean IsFromPermit)
	{
		set_Value (COLUMNNAME_IsFromPermit, Boolean.valueOf(IsFromPermit));
	}

	@Override
	public boolean isFromPermit()
	{
		return get_ValueAsBoolean(COLUMNNAME_IsFromPermit);
	}

	/** Personel PTW = PT */
	public static final String PERSONROLE_PersonelPtw = "PT";
}
