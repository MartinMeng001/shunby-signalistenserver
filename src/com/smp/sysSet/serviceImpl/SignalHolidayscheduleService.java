package com.smp.sysSet.serviceImpl;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.CommonDAO;
import com.smp.sysSet.dalImpl.SignaldayscheduleDAO;
import com.smp.sysSet.domain.Signaldayschedule;
import com.smp.sysSet.service.ISignalHolidayscheduleService;
import java.util.Iterator;
import java.util.List;

public class SignalHolidayscheduleService implements ISignalHolidayscheduleService {
	public String Update(List<Signaldayschedule> persistentInstance) throws Exception {
		Iterator<Signaldayschedule> iter = persistentInstance.iterator();
		while (iter.hasNext()) {
			SignaldayscheduleDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
					.update((Signaldayschedule) iter.next());
		}
		return ErrorInfo.GetErrorMessage(1);
	}

	public String Write(Integer id, boolean isholiday) throws Exception {
		String haswrite = "1";
		Iterator<Signaldayschedule> iter = FindBySingalId(id, isholiday).iterator();
		while (iter.hasNext()) {
			Signaldayschedule persistentInstances = (Signaldayschedule) iter.next();
			persistentInstances.setHaswrite(haswrite);
			SignaldayscheduleDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
					.attachDirty(persistentInstances);
		}
		return ErrorInfo.GetErrorMessage(1);
	}

	public List<Signaldayschedule> FindBySingalId(Integer id, boolean isholiday) throws Exception {
		if (isholiday) {
			return CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).Find(
					"select a.* from signaldayschedule a join signal c on c.sigid = a.sigid where  rownum<=32 and a.type = 1 and c.sigid="
							+ String.valueOf(id),
					11);
		}

		return CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).Find(
				"select a.* from signaldayschedule a join signal c on c.sigid = a.sigid where  rownum<=32 a.type = 2 and c.sigid="
						+ String.valueOf(id),
				11);
	}

	@Override
	public List<Signaldayschedule> FindBySingalId(Integer paramInteger, boolean paramBoolean, Integer beginMonth,
			Integer beginDay, Integer endMonth, Integer endDay) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
}
