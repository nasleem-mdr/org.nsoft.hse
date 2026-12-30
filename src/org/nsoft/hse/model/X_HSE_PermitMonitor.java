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

/** Generated Model for HSE_PermitMonitor
 *  @author iDempiere (generated)
 *  @version Release 13 - $Id$ */
@org.adempiere.base.Model(table="HSE_PermitMonitor")
public class X_HSE_PermitMonitor extends PO implements I_HSE_PermitMonitor, I_Persistent
{

	/**
	 *
	 */
	private static final long serialVersionUID = 20261230L;

    /** Standard Constructor */
    public X_HSE_PermitMonitor (Properties ctx, int HSE_PermitMonitor_ID, String trxName)
    {
      super (ctx, HSE_PermitMonitor_ID, trxName);
      /** if (HSE_PermitMonitor_ID == 0)
        {
			setDateTrx (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setHSE_PermitMonitor_ID (0);
			setHSE_Permit_ID (0);
			setNote (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_PermitMonitor (Properties ctx, int HSE_PermitMonitor_ID, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_PermitMonitor_ID, trxName, virtualColumns);
      /** if (HSE_PermitMonitor_ID == 0)
        {
			setDateTrx (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setHSE_PermitMonitor_ID (0);
			setHSE_Permit_ID (0);
			setNote (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_PermitMonitor (Properties ctx, String HSE_PermitMonitor_UU, String trxName)
    {
      super (ctx, HSE_PermitMonitor_UU, trxName);
      /** if (HSE_PermitMonitor_UU == null)
        {
			setDateTrx (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setHSE_PermitMonitor_ID (0);
			setHSE_Permit_ID (0);
			setNote (null);
        } */
    }

    /** Standard Constructor */
    public X_HSE_PermitMonitor (Properties ctx, String HSE_PermitMonitor_UU, String trxName, String ... virtualColumns)
    {
      super (ctx, HSE_PermitMonitor_UU, trxName, virtualColumns);
      /** if (HSE_PermitMonitor_UU == null)
        {
			setDateTrx (new Timestamp( System.currentTimeMillis() ));
// @#Date@
			setHSE_PermitMonitor_ID (0);
			setHSE_Permit_ID (0);
			setNote (null);
        } */
    }

    /** Load Constructor */
    public X_HSE_PermitMonitor (Properties ctx, ResultSet rs, String trxName)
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
      StringBuilder sb = new StringBuilder ("X_HSE_PermitMonitor[")
        .append(get_ID()).append("]");
      return sb.toString();
    }

	/** Set Transaction Date.
		@param DateTrx Transaction Date
	*/
	public void setDateTrx (Timestamp DateTrx)
	{
		set_Value (COLUMNNAME_DateTrx, DateTrx);
	}

	/** Get Transaction Date.
		@return Transaction Date
	  */
	public Timestamp getDateTrx()
	{
		return (Timestamp)get_Value(COLUMNNAME_DateTrx);
	}

	/** Set Permit Monitoring.
		@param HSE_PermitMonitor_ID Permit Monitoring
	*/
	public void setHSE_PermitMonitor_ID (int HSE_PermitMonitor_ID)
	{
		if (HSE_PermitMonitor_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_PermitMonitor_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_PermitMonitor_ID, Integer.valueOf(HSE_PermitMonitor_ID));
	}

	/** Get Permit Monitoring.
		@return Permit Monitoring	  */
	public int getHSE_PermitMonitor_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_PermitMonitor_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
	}

	/** Set HSE_PermitMonitor_UU.
		@param HSE_PermitMonitor_UU HSE_PermitMonitor_UU
	*/
	public void setHSE_PermitMonitor_UU (String HSE_PermitMonitor_UU)
	{
		set_Value (COLUMNNAME_HSE_PermitMonitor_UU, HSE_PermitMonitor_UU);
	}

	/** Get HSE_PermitMonitor_UU.
		@return HSE_PermitMonitor_UU	  */
	public String getHSE_PermitMonitor_UU()
	{
		return (String)get_Value(COLUMNNAME_HSE_PermitMonitor_UU);
	}

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_Permit getHSE_Permit() throws RuntimeException
	{
		return (I_HSE_Permit)MTable.get(getCtx(), I_HSE_Permit.Table_ID)
			.getPO(getHSE_Permit_ID(), get_TrxName());
	}

	/** Set Permit.
		@param HSE_Permit_ID Permit
	*/
	public void setHSE_Permit_ID (int HSE_Permit_ID)
	{
		if (HSE_Permit_ID < 1)
			set_ValueNoCheck (COLUMNNAME_HSE_Permit_ID, null);
		else
			set_ValueNoCheck (COLUMNNAME_HSE_Permit_ID, Integer.valueOf(HSE_Permit_ID));
	}

	/** Get Permit.
		@return Permit	  */
	public int getHSE_Permit_ID()
	{
		Integer ii = (Integer)get_Value(COLUMNNAME_HSE_Permit_ID);
		if (ii == null)
			 return 0;
		return ii.intValue();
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
}