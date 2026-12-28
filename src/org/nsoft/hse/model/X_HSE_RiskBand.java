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

/** Generated Model for HSE_RiskBand
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_RiskBand")
public class X_HSE_RiskBand extends PO implements I_HSE_RiskBand, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261228L;

    /** Standard Constructor */
    public X_HSE_RiskBand (Properties ctx, int HSE_RiskBand_ID, String trxName)
    {
      super (ctx, HSE_RiskBand_ID, trxName);
      /** if (HSE_RiskBand_ID == 0)
        {
			setHSE_RiskBand_ID (0);
			setIsAcceptable (false);
// N
			setMaxScore (0);
			setMinScore (0);
			setRiskLevel (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_RiskBand (Properties ctx, int HSE_RiskBand_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_RiskBand_ID, trxName, virtualColumns);
      /** if (HSE_RiskBand_ID == 0)
        {
			setHSE_RiskBand_ID (0);
			setIsAcceptable (false);
// N
			setMaxScore (0);
			setMinScore (0);
			setRiskLevel (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_RiskBand (Properties ctx, String HSE_RiskBand_UU, String trxName)
    {
      super (ctx, HSE_RiskBand_UU, trxName);
      /** if (HSE_RiskBand_UU == null)
        {
			setHSE_RiskBand_ID (0);
			setIsAcceptable (false);
// N
			setMaxScore (0);
			setMinScore (0);
			setRiskLevel (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_RiskBand (Properties ctx, String HSE_RiskBand_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_RiskBand_UU, trxName, virtualColumns);
      /** if (HSE_RiskBand_UU == null)
        {
			setHSE_RiskBand_ID (0);
			setIsAcceptable (false);
// N
			setMaxScore (0);
			setMinScore (0);
			setRiskLevel (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_RiskBand (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_RiskBand[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Generate Matrix.
		@param GenerateMatrix Generate Matrix
	*/
	public void setGenerateMatrix (String GenerateMatrix)
	{
		set_Value (COLUMNNAME_GenerateMatrix, GenerateMatrix);
	}

	/** Get Generate Matrix.
		@return Generate Matrix	  */
	public String getGenerateMatrix()
	{
		return (String)get_Value(COLUMNNAME_GenerateMatrix);
	}

	/** Set Risk Level Setup.
		@param HSE_RiskBand_ID Risk Level Setup
	*/
	public void setHSE_RiskBand_ID (int HSE_RiskBand_ID)
	{
		if (HSE_RiskBand_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_RiskBand_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_RiskBand_ID, Integer.valueOf(HSE_RiskBand_ID));
	}

	/** Get Risk Level Setup.
		@return Risk Level Setup	  */
	public int getHSE_RiskBand_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_RiskBand_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_RiskBand_UU.
		@param HSE_RiskBand_UU HSE_RiskBand_UU
	*/
	public void setHSE_RiskBand_UU (String HSE_RiskBand_UU)
	{
		set_Value (COLUMNNAME_HSE_RiskBand_UU, HSE_RiskBand_UU);
	}

	/** Get HSE_RiskBand_UU.
		@return HSE_RiskBand_UU	  */
	public String getHSE_RiskBand_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_RiskBand_UU);
	}

	/** Set Acceptable.
		@param IsAcceptable Acceptable
	*/
	public void setIsAcceptable (boolean IsAcceptable)
	{
		set_Value (COLUMNNAME_IsAcceptable, Boolean.valueOf(IsAcceptable));
	}

	/** Get Acceptable.
		@return Acceptable	  */
	public boolean isAcceptable()
	{
		Object oo = get_Value(COLUMNNAME_IsAcceptable);
		if (oo != null)
		{
			 if (oo instanceof Boolean)
				 return ((Boolean)oo).booleanValue();
			return "Y".equals(oo);
		}
		return false;
	}

	/** Set Maximum Score.
		@param MaxScore Maximum Score
	*/
	public void setMaxScore (int MaxScore)
	{
		set_Value (COLUMNNAME_MaxScore, Integer.valueOf(MaxScore));
	}

	/** Get Maximum Score.
		@return Maximum Score	  */
	public int getMaxScore()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_MaxScore);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Minimum Score.
		@param MinScore Minimum Score
	*/
	public void setMinScore (int MinScore)
	{
		set_Value (COLUMNNAME_MinScore, Integer.valueOf(MinScore));
	}

	/** Get Minimum Score.
		@return Minimum Score	  */
	public int getMinScore()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_MinScore);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set Required Action.
		@param RequiredAction Required Action
	*/
	public void setRequiredAction (String RequiredAction)
	{
		set_Value (COLUMNNAME_RequiredAction, RequiredAction);
	}

	/** Get Required Action.
		@return Required Action	  */
	public String getRequiredAction()
	{
		return (String)get_Value(COLUMNNAME_RequiredAction);
	}

	/** Extreme = E */
	public static final String RISKLEVEL_Extreme = "E";
	/** High = H */
	public static final String RISKLEVEL_High = "H";
	/** Low = L */
	public static final String RISKLEVEL_Low = "L";
	/** Medium = M */
	public static final String RISKLEVEL_Medium = "M";
	/** Set Risk Level.
		@param RiskLevel Risk Level
	*/
	public void setRiskLevel (String RiskLevel)
	{

		set_Value (COLUMNNAME_RiskLevel, RiskLevel);
	}

	/** Get Risk Level.
		@return Risk Level	  */
	public String getRiskLevel()
	{
		return (String)get_Value(COLUMNNAME_RiskLevel);
	}
}