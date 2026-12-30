package org.nsoft.hse.factory;

import org.adempiere.base.IProcessFactory;
import org.compiere.process.ProcessCall;
import org.nsoft.hse.process.*;
import org.nsoft.hse.setup.HSESetup;

public class HSEProcessFactory implements IProcessFactory {
	@Override
	public ProcessCall newProcessInstance(String className) {
		if (HSESetup.class.getName().equals(className)) return new HSESetup();
		if (ChangeStatus.class.getName().equals(className)) return new ChangeStatus();
		if (CreateCapa.class.getName().equals(className)) return new CreateCapa();
		if (SeoToIncident.class.getName().equals(className)) return new SeoToIncident();
		if (ReviseHira.class.getName().equals(className)) return new ReviseHira();
		if (CreateWorkReference.class.getName().equals(className)) return new CreateWorkReference();
		if (SetWorkflowRole.class.getName().equals(className)) return new SetWorkflowRole();
		if (InitRiskMatrix.class.getName().equals(className)) return new InitRiskMatrix();
		if (GenerateRiskMatrix.class.getName().equals(className)) return new GenerateRiskMatrix();
		if (CheckExpiry.class.getName().equals(className)) return new CheckExpiry();
		if (LoadPermitData.class.getName().equals(className)) return new LoadPermitData();
		if (GenerateManHours.class.getName().equals(className)) return new GenerateManHours();
		if (FetchWeather.class.getName().equals(className)) return new FetchWeather();
		return null;
	}
}
