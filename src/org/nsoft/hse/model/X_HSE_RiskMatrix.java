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

/** Generated Model for HSE_RiskMatrix
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_RiskMatrix")
public class X_HSE_RiskMatrix extends PO implements I_HSE_RiskMatrix, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261228L;

    /** Standard Constructor */
    public X_HSE_RiskMatrix (Properties ctx, int HSE_RiskMatrix_ID, String trxName)
    {
      super (ctx, HSE_RiskMatrix_ID, trxName);
      /** if (HSE_RiskMatrix_ID == 0)
        {
			setHSE_RiskMatrix_ID (0);
			setIsAcceptable (false);
// N
			setLikelihood (0);
			setRiskLevel (null);
// @RiskLevel@
			setSeverity (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_RiskMatrix (Properties ctx, int HSE_RiskMatrix_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_RiskMatrix_ID, trxName, virtualColumns);
      /** if (HSE_RiskMatrix_ID == 0)
        {
			setHSE_RiskMatrix_ID (0);
			setIsAcceptable (false);
// N
			setLikelihood (0);
			setRiskLevel (null);
// @RiskLevel@
			setSeverity (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_RiskMatrix (Properties ctx, String HSE_RiskMatrix_UU, String trxName)
    {
      super (ctx, HSE_RiskMatrix_UU, trxName);
      /** if (HSE_RiskMatrix_UU == null)
        {
			setHSE_RiskMatrix_ID (0);
			setIsAcceptable (false);
// N
			setLikelihood (0);
			setRiskLevel (null);
// @RiskLevel@
			setSeverity (0);
        } */
    }

    /** Standard Constructor */
    public X_HSE_RiskMatrix (Properties ctx, String HSE_RiskMatrix_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_RiskMatrix_UU, trxName, virtualColumns);
      /** if (HSE_RiskMatrix_UU == null)
        {
			setHSE_RiskMatrix_ID (0);
			setIsAcceptable (false);
// N
			setLikelihood (0);
			setRiskLevel (null);
// @RiskLevel@
			setSeverity (0);
        } */
    }

    /** Load Constructor */
    public X_HSE_RiskMatrix (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_RiskMatrix[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_RiskBand getHSE_RiskBand() throws RuntimeException
	{
		return (I_HSE_RiskBand)MTable.get(getCtx(), I_HSE_RiskBand.Table_ID)
			.getPO(getHSE_RiskBand_ID(), get_TrxName());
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

	/** Set HSE Risk Matrix.
		@param HSE_RiskMatrix_ID HSE Risk Matrix
	*/
	public void setHSE_RiskMatrix_ID (int HSE_RiskMatrix_ID)
	{
		if (HSE_RiskMatrix_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_RiskMatrix_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_RiskMatrix_ID, Integer.valueOf(HSE_RiskMatrix_ID));
	}

	/** Get HSE Risk Matrix.
		@return HSE Risk Matrix	  */
	public int getHSE_RiskMatrix_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_RiskMatrix_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_RiskMatrix_UU.
		@param HSE_RiskMatrix_UU HSE_RiskMatrix_UU
	*/
	public void setHSE_RiskMatrix_UU (String HSE_RiskMatrix_UU)
	{
		set_Value (COLUMNNAME_HSE_RiskMatrix_UU, HSE_RiskMatrix_UU);
	}

	/** Get HSE_RiskMatrix_UU.
		@return HSE_RiskMatrix_UU	  */
	public String getHSE_RiskMatrix_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_RiskMatrix_UU);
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
}