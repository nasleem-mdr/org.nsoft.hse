/** Model PO untuk HSE_CertExpiry_V (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_CertExpiry_V extends PO implements I_HSE_CertExpiry_V, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_CertExpiry_V (Properties ctx, int HSE_CertExpiry_V_ID, String trxName)
	{
		super (ctx, HSE_CertExpiry_V_ID, trxName);
	}

	public X_HSE_CertExpiry_V (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_CertExpiry_V[" + get_ID() + "]";
	}

	@Override
	public void setHSE_CertExpiry_V_ID (int HSE_CertExpiry_V_ID)
	{
		if (HSE_CertExpiry_V_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_CertExpiry_V_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_CertExpiry_V_ID, Integer.valueOf(HSE_CertExpiry_V_ID));
	}

	@Override
	public int getHSE_CertExpiry_V_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_CertExpiry_V_ID);
	}

	// Reference list HSE_CertSource
	/** Personil = PS */
	public static final String CERTSOURCE_Personil = "PS";
	/** Master Equipment = EQ */
	public static final String CERTSOURCE_MasterEquipment = "EQ";
	/** Equipment Permit (Manual) = PE */
	public static final String CERTSOURCE_EquipmentPermitManual = "PE";

	@Override
	public void setCertSource (String CertSource)
	{
		set_Value (COLUMNNAME_CertSource, CertSource);
	}

	@Override
	public String getCertSource()
	{
		return (String)get_Value(COLUMNNAME_CertSource);
	}

	@Override
	public void setRecord_ID (int Record_ID)
	{
		if (Record_ID < 1)
			set_Value (COLUMNNAME_Record_ID, null);
		else
			set_Value (COLUMNNAME_Record_ID, Integer.valueOf(Record_ID));
	}

	@Override
	public int getRecord_ID()
	{
		return get_ValueAsInt(COLUMNNAME_Record_ID);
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
	public void setDaysRemaining (int DaysRemaining)
	{
		set_Value (COLUMNNAME_DaysRemaining, Integer.valueOf(DaysRemaining));
	}

	@Override
	public int getDaysRemaining()
	{
		return get_ValueAsInt(COLUMNNAME_DaysRemaining);
	}

	// Reference list HSE_CertStatus
	/** Belum Ada Sertifikat = NC */
	public static final String CERTSTATUS_BelumAdaSertifikat = "NC";
	/** Belum Ada Tgl Expired = ND */
	public static final String CERTSTATUS_BelumAdaTglExpired = "ND";
	/** Expired = EX */
	public static final String CERTSTATUS_Expired = "EX";
	/** Expired <= 30 Hari = C30 */
	public static final String CERTSTATUS_Expired30Hari = "C30";
	/** Expired <= 90 Hari = C90 */
	public static final String CERTSTATUS_Expired90Hari = "C90";
	/** Berlaku = OK */
	public static final String CERTSTATUS_Berlaku = "OK";

	@Override
	public void setCertStatus (String CertStatus)
	{
		set_Value (COLUMNNAME_CertStatus, CertStatus);
	}

	@Override
	public String getCertStatus()
	{
		return (String)get_Value(COLUMNNAME_CertStatus);
	}

	// Reference list HSE_PermitType
	/** Hot Work = HW */
	public static final String PERMITTYPE_HotWork = "HW";
	/** Cold Work = CW */
	public static final String PERMITTYPE_ColdWork = "CW";
	/** Work at Height = WH */
	public static final String PERMITTYPE_WorkatHeight = "WH";
	/** Confined Space = CS */
	public static final String PERMITTYPE_ConfinedSpace = "CS";
	/** Electrical / LOTO = EL */
	public static final String PERMITTYPE_ElectricalLOTO = "EL";
	/** Excavation = EX */
	public static final String PERMITTYPE_Excavation = "EX";
	/** Lifting Operation = LF */
	public static final String PERMITTYPE_LiftingOperation = "LF";
	/** General Work = GW */
	public static final String PERMITTYPE_GeneralWork = "GW";

	@Override
	public void setPermitType (String PermitType)
	{
		set_Value (COLUMNNAME_PermitType, PermitType);
	}

	@Override
	public String getPermitType()
	{
		return (String)get_Value(COLUMNNAME_PermitType);
	}

	@Override
	public void setDocumentNo (String DocumentNo)
	{
		set_Value (COLUMNNAME_DocumentNo, DocumentNo);
	}

	@Override
	public String getDocumentNo()
	{
		return (String)get_Value(COLUMNNAME_DocumentNo);
	}
}
