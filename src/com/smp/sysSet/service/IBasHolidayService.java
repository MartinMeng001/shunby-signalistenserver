package com.smp.sysSet.service;

import com.smp.sysSet.domain.BasHoliday;

import java.util.List;

public abstract interface IBasHolidayService {
	public abstract String Insert(BasHoliday paramBasHoliday) throws Exception;

	public abstract String Update(BasHoliday paramBasHoliday) throws Exception;

	public abstract String Delete(Integer paramInteger) throws Exception;

	public abstract BasHoliday FindById(Integer paramInteger) throws Exception;

	public abstract List<BasHoliday> FindAll() throws Exception;

	public abstract List<BasHoliday> FindByDate(Integer fromYear, Integer beginMonth, Integer beginDay, Integer toYear, Integer endMonth, Integer endDay) throws Exception;
}
