package com.smp.sysSet.serviceImpl;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.BasSpecialperiodDAO;
import com.smp.sysSet.dalImpl.CommonDAO;
import com.smp.sysSet.domain.BasSpecialperiod;
import com.smp.sysSet.service.IBasSpecialPeriodService;
import java.util.List;

public class BasSpecialPeriodService implements IBasSpecialPeriodService {
	public String Insert(BasSpecialperiod transientInstance) throws Exception {
		BasSpecialperiodDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
				.save(transientInstance);
		return ErrorInfo.GetErrorMessage(1);
	}

	public String Update(BasSpecialperiod persistentInstance) throws Exception {
		BasSpecialperiodDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
				.update(persistentInstance);
		return ErrorInfo.GetErrorMessage(1);
	}

	public String Delete(Integer id) throws Exception {
		BasSpecialperiod transientInstance = BasSpecialperiodDAO
				.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(id);
		transientInstance.setIsactive("0");
		BasSpecialperiodDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
				.update(transientInstance);
		return ErrorInfo.GetErrorMessage(1);
	}

	public BasSpecialperiod FindById(Integer id) throws Exception {
		return BasSpecialperiodDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(id);
	}

	public List<BasSpecialperiod> FindAll() throws Exception {
		return BasSpecialperiodDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
	}

	public List<BasSpecialperiod> FindByDate(Integer Year, Integer Month, Integer Day, Integer beginHour,
			Integer beginMinute, Integer beginSecond, Integer endHour, Integer endMinute, Integer endSecond)
			throws Exception {
		return CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
				.Find("select a.* from bas_specialperiod a where " + "(a.starthour=" + String.valueOf(beginHour)
						+ " and a.endhour=" + String.valueOf(endHour) + ") and " + "(a.startminute="
						+ String.valueOf(beginMinute) + " and a.endminute>=" + String.valueOf(endMinute) + ") and "
						+ "(a.startsecond=" + String.valueOf(beginSecond) + " and a.endsecond>="
						+ String.valueOf(endSecond) + ") and " + "(a.year=" + String.valueOf(Year) + " and a.month="
						+ String.valueOf(Month) + " and a.day=" + String.valueOf(Day) + ") and " + "a.isactive=1", 21);
	}

	public String FindHolidayName(Integer Year, Integer Month, Integer Day, Integer beginHour, Integer beginMinute,
			Integer beginSecond, Integer endHour, Integer endMinute, Integer endSecond) throws Exception {
		List<BasSpecialperiod> items = FindByDate(Year, Month, Day, beginHour, beginMinute, beginSecond, endHour,
				endMinute, endSecond);
		String ret = null;
		if (items.size() > 0) {
			ret = items.get(0).getSpecialperiodtitle();
		}
		return ret;
	}
}
