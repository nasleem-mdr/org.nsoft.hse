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

/** Generated Model for HSE_IncidentHIRAReview
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_IncidentHIRAReview")
public class X_HSE_IncidentHIRAReview extends PO implements I_HSE_IncidentHIRAReview, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_IncidentHIRAReview (Properties ctx, int HSE_IncidentHIRAReview_ID, String trxName)
    {
      super (ctx, HSE_IncidentHIRAReview_ID, trxName);
      /** if (HSE_IncidentHIRAReview_ID == 0)
        {
			setHSE_IncidentHIRAReview_ID (0);
			setHSE_Incident_ID (0);
			setWorkStep (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_IncidentHIRAReview (Properties ctx, int HSE_IncidentHIRAReview_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_IncidentHIRAReview_ID, trxName, virtualColumns);
      /** if (HSE_IncidentHIRAReview_ID == 0)
        {
			setHSE_IncidentHIRAReview_ID (0);
			setHSE_Incident_ID (0);
			setWorkStep (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_IncidentHIRAReview (Properties ctx, String HSE_IncidentHIRAReview_UU, String trxName)
    {
      super (ctx, HSE_IncidentHIRAReview_UU, trxName);
      /** if (HSE_IncidentHIRAReview_UU == null)
        {
			setHSE_IncidentHIRAReview_ID (0);
			setHSE_Incident_ID (0);
			setWorkStep (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_IncidentHIRAReview (Properties ctx, String HSE_IncidentHIRAReview_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_IncidentHIRAReview_UU, trxName, virtualColumns);
      /** if (HSE_IncidentHIRAReview_UU == null)
        {
			setHSE_IncidentHIRAReview_ID (0);
			setHSE_Incident_ID (0);
			setWorkStep (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_IncidentHIRAReview (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_IncidentHIRAReview[")
        .append(get_ID()).append("]");
      return sb.toString();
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

	/** Set Incident HIRA Review.
		@param HSE_IncidentHIRAReview_ID Incident HIRA Review
	*/
	public void setHSE_IncidentHIRAReview_ID (int HSE_IncidentHIRAReview_ID)
	{
		if (HSE_IncidentHIRAReview_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentHIRAReview_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_IncidentHIRAReview_ID, Integer.valueOf(HSE_IncidentHIRAReview_ID));
	}

	/** Get Incident HIRA Review.
		@return Incident HIRA Review	  */
	public int getHSE_IncidentHIRAReview_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_IncidentHIRAReview_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_IncidentHIRAReview_UU.
		@param HSE_IncidentHIRAReview_UU HSE_IncidentHIRAReview_UU
	*/
	public void setHSE_IncidentHIRAReview_UU (String HSE_IncidentHIRAReview_UU)
	{
		set_Value (COLUMNNAME_HSE_IncidentHIRAReview_UU, HSE_IncidentHIRAReview_UU);
	}

	/** Get HSE_IncidentHIRAReview_UU.
		@return HSE_IncidentHIRAReview_UU	  */
	public String getHSE_IncidentHIRAReview_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_IncidentHIRAReview_UU);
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

	/** Set Note.
		@param Note Optional additional user defined information
	*/
	public void setNote (String Note)
	{
		set_Value (COLUMNNAME_Note, Note);
	}

	/** Get Note.
		@return Optional additional user defined information
	  */
	public String getNote()
	{
		return (String)get_Value(COLUMNNAME_Note);
	}

	/** Applied, Not Effective = IE */
	public static final String REVIEWRESULT_AppliedNotEffective = "IE";
	/** Not Applied = NI */
	public static final String REVIEWRESULT_NotApplied = "NI";
	/** Not Relevant = NR */
	public static final String REVIEWRESULT_NotRelevant = "NR";
	/** Applied and Effective = OK */
	public static final String REVIEWRESULT_AppliedAndEffective = "OK";
	/** Set Review Result.
		@param ReviewResult Review Result
	*/
	public void setReviewResult (String ReviewResult)
	{

		set_Value (COLUMNNAME_ReviewResult, ReviewResult);
	}

	/** Get Review Result.
		@return Review Result	  */
	public String getReviewResult()
	{
		return (String)get_Value(COLUMNNAME_ReviewResult);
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