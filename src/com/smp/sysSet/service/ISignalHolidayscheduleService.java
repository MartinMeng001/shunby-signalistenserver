package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signaldayschedule;
import java.util.List;

public abstract interface ISignalHolidayscheduleService {
	public abstract String Update(List<Signaldayschedule> paramList) throws Exception;

	public abstract String Write(Integer paramInteger, boolean paramBoolean) throws Exception;

	public abstract List<Signaldayschedule> FindBySingalId(Integer paramInteger, boolean paramBoolean) throws Exception;

	public abstract List<Signaldayschedule> FindBySingalId(Integer paramInteger, boolean paramBoolean,
			Integer beginMonth, Integer beginDay, Integer endMonth, Integer endDay) throws Exception;
}
