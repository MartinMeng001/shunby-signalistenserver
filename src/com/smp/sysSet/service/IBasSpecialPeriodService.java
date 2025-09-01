package com.smp.sysSet.service;

import com.smp.sysSet.domain.BasSpecialperiod;
import java.util.List;

public abstract interface IBasSpecialPeriodService {
	public abstract String Insert(BasSpecialperiod paramBasSpecialperiod) throws Exception;

	public abstract String Update(BasSpecialperiod paramBasSpecialperiod) throws Exception;

	public abstract String Delete(Integer paramInteger) throws Exception;

	public abstract BasSpecialperiod FindById(Integer paramInteger) throws Exception;

	public abstract List<BasSpecialperiod> FindAll() throws Exception;

	public List<BasSpecialperiod> FindByDate(Integer Year, Integer Month, Integer Day, Integer beginHour,
			Integer beginMinute, Integer beginSecond, Integer endHour, Integer endMinute, Integer endSecond)
			throws Exception;
}
