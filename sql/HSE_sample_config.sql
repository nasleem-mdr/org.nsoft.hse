-- Konfigurasi awal HSE: Risk Matrix 5x5, Approval Matrix, Checklist Template.
-- Prasyarat: HSE_Setup sudah dijalankan. !! Menghapus dulu Risk Matrix, Approval Matrix, dan Checklist Template client ini.
-- Jalankan: psql -U adempiere -d idempiere -v ON_ERROR_STOP=1 -f HSE_sample_config.sql
-- Nilai di bawah hanya CONTOH: tinjau bersama tim HSE.

BEGIN;
SET LOCAL search_path TO adempiere;

CREATE OR REPLACE FUNCTION pg_temp.hse_id(p_table text) RETURNS numeric AS $f$
DECLARE v_seq integer;
BEGIN
    SELECT AD_Sequence_ID INTO v_seq FROM AD_Sequence WHERE Name = p_table AND IsTableID = 'Y';
    IF v_seq IS NULL THEN
        RAISE EXCEPTION 'Sequence % belum ada: jalankan HSE_Setup dulu', p_table;
    END IF;
    RETURN nextidfunc(v_seq, 'N');
END $f$ LANGUAGE plpgsql;

DO $$
DECLARE
    -- SESUAIKAN
    v_client  numeric := 11;
    v_user    numeric := 100;
    v_role    text    := 'GardenWorld Admin';  -- nama role approver

    v_org     numeric := 0;  -- * (berlaku untuk semua organisasi)
    v_role_id numeric;
BEGIN
    SELECT AD_Role_ID INTO v_role_id FROM AD_Role WHERE Name = v_role AND AD_Client_ID = v_client;
    IF v_role_id IS NULL THEN
        RAISE EXCEPTION 'Role "%" tidak ditemukan pada client %', v_role, v_client;
    END IF;

    -- RESET konfigurasi HSE milik client ini
    DELETE FROM HSE_ChecklistTemplate WHERE AD_Client_ID = v_client;
    -- template yang sudah dipakai unit alat / permit tidak dihapus
    DELETE FROM HSE_EquipmentTemplate t WHERE t.AD_Client_ID = v_client
        AND NOT EXISTS (SELECT 1 FROM HSE_Equipment u WHERE u.HSE_EquipmentTemplate_ID = t.HSE_EquipmentTemplate_ID)
        AND NOT EXISTS (SELECT 1 FROM HSE_PermitEquipment e WHERE e.HSE_EquipmentTemplate_ID = t.HSE_EquipmentTemplate_ID);
    DELETE FROM HSE_ApprovalMatrix WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_RiskMatrix WHERE AD_Client_ID = v_client;

    -- 1. Risk Matrix 5x5: skor = likelihood x severity
    --    <=4 Low, <=9 Medium, <=16 High, >16 Extreme; acceptable jika skor <=9
    INSERT INTO HSE_RiskMatrix (HSE_RiskMatrix_ID, HSE_RiskMatrix_UU, AD_Client_ID, AD_Org_ID, CreatedBy, UpdatedBy,
        Likelihood, Severity, RiskLevel, IsAcceptable)
    SELECT pg_temp.hse_id('HSE_RiskMatrix'), generate_uuid(), v_client, v_org, v_user, v_user, l, s,
        CASE WHEN l * s <= 4 THEN 'L' WHEN l * s <= 9 THEN 'M' WHEN l * s <= 16 THEN 'H' ELSE 'E' END,
        CASE WHEN l * s <= 9 THEN 'Y' ELSE 'N' END
    FROM generate_series(1, 5) l CROSS JOIN generate_series(1, 5) s
    WHERE NOT EXISTS (SELECT 1 FROM HSE_RiskMatrix m WHERE m.AD_Client_ID = v_client AND m.AD_Org_ID = v_org
        AND m.Likelihood = l AND m.Severity = s);

    -- 2. Approval Matrix: approval dokumen diatur lewat role workflow (menu Set Role Workflow).
    --    Matriks dipakai untuk revalidasi permit (Suspended -> Active) dan pembatasan per PermitType.
    INSERT INTO HSE_ApprovalMatrix (HSE_ApprovalMatrix_ID, HSE_ApprovalMatrix_UU, AD_Client_ID, AD_Org_ID,
        CreatedBy, UpdatedBy, HSETable, ToStatus, AD_Role_ID)
    SELECT pg_temp.hse_id('HSE_ApprovalMatrix'), generate_uuid(), v_client, v_org, v_user, v_user,
        x.tbl, x.st, v_role_id
    FROM (VALUES ('HSE_Permit', 'AC')) AS x(tbl, st)
    WHERE NOT EXISTS (SELECT 1 FROM HSE_ApprovalMatrix m WHERE m.AD_Client_ID = v_client AND m.AD_Org_ID = v_org
        AND m.HSETable = x.tbl AND m.ToStatus = x.st AND m.PermitType IS NULL AND m.AD_Role_ID = v_role_id);

    -- 3. Checklist Template per Permit Type
    INSERT INTO HSE_ChecklistTemplate (HSE_ChecklistTemplate_ID, HSE_ChecklistTemplate_UU, AD_Client_ID, AD_Org_ID,
        CreatedBy, UpdatedBy, PermitType, SeqNo, Name, IsMandatory)
    SELECT pg_temp.hse_id('HSE_ChecklistTemplate'), generate_uuid(), v_client, v_org, v_user, v_user,
        x.ptype, x.seqno, x.name, 'Y'
    FROM (VALUES
        ('HW', 10, 'Area bebas material mudah terbakar'), ('HW', 20, 'APAR siap di lokasi'), ('HW', 30, 'Fire watch ditunjuk'),
        ('CW', 10, 'JSA / briefing sudah dilakukan'), ('CW', 20, 'APD sesuai pekerjaan'), ('CW', 30, 'Area kerja diberi rambu'),
        ('WH', 10, 'Full body harness diperiksa'), ('WH', 20, 'Anchor point / lifeline aman'), ('WH', 30, 'Scaffolding / tangga layak pakai'),
        ('CS', 10, 'Gas test dilakukan dan aman'), ('CS', 20, 'Ventilasi memadai'), ('CS', 30, 'Attendant dan rencana rescue siap'),
        ('EL', 10, 'Sumber energi diisolasi'), ('EL', 20, 'LOTO terpasang'), ('EL', 30, 'Uji nol tegangan dilakukan'),
        ('EX', 10, 'Utilitas bawah tanah diperiksa'), ('EX', 20, 'Dinding galian diamankan'), ('EX', 30, 'Barikade dan akses keluar tersedia'),
        ('LF', 10, 'Sertifikat alat angkat dan operator berlaku'), ('LF', 20, 'Sling dan shackle diperiksa'), ('LF', 30, 'Area angkat disterilkan'),
        ('GW', 10, 'JSA / briefing sudah dilakukan'), ('GW', 20, 'APD sesuai pekerjaan'), ('GW', 30, 'Kontak darurat diketahui tim')
    ) AS x(ptype, seqno, name)
    WHERE NOT EXISTS (SELECT 1 FROM HSE_ChecklistTemplate t WHERE t.AD_Client_ID = v_client AND t.AD_Org_ID = v_org
        AND t.PermitType = x.ptype AND t.SeqNo = x.seqno);

    -- 4. Equipment Template per Permit Type
    INSERT INTO HSE_EquipmentTemplate (HSE_EquipmentTemplate_ID, HSE_EquipmentTemplate_UU, AD_Client_ID, AD_Org_ID,
        CreatedBy, UpdatedBy, PermitType, SeqNo, Name, IsCertificateRequired)
    SELECT pg_temp.hse_id('HSE_EquipmentTemplate'), generate_uuid(), v_client, v_org, v_user, v_user,
        x.ptype, x.seqno, x.name, x.cert
    FROM (VALUES
        ('HW', 10, 'Mesin las', 'Y'), ('HW', 20, 'APAR', 'Y'), ('HW', 30, 'Gerinda tangan', 'N'),
        ('WH', 10, 'Full body harness', 'Y'), ('WH', 20, 'Scaffolding', 'Y'),
        ('CS', 10, 'Gas detector', 'Y'), ('CS', 20, 'Blower ventilasi', 'N'),
        ('EL', 10, 'Voltage tester', 'Y'), ('EX', 10, 'Excavator', 'Y'),
        ('LF', 10, 'Crane / hoist', 'Y'), ('LF', 20, 'Sling dan shackle', 'Y')
    ) AS x(ptype, seqno, name, cert)
    WHERE NOT EXISTS (SELECT 1 FROM HSE_EquipmentTemplate t WHERE t.AD_Client_ID = v_client AND t.AD_Org_ID = v_org
        AND t.PermitType = x.ptype AND t.Name = x.name);
END $$;

COMMIT;
