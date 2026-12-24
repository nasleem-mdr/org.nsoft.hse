package org.nsoft.hse.model;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.compiere.util.DB;

/** Perubahan personel/equipment pada permit yang sudah berjalan. Diterapkan saat Complete. */
public class MPermitChange extends MHSEWorkflowDoc {
	private static final long serialVersionUID = 1L;

	public MPermitChange(Properties ctx, int id, String trxName) { super(ctx, id, trxName); }
	public MPermitChange(Properties ctx, String uuid, String trxName) { super(ctx, uuid, trxName); }
	public MPermitChange(Properties ctx, ResultSet rs, String trxName) { super(ctx, rs, trxName); }
	@Override protected String tableName() { return "HSE_PermitChange"; }

	@Override
	public List<Step> steps() {
		return List.of(new Step("HSE Officer", "SB", null), new Step("HSE Authorized Person", "RV", null));
	}
	@Override protected String initialStatus() { return "DR"; }
	@Override protected String completedStatus() { return "AP"; }

	private MPermit permit() { return new MPermit(getCtx(), num("HSE_Permit_ID"), get_TrxName()); }

	@Override
	protected void validateData() {
		require("HSE_Permit_ID", "Permit");
		require("Description", "Alasan perubahan");
		if (!yes("Processed"))
			setAD_Org_ID(permit().getAD_Org_ID());
	}

	private List<MPermitChangeLine> lines() {
		List<MPermitChangeLine> lines = new ArrayList<>();
		int[] ids = DB.getIDsEx(get_TrxName(), "SELECT HSE_PermitChangeLine_ID FROM HSE_PermitChangeLine"
				+ " WHERE HSE_PermitChange_ID=? AND IsActive='Y' ORDER BY SeqNo", get_ID());
		for (int id : ids)
			lines.add(new MPermitChangeLine(getCtx(), id, get_TrxName()));
		return lines;
	}

	/** Diperiksa saat submit, tiap approval, dan sebelum diterapkan: kondisi bisa berubah di antaranya. */
	private String changeError() {
		MPermit permit = permit();
		if (!Set.of("AC", "SP").contains(permit.status()))
			return "Perubahan hanya untuk permit Active atau Suspended";
		List<MPermitChangeLine> lines = lines();
		if (lines.isEmpty())
			return "Detail perubahan masih kosong";
		Set<String> used = new HashSet<>();
		for (MPermitChangeLine line : lines) {
			String error = line.error(permit);
			if (error == null)
				for (String key : line.keys())
					if (!used.add(key))
						error = "data yang sama dipakai lebih dari satu baris";
			if (error != null)
				return "Baris " + line.num("SeqNo") + ": " + error;
		}
		return null;
	}

	@Override
	protected void validatePrepare() {
		String error = changeError();
		check(error == null, error);
	}

	@Override
	protected String approvalError(int step, int userId) {
		return userId == getCreatedBy() ? "Pengaju tidak boleh menyetujui perubahan sendiri" : changeError();
	}

	@Override protected String completionError() { return changeError(); }

	@Override
	protected void afterComplete() {
		String error = changeError();
		check(error == null, error);
		// lepas semua baris lama dulu, baru tambah, agar pertukaran tidak dianggap dobel
		List<MPermitChangeLine> lines = lines();
		lines.forEach(MPermitChangeLine::retireOld);
		lines.forEach(line -> line.addNew(num("HSE_Permit_ID")));
	}
}
