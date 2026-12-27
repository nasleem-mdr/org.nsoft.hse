-- Data contoh HSE_PersonnelTemplate (satu per user) + HSE_PersonnelDetail (satu per sertifikat).
-- Prasyarat: tabel HSE sudah ada dan proses HSE_Setup sudah dijalankan.
-- Jalankan: psql -U adempiere -d idempiere -v ON_ERROR_STOP=1 -f HSE_sample_personnel_template.sql
-- AD_User dicari berdasarkan Name; jika belum ada, dibuat baru (tanpa password/role).
-- SQL langsung tidak melewati validasi model. Aman dijalankan ulang.

BEGIN;
SET LOCAL search_path TO adempiere;

CREATE OR REPLACE FUNCTION pg_temp.hse_id(p_table text) RETURNS numeric AS $f$
DECLARE v_seq integer;
BEGIN
    SELECT AD_Sequence_ID INTO v_seq FROM AD_Sequence WHERE Name = p_table AND IsTableID = 'Y';
    IF v_seq IS NULL THEN
        RAISE EXCEPTION 'Sequence % tidak ditemukan', p_table;
    END IF;
    RETURN nextidfunc(v_seq, 'N');
END $f$ LANGUAGE plpgsql;

DO $$
DECLARE
    -- SESUAIKAN (default: GardenWorld)
    v_client     numeric := 11;
    v_org        numeric := 11;
    v_created_by numeric := 101;

    r record;
    v_user numeric;
    v_header numeric;
BEGIN
    FOR r IN
        SELECT * FROM (VALUES
            ('Rendra Agung',    'SIO',               '001/SIO/2026',  DATE '2027-07-30'),
            ('Tumijan',         'SIM B1',            '21700000000',   DATE '2027-02-28'),
            ('Sumarno',         'SIO',               '002/SIO/2026',  DATE '2027-10-20'),
            ('Eko Susanto',     'Rigger',            '001/RIG/2026',  DATE '2027-10-10'),
            ('Fandi Traswita',  'Tehnik K3 Listrik', '002/TK3L/2026', DATE '2027-07-23'),
            ('Hafidz',          'AK3U',              '001/AK3U/2026', DATE '2027-11-20')
        ) AS t(name, cert_name, cert_no, expiry)
    LOOP
        SELECT MIN(AD_User_ID) INTO v_user
          FROM AD_User
         WHERE AD_Client_ID = v_client AND IsActive = 'Y' AND lower(Name) = lower(r.name);

        IF v_user IS NULL THEN
            v_user := pg_temp.hse_id('AD_User');
            INSERT INTO AD_User (AD_User_ID, AD_User_UU, AD_Client_ID, AD_Org_ID,
                CreatedBy, UpdatedBy, Value, Name, NotificationType)
            VALUES (v_user, generate_uuid(), v_client, 0,
                v_created_by, v_created_by, r.name, r.name, 'N');
        END IF;

        SELECT MIN(HSE_PersonnelTemplate_ID) INTO v_header
          FROM HSE_PersonnelTemplate
         WHERE AD_Client_ID = v_client AND AD_User_ID = v_user AND IsActive = 'Y';

        IF v_header IS NULL THEN
            v_header := pg_temp.hse_id('HSE_PersonnelTemplate');
            INSERT INTO HSE_PersonnelTemplate (HSE_PersonnelTemplate_ID, HSE_PersonnelTemplate_UU,
                AD_Client_ID, AD_Org_ID, CreatedBy, UpdatedBy, AD_User_ID, Name)
            VALUES (v_header, generate_uuid(), v_client, v_org, v_created_by, v_created_by, v_user, r.name);
        END IF;

        IF NOT EXISTS (SELECT 1 FROM HSE_PersonnelDetail
                        WHERE HSE_PersonnelTemplate_ID = v_header AND IsActive = 'Y'
                          AND COALESCE(CertificateName,'') = r.cert_name
                          AND COALESCE(CertificateNo,'') = r.cert_no) THEN
            INSERT INTO HSE_PersonnelDetail (HSE_PersonnelDetail_ID, HSE_PersonnelDetail_UU,
                AD_Client_ID, AD_Org_ID, CreatedBy, UpdatedBy,
                HSE_PersonnelTemplate_ID, CertificateName, CertificateNo, CertificateExpiry)
            VALUES (pg_temp.hse_id('HSE_PersonnelDetail'), generate_uuid(),
                v_client, v_org, v_created_by, v_created_by,
                v_header, r.cert_name, r.cert_no, r.expiry);
        END IF;
    END LOOP;
END $$;

COMMIT;
