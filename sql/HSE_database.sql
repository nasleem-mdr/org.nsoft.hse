-- HSE Terintegrasi: tabel, constraint, dan view (PostgreSQL / iDempiere 13)
-- Jalankan: psql -U adempiere -d idempiere -v ON_ERROR_STOP=1 -f HSE_database.sql
-- Skrip ini TIDAK mengisi Application Dictionary (window/menu): tetap jalankan proses HSE_Setup.

BEGIN;
SET LOCAL search_path TO adempiere;

-- !! RESET: semua tabel HSE_ beserta ISINYA dihapus, lalu dibuat ulang. Hanya untuk development/UAT.
-- Approval workflow HSE yang berjalan dan nomor dokumen HSE ikut direset.

DELETE FROM AD_WF_EventAudit WHERE AD_Table_ID IN (SELECT AD_Table_ID FROM AD_Table WHERE upper(TableName) LIKE 'HSE\_%');
DELETE FROM AD_WF_ActivityResult WHERE AD_WF_Activity_ID IN (SELECT AD_WF_Activity_ID FROM AD_WF_Activity WHERE AD_Table_ID IN (SELECT AD_Table_ID FROM AD_Table WHERE upper(TableName) LIKE 'HSE\_%'));
DELETE FROM AD_WF_Activity WHERE AD_Table_ID IN (SELECT AD_Table_ID FROM AD_Table WHERE upper(TableName) LIKE 'HSE\_%');
DELETE FROM AD_WF_Process WHERE AD_Table_ID IN (SELECT AD_Table_ID FROM AD_Table WHERE upper(TableName) LIKE 'HSE\_%');
DELETE FROM AD_Sequence_No WHERE AD_Sequence_ID IN (SELECT AD_Sequence_ID FROM AD_Sequence WHERE Name LIKE 'DocumentNo\_HSE\_%');
UPDATE AD_Sequence SET CurrentNext=StartNo WHERE Name LIKE 'DocumentNo\_HSE\_%';

DROP VIEW IF EXISTS HSE_KPI_V;
DROP VIEW IF EXISTS HSE_Overdue_V;
DROP VIEW IF EXISTS HSE_ActivePermit_V;
DROP TABLE IF EXISTS HSE_StatusHistory CASCADE;
DROP TABLE IF EXISTS HSE_CAPAAction CASCADE;
DROP TABLE IF EXISTS HSE_CAPA CASCADE;
DROP TABLE IF EXISTS HSE_IncidentInvestigation CASCADE;
DROP TABLE IF EXISTS HSE_IncidentPerson CASCADE;
DROP TABLE IF EXISTS HSE_Incident CASCADE;
DROP TABLE IF EXISTS HSE_SEO CASCADE;
DROP TABLE IF EXISTS HSE_PermitMonitor CASCADE;
DROP TABLE IF EXISTS HSE_PermitLine CASCADE;
DROP TABLE IF EXISTS HSE_PermitPersonnel CASCADE;
DROP TABLE IF EXISTS HSE_PermitEquipment CASCADE;
DROP TABLE IF EXISTS HSE_Permit CASCADE;
DROP TABLE IF EXISTS HSE_HIRALine CASCADE;
DROP TABLE IF EXISTS HSE_HIRA CASCADE;
DROP TABLE IF EXISTS HSE_ManHours CASCADE;
DROP TABLE IF EXISTS HSE_ChecklistTemplate CASCADE;
DROP TABLE IF EXISTS HSE_EquipmentTemplate CASCADE;
DROP TABLE IF EXISTS HSE_PersonnelDetail CASCADE;
DROP TABLE IF EXISTS HSE_PersonnelTemplate CASCADE;
DROP TABLE IF EXISTS HSE_Equipment CASCADE;
DROP TABLE IF EXISTS HSE_ApprovalMatrix CASCADE;
DROP TABLE IF EXISTS HSE_RiskMatrix CASCADE;
DROP TABLE IF EXISTS HSE_WorkReference CASCADE;

CREATE TABLE HSE_WorkReference (
    HSE_WorkReference_ID           NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    DocumentNo                     VARCHAR(30),
    DateDoc                        TIMESTAMP NOT NULL,
    SourceType                     VARCHAR(3) NOT NULL,
    IsSOTrx                        CHAR(1) DEFAULT 'N' CHECK (IsSOTrx IN ('Y','N')),
    C_Order_ID                     NUMERIC(10),
    C_Project_ID                   NUMERIC(10),
    R_Request_ID                   NUMERIC(10),
    C_BPartner_ID                  NUMERIC(10),
    WorkLocation                   VARCHAR(255),
    Description                    VARCHAR(2000) NOT NULL,
    StartDate                      TIMESTAMP,
    EndDate                        TIMESTAMP,
    StatusNote                     VARCHAR(2000),
    HSEStatus                      VARCHAR(3) DEFAULT 'DR' NOT NULL,
    DocStatus                      VARCHAR(2) DEFAULT 'DR' NOT NULL,
    ApprovalStep                   NUMERIC(10) DEFAULT 0,
    IsApproved                     CHAR(1) DEFAULT 'N' CHECK (IsApproved IN ('Y','N')),
    Processed                      CHAR(1) DEFAULT 'N' CHECK (Processed IN ('Y','N')),
    ApprovedBy_ID                  NUMERIC(10),
    DateApproved                   TIMESTAMP,
    ClosedBy_ID                    NUMERIC(10),
    DateClosed                     TIMESTAMP,
    DocAction                      CHAR(2) DEFAULT 'CO' NOT NULL,
    HSE_WorkReference_UU           VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_workreference_key PRIMARY KEY (HSE_WorkReference_ID),
    CONSTRAINT fk_hse_workreference_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_workreference_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_workreference_c_order_id FOREIGN KEY (C_Order_ID) REFERENCES C_Order(C_Order_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_workreference_c_project_id FOREIGN KEY (C_Project_ID) REFERENCES C_Project(C_Project_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_workreference_r_request_id FOREIGN KEY (R_Request_ID) REFERENCES R_Request(R_Request_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_workreference_c_bpartner_id FOREIGN KEY (C_BPartner_ID) REFERENCES C_BPartner(C_BPartner_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_workreference_approvedby_id FOREIGN KEY (ApprovedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_workreference_closedby_id FOREIGN KEY (ClosedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_workreference_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_workreference_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_workreference_uuidx UNIQUE (HSE_WorkReference_UU)
);

CREATE TABLE HSE_RiskMatrix (
    HSE_RiskMatrix_ID              NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    Likelihood                     NUMERIC(10) NOT NULL,
    Severity                       NUMERIC(10) NOT NULL,
    RiskLevel                      VARCHAR(3) NOT NULL,
    IsAcceptable                   CHAR(1) CHECK (IsAcceptable IN ('Y','N')),
    HSE_RiskMatrix_UU              VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_riskmatrix_key PRIMARY KEY (HSE_RiskMatrix_ID),
    CONSTRAINT fk_hse_riskmatrix_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_riskmatrix_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_riskmatrix_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_riskmatrix_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_riskmatrix_uuidx UNIQUE (HSE_RiskMatrix_UU)
);

CREATE TABLE HSE_ApprovalMatrix (
    HSE_ApprovalMatrix_ID          NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    HSETable                       VARCHAR(30) NOT NULL,
    ToStatus                       VARCHAR(3) NOT NULL,
    PermitType                     VARCHAR(3),
    AD_Role_ID                     NUMERIC(10) NOT NULL,
    HSE_ApprovalMatrix_UU          VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_approvalmatrix_key PRIMARY KEY (HSE_ApprovalMatrix_ID),
    CONSTRAINT fk_hse_approvalmatrix_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_approvalmatrix_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_approvalmatrix_ad_role_id FOREIGN KEY (AD_Role_ID) REFERENCES AD_Role(AD_Role_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_approvalmatrix_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_approvalmatrix_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_approvalmatrix_uuidx UNIQUE (HSE_ApprovalMatrix_UU)
);

CREATE TABLE HSE_ChecklistTemplate (
    HSE_ChecklistTemplate_ID       NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    PermitType                     VARCHAR(3) NOT NULL,
    SeqNo                          NUMERIC(10) NOT NULL,
    Name                           VARCHAR(255) NOT NULL,
    IsMandatory                    CHAR(1) DEFAULT 'Y' CHECK (IsMandatory IN ('Y','N')),
    HSE_ChecklistTemplate_UU       VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_checklisttemplate_key PRIMARY KEY (HSE_ChecklistTemplate_ID),
    CONSTRAINT fk_hse_checklisttemplate_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_checklisttemplate_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_checklisttemplate_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_checklisttemplate_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_checklisttemplate_uuidx UNIQUE (HSE_ChecklistTemplate_UU)
);

CREATE TABLE HSE_EquipmentTemplate (
    HSE_EquipmentTemplate_ID       NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    PermitType                     VARCHAR(3) NOT NULL,
    SeqNo                          NUMERIC(10) NOT NULL,
    Name                           VARCHAR(255) NOT NULL,
    IsCertificateRequired                    CHAR(1) DEFAULT 'Y' CHECK (IsCertificateRequired IN ('Y','N')),
    HSE_EquipmentTemplate_UU       VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_equipmenttemplate_key PRIMARY KEY (HSE_EquipmentTemplate_ID),
    CONSTRAINT fk_hse_equipmenttemplate_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_equipmenttemplate_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_equipmenttemplate_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_equipmenttemplate_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_equipmenttemplate_uuidx UNIQUE (HSE_EquipmentTemplate_UU)
);

CREATE TABLE HSE_ManHours (
    HSE_ManHours_ID                NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    DateDoc                        TIMESTAMP NOT NULL,
    ManHours                       NUMERIC NOT NULL,
    Description                    VARCHAR(255),
    HSE_ManHours_UU                VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_manhours_key PRIMARY KEY (HSE_ManHours_ID),
    CONSTRAINT fk_hse_manhours_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_manhours_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_manhours_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_manhours_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_manhours_uuidx UNIQUE (HSE_ManHours_UU)
);

CREATE TABLE HSE_HIRA (
    HSE_HIRA_ID                    NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    DocumentNo                     VARCHAR(30),
    DateDoc                        TIMESTAMP NOT NULL,
    Name                           VARCHAR(255) NOT NULL,
    Activity                       VARCHAR(2000),
    WorkLocation                   VARCHAR(255),
    HSE_WorkReference_ID           NUMERIC(10),
    Owner_ID                       NUMERIC(10),
    RevisionNo                     NUMERIC(10) DEFAULT 0,
    PreviousHIRA_ID                NUMERIC(10),
    ReviseHIRA                     CHAR(1),
    StatusNote                     VARCHAR(2000),
    HSEStatus                      VARCHAR(3) DEFAULT 'DR' NOT NULL,
    DocStatus                      VARCHAR(2) DEFAULT 'DR' NOT NULL,
    ApprovalStep                   NUMERIC(10) DEFAULT 0,
    IsApproved                     CHAR(1) DEFAULT 'N' CHECK (IsApproved IN ('Y','N')),
    Processed                      CHAR(1) DEFAULT 'N' CHECK (Processed IN ('Y','N')),
    ApprovedBy_ID                  NUMERIC(10),
    DateApproved                   TIMESTAMP,
    ClosedBy_ID                    NUMERIC(10),
    DateClosed                     TIMESTAMP,
    DocAction                      CHAR(2) DEFAULT 'CO' NOT NULL,
    HSE_HIRA_UU                    VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_hira_key PRIMARY KEY (HSE_HIRA_ID),
    CONSTRAINT fk_hse_hira_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hira_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hira_hse_workreference_id FOREIGN KEY (HSE_WorkReference_ID) REFERENCES HSE_WorkReference(HSE_WorkReference_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hira_owner_id FOREIGN KEY (Owner_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hira_previoushira_id FOREIGN KEY (PreviousHIRA_ID) REFERENCES HSE_HIRA(HSE_HIRA_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hira_approvedby_id FOREIGN KEY (ApprovedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hira_closedby_id FOREIGN KEY (ClosedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hira_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hira_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_hira_uuidx UNIQUE (HSE_HIRA_UU)
);

CREATE TABLE HSE_HIRALine (
    HSE_HIRALine_ID                NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    HSE_HIRA_ID                    NUMERIC(10) NOT NULL,
    SeqNo                          NUMERIC(10) NOT NULL,
    WorkStep                       VARCHAR(255) NOT NULL,
    Hazard                         VARCHAR(2000) NOT NULL,
    Consequence                    VARCHAR(2000),
    ExistingControl                VARCHAR(2000),
    Likelihood                     NUMERIC(10) NOT NULL,
    Severity                       NUMERIC(10) NOT NULL,
    InitialRisk                    VARCHAR(3),
    ControlMeasure                 VARCHAR(2000),
    ControlType                    VARCHAR(3),
    PIC_ID                         NUMERIC(10),
    DueDate                        TIMESTAMP,
    ResidualLikelihood             NUMERIC(10) NOT NULL,
    ResidualSeverity               NUMERIC(10) NOT NULL,
    ResidualRisk                   VARCHAR(3),
    IsResidualAcceptable           CHAR(1) CHECK (IsResidualAcceptable IN ('Y','N')),
    HSE_HIRALine_UU                VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_hiraline_key PRIMARY KEY (HSE_HIRALine_ID),
    CONSTRAINT fk_hse_hiraline_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hiraline_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hiraline_hse_hira_id FOREIGN KEY (HSE_HIRA_ID) REFERENCES HSE_HIRA(HSE_HIRA_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hiraline_pic_id FOREIGN KEY (PIC_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hiraline_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_hiraline_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_hiraline_uuidx UNIQUE (HSE_HIRALine_UU)
);

CREATE TABLE HSE_Permit (
    HSE_Permit_ID                  NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    DocumentNo                     VARCHAR(30),
    DateDoc                        TIMESTAMP NOT NULL,
    PermitType                     VARCHAR(3) NOT NULL,
    HSE_WorkReference_ID           NUMERIC(10) NOT NULL,
    HSE_HIRA_ID                    NUMERIC(10),
    HIRAExceptionReason            VARCHAR(2000),
    Description                    VARCHAR(2000) NOT NULL,
    WorkLocation                   VARCHAR(255) NOT NULL,
    Requester_ID                   NUMERIC(10) NOT NULL,
    WorkSupervisor_ID              NUMERIC(10) NOT NULL,
    HSEOfficer_ID                  NUMERIC(10),
    C_BPartner_ID                  NUMERIC(10),
    StartTime                      TIMESTAMP NOT NULL,
    EndTime                        TIMESTAMP NOT NULL,
    SimultaneousOps                VARCHAR(2000),
    PPE                            VARCHAR(2000),
    Isolation                      VARCHAR(2000),
    GasTest                        VARCHAR(2000),
    EmergencyPlan                  VARCHAR(2000),
    IsWorkAreaChecked              CHAR(1) CHECK (IsWorkAreaChecked IN ('Y','N')),
    ClosureNote                    VARCHAR(2000),
    Processing                     CHAR(1),
    StatusNote                     VARCHAR(2000),
    HSEStatus                      VARCHAR(3) DEFAULT 'DR' NOT NULL,
    DocStatus                      VARCHAR(2) DEFAULT 'DR' NOT NULL,
    ApprovalStep                   NUMERIC(10) DEFAULT 0,
    IsApproved                     CHAR(1) DEFAULT 'N' CHECK (IsApproved IN ('Y','N')),
    Processed                      CHAR(1) DEFAULT 'N' CHECK (Processed IN ('Y','N')),
    ApprovedBy_ID                  NUMERIC(10),
    DateApproved                   TIMESTAMP,
    ClosedBy_ID                    NUMERIC(10),
    DateClosed                     TIMESTAMP,
    DocAction                      CHAR(2) DEFAULT 'CO' NOT NULL,
    HSE_Permit_UU                  VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_permit_key PRIMARY KEY (HSE_Permit_ID),
    CONSTRAINT fk_hse_permit_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permit_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permit_hse_workreference_id FOREIGN KEY (HSE_WorkReference_ID) REFERENCES HSE_WorkReference(HSE_WorkReference_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permit_hse_hira_id FOREIGN KEY (HSE_HIRA_ID) REFERENCES HSE_HIRA(HSE_HIRA_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permit_requester_id FOREIGN KEY (Requester_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permit_worksupervisor_id FOREIGN KEY (WorkSupervisor_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permit_hseofficer_id FOREIGN KEY (HSEOfficer_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permit_c_bpartner_id FOREIGN KEY (C_BPartner_ID) REFERENCES C_BPartner(C_BPartner_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permit_approvedby_id FOREIGN KEY (ApprovedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permit_closedby_id FOREIGN KEY (ClosedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permit_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permit_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_permit_uuidx UNIQUE (HSE_Permit_UU)
);

CREATE TABLE HSE_PermitLine (
    HSE_PermitLine_ID              NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    HSE_Permit_ID                  NUMERIC(10) NOT NULL,
    SeqNo                          NUMERIC(10) NOT NULL,
    Name                           VARCHAR(255) NOT NULL,
    IsMandatory                    CHAR(1) CHECK (IsMandatory IN ('Y','N')),
    IsChecked                      CHAR(1) CHECK (IsChecked IN ('Y','N')),
    Note                           VARCHAR(2000),
    HSE_PermitLine_UU              VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_permitline_key PRIMARY KEY (HSE_PermitLine_ID),
    CONSTRAINT fk_hse_permitline_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitline_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitline_hse_permit_id FOREIGN KEY (HSE_Permit_ID) REFERENCES HSE_Permit(HSE_Permit_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitline_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitline_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_permitline_uuidx UNIQUE (HSE_PermitLine_UU)
);

CREATE TABLE HSE_Equipment (
    HSE_Equipment_ID               NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    HSE_EquipmentTemplate_ID       NUMERIC(10),
    Value                          VARCHAR(40) NOT NULL,
    Name                           VARCHAR(255) NOT NULL,
    IsCertificateRequired          CHAR(1) DEFAULT 'Y' CHECK (IsCertificateRequired IN ('Y','N')),
    CertificateName                VARCHAR(120),
    CertificateNo                  VARCHAR(60),
    CertificateExpiry              TIMESTAMP,
    Description                    VARCHAR(255),
    HSE_Equipment_UU               VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_equipment_key PRIMARY KEY (HSE_Equipment_ID),
    CONSTRAINT fk_hse_equipment_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_equipment_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_equipment_template FOREIGN KEY (HSE_EquipmentTemplate_ID) REFERENCES HSE_EquipmentTemplate(HSE_EquipmentTemplate_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_equipment_uuidx UNIQUE (HSE_Equipment_UU)
);

CREATE TABLE HSE_PermitEquipment (
    HSE_PermitEquipment_ID              NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    HSE_Permit_ID                  NUMERIC(10) NOT NULL,
    SeqNo                          NUMERIC(10) NOT NULL,
    HSE_EquipmentTemplate_ID       NUMERIC(10),
    HSE_Equipment_ID               NUMERIC(10),
    Name                           VARCHAR(255) NOT NULL,
    IsCertificateRequired          CHAR(1) CHECK (IsCertificateRequired IN ('Y','N')),
    IsCertified                    CHAR(1) CHECK (IsCertified IN ('Y','N')),
    CertificateNo                  VARCHAR(60),
    CertificateExpiry              TIMESTAMP,
    Note                           VARCHAR(2000),
    HSE_PermitEquipment_UU              VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_permitequipment_key PRIMARY KEY (HSE_PermitEquipment_ID),
    CONSTRAINT fk_hse_permitequipment_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitequipment_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitequipment_hse_permit_id FOREIGN KEY (HSE_Permit_ID) REFERENCES HSE_Permit(HSE_Permit_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitequipment_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitequipment_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitequipment_equipment FOREIGN KEY (HSE_Equipment_ID) REFERENCES HSE_Equipment(HSE_Equipment_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitequipment_template FOREIGN KEY (HSE_EquipmentTemplate_ID) REFERENCES HSE_EquipmentTemplate(HSE_EquipmentTemplate_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_permitequipment_uuidx UNIQUE (HSE_PermitEquipment_UU)
);

CREATE TABLE HSE_PersonnelTemplate (
    HSE_PersonnelTemplate_ID       NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    AD_User_ID                     NUMERIC(10) NOT NULL,
    Name                           VARCHAR(255) NOT NULL,
    CompanyName                    VARCHAR(120),
    HSE_PersonnelTemplate_UU       VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_personneltemplate_key PRIMARY KEY (HSE_PersonnelTemplate_ID),
    CONSTRAINT fk_hse_personneltemplate_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_personneltemplate_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_personneltemplate_ad_user_id FOREIGN KEY (AD_User_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_personneltemplate_uuidx UNIQUE (HSE_PersonnelTemplate_UU)
);

CREATE TABLE HSE_PersonnelDetail (
    HSE_PersonnelDetail_ID         NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    HSE_PersonnelTemplate_ID       NUMERIC(10) NOT NULL,
    PersonnelRole                  VARCHAR(60),
    CertificateName                VARCHAR(120),
    CertificateNo                  VARCHAR(60),
    CertificateExpiry              TIMESTAMP,
    IsBlockIfExpired               CHAR(1) DEFAULT 'N' CHECK (IsBlockIfExpired IN ('Y','N')),
    HSE_PersonnelDetail_UU         VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_personneldetail_key PRIMARY KEY (HSE_PersonnelDetail_ID),
    CONSTRAINT fk_hse_personneldetail_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_personneldetail_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_personneldetail_template FOREIGN KEY (HSE_PersonnelTemplate_ID) REFERENCES HSE_PersonnelTemplate(HSE_PersonnelTemplate_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_personneldetail_uuidx UNIQUE (HSE_PersonnelDetail_UU)
);

CREATE TABLE HSE_PermitPersonnel (
    HSE_PermitPersonnel_ID              NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    HSE_Permit_ID                  NUMERIC(10) NOT NULL,
    SeqNo                          NUMERIC(10) NOT NULL,
    Name                           VARCHAR(255) NOT NULL,
    AD_User_ID                     NUMERIC(10),
    HSE_PersonnelTemplate_ID       NUMERIC(10),
    HSE_PersonnelDetail_ID         NUMERIC(10),
    CertificateName                VARCHAR(120),
    PersonnelRole                  VARCHAR(60),
    CompanyName                    VARCHAR(120),
    CertificateNo                  VARCHAR(60),
    CertificateExpiry              TIMESTAMP,
    CertificateWarning             VARCHAR(255),
    Note                           VARCHAR(2000),
    HSE_PermitPersonnel_UU              VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_permitpersonnel_key PRIMARY KEY (HSE_PermitPersonnel_ID),
    CONSTRAINT fk_hse_permitpersonnel_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitpersonnel_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitpersonnel_hse_permit_id FOREIGN KEY (HSE_Permit_ID) REFERENCES HSE_Permit(HSE_Permit_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitpersonnel_ad_user_id FOREIGN KEY (AD_User_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitpersonnel_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitpersonnel_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitpersonnel_template FOREIGN KEY (HSE_PersonnelTemplate_ID) REFERENCES HSE_PersonnelTemplate(HSE_PersonnelTemplate_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitpersonnel_detail FOREIGN KEY (HSE_PersonnelDetail_ID) REFERENCES HSE_PersonnelDetail(HSE_PersonnelDetail_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_permitpersonnel_uuidx UNIQUE (HSE_PermitPersonnel_UU)
);

CREATE TABLE HSE_PermitMonitor (
    HSE_PermitMonitor_ID           NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    HSE_Permit_ID                  NUMERIC(10) NOT NULL,
    DateTrx                        TIMESTAMP NOT NULL,
    Note                           VARCHAR(2000) NOT NULL,
    HSE_PermitMonitor_UU           VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_permitmonitor_key PRIMARY KEY (HSE_PermitMonitor_ID),
    CONSTRAINT fk_hse_permitmonitor_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitmonitor_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitmonitor_hse_permit_id FOREIGN KEY (HSE_Permit_ID) REFERENCES HSE_Permit(HSE_Permit_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitmonitor_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_permitmonitor_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_permitmonitor_uuidx UNIQUE (HSE_PermitMonitor_UU)
);

CREATE TABLE HSE_SEO (
    HSE_SEO_ID                     NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    DocumentNo                     VARCHAR(30),
    DateDoc                        TIMESTAMP NOT NULL,
    Reporter_ID                    NUMERIC(10),
    EventDate                      TIMESTAMP NOT NULL,
    ObservationType                VARCHAR(3) NOT NULL,
    Category                       VARCHAR(3) NOT NULL,
    WorkLocation                   VARCHAR(255) NOT NULL,
    Description                    VARCHAR(2000) NOT NULL,
    ImmediateAction                VARCHAR(2000),
    ObservedPerson_ID              NUMERIC(10),
    PIC_ID                         NUMERIC(10),
    DueDate                        TIMESTAMP,
    ActionTaken                    VARCHAR(2000),
    IsQCReviewed                   CHAR(1) DEFAULT 'N' CHECK (IsQCReviewed IN ('Y','N')),
    QCReviewedBy_ID                NUMERIC(10),
    DateQCReviewed                 TIMESTAMP,
    IsPICAcknowledged              CHAR(1) DEFAULT 'N' CHECK (IsPICAcknowledged IN ('Y','N')),
    DatePICAcknowledged            TIMESTAMP,
    CreateCAPA                     CHAR(1),
    CreateIncident                 CHAR(1),
    StatusNote                     VARCHAR(2000),
    HSEStatus                      VARCHAR(3) DEFAULT 'SB' NOT NULL,
    DocStatus                      VARCHAR(2) DEFAULT 'DR' NOT NULL,
    ApprovalStep                   NUMERIC(10) DEFAULT 0,
    IsApproved                     CHAR(1) DEFAULT 'N' CHECK (IsApproved IN ('Y','N')),
    Processed                      CHAR(1) DEFAULT 'N' CHECK (Processed IN ('Y','N')),
    ApprovedBy_ID                  NUMERIC(10),
    DateApproved                   TIMESTAMP,
    ClosedBy_ID                    NUMERIC(10),
    DateClosed                     TIMESTAMP,
    DocAction                      CHAR(2) DEFAULT 'CO' NOT NULL,
    HSE_SEO_UU                     VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_seo_key PRIMARY KEY (HSE_SEO_ID),
    CONSTRAINT fk_hse_seo_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_seo_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_seo_reporter_id FOREIGN KEY (Reporter_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_seo_observedperson_id FOREIGN KEY (ObservedPerson_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_seo_pic_id FOREIGN KEY (PIC_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_seo_qcreviewedby_id FOREIGN KEY (QCReviewedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_seo_approvedby_id FOREIGN KEY (ApprovedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_seo_closedby_id FOREIGN KEY (ClosedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_seo_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_seo_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_seo_uuidx UNIQUE (HSE_SEO_UU)
);

CREATE TABLE HSE_Incident (
    HSE_Incident_ID                NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    DocumentNo                     VARCHAR(30),
    DateDoc                        TIMESTAMP NOT NULL,
    EventDate                      TIMESTAMP NOT NULL,
    Classification                 VARCHAR(3),
    IsRecordable                   CHAR(1) CHECK (IsRecordable IN ('Y','N')),
    IsLostTime                     CHAR(1) CHECK (IsLostTime IN ('Y','N')),
    WorkLocation                   VARCHAR(255) NOT NULL,
    HSE_WorkReference_ID           NUMERIC(10),
    HSE_SEO_ID                     NUMERIC(10),
    Description                    VARCHAR(2000) NOT NULL,
    ImmediateAction                VARCHAR(2000),
    ActualImpact                   VARCHAR(2000),
    PotentialImpact                VARCHAR(2000),
    CreateCAPA                     CHAR(1),
    Processing                     CHAR(1),
    StatusNote                     VARCHAR(2000),
    HSEStatus                      VARCHAR(3) DEFAULT 'RP' NOT NULL,
    DocStatus                      VARCHAR(2) DEFAULT 'DR' NOT NULL,
    ApprovalStep                   NUMERIC(10) DEFAULT 0,
    IsApproved                     CHAR(1) DEFAULT 'N' CHECK (IsApproved IN ('Y','N')),
    Processed                      CHAR(1) DEFAULT 'N' CHECK (Processed IN ('Y','N')),
    ApprovedBy_ID                  NUMERIC(10),
    DateApproved                   TIMESTAMP,
    ClosedBy_ID                    NUMERIC(10),
    DateClosed                     TIMESTAMP,
    DocAction                      CHAR(2) DEFAULT 'CO' NOT NULL,
    HSE_Incident_UU                VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_incident_key PRIMARY KEY (HSE_Incident_ID),
    CONSTRAINT fk_hse_incident_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incident_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incident_hse_workreference_id FOREIGN KEY (HSE_WorkReference_ID) REFERENCES HSE_WorkReference(HSE_WorkReference_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incident_hse_seo_id FOREIGN KEY (HSE_SEO_ID) REFERENCES HSE_SEO(HSE_SEO_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incident_approvedby_id FOREIGN KEY (ApprovedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incident_closedby_id FOREIGN KEY (ClosedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incident_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incident_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_incident_uuidx UNIQUE (HSE_Incident_UU)
);

CREATE TABLE HSE_IncidentPerson (
    HSE_IncidentPerson_ID          NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    HSE_Incident_ID                NUMERIC(10) NOT NULL,
    Name                           VARCHAR(255) NOT NULL,
    AD_User_ID                     NUMERIC(10),
    PersonRole                     VARCHAR(3) NOT NULL,
    Note                           VARCHAR(2000),
    HSE_IncidentPerson_UU          VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_incidentperson_key PRIMARY KEY (HSE_IncidentPerson_ID),
    CONSTRAINT fk_hse_incidentperson_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incidentperson_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incidentperson_hse_incident_id FOREIGN KEY (HSE_Incident_ID) REFERENCES HSE_Incident(HSE_Incident_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incidentperson_ad_user_id FOREIGN KEY (AD_User_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incidentperson_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incidentperson_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_incidentperson_uuidx UNIQUE (HSE_IncidentPerson_UU)
);

CREATE TABLE HSE_IncidentInvestigation (
    HSE_IncidentInvestigation_ID   NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    HSE_Incident_ID                NUMERIC(10) NOT NULL,
    Chronology                     VARCHAR(2000) NOT NULL,
    DirectCause                    VARCHAR(2000),
    ContributingFactor             VARCHAR(2000),
    RootCause                      VARCHAR(2000),
    Method                         VARCHAR(255),
    Investigator_ID                NUMERIC(10),
    HSE_IncidentInvestigation_UU   VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_incidentinvestigation_key PRIMARY KEY (HSE_IncidentInvestigation_ID),
    CONSTRAINT fk_hse_incidentinvestigation_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incidentinvestigation_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incidentinvestigation_hse_incident_id FOREIGN KEY (HSE_Incident_ID) REFERENCES HSE_Incident(HSE_Incident_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incidentinvestigation_investigator_id FOREIGN KEY (Investigator_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incidentinvestigation_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_incidentinvestigation_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_incidentinvestigation_uuidx UNIQUE (HSE_IncidentInvestigation_UU)
);

CREATE TABLE HSE_CAPA (
    HSE_CAPA_ID                    NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    DocumentNo                     VARCHAR(30),
    DateDoc                        TIMESTAMP NOT NULL,
    SourceType                     VARCHAR(3) NOT NULL,
    HSE_SEO_ID                     NUMERIC(10),
    HSE_Incident_ID                NUMERIC(10),
    HSE_HIRA_ID                    NUMERIC(10),
    HSE_Permit_ID                  NUMERIC(10),
    ActionType                     VARCHAR(3) NOT NULL,
    Finding                        VARCHAR(2000) NOT NULL,
    RootCause                      VARCHAR(2000),
    ActionPlan                     VARCHAR(2000),
    PIC_ID                         NUMERIC(10),
    DueDate                        TIMESTAMP,
    EvidenceNote                   VARCHAR(2000),
    VerificationResult             VARCHAR(2000),
    Effectiveness                  VARCHAR(3),
    Processing                     CHAR(1),
    StatusNote                     VARCHAR(2000),
    HSEStatus                      VARCHAR(3) DEFAULT 'OP' NOT NULL,
    DocStatus                      VARCHAR(2) DEFAULT 'DR' NOT NULL,
    ApprovalStep                   NUMERIC(10) DEFAULT 0,
    IsApproved                     CHAR(1) DEFAULT 'N' CHECK (IsApproved IN ('Y','N')),
    Processed                      CHAR(1) DEFAULT 'N' CHECK (Processed IN ('Y','N')),
    ApprovedBy_ID                  NUMERIC(10),
    DateApproved                   TIMESTAMP,
    ClosedBy_ID                    NUMERIC(10),
    DateClosed                     TIMESTAMP,
    DocAction                      CHAR(2) DEFAULT 'CO' NOT NULL,
    HSE_CAPA_UU                    VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_capa_key PRIMARY KEY (HSE_CAPA_ID),
    CONSTRAINT fk_hse_capa_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capa_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capa_hse_seo_id FOREIGN KEY (HSE_SEO_ID) REFERENCES HSE_SEO(HSE_SEO_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capa_hse_incident_id FOREIGN KEY (HSE_Incident_ID) REFERENCES HSE_Incident(HSE_Incident_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capa_hse_hira_id FOREIGN KEY (HSE_HIRA_ID) REFERENCES HSE_HIRA(HSE_HIRA_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capa_hse_permit_id FOREIGN KEY (HSE_Permit_ID) REFERENCES HSE_Permit(HSE_Permit_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capa_pic_id FOREIGN KEY (PIC_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capa_approvedby_id FOREIGN KEY (ApprovedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capa_closedby_id FOREIGN KEY (ClosedBy_ID) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capa_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capa_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_capa_uuidx UNIQUE (HSE_CAPA_UU)
);

CREATE TABLE HSE_CAPAAction (
    HSE_CAPAAction_ID              NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    HSE_CAPA_ID                    NUMERIC(10) NOT NULL,
    SeqNo                          NUMERIC(10) NOT NULL,
    Name                           VARCHAR(255) NOT NULL,
    DueDate                        TIMESTAMP,
    IsDone                         CHAR(1) CHECK (IsDone IN ('Y','N')),
    HSE_CAPAAction_UU              VARCHAR(36),
    Created                        TIMESTAMP DEFAULT now() NOT NULL,
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    CreatedBy                      NUMERIC(10) NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_capaaction_key PRIMARY KEY (HSE_CAPAAction_ID),
    CONSTRAINT fk_hse_capaaction_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capaaction_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capaaction_hse_capa_id FOREIGN KEY (HSE_CAPA_ID) REFERENCES HSE_CAPA(HSE_CAPA_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capaaction_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_capaaction_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_capaaction_uuidx UNIQUE (HSE_CAPAAction_UU)
);

CREATE TABLE HSE_StatusHistory (
    HSE_StatusHistory_ID           NUMERIC(10) NOT NULL,
    AD_Client_ID                   NUMERIC(10) NOT NULL,
    AD_Org_ID                      NUMERIC(10) NOT NULL,
    IsActive                       CHAR(1) DEFAULT 'Y' CHECK (IsActive IN ('Y','N')),
    AD_Table_ID                    NUMERIC(10) NOT NULL,
    Record_ID                      NUMERIC(10) NOT NULL,
    DocumentNo                     VARCHAR(30),
    FromStatus                     VARCHAR(3),
    ToStatus                       VARCHAR(3) NOT NULL,
    StatusNote                     VARCHAR(2000),
    Created                        TIMESTAMP DEFAULT now(),
    CreatedBy                      NUMERIC(10),
    HSE_StatusHistory_UU           VARCHAR(36),
    Updated                        TIMESTAMP DEFAULT now() NOT NULL,
    UpdatedBy                      NUMERIC(10) NOT NULL,
    CONSTRAINT hse_statushistory_key PRIMARY KEY (HSE_StatusHistory_ID),
    CONSTRAINT fk_hse_statushistory_ad_client_id FOREIGN KEY (AD_Client_ID) REFERENCES AD_Client(AD_Client_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_statushistory_ad_org_id FOREIGN KEY (AD_Org_ID) REFERENCES AD_Org(AD_Org_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_statushistory_ad_table_id FOREIGN KEY (AD_Table_ID) REFERENCES AD_Table(AD_Table_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_statushistory_createdby FOREIGN KEY (CreatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT fk_hse_statushistory_updatedby FOREIGN KEY (UpdatedBy) REFERENCES AD_User(AD_User_ID) DEFERRABLE INITIALLY DEFERRED,
    CONSTRAINT hse_statushistory_uuidx UNIQUE (HSE_StatusHistory_UU)
);

CREATE OR REPLACE VIEW HSE_KPI_V AS
WITH e AS (
  SELECT AD_Client_ID, AD_Org_ID, date_trunc('month', EventDate) AS m, 1 AS inc,
    CASE WHEN IsRecordable='Y' THEN 1 ELSE 0 END AS rec, CASE WHEN IsLostTime='Y' THEN 1 ELSE 0 END AS lti,
    CASE WHEN Classification='NM' THEN 1 ELSE 0 END AS nm, 0 AS seo, NULL::numeric AS rep, 0 AS seocl,
    0 AS capa, 0 AS capacl, 0::numeric AS mh
  FROM HSE_Incident WHERE IsActive='Y'
  UNION ALL
  SELECT AD_Client_ID, AD_Org_ID, date_trunc('month', EventDate), 0, 0, 0,
    CASE WHEN ObservationType='NM' THEN 1 ELSE 0 END, 1, Reporter_ID, CASE WHEN HSEStatus='CL' THEN 1 ELSE 0 END, 0, 0, 0
  FROM HSE_SEO WHERE IsActive='Y'
  UNION ALL
  SELECT AD_Client_ID, AD_Org_ID, date_trunc('month', DateDoc), 0, 0, 0, 0, 0, NULL, 0, 1,
    CASE WHEN HSEStatus='CL' THEN 1 ELSE 0 END, 0
  FROM HSE_CAPA WHERE IsActive='Y'
  UNION ALL
  SELECT AD_Client_ID, AD_Org_ID, date_trunc('month', DateDoc), 0, 0, 0, 0, 0, NULL, 0, 0, 0, ManHours
  FROM HSE_ManHours WHERE IsActive='Y'
), s AS (
  SELECT AD_Client_ID, AD_Org_ID, m, SUM(inc) inc, SUM(rec) rec, SUM(lti) lti, SUM(nm) nm, SUM(seo) seo,
    COUNT(DISTINCT rep) rep, SUM(seocl) seocl, SUM(capa) capa, SUM(capacl) capacl, SUM(mh) mh
  FROM e GROUP BY AD_Client_ID, AD_Org_ID, m
)
SELECT (row_number() OVER (ORDER BY AD_Client_ID, AD_Org_ID, m))::numeric(10) AS HSE_KPI_V_ID,
  AD_Client_ID, AD_Org_ID, 'Y'::char(1) AS IsActive, m::timestamp AS DateDoc,
  inc AS IncidentCount, rec AS RecordableCount, lti AS LostTimeCount, nm AS NearMissCount,
  seo AS SeoCount, rep AS SeoReporterCount, seocl AS SeoClosedCount, capa AS CapaCount, capacl AS CapaClosedCount,
  mh AS ManHours, ROUND(rec * COALESCE((
    SELECT CASE WHEN trim(sc.Value) ~ '^[1-9][0-9]*$' THEN trim(sc.Value)::numeric END
    FROM AD_SysConfig sc
    WHERE sc.Name='HSE_TRIR_BASE' AND sc.IsActive='Y'
      AND sc.AD_Client_ID IN (0, s.AD_Client_ID) AND sc.AD_Org_ID IN (0, s.AD_Org_ID)
    ORDER BY sc.AD_Client_ID DESC, sc.AD_Org_ID DESC LIMIT 1
  ), 200000) / NULLIF(mh, 0), 2) AS TRIR, ROUND(lti * 1000000.0 / NULLIF(mh, 0), 2) AS LTIFR,
  ROUND(seocl * 100.0 / NULLIF(seo, 0), 1) AS SeoClosureRate, ROUND(capacl * 100.0 / NULLIF(capa, 0), 1) AS CapaClosureRate,
  m::timestamp AS Created, 0::numeric(10) AS CreatedBy, m::timestamp AS Updated, 0::numeric(10) AS UpdatedBy
FROM s;

CREATE OR REPLACE VIEW HSE_Overdue_V AS
SELECT HSE_CAPA_ID AS HSE_Overdue_V_ID, AD_Client_ID, AD_Org_ID, IsActive, DocumentNo, Finding, PIC_ID, DueDate,
  (current_date - DueDate::date)::numeric(10) AS DaysOverdue, HSEStatus,
  Created, CreatedBy, Updated, UpdatedBy
FROM HSE_CAPA WHERE IsActive='Y' AND HSEStatus<>'CL' AND DueDate::date < current_date;

CREATE OR REPLACE VIEW HSE_ActivePermit_V AS
SELECT HSE_Permit_ID AS HSE_ActivePermit_V_ID, AD_Client_ID, AD_Org_ID, IsActive, DocumentNo, PermitType,
  WorkLocation, WorkSupervisor_ID, StartTime, EndTime,
  Created, CreatedBy, Updated, UpdatedBy
FROM HSE_Permit WHERE IsActive='Y' AND HSEStatus='AC' AND localtimestamp BETWEEN StartTime AND EndTime;

CREATE OR REPLACE VIEW HSE_CertExpiry_V AS
WITH c AS (
  SELECT d.HSE_PersonnelDetail_ID*10+1 AS id, d.AD_Client_ID, d.AD_Org_ID, 'PS' AS src, t.HSE_PersonnelTemplate_ID AS rid,
    t.Name, d.CertificateName, d.CertificateNo, d.CertificateExpiry, NULL::varchar AS PermitType, NULL::varchar AS DocumentNo
  FROM HSE_PersonnelDetail d JOIN HSE_PersonnelTemplate t ON t.HSE_PersonnelTemplate_ID=d.HSE_PersonnelTemplate_ID
  WHERE d.IsActive='Y' AND t.IsActive='Y'
  UNION ALL
  SELECT HSE_Equipment_ID*10+2, AD_Client_ID, AD_Org_ID, 'EQ', HSE_Equipment_ID,
    Name, CertificateName, CertificateNo, CertificateExpiry, NULL, Value
  FROM HSE_Equipment
  WHERE IsActive='Y' AND (IsCertificateRequired='Y' OR CertificateNo IS NOT NULL)
  UNION ALL
  SELECT e.HSE_PermitEquipment_ID*10+3, e.AD_Client_ID, e.AD_Org_ID, 'PE', e.HSE_PermitEquipment_ID,
    e.Name, NULL, e.CertificateNo, e.CertificateExpiry, p.PermitType, p.DocumentNo
  FROM HSE_PermitEquipment e JOIN HSE_Permit p ON p.HSE_Permit_ID=e.HSE_Permit_ID
  WHERE e.IsActive='Y' AND p.IsActive='Y' AND p.HSEStatus NOT IN ('CL','VO','EX') AND e.HSE_Equipment_ID IS NULL
    AND (e.IsCertificateRequired='Y' OR e.CertificateNo IS NOT NULL)
)
SELECT id::numeric(10) AS HSE_CertExpiry_V_ID, AD_Client_ID, AD_Org_ID, 'Y'::char(1) AS IsActive,
  src::varchar(3) AS CertSource, rid::numeric(10) AS Record_ID, Name, CertificateName, CertificateNo,
  CertificateExpiry, (CertificateExpiry::date - current_date)::numeric(10) AS DaysRemaining,
  (CASE WHEN COALESCE(trim(CertificateNo),'')='' THEN 'NC'
        WHEN CertificateExpiry IS NULL THEN 'ND'
        WHEN CertificateExpiry::date < current_date THEN 'EX'
        WHEN CertificateExpiry::date <= current_date+30 THEN 'C30'
        WHEN CertificateExpiry::date <= current_date+90 THEN 'C90'
        ELSE 'OK' END)::varchar(3) AS CertStatus,
  PermitType, DocumentNo,
  current_date::timestamp AS Created, 0::numeric(10) AS CreatedBy,
  current_date::timestamp AS Updated, 0::numeric(10) AS UpdatedBy
FROM c;

COMMIT;
