/******************************************************************************
 * Product: iDempiere ERP & CRM Smart Business Solution                       *
 * Copyright (C) 1999-2012 ComPiere, Inc. All Rights Reserved.                *
 * This program is free software, you can redistribute it and/or modify it    *
 * under the terms version 2 of the GNU General Public License as published   *
 * by the Free Software Foundation. This program is distributed in the hope   *
 * that it will be useful, but WITHOUT ANY WARRANTY, without even the implied *
 * warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.           *
 * See the GNU General Public License for more details.                       *
 * You should have received a copy of the GNU General Public License along    *
 * with this program, if not, write to the Free Software Foundation, Inc.,    *
 * 59 Temple Place, Suite 330, Boston, MA 02111-1307 USA.                     *
 * For the text or an alternative of this public license, you may reach us    *
 * ComPiere, Inc., 2620 Augustine Dr. #245, Santa Clara, CA 95054, USA        *
 * or via info@compiere.org or http://www.compiere.org/license.html           *
 *****************************************************************************/
/** Generated Model - DO NOT CHANGE */
package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.Properties;
import org.compiere.model.*;

/** Generated Model for HSE_IncidentInvestigation
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_IncidentInvestigation")
public class X_HSE_IncidentInvestigation extends PO implements I_HSE_IncidentInvestigation, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_IncidentInvestigation (Properties ctx, int HSE_IncidentInvestigation_ID, String trxName)
    {
      super (ctx, HSE_IncidentInvestigation_ID, trxName);
      /** if (HSE_IncidentInvestigation_ID == 0)
        {
			setChronology (null);
			setHSE_IncidentInvestigation_ID (0);
			setHSE_Incident_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_IncidentInvestigation (Properties ctx, int HSE_IncidentInvestigation_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_IncidentInvestigation_ID, trxName, virtualColumns);
      /** if (HSE_IncidentInvestigation_ID == 0)
        {
			setChronology (null);
			setHSE_IncidentInvestigation_ID (0);
			setHSE_Incident_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_IncidentInvestigation (Properties ctx, String HSE_IncidentInvestigation_UU, String trxName)
    {
      super (ctx, HSE_IncidentInvestigation_UU, trxName);
      /** if (HSE_IncidentInvestigation_UU == null)
        {
			setChronology (null);
			setHSE_IncidentInvestigation_ID (0);
			setHSE_Incident_ID (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_IncidentInvestigation (Properties ctx, String HSE_IncidentInvestigation_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_IncidentInvestigation_UU, trxName, virtualColumns);
      /** if (HSE_IncidentInvestigation_UU == null)
        {
			setChronology (null);
			setHSE_IncidentInvestigation_ID (0);
			setHSE_Incident_ID (0);
        } */
    }

    /** Load Constructor */
    public X_HSE_IncidentInvestigation (Properties ctx, ResultSet rs, String trxName)
    {
      super (ctx, rs, trxName);
    }

    /** AccessLevel
      * @return 3 - Client - Org
      */
    protected int get_AccessLevel()
    {
      return accessLevel.intValue();
    }

    /** Load Meta Data */
    protected POInfo initPO (Properties ctx)
    {
      POInfo poi = POInfo.getPOInfo (ctx, Table_ID, get_TrxName());
      return poi;
    }

    public String toString()
    {
      StringBuilder sb = new StringBuilder ("X_HSE_IncidentInvestigation[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Chronology.
		@param Chronology Chronology
	*/
	public void setChronology (String Chronology)
	{
		set_Value (COLUMNNAME_Chronology, Chronology);
	}

	/** Get Chronology.
		@return Chronology	  */
	public String getChronology()
	{
		return (String)get_Value(COLUMNNAME_Chronology);
	}

	/** Set Contributing Factor.
		@param ContributingFactor Contributing Factor
	*/
	public void setContributingFactor (String ContributingFactor)
	{
		set_Value (COLUMNNAME_ContributingFactor, ContributingFactor);
	}

	/** Get Contributing Factor.
		@return Contributing Factor	  */
	public String getContributingFactor()
	{
		return (String)get_Value(COLUMNNAME_ContributingFactor);
	}

	/** Set Direct Cause.
		@param DirectCause Direct Cause
	*/
	public void setDirectCause (String DirectCause)
	{
		set_Value (COLUMNNAME_DirectCause, DirectCause);
	}

	/** Get Direct Cause.
		@return Direct Cause	  */
	public String getDirectCause()
	{
		return (String)get_Value(COLUMNNAME_DirectCause);
	}

	/** Set Incident Investigation.
		@param HSE_IncidentInvestigation_ID Incident Investigation
	*/
	public void setHSE_IncidentInvestigation_ID (int HSE_IncidentInvestigation_ID)
	{
		if (HSE_IncidentInvestigation_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentInvestigation_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentInvestigation_ID, Integer.valueOf(HSE_IncidentInvestigation_ID));
	}

	/** Get Incident Investigation.
		@return Incident Investigation	  */
	public int getHSE_IncidentInvestigation_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_IncidentInvestigation_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_IncidentInvestigation_UU.
		@param HSE_IncidentInvestigation_UU HSE_IncidentInvestigation_UU
	*/
	public void setHSE_IncidentInvestigation_UU (String HSE_IncidentInvestigation_UU)
	{
		set_Value (COLUMNNAME_HSE_IncidentInvestigation_UU, HSE_IncidentInvestigation_UU);
	}

	/** Get HSE_IncidentInvestigation_UU.
		@return HSE_IncidentInvestigation_UU	  */
	public String getHSE_IncidentInvestigation_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_IncidentInvestigation_UU);
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_Incident getHSE_Incident() throws RuntimeException
	{
		return (I_HSE_Incident)MTable.get(getCtx(), I_HSE_Incident.Table_ID)
			.getPO(getHSE_Incident_ID(), get_TrxName());
	}

	/** Set Incident.
		@param HSE_Incident_ID Incident
	*/
	public void setHSE_Incident_ID (int HSE_Incident_ID)
	{
		if (HSE_Incident_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Incident_ID, Integer.valueOf(HSE_Incident_ID));
	}

	/** Get Incident.
		@return Incident	  */
	public int getHSE_Incident_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_Incident_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getInvestigator() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getInvestigator_ID(), get_TrxName());
	}

	/** Set Investigator.
		@param Investigator_ID Investigator
	*/
	public void setInvestigator_ID (int Investigator_ID)
	{
		if (Investigator_ID < 1)
			set_Value (COLUMNNAME_Investigator_ID, null);
		else
			set_Value (COLUMNNAME_Investigator_ID, Integer.valueOf(Investigator_ID));
	}

	/** Get Investigator.
		@return Investigator	  */
	public int getInvestigator_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_Investigator_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Method.
		@param Method Method
	*/
	public void setMethod (String Method)
	{
		set_Value (COLUMNNAME_Method, Method);
	}

	/** Get Method.
		@return Method	  */
	public String getMethod()
	{
		return (String)get_Value(COLUMNNAME_Method);
	}

	/** Set Root Cause.
		@param RootCause Root Cause
	*/
	public void setRootCause (String RootCause)
	{
		set_Value (COLUMNNAME_RootCause, RootCause);
	}

	/** Get Root Cause.
		@return Root Cause	  */
	public String getRootCause()
	{
		return (String)get_Value(COLUMNNAME_RootCause);
	}
}