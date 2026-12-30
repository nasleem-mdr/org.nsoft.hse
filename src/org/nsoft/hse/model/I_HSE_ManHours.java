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
package org.nsoft.hse.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import org.compiere.model.*;
import org.compiere.util.KeyNamePair;

/** Generated Interface for HSE_ManHours
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_ManHours 
{

    /** TableName=HSE_ManHours */
    public static final String Table_Name = "HSE_ManHours";

    /** AD_Table_ID=1000007 */
    public static final int Table_ID = MTable.getTable_ID(Table_Name);

    KeyNamePair Model = new KeyNamePair(Table_ID, Table_Name);

    /** AccessLevel = 3 - Client - Org 
     */
    BigDecimal accessLevel = BigDecimal.valueOf(3);

    /** Load Meta Data */

    /** Column name AD_Client_ID */
    public static final String COLUMNNAME_AD_Client_ID = "AD_Client_ID";

	/** Get Tenant.
	  * Tenant for this installation.
	  */
	public int getAD_Client_ID();

    /** Column name AD_Org_ID */
    public static final String COLUMNNAME_AD_Org_ID = "AD_Org_ID";

	/** Set Organization.
	  * Organizational entity within tenant
	  */
	public void setAD_Org_ID (int AD_Org_ID);

	/** Get Organization.
	  * Organizational entity within tenant
	  */
	public int getAD_Org_ID();

    /** Column name AbsentHours */
    public static final String COLUMNNAME_AbsentHours = "AbsentHours";

	/** Set Absent Hours	  */
	public void setAbsentHours (BigDecimal AbsentHours);

	/** Get Absent Hours	  */
	public BigDecimal getAbsentHours();

    /** Column name Created */
    public static final String COLUMNNAME_Created = "Created";

	/** Get Created.
	  * Date this record was created
	  */
	public Timestamp getCreated();

    /** Column name CreatedBy */
    public static final String COLUMNNAME_CreatedBy = "CreatedBy";

	/** Get Created By.
	  * User who created this records
	  */
	public int getCreatedBy();

    /** Column name DateDoc */
    public static final String COLUMNNAME_DateDoc = "DateDoc";

	/** Set Document Date.
	  * Date of the Document
	  */
	public void setDateDoc (Timestamp DateDoc);

	/** Get Document Date.
	  * Date of the Document
	  */
	public Timestamp getDateDoc();

    /** Column name DateReviewed */
    public static final String COLUMNNAME_DateReviewed = "DateReviewed";

	/** Set Date Reviewed	  */
	public void setDateReviewed (Timestamp DateReviewed);

	/** Get Date Reviewed	  */
	public Timestamp getDateReviewed();

    /** Column name Description */
    public static final String COLUMNNAME_Description = "Description";

	/** Set Description.
	  * Optional short description of the record
	  */
	public void setDescription (String Description);

	/** Get Description.
	  * Optional short description of the record
	  */
	public String getDescription();

    /** Column name HSE_ManHours_ID */
    public static final String COLUMNNAME_HSE_ManHours_ID = "HSE_ManHours_ID";

	/** Set HSE Man Hours	  */
	public void setHSE_ManHours_ID (int HSE_ManHours_ID);

	/** Get HSE Man Hours	  */
	public int getHSE_ManHours_ID();

    /** Column name HSE_ManHours_UU */
    public static final String COLUMNNAME_HSE_ManHours_UU = "HSE_ManHours_UU";

	/** Set HSE_ManHours_UU	  */
	public void setHSE_ManHours_UU (String HSE_ManHours_UU);

	/** Get HSE_ManHours_UU	  */
	public String getHSE_ManHours_UU();

    /** Column name Headcount */
    public static final String COLUMNNAME_Headcount = "Headcount";

	/** Set Headcount	  */
	public void setHeadcount (int Headcount);

	/** Get Headcount	  */
	public int getHeadcount();

    /** Column name HoursPerPerson */
    public static final String COLUMNNAME_HoursPerPerson = "HoursPerPerson";

	/** Set Hours per Person	  */
	public void setHoursPerPerson (BigDecimal HoursPerPerson);

	/** Get Hours per Person	  */
	public BigDecimal getHoursPerPerson();

    /** Column name IsActive */
    public static final String COLUMNNAME_IsActive = "IsActive";

	/** Set Active.
	  * The record is active in the system
	  */
	public void setIsActive (boolean IsActive);

	/** Get Active.
	  * The record is active in the system
	  */
	public boolean isActive();

    /** Column name IsReviewed */
    public static final String COLUMNNAME_IsReviewed = "IsReviewed";

	/** Set Reviewed	  */
	public void setIsReviewed (boolean IsReviewed);

	/** Get Reviewed	  */
	public boolean isReviewed();

    /** Column name ManHourSource */
    public static final String COLUMNNAME_ManHourSource = "ManHourSource";

	/** Set Source	  */
	public void setManHourSource (String ManHourSource);

	/** Get Source	  */
	public String getManHourSource();

    /** Column name ManHours */
    public static final String COLUMNNAME_ManHours = "ManHours";

	/** Set Man Hours	  */
	public void setManHours (BigDecimal ManHours);

	/** Get Man Hours	  */
	public BigDecimal getManHours();

    /** Column name OvertimeHours */
    public static final String COLUMNNAME_OvertimeHours = "OvertimeHours";

	/** Set Overtime Hours	  */
	public void setOvertimeHours (BigDecimal OvertimeHours);

	/** Get Overtime Hours	  */
	public BigDecimal getOvertimeHours();

    /** Column name ReviewedBy_ID */
    public static final String COLUMNNAME_ReviewedBy_ID = "ReviewedBy_ID";

	/** Set Reviewed By	  */
	public void setReviewedBy_ID (int ReviewedBy_ID);

	/** Get Reviewed By	  */
	public int getReviewedBy_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getReviewedBy() throws RuntimeException;

    /** Column name Updated */
    public static final String COLUMNNAME_Updated = "Updated";

	/** Get Updated.
	  * Date this record was updated
	  */
	public Timestamp getUpdated();

    /** Column name UpdatedBy */
    public static final String COLUMNNAME_UpdatedBy = "UpdatedBy";

	/** Get Updated By.
	  * User who updated this records
	  */
	public int getUpdatedBy();
}
