package com.smp.sysSet.serviceImpl;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.BasHolidayDAO;
import com.smp.sysSet.dalImpl.CommonDAO;
import com.smp.sysSet.domain.BasHoliday;
import com.smp.sysSet.service.IBasHolidayService;
import java.util.List;

public class BasHolidayService implements IBasHolidayService {
	public String Insert(BasHoliday transientInstance) throws Exception {
		BasHolidayDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(transientInstance);
		return ErrorInfo.GetErrorMessage(1);
	}

	public String Update(BasHoliday persistentInstance) throws Exception {
		BasHolidayDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(persistentInstance);
		return ErrorInfo.GetErrorMessage(1);
	}

	public String Delete(Integer id) throws Exception {
		BasHolidayDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).delete(FindById(id));
		return ErrorInfo.GetErrorMessage(1);
	}

	public BasHoliday FindById(Integer id) throws Exception {
		return BasHolidayDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(id);
	}

	public List<BasHoliday> FindAll() throws Exception {
		return BasHolidayDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
	}

	@Override
	public List<BasHoliday> FindByDate(Integer fromYear, Integer beginMonth, Integer beginDay, Integer toYear, Integer endMonth, Integer endDay)
			throws Exception {
		return CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).Find(
				"select a.* from bas_holiday a where " +
				"(a.frommonth=" + String.valueOf(beginMonth)+" and a.tomonth="+ String.valueOf(endMonth)+") and "+
				"(a.fromdate=" + String.valueOf(beginDay)+" and a.todate="+ String.valueOf(endDay)+") and "+
				"(a.fromyear=" + String.valueOf(fromYear)+" and a.toyear="+ String.valueOf(toYear)+") and "+
				"a.isactive=1",
				20);
	}
	
	public String FindHolidayName(Integer fromYear, Integer beginMonth, Integer beginDay, Integer toYear, Integer endMonth, Integer endDay) throws Exception {
		List<BasHoliday> items = FindByDate(fromYear, beginMonth, beginDay, toYear, endMonth, endDay);
		String ret = null;
		if(items.size()>0) {
			ret = items.get(0).getHolidayname();
		}
		return ret;
	}
}
