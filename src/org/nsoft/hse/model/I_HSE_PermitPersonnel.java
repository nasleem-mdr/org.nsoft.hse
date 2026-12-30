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

/** Generated Interface for HSE_PermitPersonnel
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_PermitPersonnel 
{

    /** TableName=HSE_PermitPersonnel */
    public static final String Table_Name = "HSE_PermitPersonnel";

    /** AD_Table_ID=1000041 */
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

    /** Column name AD_User_ID */
    public static final String COLUMNNAME_AD_User_ID = "AD_User_ID";

	/** Set User/Contact.
	  * User within the system - Internal or Business Partner Contact
	  */
	public void setAD_User_ID (int AD_User_ID);

	/** Get User/Contact.
	  * User within the system - Internal or Business Partner Contact
	  */
	public int getAD_User_ID();

	@Deprecated(since="13") // use better methods with cache
	public org.compiere.model.I_AD_User getAD_User() throws RuntimeException;

    /** Column name CertificateExpiry */
    public static final String COLUMNNAME_CertificateExpiry = "CertificateExpiry";

	/** Set Valid Until	  */
	public void setCertificateExpiry (Timestamp CertificateExpiry);

	/** Get Valid Until	  */
	public Timestamp getCertificateExpiry();

    /** Column name CertificateName */
    public static final String COLUMNNAME_CertificateName = "CertificateName";

	/** Set Certificate Name	  */
	public void setCertificateName (String CertificateName);

	/** Get Certificate Name	  */
	public String getCertificateName();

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

    /** Column name CompanyName */
    public static final String COLUMNNAME_CompanyName = "CompanyName";

	/** Set Company	  */
	public void setCompanyName (String CompanyName);

	/** Get Company	  */
	public String getCompanyName();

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

    /** Column name HSE_PermitChange_ID */
    public static final String COLUMNNAME_HSE_PermitChange_ID = "HSE_PermitChange_ID";

	/** Set Permit Change	  */
	public void setHSE_PermitChange_ID (int HSE_PermitChange_ID);

	/** Get Permit Change	  */
	public int getHSE_PermitChange_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_PermitChange getHSE_PermitChange() throws RuntimeException;

    /** Column name HSE_PermitPersonnel_ID */
    public static final String COLUMNNAME_HSE_PermitPersonnel_ID = "HSE_PermitPersonnel_ID";

	/** Set Old Personnel	  */
	public void setHSE_PermitPersonnel_ID (int HSE_PermitPersonnel_ID);

	/** Get Old Personnel	  */
	public int getHSE_PermitPersonnel_ID();

    /** Column name HSE_PermitPersonnel_UU */
    public static final String COLUMNNAME_HSE_PermitPersonnel_UU = "HSE_PermitPersonnel_UU";

	/** Set HSE_PermitPersonnel_UU	  */
	public void setHSE_PermitPersonnel_UU (String HSE_PermitPersonnel_UU);

	/** Get HSE_PermitPersonnel_UU	  */
	public String getHSE_PermitPersonnel_UU();

    /** Column name HSE_Permit_ID */
    public static final String COLUMNNAME_HSE_Permit_ID = "HSE_Permit_ID";

	/** Set Permit	  */
	public void setHSE_Permit_ID (int HSE_Permit_ID);

	/** Get Permit	  */
	public int getHSE_Permit_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_Permit getHSE_Permit() throws RuntimeException;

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

    /** Column name PersonnelRole */
    public static final String COLUMNNAME_PersonnelRole = "PersonnelRole";

	/** Set Role in Work	  */
	public void setPersonnelRole (String PersonnelRole);

	/** Get Role in Work	  */
	public String getPersonnelRole();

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
