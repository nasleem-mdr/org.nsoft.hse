-- Hapus workflow approval buatan HSE Setup, ganti dengan versi _Std (dinamai ulang Process_HSE_*).
-- Prasyarat: HSE_workflow_standard.sql sudah dijalankan. Deploy juga patch Java hse-standard-workflow.
BEGIN;
SET LOCAL search_path TO adempiere;

DO $$
DECLARE t text; v_old numeric; v_new numeric;
BEGIN
    FOREACH t IN ARRAY ARRAY['HSE_WorkReference','HSE_HIRA','HSE_Permit','HSE_Incident','HSE_CAPA','HSE_SEO'] LOOP
        SELECT AD_Workflow_ID INTO v_new FROM AD_Workflow WHERE Value = 'Process_' || t || '_Std';
        IF v_new IS NULL THEN
            RAISE EXCEPTION 'Process_%_Std tidak ada: jalankan HSE_workflow_standard.sql dulu', t;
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
    END LOOP;
END $$;

-- Dokumen yang sedang menunggu approval dikembalikan ke Draft
UPDATE HSE_WorkReference SET DocStatus='DR', DocAction='CO', ApprovalStep=0, HSEStatus='DR' WHERE DocStatus='IP';
UPDATE HSE_HIRA     SET DocStatus='DR', DocAction='CO', ApprovalStep=0, HSEStatus='DR' WHERE DocStatus='IP';
UPDATE HSE_Permit   SET DocStatus='DR', DocAction='CO', ApprovalStep=0, HSEStatus='DR' WHERE DocStatus='IP';
UPDATE HSE_SEO      SET DocStatus='DR', DocAction='CO', ApprovalStep=0, HSEStatus='SB' WHERE DocStatus='IP';
UPDATE HSE_CAPA     SET DocStatus='DR', DocAction='CO', ApprovalStep=0, HSEStatus='IP' WHERE DocStatus='IP';
UPDATE HSE_Incident SET DocStatus='DR', DocAction='CO', ApprovalStep=0, HSEStatus='VF' WHERE DocStatus='IP';

COMMIT;
