package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;

/** Salinan data PTW sebagai bukti investigasi: hanya kolom penilaian yang boleh diubah. */
public abstract class MIncidentSnapshot extends MHSEChild {
	private static final long serialVersionUID = 1L;

	protected MIncidentSnapshot(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	protected MIncidentSnapshot(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	protected MIncidentSnapshot(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }

	@Override protected String parentTable() { return "HSE_Incident"; }
	@Override protected Set<String> openStatuses() { return Set.of("RP", "AS", "IN", "AO", "VF"); }

	/** Kolom hasil salinan dari PTW / HIRA. */
	public abstract List<String> copiedColumns();

	@Override
	protected boolean beforeSave(boolean newRecord) {
		super.beforeSave(newRecord);
		if (!newRecord)
			for (String c : copiedColumns())
				check(!is_ValueChanged(c), c + " adalah salinan PTW dan tidak boleh diubah");
		return true;
	}
}
