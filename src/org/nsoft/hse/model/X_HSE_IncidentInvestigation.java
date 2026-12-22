/** Model PO untuk HSE_IncidentInvestigation (iDempiere 13) */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.I_Persistent;
import org.compiere.model.MTable;
import org.compiere.model.PO;
import org.compiere.model.POInfo;

@SuppressWarnings("all")
public class X_HSE_IncidentInvestigation extends PO implements I_HSE_IncidentInvestigation, I_Persistent
{
	private static final long serialVersionUID = 20261222L;

	public X_HSE_IncidentInvestigation (Properties ctx, int HSE_IncidentInvestigation_ID, String trxName)
	{
		super (ctx, HSE_IncidentInvestigation_ID, trxName);
	}

	public X_HSE_IncidentInvestigation (Properties ctx, String HSE_IncidentInvestigation_UU, String trxName)
	{
		super (ctx, HSE_IncidentInvestigation_UU, trxName);
	}

	public X_HSE_IncidentInvestigation (Properties ctx, ResultSet rs, String trxName)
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
		return "X_HSE_IncidentInvestigation[" + get_ID() + "]";
	}

	@Override
	public void setHSE_IncidentInvestigation_ID (int HSE_IncidentInvestigation_ID)
	{
		if (HSE_IncidentInvestigation_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentInvestigation_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentInvestigation_ID, Integer.valueOf(HSE_IncidentInvestigation_ID));
	}

	@Override
	public int getHSE_IncidentInvestigation_ID()
	{
		return get_ValueAsInt(COLUMNNAME_HSE_IncidentInvestigation_ID);
	}

	@Override
	public void setHSE_IncidentInvestigation_UU (String HSE_IncidentInvestigation_UU)
	{
		set_Value (COLUMNNAME_HSE_IncidentInvestigation_UU, HSE_IncidentInvestigation_UU);
	}

	@Override
	public String getHSE_IncidentInvestigation_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_IncidentInvestigation_UU);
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
	public void setChronology (String Chronology)
	{
		set_Value (COLUMNNAME_Chronology, Chronology);
	}

	@Override
	public String getChronology()
	{
		return (String)get_Value(COLUMNNAME_Chronology);
	}

	@Override
	public void setDirectCause (String DirectCause)
	{
		set_Value (COLUMNNAME_DirectCause, DirectCause);
	}

	@Override
	public String getDirectCause()
	{
		return (String)get_Value(COLUMNNAME_DirectCause);
	}

	@Override
	public void setContributingFactor (String ContributingFactor)
	{
		set_Value (COLUMNNAME_ContributingFactor, ContributingFactor);
	}

	@Override
	public String getContributingFactor()
	{
		return (String)get_Value(COLUMNNAME_ContributingFactor);
	}

	@Override
	public void setRootCause (String RootCause)
	{
		set_Value (COLUMNNAME_RootCause, RootCause);
	}

	@Override
	public String getRootCause()
	{
		return (String)get_Value(COLUMNNAME_RootCause);
	}

	@Override
	public void setMethod (String Method)
	{
		set_Value (COLUMNNAME_Method, Method);
	}

	@Override
	public String getMethod()
	{
		return (String)get_Value(COLUMNNAME_Method);
	}

	@Override
	public void setInvestigator_ID (int Investigator_ID)
	{
		if (Investigator_ID < 1)
			set_Value (COLUMNNAME_Investigator_ID, null);
		else
			set_Value (COLUMNNAME_Investigator_ID, Integer.valueOf(Investigator_ID));
	}

	@Override
	public int getInvestigator_ID()
	{
		return get_ValueAsInt(COLUMNNAME_Investigator_ID);
	}

	@Override
	public org.compiere.model.I_AD_User getInvestigator() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getInvestigator_ID(), get_TrxName());
	}
}
