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

/** Generated Interface for HSE_PermitChangeLine
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_PermitChangeLine 
{

    /** TableName=HSE_PermitChangeLine */
    public static final String Table_Name = "HSE_PermitChangeLine";

    /** AD_Table_ID=1000040 */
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

    /** Column name CertificateExpiry */
    public static final String COLUMNNAME_CertificateExpiry = "CertificateExpiry";

	/** Set Valid Until	  */
	public void setCertificateExpiry (Timestamp CertificateExpiry);

	/** Get Valid Until	  */
	public Timestamp getCertificateExpiry();

    /** Column name CertificateNo */
    public static final String COLUMNNAME_CertificateNo = "CertificateNo";

	/** Set Certificate No	  */
	public void setCertificateNo (String CertificateNo);

	/** Get Certificate No	  */
	public String getCertificateNo();

    /** Column name CertificateWarning */
    public static final String COLUMNNAME_CertificateWarning = "CertificateWarning";

	/** Set Certificate Warning	  */
	public void setCertificateWarning (String CertificateWarning);

	/** Get Certificate Warning	  */
	public String getCertificateWarning();

    /** Column name ChangeAction */
    public static final String COLUMNNAME_ChangeAction = "ChangeAction";

	/** Set Action	  */
	public void setChangeAction (String ChangeAction);

	/** Get Action	  */
	public String getChangeAction();

    /** Column name ChangeType */
    public static final String COLUMNNAME_ChangeType = "ChangeType";

	/** Set Change Type	  */
	public void setChangeType (String ChangeType);

	/** Get Change Type	  */
	public String getChangeType();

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

    /** Column name HSE_Equipment_ID */
    public static final String COLUMNNAME_HSE_Equipment_ID = "HSE_Equipment_ID";

	/** Set Replacement Unit	  */
	public void setHSE_Equipment_ID (int HSE_Equipment_ID);

	/** Get Replacement Unit	  */
	public int getHSE_Equipment_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_Equipment getHSE_Equipment() throws RuntimeException;

    /** Column name HSE_PermitChangeLine_ID */
    public static final String COLUMNNAME_HSE_PermitChangeLine_ID = "HSE_PermitChangeLine_ID";

	/** Set Permit Change Line	  */
	public void setHSE_PermitChangeLine_ID (int HSE_PermitChangeLine_ID);

	/** Get Permit Change Line	  */
	public int getHSE_PermitChangeLine_ID();

    /** Column name HSE_PermitChangeLine_UU */
    public static final String COLUMNNAME_HSE_PermitChangeLine_UU = "HSE_PermitChangeLine_UU";

	/** Set HSE_PermitChangeLine_UU	  */
	public void setHSE_PermitChangeLine_UU (String HSE_PermitChangeLine_UU);

	/** Get HSE_PermitChangeLine_UU	  */
	public String getHSE_PermitChangeLine_UU();

    /** Column name HSE_PermitChange_ID */
    public static final String COLUMNNAME_HSE_PermitChange_ID = "HSE_PermitChange_ID";

	/** Set Permit Change	  */
	public void setHSE_PermitChange_ID (int HSE_PermitChange_ID);

	/** Get Permit Change	  */
	public int getHSE_PermitChange_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_PermitChange getHSE_PermitChange() throws RuntimeException;

    /** Column name HSE_PermitEquipment_ID */
    public static final String COLUMNNAME_HSE_PermitEquipment_ID = "HSE_PermitEquipment_ID";

	/** Set Old Equipment	  */
	public void setHSE_PermitEquipment_ID (int HSE_PermitEquipment_ID);

	/** Get Old Equipment	  */
	public int getHSE_PermitEquipment_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_PermitEquipment getHSE_PermitEquipment() throws RuntimeException;

    /** Column name HSE_PermitPersonnel_ID */
    public static final String COLUMNNAME_HSE_PermitPersonnel_ID = "HSE_PermitPersonnel_ID";

	/** Set Old Personnel	  */
	public void setHSE_PermitPersonnel_ID (int HSE_PermitPersonnel_ID);

	/** Get Old Personnel	  */
	public int getHSE_PermitPersonnel_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_PermitPersonnel getHSE_PermitPersonnel() throws RuntimeException;

    /** Column name HSE_PersonnelDetail_ID */
    public static final String COLUMNNAME_HSE_PersonnelDetail_ID = "HSE_PersonnelDetail_ID";

	/** Set Registered Certificate	  */
	public void setHSE_PersonnelDetail_ID (int HSE_PersonnelDetail_ID);

	/** Get Registered Certificate	  */
	public int getHSE_PersonnelDetail_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_PersonnelDetail getHSE_PersonnelDetail() throws RuntimeException;

    /** Column name HSE_PersonnelTemplate_ID */
    public static final String COLUMNNAME_HSE_PersonnelTemplate_ID = "HSE_PersonnelTemplate_ID";

	/** Set Registered Personnel	  */
	public void setHSE_PersonnelTemplate_ID (int HSE_PersonnelTemplate_ID);

	/** Get Registered Personnel	  */
	public int getHSE_PersonnelTemplate_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_PersonnelTemplate getHSE_PersonnelTemplate() throws RuntimeException;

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

    /** Column name Name */
    public static final String COLUMNNAME_Name = "Name";

	/** Set Name.
	  * Alphanumeric identifier of the entity
	  */
	public void setName (String Name);

	/** Get Name.
	  * Alphanumeric identifier of the entity
	  */
	public String getName();

    /** Column name Note */
    public static final String COLUMNNAME_Note = "Note";

	/** Set Note.
	  * Optional additional user defined information
	  */
	public void setNote (String Note);

	/** Get Note.
	  * Optional additional user defined information
	  */
	public String getNote();

    /** Column name SeqNo */
    public static final String COLUMNNAME_SeqNo = "SeqNo";

	/** Set Sequence.
	  * Method of ordering records;
 lowest number comes first
	  */
	public void setSeqNo (int SeqNo);

	/** Get Sequence.
	  * Method of ordering records;
 lowest number comes first
	  */
	public int getSeqNo();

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
