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
import java.sql.Timestamp;
import java.util.Properties;
import org.compiere.model.*;

/** Generated Model for HSE_HIRALine
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_HIRALine")
public class X_HSE_HIRALine extends PO implements I_HSE_HIRALine, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261227L;

    /** Standard Constructor */
    public X_HSE_HIRALine (Properties ctx, int HSE_HIRALine_ID, String trxName)
    {
      super (ctx, HSE_HIRALine_ID, trxName);
      /** if (HSE_HIRALine_ID == 0)
        {
			setHSE_HIRALine_ID (0);
			setHSE_HIRA_ID (0);
			setHazard (null);
			setIsResidualAcceptable (false);
// N
			setLikelihood (0);
			setResidualLikelihood (0);
			setResidualSeverity (0);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_HIRALine WHERE HSE_HIRA_ID=@HSE_HIRA_ID@
			setSeverity (0);
			setWorkStep (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_HIRALine (Properties ctx, int HSE_HIRALine_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_HIRALine_ID, trxName, virtualColumns);
      /** if (HSE_HIRALine_ID == 0)
        {
			setHSE_HIRALine_ID (0);
			setHSE_HIRA_ID (0);
			setHazard (null);
			setIsResidualAcceptable (false);
// N
			setLikelihood (0);
			setResidualLikelihood (0);
			setResidualSeverity (0);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_HIRALine WHERE HSE_HIRA_ID=@HSE_HIRA_ID@
			setSeverity (0);
			setWorkStep (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_HIRALine (Properties ctx, String HSE_HIRALine_UU, String trxName)
    {
      super (ctx, HSE_HIRALine_UU, trxName);
      /** if (HSE_HIRALine_UU == null)
        {
			setHSE_HIRALine_ID (0);
			setHSE_HIRA_ID (0);
			setHazard (null);
			setIsResidualAcceptable (false);
// N
			setLikelihood (0);
			setResidualLikelihood (0);
			setResidualSeverity (0);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_HIRALine WHERE HSE_HIRA_ID=@HSE_HIRA_ID@
			setSeverity (0);
			setWorkStep (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_HIRALine (Properties ctx, String HSE_HIRALine_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_HIRALine_UU, trxName, virtualColumns);
      /** if (HSE_HIRALine_UU == null)
        {
			setHSE_HIRALine_ID (0);
			setHSE_HIRA_ID (0);
			setHazard (null);
			setIsResidualAcceptable (false);
// N
			setLikelihood (0);
			setResidualLikelihood (0);
			setResidualSeverity (0);
			setSeqNo (0);
// @SQL=SELECT COALESCE(MAX(SeqNo),0)+1 AS DefaultValue FROM HSE_HIRALine WHERE HSE_HIRA_ID=@HSE_HIRA_ID@
			setSeverity (0);
			setWorkStep (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_HIRALine (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_HIRALine[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Consequence.
		@param Consequence Consequence
	*/
	public void setConsequence (String Consequence)
	{
		set_Value (COLUMNNAME_Consequence, Consequence);
	}

	/** Get Consequence.
		@return Consequence	  */
	public String getConsequence()
	{
		return (String)get_Value(COLUMNNAME_Consequence);
	}

	/** Set Control Measure.
		@param ControlMeasure Control Measure
	*/
	public void setControlMeasure (String ControlMeasure)
	{
		set_Value (COLUMNNAME_ControlMeasure, ControlMeasure);
	}

	/** Get Control Measure.
		@return Control Measure	  */
	public String getControlMeasure()
	{
		return (String)get_Value(COLUMNNAME_ControlMeasure);
	}

	/** Administrative = AD */
	public static final String CONTROLTYPE_Administrative = "AD";
	/** Elimination = EL */
	public static final String CONTROLTYPE_Elimination = "EL";
	/** Engineering = EN */
	public static final String CONTROLTYPE_Engineering = "EN";
	/** PPE = PP */
	public static final String CONTROLTYPE_PPE = "PP";
	/** Substitution = SU */
	public static final String CONTROLTYPE_Substitution = "SU";
	/** Set Hierarchy of Control.
		@param ControlType Hierarchy of Control
	*/
	public void setControlType (String ControlType)
	{

		set_Value (COLUMNNAME_ControlType, ControlType);
	}

	/** Get Hierarchy of Control.
		@return Hierarchy of Control	  */
	public String getControlType()
	{
		return (String)get_Value(COLUMNNAME_ControlType);
	}

	/** Set Due Date.
		@param DueDate Date when the payment is due
	*/
	public void setDueDate (Timestamp DueDate)
	{
		set_Value (COLUMNNAME_DueDate, DueDate);
	}

	/** Get Due Date.
		@return Date when the payment is due
	  */
	public Timestamp getDueDate()
	{
		return (Timestamp)get_Value(COLUMNNAME_DueDate);
	}

	/** Set Existing Control.
		@param ExistingControl Existing Control
	*/
	public void setExistingControl (String ExistingControl)
	{
		set_Value (COLUMNNAME_ExistingControl, ExistingControl);
	}

	/** Get Existing Control.
		@return Existing Control	  */
	public String getExistingControl()
	{
		return (String)get_Value(COLUMNNAME_ExistingControl);
	}

	/** Set HIRA Line.
		@param HSE_HIRALine_ID HIRA Line
	*/
	public void setHSE_HIRALine_ID (int HSE_HIRALine_ID)
	{
		if (HSE_HIRALine_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_HIRALine_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_HIRALine_ID, Integer.valueOf(HSE_HIRALine_ID));
	}

	/** Get HIRA Line.
		@return HIRA Line	  */
	public int getHSE_HIRALine_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_HIRALine_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_HIRALine_UU.
		@param HSE_HIRALine_UU HSE_HIRALine_UU
	*/
	public void setHSE_HIRALine_UU (String HSE_HIRALine_UU)
	{
		set_Value (COLUMNNAME_HSE_HIRALine_UU, HSE_HIRALine_UU);
	}

	/** Get HSE_HIRALine_UU.
		@return HSE_HIRALine_UU	  */
	public String getHSE_HIRALine_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_HIRALine_UU);
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_HIRA getHSE_HIRA() throws RuntimeException
	{
		return (I_HSE_HIRA)MTable.get(getCtx(), I_HSE_HIRA.Table_ID)
			.getPO(getHSE_HIRA_ID(), get_TrxName());
	}

	/** Set HIRA.
		@param HSE_HIRA_ID HIRA
	*/
	public void setHSE_HIRA_ID (int HSE_HIRA_ID)
	{
		if (HSE_HIRA_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_HIRA_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_HIRA_ID, Integer.valueOf(HSE_HIRA_ID));
	}

	/** Get HIRA.
		@return HIRA	  */
	public int getHSE_HIRA_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_HIRA_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Hazard.
		@param Hazard Hazard
	*/
	public void setHazard (String Hazard)
	{
		set_Value (COLUMNNAME_Hazard, Hazard);
	}

	/** Get Hazard.
		@return Hazard	  */
	public String getHazard()
	{
		return (String)get_Value(COLUMNNAME_Hazard);
	}

	/** Extreme = E */
	public static final String INITIALRISK_Extreme = "E";
	/** High = H */
	public static final String INITIALRISK_High = "H";
	/** Low = L */
	public static final String INITIALRISK_Low = "L";
	/** Medium = M */
	public static final String INITIALRISK_Medium = "M";
	/** Set Initial Risk.
		@param InitialRisk Initial Risk
	*/
	public void setInitialRisk (String InitialRisk)
	{

		set_Value (COLUMNNAME_InitialRisk, InitialRisk);
	}

	/** Get Initial Risk.
		@return Initial Risk	  */
	public String getInitialRisk()
	{
		return (String)get_Value(COLUMNNAME_InitialRisk);
	}

	/** Set Residual Acceptable.
		@param IsResidualAcceptable Residual Acceptable
	*/
	public void setIsResidualAcceptable (boolean IsResidualAcceptable)
	{
		set_Value (COLUMNNAME_IsResidualAcceptable, Boolean.valueOf(IsResidualAcceptable));
	}

	/** Get Residual Acceptable.
		@return Residual Acceptable	  */
	public boolean isResidualAcceptable()
	{
		Object oo = get_Value(COLUMNNAME_IsResidualAcceptable);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Likelihood.
		@param Likelihood Likelihood
	*/
	public void setLikelihood (int Likelihood)
	{
		set_Value (COLUMNNAME_Likelihood, Integer.valueOf(Likelihood));
	}

	/** Get Likelihood.
		@return Likelihood	  */
	public int getLikelihood()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_Likelihood);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getPIC() throws RuntimeException
	{
		return (org.compiere.model.I_AD_User)MTable.get(getCtx(), org.compiere.model.I_AD_User.Table_ID)
			.getPO(getPIC_ID(), get_TrxName());
	}

	/** Set PIC.
		@param PIC_ID PIC
	*/
	public void setPIC_ID (int PIC_ID)
	{
		if (PIC_ID < 1)
			set_Value (COLUMNNAME_PIC_ID, null);
		else
			set_Value (COLUMNNAME_PIC_ID, Integer.valueOf(PIC_ID));
	}

	/** Get PIC.
		@return PIC	  */
	public int getPIC_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_PIC_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Residual Likelihood.
		@param ResidualLikelihood Residual Likelihood
	*/
	public void setResidualLikelihood (int ResidualLikelihood)
	{
		set_Value (COLUMNNAME_ResidualLikelihood, Integer.valueOf(ResidualLikelihood));
	}

	/** Get Residual Likelihood.
		@return Residual Likelihood	  */
	public int getResidualLikelihood()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ResidualLikelihood);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Extreme = E */
	public static final String RESIDUALRISK_Extreme = "E";
	/** High = H */
	public static final String RESIDUALRISK_High = "H";
	/** Low = L */
	public static final String RESIDUALRISK_Low = "L";
	/** Medium = M */
	public static final String RESIDUALRISK_Medium = "M";
	/** Set Residual Risk.
		@param ResidualRisk Residual Risk
	*/
	public void setResidualRisk (String ResidualRisk)
	{

		set_Value (COLUMNNAME_ResidualRisk, ResidualRisk);
	}

	/** Get Residual Risk.
		@return Residual Risk	  */
	public String getResidualRisk()
	{
		return (String)get_Value(COLUMNNAME_ResidualRisk);
	}

	/** Set Residual Severity.
		@param ResidualSeverity Residual Severity
	*/
	public void setResidualSeverity (int ResidualSeverity)
	{
		set_Value (COLUMNNAME_ResidualSeverity, Integer.valueOf(ResidualSeverity));
	}

	/** Get Residual Severity.
		@return Residual Severity	  */
	public int getResidualSeverity()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_ResidualSeverity);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Sequence.
		@param SeqNo Method of ordering records; lowest number comes first
	*/
	public void setSeqNo (int SeqNo)
	{
		set_Value (COLUMNNAME_SeqNo, Integer.valueOf(SeqNo));
	}

	/** Get Sequence.
		@return Method of ordering records; lowest number comes first
	  */
	public int getSeqNo()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_SeqNo);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Severity.
		@param Severity Severity
	*/
	public void setSeverity (int Severity)
	{
		set_Value (COLUMNNAME_Severity, Integer.valueOf(Severity));
	}

	/** Get Severity.
		@return Severity	  */
	public int getSeverity()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_Severity);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Work Step.
		@param WorkStep Work Step
	*/
	public void setWorkStep (String WorkStep)
	{
		set_Value (COLUMNNAME_WorkStep, WorkStep);
	}

	/** Get Work Step.
		@return Work Step	  */
	public String getWorkStep()
	{
		return (String)get_Value(COLUMNNAME_WorkStep);
	}
}