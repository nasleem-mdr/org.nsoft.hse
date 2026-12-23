-- Menambah item APD ke Checklist Template. Tidak menghapus data; aman diulang.
-- Item dilewati bila jenis permit itu sudah punya item yang memuat kata kuncinya.
-- Daftar APD hanya CONTOH: tinjau bersama tim HSE.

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
    v_client numeric := 11;
    v_user   numeric := 100;
    r        record;
BEGIN
    FOR r IN
        SELECT * FROM (VALUES
            ('HW','helm','APD: safety helmet'), ('HW','sepatu','APD: sepatu safety'), ('HW','kedok','APD: kedok las / face shield'), ('HW','sarung','APD: sarung tangan kulit'),
            ('CW','helm','APD: safety helmet'), ('CW','sepatu','APD: sepatu safety'), ('CW','goggle','APD: safety goggles'), ('CW','sarung','APD: sarung tangan'),
            ('WH','helm','APD: safety helmet dengan chin strap'), ('WH','sepatu','APD: sepatu safety'), ('WH','harness','APD: full body harness dipakai'),
            ('CS','helm','APD: safety helmet'), ('CS','sepatu','APD: sepatu safety'), ('CS','respirator','APD: respirator / SCBA sesuai hasil gas test'),
            ('EL','helm','APD: safety helmet'), ('EL','sepatu','APD: sepatu safety isolasi'), ('EL','sarung','APD: sarung tangan isolasi'), ('EL','face shield','APD: face shield arc flash'),
            ('EX','helm','APD: safety helmet'), ('EX','sepatu','APD: sepatu safety'), ('EX','rompi','APD: rompi reflektif'),
            ('LF','helm','APD: safety helmet'), ('LF','sepatu','APD: sepatu safety'), ('LF','sarung','APD: sarung tangan'), ('LF','rompi','APD: rompi reflektif'),
            ('GW','helm','APD: safety helmet'), ('GW','sepatu','APD: sepatu safety'), ('GW','goggle','APD: safety goggles')
        ) AS x(ptype, keyword, name)
    LOOP
        INSERT INTO HSE_ChecklistTemplate (HSE_ChecklistTemplate_ID, HSE_ChecklistTemplate_UU, AD_Client_ID, AD_Org_ID,
            CreatedBy, UpdatedBy, PermitType, SeqNo, Name, IsMandatory)
        SELECT pg_temp.hse_id('HSE_ChecklistTemplate'), generate_uuid(), v_client, 0, v_user, v_user, r.ptype,
            (SELECT COALESCE(MAX(SeqNo), 0) + 10 FROM HSE_ChecklistTemplate
                WHERE AD_Client_ID = v_client AND PermitType = r.ptype),
            r.name, 'Y'
        WHERE NOT EXISTS (SELECT 1 FROM HSE_ChecklistTemplate t WHERE t.AD_Client_ID = v_client
            AND t.PermitType = r.ptype AND t.Name ILIKE '%' || r.keyword || '%');
    END LOOP;
END $$;

COMMIT;
