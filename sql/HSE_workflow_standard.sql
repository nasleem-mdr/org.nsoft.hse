-- Ganti workflow approval buatan HSE Setup dengan versi _Std (dinamai ulang Process_HSE_*).
-- Aman dijalankan ulang: dokumen tanpa Process_<tabel>_Std dilewati (NOTICE), tidak dihapus/diubah.
-- Script ini TIDAK membuat workflow _Std.
-- Posisi node di Workflow Editor: X = nomor kolom grid, Y = nomor baris (bukan pixel).
-- Berlaku untuk semua workflow Process_HSE_* (termasuk _Std).
-- Sengaja di luar transaksi di bawah: kalau penggantian workflow gagal/rollback, posisi tetap ter-update.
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

COMMIT;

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