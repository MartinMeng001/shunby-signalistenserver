package com.smp.sysSet.service;

import com.smp.sysSet.domain.Coordinationarea;
import com.smp.sysSet.domain.Coorregion;
import com.smp.sysSet.domain.Coorregionperiod;
import com.smp.sysSet.domain.Coorregionperiodcontrol;
import com.smp.sysSet.domain.Coorregionsim;
import com.smp.sysSet.domain.Greenspeed;
import com.smp.sysSet.domain.Signal;
import java.util.List;

public abstract interface ICoorregionService
{
  public abstract String Insert(Coorregion paramCoorregion)
    throws Exception;

  public abstract String Update(Coorregion paramCoorregion)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract Coorregion FindById(Integer paramInteger)
    throws Exception;

  public abstract List<Coorregion> FindAll()
    throws Exception;

  public abstract List<Signal> FindSingnalById(Integer paramInteger)
    throws Exception;

  public abstract String SaveItem(Integer paramInteger, List<Coordinationarea> paramList)
    throws Exception;

  public abstract List<Coordinationarea> FindItemById(Integer paramInteger)
    throws Exception;

  public abstract String SaveAllPeriod(Integer paramInteger, List<Coorregionperiod> paramList)
    throws Exception;

  public abstract String SaveTypePeriod(Integer paramInteger1, Integer paramInteger2, List<Coorregionperiod> paramList)
    throws Exception;

  public abstract String SaveWeekPeriod(Integer paramInteger1, Integer paramInteger2, List<Coorregionperiod> paramList)
    throws Exception;

  public abstract String SaveHolidayPeriod(Integer paramInteger1, Integer paramInteger2, List<Coorregionperiod> paramList)
    throws Exception;

  public abstract String SaveSpecialPeriod(Integer paramInteger, List<Coorregionperiod> paramList)
    throws Exception;

  public abstract List<Coorregionperiod> FindPeriod(Integer paramInteger)
    throws Exception;

  public abstract Coorregionperiod FindPeriodByID(Integer paramInteger)
    throws Exception;

  public abstract List<Coorregionperiod> FindPeriodByType(Integer paramInteger1, Integer paramInteger2)
    throws Exception;

  public abstract List<Coorregionperiod> FindPeriodByWeek(Integer paramInteger1, Integer paramInteger2)
    throws Exception;

  public abstract List<Coorregionperiod> FindPeriodByHolidayDay(Integer paramInteger1, Integer paramInteger2)
    throws Exception;

  public abstract List<Coorregionperiod> FindPeriodBySpecial(Integer paramInteger)
    throws Exception;

  public abstract String InsertSchemeAndSim(Integer paramInteger, List<Coorregionperiodcontrol> paramList, Coorregionsim paramCoorregionsim)
    throws Exception;

  public abstract String InsertScheme(Integer paramInteger, List<Coorregionperiodcontrol> paramList)
    throws Exception;

  public abstract String UpdateScheme(Integer paramInteger, List<Coorregionperiodcontrol> paramList)
    throws Exception;

  public abstract List<Coorregionperiodcontrol> FindAllScheme(Integer paramInteger)
    throws Exception;

  public abstract List<Object[]> FindSchemeByPeriod(Integer paramInteger1, Integer paramInteger2)
    throws Exception;

  public abstract List<Coorregionperiodcontrol> FindSchemeBySpeed(Integer paramInteger, double paramDouble)
    throws Exception;

  public abstract List<Greenspeed> FindSpeed(Integer paramInteger)
    throws Exception;

  public abstract String DeleteSchemeAndSim(Integer paramInteger)
    throws Exception;

  public abstract String InsertSim(Integer paramInteger, Coorregionsim paramCoorregionsim)
    throws Exception;

  public abstract String UpdateSim(Integer paramInteger, Coorregionsim paramCoorregionsim)
    throws Exception;

  public abstract List<Coorregionsim> FindAllSim(Integer paramInteger)
    throws Exception;

  public abstract String SetStandardScheme(Integer paramInteger1, Integer paramInteger2)
    throws Exception;

  public abstract String WriteStandardScheme(Integer paramInteger)
    throws Exception;
}
