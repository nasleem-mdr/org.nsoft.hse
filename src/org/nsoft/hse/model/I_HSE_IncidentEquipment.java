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

/** Generated Interface for HSE_IncidentEquipment
 *  @author iDempiere (generated) 
 *  @version Release 13
 */
@SuppressWarnings("all")
public interface I_HSE_IncidentEquipment 
{

    /** TableName=HSE_IncidentEquipment */
    public static final String Table_Name = "HSE_IncidentEquipment";

    /** AD_Table_ID=1000019 */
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

    /** Column name HSE_IncidentEquipment_ID */
    public static final String COLUMNNAME_HSE_IncidentEquipment_ID = "HSE_IncidentEquipment_ID";

	/** Set Incident Equipment	  */
	public void setHSE_IncidentEquipment_ID (int HSE_IncidentEquipment_ID);

	/** Get Incident Equipment	  */
	public int getHSE_IncidentEquipment_ID();

    /** Column name HSE_IncidentEquipment_UU */
    public static final String COLUMNNAME_HSE_IncidentEquipment_UU = "HSE_IncidentEquipment_UU";

	/** Set HSE_IncidentEquipment_UU	  */
	public void setHSE_IncidentEquipment_UU (String HSE_IncidentEquipment_UU);

	/** Get HSE_IncidentEquipment_UU	  */
	public String getHSE_IncidentEquipment_UU();

    /** Column name HSE_Incident_ID */
    public static final String COLUMNNAME_HSE_Incident_ID = "HSE_Incident_ID";

	/** Set Incident	  */
	public void setHSE_Incident_ID (int HSE_Incident_ID);

	/** Get Incident	  */
	public int getHSE_Incident_ID();

	@Deprecated(since="13") // use better methods with cache
	public I_HSE_Incident getHSE_Incident() throws RuntimeException;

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

    /** Column name IsCertificateRequired */
    public static final String COLUMNNAME_IsCertificateRequired = "IsCertificateRequired";

	/** Set Certificate Required	  */
	public void setIsCertificateRequired (boolean IsCertificateRequired);

	/** Get Certificate Required	  */
	public boolean isCertificateRequired();

    /** Column name IsCertified */
    public static final String COLUMNNAME_IsCertified = "IsCertified";

	/** Set Certified	  */
	public void setIsCertified (boolean IsCertified);

	/** Get Certified	  */
	public boolean isCertified();

    /** Column name IsInvolved */
    public static final String COLUMNNAME_IsInvolved = "IsInvolved";

	/** Set Involved in Incident	  */
	public void setIsInvolved (boolean IsInvolved);

	/** Get Involved in Incident	  */
	public boolean isInvolved();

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
