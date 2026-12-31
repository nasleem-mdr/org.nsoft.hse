package org.nsoft.hse.factory;

import java.sql.ResultSet;
import java.util.Map;

import org.adempiere.base.IModelFactory;
import org.adempiere.exceptions.AdempiereException;
import org.compiere.model.PO;
import org.compiere.util.Env;
import org.nsoft.hse.model.*;

public class HSEModelFactory implements IModelFactory {
	private static final Map<String, Class<? extends MHSE>> MODELS = Map.ofEntries(
		Map.entry("HSE_WorkReference", MWorkReference.class),
		Map.entry("HSE_RiskBand", MRiskBand.class),
		Map.entry("HSE_RiskMatrix", MRiskMatrix.class),
		Map.entry("HSE_HIRA", MHira.class),
		Map.entry("HSE_HIRALine", MHiraLine.class),
		Map.entry("HSE_JSA", MJsa.class),
		Map.entry("HSE_ChecklistTemplate", MChecklistTemplate.class),
		Map.entry("HSE_JSALine", MJsaLine.class),
		Map.entry("HSE_Permit", MPermit.class),
		Map.entry("HSE_PermitLine", MPermitLine.class),
		Map.entry("HSE_PermitChange", MPermitChange.class),
		Map.entry("HSE_PermitChangeLine", MPermitChangeLine.class),
		Map.entry("HSE_Equipment", MEquipment.class),
		Map.entry("HSE_PermitEquipment", MPermitEquipment.class),
		Map.entry("HSE_PermitPersonnel", MPermitPersonnel.class),
		Map.entry("HSE_PersonnelTemplate", MPersonnelTemplate.class),
		Map.entry("HSE_PersonnelDetail", MPersonnelDetail.class),
		Map.entry("HSE_PermitMonitor", MPermitMonitor.class),
		Map.entry("HSE_Incident", MIncident.class),
		Map.entry("HSE_IncidentPerson", MIncidentPerson.class),
		Map.entry("HSE_IncidentInvestigation", MInvestigation.class),
		Map.entry("HSE_IncidentEquipment", MIncidentEquipment.class),
		Map.entry("HSE_IncidentChecklist", MIncidentChecklist.class),
		Map.entry("HSE_IncidentHIRAReview", MIncidentHIRAReview.class),
		Map.entry("HSE_SEO", MSeo.class),
		Map.entry("HSE_CAPA", MCapa.class),
		Map.entry("HSE_CAPAAction", MCapaAction.class),
		Map.entry("HSE_ManHours", MManHours.class),
		Map.entry("HSE_ManHoursStandard", MManHoursStandard.class),
		Map.entry("HSE_StatusHistory", MStatusHistory.class));

	@Override
	public Class<?> getClass(String tableName) {
		return MODELS.get(tableName);
	}

	@Override
	public PO getPO(String tableName, int recordId, String trxName) {
		return create(tableName, new Class<?>[] { int.class }, recordId, trxName);
	}

	@Override
	public PO getPO(String tableName, String uuid, String trxName) {
		return create(tableName, new Class<?>[] { String.class }, uuid, trxName);
	}

	@Override
	public PO getPO(String tableName, ResultSet rs, String trxName) {
		return create(tableName, new Class<?>[] { ResultSet.class }, rs, trxName);
	}

	private PO create(String tableName, Class<?>[] keyType, Object key, String trxName) {
		Class<? extends MHSE> clazz = MODELS.get(tableName);
		if (clazz == null)
			return null;
		try {
			return clazz.getConstructor(java.util.Properties.class, keyType[0], String.class)
					.newInstance(Env.getCtx(), key, trxName);
		} catch (java.lang.reflect.InvocationTargetException e) {
			throw new AdempiereException("Gagal membuat model " + tableName + ": " + e.getCause(), e.getCause());
		} catch (ReflectiveOperationException e) {
			throw new AdempiereException("Gagal membuat model " + tableName + ": " + e, e);
		}
	}
}
