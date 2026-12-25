-- Data contoh HSE: Work Reference, HIRA + Line, Permit + Line, SEO.
-- Prasyarat: tabel HSE sudah ada DAN proses HSE_Setup sudah dijalankan (untuk sequence ID).
-- Jalankan: psql -U adempiere -d idempiere -v ON_ERROR_STOP=1 -f HSE_sample_data.sql
-- !! Menghapus dulu SEMUA transaksi HSE client ini. HANYA untuk database development/UAT. SQL langsung tidak melewati validasi model.

BEGIN;
SET LOCAL search_path TO adempiere;

-- ID diambil dari sequence tabel iDempiere supaya tidak bentrok dengan input dari UI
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
    -- SESUAIKAN (default: GardenWorld)
    v_client   numeric := 11;
    v_org      numeric := 11;
    v_user     numeric := 101;  -- pembuat / pengaju
    v_approver numeric := 100;  -- approver (harus beda dengan pembuat)

    v_wr1 numeric; v_wr2 numeric; v_hira numeric; v_permit numeric; v_wr3 numeric; v_hira2 numeric;
BEGIN
    IF NOT EXISTS (SELECT 1 FROM AD_Org WHERE AD_Org_ID = v_org) THEN
        RAISE EXCEPTION 'Organisasi % tidak ditemukan', v_org;
    END IF;
    -- RESET: hapus SEMUA transaksi HSE milik client ini
    DELETE FROM AD_WF_EventAudit WHERE AD_Table_ID IN (SELECT AD_Table_ID FROM AD_Table WHERE upper(TableName) LIKE 'HSE\_%') AND AD_Client_ID = v_client;
    DELETE FROM AD_WF_ActivityResult WHERE AD_WF_Activity_ID IN (SELECT AD_WF_Activity_ID FROM AD_WF_Activity WHERE AD_Table_ID IN (SELECT AD_Table_ID FROM AD_Table WHERE upper(TableName) LIKE 'HSE\_%') AND AD_Client_ID = v_client);
    DELETE FROM AD_WF_Activity WHERE AD_Table_ID IN (SELECT AD_Table_ID FROM AD_Table WHERE upper(TableName) LIKE 'HSE\_%') AND AD_Client_ID = v_client;
    DELETE FROM AD_WF_Process WHERE AD_Table_ID IN (SELECT AD_Table_ID FROM AD_Table WHERE upper(TableName) LIKE 'HSE\_%') AND AD_Client_ID = v_client;
    DELETE FROM HSE_StatusHistory WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_CAPAAction WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_CAPA WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_IncidentInvestigation WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_IncidentPerson WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_IncidentEquipment WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_IncidentChecklist WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_IncidentHIRAReview WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_Incident WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_SEO WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_PermitChangeLine WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_PermitMonitor WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_PermitLine WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_PermitEquipment WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_PermitPersonnel WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_PermitChange WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_Permit WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_HIRALine WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_HIRA WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_ManHours WHERE AD_Client_ID = v_client;
    DELETE FROM HSE_WorkReference WHERE AD_Client_ID = v_client;

    -- 1. Work Reference
    v_wr1 := pg_temp.hse_id('HSE_WorkReference');
    v_wr2 := pg_temp.hse_id('HSE_WorkReference');
    INSERT INTO HSE_WorkReference (HSE_WorkReference_ID, HSE_WorkReference_UU, AD_Client_ID, AD_Org_ID,
        CreatedBy, UpdatedBy, DocumentNo, DateDoc, SourceType, WorkLocation, Description, StartDate, EndDate,
        HSEStatus, DocStatus, DocAction, Processed, ApprovalStep)
    VALUES
        (v_wr1, generate_uuid(), v_client, v_org, v_user, v_user, 'WR-SAMPLE-001', current_date, 'MN',
         'Workshop A', 'Perbaikan struktur rangka atap (pengelasan)', current_date, current_date + 7, 'AP', 'CO', 'CL', 'Y', 1),
        (v_wr2, generate_uuid(), v_client, v_org, v_user, v_user, 'WR-SAMPLE-002', current_date, 'IN',
         'Gudang B', 'Penggantian lampu gudang di ketinggian', current_date, current_date + 3, 'DR', 'DR', 'CO', 'N', 0);

    -- 2. HIRA (Approved) + detail bahaya
    v_hira := pg_temp.hse_id('HSE_HIRA');
    INSERT INTO HSE_HIRA (HSE_HIRA_ID, HSE_HIRA_UU, AD_Client_ID, AD_Org_ID, CreatedBy, UpdatedBy,
        DocumentNo, DateDoc, HSEStatus, Name, Activity, WorkLocation, HSE_WorkReference_ID, Owner_ID,
        RevisionNo, ApprovedBy_ID, DateApproved, DocStatus, DocAction, Processed, ApprovalStep)
    VALUES (v_hira, generate_uuid(), v_client, v_org, v_user, v_user, 'HIRA-SAMPLE-001', current_date, 'AP',
        'Pengelasan rangka atap', 'Pekerjaan panas di ketinggian', 'Workshop A', v_wr1, v_user,
        0, v_approver, now(), 'CO', 'CL', 'Y', 2);

    INSERT INTO HSE_HIRALine (HSE_HIRALine_ID, HSE_HIRALine_UU, AD_Client_ID, AD_Org_ID, CreatedBy, UpdatedBy,
        HSE_HIRA_ID, SeqNo, WorkStep, Hazard, Consequence, ExistingControl, Likelihood, Severity, InitialRisk,
        ControlMeasure, ControlType, PIC_ID, DueDate, ResidualLikelihood, ResidualSeverity, ResidualRisk,
        IsResidualAcceptable)
    SELECT pg_temp.hse_id('HSE_HIRALine'), generate_uuid(), v_client, v_org, v_user, v_user,
        v_hira, x.seqno, x.step, x.hazard, x.effect, x.existing, x.l, x.s, x.risk,
        x.control, x.ctype, v_user, current_date, x.rl, x.rs, x.rrisk, 'Y'
    FROM (VALUES
        (10, 'Persiapan area', 'Material mudah terbakar di sekitar', 'Kebakaran', 'APAR tersedia', 4, 4, 'H',
             'Bersihkan radius 11 m, fire watch', 'AD', 2, 4, 'M'),
        (20, 'Naik ke rangka atap', 'Jatuh dari ketinggian', 'Cedera berat / fatal', 'Tangga', 4, 5, 'E',
             'Scaffolding, full body harness, lifeline', 'EN', 2, 4, 'M'),
        (30, 'Proses pengelasan', 'Percikan dan asap las', 'Luka bakar, gangguan napas', 'Masker las', 3, 3, 'M',
             'APD las lengkap dan ventilasi', 'PP', 1, 3, 'L')
    ) AS x(seqno, step, hazard, effect, existing, l, s, risk, control, ctype, rl, rs, rrisk);

    -- 2b. HIRA Lifting Material (Approved). PIC_ID diisi v_user; jabatan PIC ditulis di ControlMeasure.
    v_wr3 := pg_temp.hse_id('HSE_WorkReference');
    INSERT INTO HSE_WorkReference (HSE_WorkReference_ID, HSE_WorkReference_UU, AD_Client_ID, AD_Org_ID,
        CreatedBy, UpdatedBy, DocumentNo, DateDoc, SourceType, WorkLocation, Description, StartDate, EndDate,
        HSEStatus, DocStatus, DocAction, Processed, ApprovalStep)
    VALUES (v_wr3, generate_uuid(), v_client, v_org, v_user, v_user, 'WR-SAMPLE-003', current_date, 'MN',
        'Area Lifting', 'Pengangkatan material dengan crane', current_date, current_date + 7, 'AP', 'CO', 'CL', 'Y', 1);

    v_hira2 := pg_temp.hse_id('HSE_HIRA');
    INSERT INTO HSE_HIRA (HSE_HIRA_ID, HSE_HIRA_UU, AD_Client_ID, AD_Org_ID, CreatedBy, UpdatedBy,
        DocumentNo, DateDoc, HSEStatus, Name, Activity, WorkLocation, HSE_WorkReference_ID, Owner_ID,
        RevisionNo, ApprovedBy_ID, DateApproved, DocStatus, DocAction, Processed, ApprovalStep)
    VALUES (v_hira2, generate_uuid(), v_client, v_org, v_user, v_user, 'HIRA-SAMPLE-002', current_date, 'AP',
        'Lifting Material', 'Pengangkatan dan pemindahan material dengan crane', 'Area Lifting', v_wr3, v_user,
        0, v_approver, now(), 'CO', 'CL', 'Y', 2);

    -- Risk: <=4 Low, <=9 Medium, <=16 High, >16 Extreme; acceptable jika <=9 (sama dengan HSE_sample_config.sql)
    INSERT INTO HSE_HIRALine (HSE_HIRALine_ID, HSE_HIRALine_UU, AD_Client_ID, AD_Org_ID, CreatedBy, UpdatedBy,
        HSE_HIRA_ID, SeqNo, WorkStep, Hazard, Consequence, ExistingControl, Likelihood, Severity, InitialRisk,
        ControlMeasure, ControlType, PIC_ID, DueDate, ResidualLikelihood, ResidualSeverity, ResidualRisk,
        IsResidualAcceptable)
    SELECT pg_temp.hse_id('HSE_HIRALine'), generate_uuid(), v_client, v_org, v_user, v_user,
        v_hira2, x.seqno, x.step, x.hazard, x.effect, x.existing, x.l, x.s,
        CASE WHEN x.l * x.s <= 4 THEN 'L' WHEN x.l * x.s <= 9 THEN 'M' WHEN x.l * x.s <= 16 THEN 'H' ELSE 'E' END,
        x.control, x.ctype, v_user, current_date, x.rl, x.rs,
        CASE WHEN x.rl * x.rs <= 4 THEN 'L' WHEN x.rl * x.rs <= 9 THEN 'M' WHEN x.rl * x.rs <= 16 THEN 'H' ELSE 'E' END,
        CASE WHEN x.rl * x.rs <= 9 THEN 'Y' ELSE 'N' END
    FROM (VALUES
        (10, 'Persiapan & Pre-Use Inspection Area Kerja',
             'Permukaan tanah tidak rata/lembek, kabel udara (overhead power line), angin kencang, akses sempit',
             'Crane amblas/tumbang, tersengat listrik tegangan tinggi, tabrakan',
             5, 3, 'Site survey awal & pengecekan cuaca harian', 'EN',
             'Pasang barricade & rambu overhead line, gunakan ground mat/pelat landasan, hentikan lift jika angin melebihi batas aman. PIC: HSE Officer / Lift Supervisor',
             5, 1),
        (20, 'Inspeksi Crane & Alat Bantu Angkat (Rigging)',
             'Wire rope aus/kinking, hook latch rusak, sling sobek, rem/sensor LMI gagal',
             'Beban jatuh mendadak, tali putus, kegagalan mekanis saat mengangkat',
             5, 3, 'Daily checklist operator & sertifikat laik operasi (SILO/SIA)', 'AD',
             'Quarantine & tag out alat reject, verifikasi load chart & sertifikasi rigging sebelum lift. PIC: Operator Crane & Rigger',
             4, 1),
        (30, 'Mobilisasi & Set-Up (Outrigger & Leveling)',
             'Outrigger tidak penuh/tanpa cribbing, posisi dekat galian/parit, manuver tanpa spotter',
             'Crane terguling, kaki penopang selip, menabrak fasilitas sekitar',
             5, 3, 'Penempatan cribbing standar & pendampingan spotter', 'EN',
             'Hitung bearing pressure, gunakan level indicator digital/manual, jaga jarak aman dari trench. PIC: Operator Crane',
             4, 1),
        (40, 'Rigging & Pengikatan Material',
             'Sudut sling terlalu landai, center of gravity tidak seimbang, tepi tajam memotong sling',
             'Beban tergelincir/miring, sling putus, cedera terjepit tangan',
             4, 3, 'Penggunaan softener/pelindung sudut & tag line', 'AD',
             'Terapkan lifting plan, gunakan shackle berulir/pin aman, larang posisi tangan di titik jepit. PIC: Rigger',
             3, 1),
        (50, 'Trial Lift & Pengangkatan Awal (Lift Off)',
             'Beban melebihi SWL, shock loading, swing mendadak, komunikasi sinyal tidak seragam',
             'Tipping, kerusakan struktur crane, beban menghantam pekerja',
             5, 3, 'Toolbox meeting & komunikasi radio/hand signal', 'AD',
             'Lakukan lift 10-30 cm untuk cek keseimbangan & rem, tetapkan 1 signalman utama. PIC: Rigger / Signalman',
             4, 1),
        (60, 'Pemindahan (Slewing & Traveling)',
             'Pendulum effect/ayunan beban, pekerja masuk exclusion zone, blind spot',
             'Tertabrak/tertimpa beban ayun, kerusakan material & properti',
             5, 3, 'Exclusion zone & tag line pengendali', 'AD',
             'Gunakan minimal 2 tag line (tanpa melilit ke tubuh), stop work authority aktif jika ada intrusi. PIC: Lift Supervisor',
             4, 1),
        (70, 'Penurunan (Lowering) & Pelepasan Beban',
             'Penempatan di stacking tidak rata, jari terjepit saat melepas hook, snap-back',
             'Beban roboh/jatuh saat dilepas, amputasi/luka robek jari',
             4, 3, 'Penyiapan dunnage/ganjal kayu & APD sarung tangan', 'PP',
             'Gunakan push/pull stick untuk melepas hook, pastikan load stabil sebelum unrigging. PIC: Rigger',
             3, 1),
        (80, 'Demobilisasi, Parkir & Post-Lift Check',
             'Boom tidak diturunkan/dikunci, key dibiarkan di kabin, area tidak dirapikan',
             'Penggunaan crane tidak sah, wind load pada boom, tersandung',
             3, 2, 'Prosedur shutdown & logbook harian', 'AD',
             'Terapkan LOTO/cabut kunci, simpan rigging di rak khusus, catat anomali di logbook. PIC: Operator Crane',
             2, 1)
    ) AS x(seqno, step, hazard, effect, s, l, existing, ctype, control, rs, rl);

    -- 3. Permit (Draft, supaya alur approval bisa diuji) + checklist
    v_permit := pg_temp.hse_id('HSE_Permit');
    INSERT INTO HSE_Permit (HSE_Permit_ID, HSE_Permit_UU, AD_Client_ID, AD_Org_ID, CreatedBy, UpdatedBy,
        DocumentNo, DateDoc, HSEStatus, PermitType, HSE_WorkReference_ID, HSE_HIRA_ID, Description, WorkLocation,
        Requester_ID, WorkSupervisor_ID, StartTime, EndTime, PPE, EmergencyPlan, IsWorkAreaChecked)
    VALUES (v_permit, generate_uuid(), v_client, v_org, v_user, v_user, 'PTW-SAMPLE-001', current_date, 'DR',
        'HW', v_wr1, v_hira, 'Pengelasan rangka atap Workshop A', 'Workshop A', v_user, v_user,
        localtimestamp, localtimestamp + interval '7 days',
        'Helm, kedok las, sarung tangan kulit, harness', 'Titik kumpul di halaman depan; APAR CO2', 'N');

    INSERT INTO HSE_PermitLine (HSE_PermitLine_ID, HSE_PermitLine_UU, AD_Client_ID, AD_Org_ID, CreatedBy, UpdatedBy,
        HSE_Permit_ID, SeqNo, Name, IsMandatory, IsChecked)
    SELECT pg_temp.hse_id('HSE_PermitLine'), generate_uuid(), v_client, v_org, v_user, v_user,
        v_permit, x.seqno, x.name, x.mandatory, 'N'
    FROM (VALUES
        (10, 'Area bebas material mudah terbakar', 'Y'),
        (20, 'APAR siap di lokasi', 'Y'),
        (30, 'Fire watch ditunjuk', 'Y'),
        (40, 'Harness dan lifeline diperiksa', 'Y'),
        (50, 'Rambu peringatan dipasang', 'N')
    ) AS x(seqno, name, mandatory);

    INSERT INTO HSE_PermitEquipment (HSE_PermitEquipment_ID, HSE_PermitEquipment_UU, AD_Client_ID, AD_Org_ID,
        CreatedBy, UpdatedBy, HSE_Permit_ID, SeqNo, Name, IsCertificateRequired, IsCertified, CertificateNo, CertificateExpiry)
    SELECT pg_temp.hse_id('HSE_PermitEquipment'), generate_uuid(), v_client, v_org, v_user, v_user,
        v_permit, x.seqno, x.name, x.req, x.done, x.certno, x.expiry
    FROM (VALUES
        (10, 'Mesin las', 'Y', 'Y', 'CERT-LAS-001', current_date + 180),
        (20, 'APAR', 'Y', 'Y', 'CERT-APAR-001', current_date + 90),
        (30, 'Gerinda tangan', 'N', 'N', NULL, NULL::date)
    ) AS x(seqno, name, req, done, certno, expiry);

    -- 4. SEO
    INSERT INTO HSE_SEO (HSE_SEO_ID, HSE_SEO_UU, AD_Client_ID, AD_Org_ID, CreatedBy, UpdatedBy,
        DocumentNo, DateDoc, HSEStatus, Reporter_ID, EventDate, ObservationType, Category, WorkLocation,
        Description, ImmediateAction)
    VALUES
        (pg_temp.hse_id('HSE_SEO'), generate_uuid(), v_client, v_org, v_user, v_user, 'SEO-SAMPLE-001',
         current_date, 'SB', v_user, localtimestamp, 'UC', 'EL', 'Gudang B',
         'Kabel panel terkelupas dekat jalur forklift', 'Area diberi barikade'),
        (pg_temp.hse_id('HSE_SEO'), generate_uuid(), v_client, v_org, v_user, v_user, 'SEO-SAMPLE-002',
         current_date, 'SB', v_user, localtimestamp, 'UA', 'PP', 'Workshop A',
         'Pekerja menggerinda tanpa face shield', 'Ditegur dan diberi face shield'),
        (pg_temp.hse_id('HSE_SEO'), generate_uuid(), v_client, v_org, v_user, v_user, 'SEO-SAMPLE-003',
         current_date, 'SB', v_user, localtimestamp, 'PO', 'HK', 'Workshop A',
         'Tim membersihkan area sebelum pekerjaan panas', NULL);

    RAISE NOTICE 'Data contoh HSE berhasil dibuat';
END $$;

COMMIT;
