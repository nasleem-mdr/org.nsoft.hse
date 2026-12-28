package org.nsoft.hse.process;

import java.sql.Timestamp;
import java.util.List;
import java.util.Set;

import org.adempiere.exceptions.AdempiereException;
import org.compiere.model.PO;
import org.compiere.model.Query;
import org.compiere.process.SvrProcess;
import org.compiere.util.DB;
import org.nsoft.hse.model.*;

/** Salin personel, alat, checklist dan bahaya HIRA dari PTW ke Incident. */
public class LoadPermitData extends SvrProcess {
	@Override
	protected void prepare() {}

	@Override
	protected String doIt() {
		MIncident incident = new MIncident(getCtx(), getRecord_ID(), get_TrxName());
		if (!Set.of("RP", "AS", "IN").contains(incident.status()))
			throw new AdempiereException("Data PTW hanya bisa diambil sampai tahap Investigation");
		if (incident.num("HSE_Permit_ID") <= 0)
			throw new AdempiereException("Pilih Permit to Work lalu simpan dulu");
		MPermit permit = new MPermit(getCtx(), incident.num("HSE_Permit_ID"), get_TrxName());
		incident.clearPermitSnapshot();
		incident.saveEx(); // menyegarkan Work Reference dan HIRA

		int equipment = 0;
		for (PO from : linesAtEvent("HSE_PermitEquipment", permit.get_ID(), incident.time("EventDate"))) {
			copy(incident, new MIncidentEquipment(getCtx(), 0, get_TrxName()), from);
			equipment++;
		}
		int checklist = 0;
		for (PO from : lines("HSE_PermitLine", "HSE_Permit_ID", permit.get_ID())) {
			copy(incident, new MIncidentChecklist(getCtx(), 0, get_TrxName()), from);
			checklist++;
		}
		int hazards = 0;
		if (permit.num("HSE_HIRA_ID") > 0)
			for (PO from : lines("HSE_HIRALine", "HSE_HIRA_ID", permit.num("HSE_HIRA_ID"))) {
				copy(incident, new MIncidentHIRAReview(getCtx(), 0, get_TrxName()), from);
				hazards++;
			}
		if (permit.num("HSE_JSA_ID") > 0)
			for (PO from : lines("HSE_JSALine", "HSE_JSA_ID", permit.num("HSE_JSA_ID"))) {
				copy(incident, new MIncidentHIRAReview(getCtx(), 0, get_TrxName()), from);
				hazards++;
			}
		int persons = 0;
		for (PO from : linesAtEvent("HSE_PermitPersonnel", permit.get_ID(), incident.time("EventDate"))) {
			// korban/saksi yang sudah dicatat manual tidak digandakan
			if (DB.getSQLValueEx(get_TrxName(), "SELECT COUNT(*) FROM HSE_IncidentPerson WHERE HSE_Incident_ID=?"
					+ " AND (AD_User_ID=? OR UPPER(Name)=UPPER(?))", incident.get_ID(), from.get_ValueAsInt("AD_User_ID"),
					from.get_ValueAsString("Name")) > 0)
				continue;
			MIncidentPerson person = new MIncidentPerson(getCtx(), 0, get_TrxName());
			person.setAD_Org_ID(incident.getAD_Org_ID());
			person.set("HSE_Incident_ID", incident.get_ID());
			for (String c : new String[] { "Name", "AD_User_ID", "PersonnelRole", "CompanyName", "CertificateName",
					"CertificateNo", "CertificateExpiry" })
				person.set(c, from.get_Value(c));
			person.set("PersonRole", "PT");
			person.set("IsFromPermit", true);
			person.saveEx();
			persons++;
		}

		Timestamp event = incident.time("EventDate");
		if (event.before(permit.time("StartTime")) || event.after(permit.time("EndTime")))
			addLog("PERHATIAN: waktu kejadian di luar masa berlaku PTW");
		if (!incident.str("WorkLocation").equalsIgnoreCase(permit.str("WorkLocation")))
			addLog("PERHATIAN: lokasi kejadian berbeda dengan lokasi PTW (" + permit.str("WorkLocation") + ")");
		return "Diambil: " + persons + " personel, " + equipment + " alat, " + checklist + " checklist, " + hazards
				+ " baris HIRA/JSA";
	}

	private List<PO> lines(String table, String column, int id) {
		return new Query(getCtx(), table, column + "=?", get_TrxName()).setParameters(id)
				.setOnlyActiveRecords(true).setOrderBy("SeqNo").list();
	}

	/** Alat / personel yang berlaku saat kejadian, walau sesudahnya diganti lewat Permit Change. */
	private List<PO> linesAtEvent(String table, int permitId, Timestamp event) {
		return new Query(getCtx(), table, "HSE_Permit_ID=? AND (HSE_PermitChange_ID IS NULL OR Created<=?)"
				+ " AND (IsActive='Y' OR Updated>?)", get_TrxName())
				.setParameters(permitId, event, event).setOrderBy("SeqNo").list();
	}

	private void copy(MIncident incident, MIncidentSnapshot to, PO from) {
		to.setAD_Org_ID(incident.getAD_Org_ID());
		to.set("HSE_Incident_ID", incident.get_ID());
		for (String c : to.copiedColumns())
			to.set(c, from.get_Value(c));
		to.saveEx();
	}
}
