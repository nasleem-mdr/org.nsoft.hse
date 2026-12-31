-- 1) Bila ada Process_HSE_*_Std: ganti workflow lama dengan versi _Std (dokumen IP kembali ke status awal).
-- 2) Tambahkan node approval pada Process_HSE_* yang belum punya (sesuai Dictionary.FLOWS).
-- 3) Atur posisi node (X = kolom grid, Y = baris).
-- Prasyarat: HSE_Setup sudah pernah dijalankan (responsible dan kolom IsApproved). Aman dijalankan ulang.

BEGIN;
SET LOCAL search_path TO adempiere;

DO $$
DECLARE t text; v_old numeric; v_new numeric;
BEGIN
    FOREACH t IN ARRAY ARRAY['HSE_WorkReference','HSE_HIRA','HSE_JSA','HSE_Permit','HSE_PermitChange','HSE_Incident','HSE_CAPA','HSE_SEO'] LOOP
        SELECT AD_Workflow_ID INTO v_new FROM AD_Workflow WHERE Value = 'Process_' || t || '_Std';
        IF v_new IS NULL THEN
            RAISE NOTICE '% dilewati: Process_%_Std tidak ada', t, t;
            CONTINUE;
        END IF;
        SELECT AD_Workflow_ID INTO v_old FROM AD_Workflow WHERE Value = 'Process_' || t;
        UPDATE AD_Process SET AD_Workflow_ID = v_new WHERE Value = t || '_Workflow';

        IF v_old IS NOT NULL THEN
            DELETE FROM AD_WF_EventAudit WHERE AD_WF_Process_ID IN (SELECT AD_WF_Process_ID FROM AD_WF_Process WHERE AD_Workflow_ID = v_old);
            DELETE FROM AD_WF_ActivityResult WHERE AD_WF_Activity_ID IN (SELECT AD_WF_Activity_ID FROM AD_WF_Activity WHERE AD_Workflow_ID = v_old);
            DELETE FROM AD_WF_Activity WHERE AD_Workflow_ID = v_old;
            DELETE FROM AD_WF_Process WHERE AD_Workflow_ID = v_old;
            UPDATE AD_Workflow SET AD_WF_Node_ID = NULL WHERE AD_Workflow_ID = v_old;
            DELETE FROM AD_WF_NextCondition WHERE AD_WF_NodeNext_ID IN (SELECT x.AD_WF_NodeNext_ID FROM AD_WF_NodeNext x
                JOIN AD_WF_Node n ON n.AD_WF_Node_ID = x.AD_WF_Node_ID WHERE n.AD_Workflow_ID = v_old);
            DELETE FROM AD_WF_NodeNext WHERE AD_WF_Node_ID IN (SELECT AD_WF_Node_ID FROM AD_WF_Node WHERE AD_Workflow_ID = v_old);
            DELETE FROM AD_WF_Node_Trl WHERE AD_WF_Node_ID IN (SELECT AD_WF_Node_ID FROM AD_WF_Node WHERE AD_Workflow_ID = v_old);
            DELETE FROM AD_WF_Node WHERE AD_Workflow_ID = v_old;
            DELETE FROM AD_Workflow_Access WHERE AD_Workflow_ID = v_old;
            DELETE FROM AD_Workflow_Trl WHERE AD_Workflow_ID = v_old;
            DELETE FROM AD_Workflow WHERE AD_Workflow_ID = v_old;
        END IF;

        UPDATE AD_Workflow SET Value = 'Process_' || t, Name = 'Process_' || t WHERE AD_Workflow_ID = v_new;
        UPDATE AD_Workflow_Trl SET Name = 'Process_' || t WHERE AD_Workflow_ID = v_new;

        -- dokumen yang menunggu approval di workflow lama kembali ke status sebelum diajukan
        IF to_regclass(t) IS NOT NULL THEN
            EXECUTE format('UPDATE %s SET DocStatus=''DR'', DocAction=''CO'', ApprovalStep=0, HSEStatus=%L WHERE DocStatus=''IP''',
                t, CASE t WHEN 'HSE_SEO' THEN 'SB' WHEN 'HSE_CAPA' THEN 'IP' WHEN 'HSE_Incident' THEN 'VF' ELSE 'DR' END);
        END IF;
    END LOOP;
END $$;

-- ---------- node approval
CREATE OR REPLACE FUNCTION pg_temp.next_id(tbl text) RETURNS numeric AS $f$
DECLARE r numeric;
BEGIN
    IF EXISTS (SELECT 1 FROM adempiere.AD_SysConfig WHERE Name='SYSTEM_NATIVE_SEQUENCE' AND Value='Y' AND IsActive='Y') THEN
        EXECUTE format('SELECT nextval(%L)', 'adempiere.' || lower(tbl) || '_sq') INTO r;
    ELSE
        SELECT adempiere.nextidfunc(AD_Sequence_ID::integer, 'N') INTO r
          FROM adempiere.AD_Sequence WHERE Name = tbl AND IsTableID = 'Y' AND AD_Client_ID = 0;
    END IF;
    RETURN r;
END $f$ LANGUAGE plpgsql;

DO $$
DECLARE
    f record; a record;
    v_wf numeric; v_prep numeric; v_done numeric; v_col numeric; v_skip numeric; v_resp numeric;
    v_from numeric; v_node numeric; v_next numeric; tpl jsonb;
BEGIN
    FOR f IN SELECT * FROM (VALUES
        ('HSE_WorkReference', '[["HSE_WR_Review","HSE Review","HSE Officer"]]'::jsonb),
        ('HSE_HIRA', '[["HSE_HIRA_Review","HSE Review","HSE Officer"],["HSE_HIRA_Manager","HSE Manager Approval","HSE Manager"]]'),
        ('HSE_JSA', '[["HSE_JSA_Review","HSE Review","HSE Officer"]]'),
        ('HSE_Permit', '[["HSE_PTW_Review","HSE Review","HSE Officer"],["HSE_PTW_Authorize","Authorized Person","HSE Authorized Person"]]'),
        ('HSE_PermitChange', '[["HSE_PTC_Review","HSE Review","HSE Officer"],["HSE_PTC_Authorize","Authorized Person","HSE Authorized Person"]]'),
        ('HSE_Incident', '[["HSE_INC_Close","Closure Approval","HSE Manager"]]'),
        ('HSE_CAPA', '[["HSE_CAPA_Verify","Verification","HSE Officer"]]'),
        ('HSE_SEO', '[["HSE_SEO_QC","QC Review","HSE QC Reviewer"],["HSE_SEO_PIC","PIC Approval","HSE PIC"]]')
    ) AS x(tbl, nodes) LOOP
        SELECT AD_Workflow_ID INTO v_wf FROM AD_Workflow WHERE Value = 'Process_' || f.tbl;
        IF v_wf IS NULL THEN RAISE NOTICE '%: workflow tidak ada, dilewati', f.tbl; CONTINUE; END IF;
        IF EXISTS (SELECT 1 FROM AD_WF_Node WHERE AD_Workflow_ID = v_wf AND Action = 'C') THEN
            RAISE NOTICE '%: sudah ada node approval, dilewati', f.tbl; CONTINUE;
        END IF;

        SELECT AD_WF_Node_ID INTO STRICT v_prep FROM AD_WF_Node
         WHERE AD_Workflow_ID = v_wf AND Action = 'D' AND DocAction = 'PR';
        SELECT AD_WF_Node_ID INTO STRICT v_done FROM AD_WF_Node
         WHERE AD_Workflow_ID = v_wf AND Action = 'D' AND DocAction = 'CO';
        SELECT c.AD_Column_ID INTO STRICT v_col FROM AD_Column c JOIN AD_Table t ON t.AD_Table_ID = c.AD_Table_ID
         WHERE lower(t.TableName) = lower(f.tbl) AND c.ColumnName = 'IsApproved';
        -- contoh baris transisi (menuju Prepare)
        SELECT to_jsonb(x) INTO STRICT tpl FROM AD_WF_NodeNext x
          JOIN AD_WF_Node n ON n.AD_WF_Node_ID = x.AD_WF_Node_ID
         WHERE n.AD_Workflow_ID = v_wf AND n.Action = 'Z' AND x.AD_WF_Next_ID = v_prep;

        -- jalur langsung Prepare -> Complete akan melewati approval
        UPDATE AD_WF_NodeNext SET IsActive = 'N', Updated = now()
         WHERE AD_WF_Node_ID = v_prep AND AD_WF_Next_ID = v_done;

        v_from := v_prep;
        FOR a IN SELECT e->>0 AS val, e->>1 AS nm, e->>2 AS resp
                   FROM jsonb_array_elements(f.nodes) WITH ORDINALITY AS j(e, o) ORDER BY o LOOP
            SELECT MAX(AD_WF_Responsible_ID) INTO v_resp FROM AD_WF_Responsible
             WHERE Name = a.resp AND AD_Client_ID = 0;
            IF v_resp IS NULL THEN RAISE EXCEPTION 'Responsible "%" belum ada: jalankan HSE_Setup', a.resp; END IF;

            v_node := pg_temp.next_id('AD_WF_Node');
            INSERT INTO AD_WF_Node
            SELECT (jsonb_populate_record(n, jsonb_build_object(
                'ad_wf_node_id', v_node, 'ad_wf_node_uu', gen_random_uuid()::text,
                'value', a.val, 'name', a.nm, 'description', NULL, 'help', NULL,
                'action', 'C', 'docaction', NULL, 'ad_column_id', v_col,
                'ad_wf_responsible_id', v_resp, 'entitytype', 'U',
                'created', now(), 'updated', now()))).*
              FROM AD_WF_Node n WHERE n.AD_WF_Node_ID = v_prep;

            INSERT INTO AD_WF_Node_Trl
            SELECT (jsonb_populate_record(l, jsonb_build_object(
                'ad_wf_node_id', v_node, 'ad_wf_node_trl_uu', gen_random_uuid()::text,
                'name', a.nm, 'description', NULL, 'help', NULL, 'istranslated', 'N'))).*
              FROM AD_WF_Node_Trl l WHERE l.AD_WF_Node_ID = v_prep;

            INSERT INTO AD_WF_NodeNext
            SELECT (jsonb_populate_record(NULL::AD_WF_NodeNext, tpl || jsonb_build_object(
                'ad_wf_nodenext_id', pg_temp.next_id('AD_WF_NodeNext'), 'ad_wf_nodenext_uu', gen_random_uuid()::text,
                'ad_wf_node_id', v_from, 'ad_wf_next_id', v_node, 'seqno', 10,
                'isstduserworkflow', 'N', 'isactive', 'Y', 'description', NULL,
                'created', now(), 'updated', now()))).*;
            v_from := v_node;
        END LOOP;

        v_next := pg_temp.next_id('AD_WF_NodeNext');
        INSERT INTO AD_WF_NodeNext
        SELECT (jsonb_populate_record(NULL::AD_WF_NodeNext, tpl || jsonb_build_object(
            'ad_wf_nodenext_id', v_next, 'ad_wf_nodenext_uu', gen_random_uuid()::text,
            'ad_wf_node_id', v_from, 'ad_wf_next_id', v_done, 'seqno', 10,
            'isstduserworkflow', 'N', 'isactive', 'Y', 'description', NULL,
            'created', now(), 'updated', now()))).*;

        -- SEO: QC -> PIC bila bukan Positive Observation, selain itu langsung Complete
        IF f.tbl = 'HSE_SEO' THEN
            SELECT c.AD_Column_ID INTO STRICT v_skip FROM AD_Column c JOIN AD_Table t ON t.AD_Table_ID = c.AD_Table_ID
             WHERE lower(t.TableName) = 'hse_seo' AND c.ColumnName = 'ObservationType';
            SELECT x.AD_WF_Node_ID INTO STRICT v_from FROM AD_WF_NodeNext x
              JOIN AD_WF_Node n ON n.AD_WF_Node_ID = x.AD_WF_Node_ID
             WHERE n.AD_Workflow_ID = v_wf AND n.Value = 'HSE_SEO_QC';

            v_next := pg_temp.next_id('AD_WF_NodeNext');
            INSERT INTO AD_WF_NodeNext
            SELECT (jsonb_populate_record(NULL::AD_WF_NodeNext, tpl || jsonb_build_object(
                'ad_wf_nodenext_id', v_next, 'ad_wf_nodenext_uu', gen_random_uuid()::text,
                'ad_wf_node_id', v_from, 'ad_wf_next_id', v_done, 'seqno', 20,
                'isstduserworkflow', 'N', 'isactive', 'Y', 'description', NULL,
                'created', now(), 'updated', now()))).*;

            INSERT INTO AD_WF_NextCondition (AD_WF_NextCondition_ID, AD_WF_NextCondition_UU, AD_Client_ID, AD_Org_ID,
                IsActive, Created, CreatedBy, Updated, UpdatedBy, AD_WF_NodeNext_ID, SeqNo, AD_Column_ID,
                Operation, Value, AndOr, EntityType)
            SELECT pg_temp.next_id('AD_WF_NextCondition'), gen_random_uuid()::text, x.AD_Client_ID, 0,
                'Y', now(), 100, now(), 100, x.AD_WF_NodeNext_ID, 10, v_skip,
                CASE WHEN x.AD_WF_Next_ID = v_done THEN '==' ELSE '!=' END, 'PO', 'A', 'U'
              FROM AD_WF_NodeNext x WHERE x.AD_WF_Node_ID = v_from AND x.IsActive = 'Y';
        END IF;
    END LOOP;
END $$;

COMMIT;

-- ---------- posisi node
UPDATE adempiere.AD_WF_Node n
SET XPosition = CASE
        WHEN n.Action = 'D' AND n.DocAction = '--' THEN 3   -- DocAuto
        WHEN n.Action = 'C' THEN 3                          -- approval
        ELSE 1                                              -- Start, Prepare, Complete
    END,
    YPosition = CASE
        WHEN n.Action = 'Z' THEN 1                          -- Start
        WHEN n.Action = 'D' AND n.DocAction = '--' THEN 1   -- DocAuto
        WHEN n.Action = 'D' AND n.DocAction = 'PR' THEN 3   -- Prepare
        WHEN n.Action = 'D' AND n.DocAction = 'CO' THEN 5   -- Complete
        WHEN n.Value LIKE 'HSE_HIRA_Manager%'
          OR n.Value LIKE 'HSE_PTW_Authorize%'
          OR n.Value LIKE 'HSE_PTC_Authorize%'
          OR n.Value LIKE 'HSE_SEO_PIC%' THEN 5             -- approval level 2
        ELSE 3                                              -- approval level 1
    END,
    Updated = now()
WHERE n.Action IN ('Z', 'D', 'C')
  AND n.AD_Workflow_ID IN (
        SELECT AD_Workflow_ID FROM adempiere.AD_Workflow
        WHERE Value LIKE 'Process\_HSE\_%'
  );


-- Cek hasil
SELECT p.Value AS proses, w.Value AS workflow, w.IsValid
  FROM adempiere.AD_Process p JOIN adempiere.AD_Workflow w ON w.AD_Workflow_ID = p.AD_Workflow_ID
 WHERE p.Value LIKE 'HSE!_%!_Workflow' ESCAPE '!'
 ORDER BY 1;

-- Cek posisi node
SELECT w.Value AS workflow, n.Value AS node, n.XPosition, n.YPosition
  FROM adempiere.AD_WF_Node n JOIN adempiere.AD_Workflow w ON w.AD_Workflow_ID = n.AD_Workflow_ID
 WHERE w.Value LIKE 'Process\_HSE\_%'
 ORDER BY w.Value, n.YPosition, n.XPosition;
