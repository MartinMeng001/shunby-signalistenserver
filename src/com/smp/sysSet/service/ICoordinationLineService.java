package com.smp.sysSet.service;

import com.smp.sysSet.domain.Coordinationcorss;
import com.smp.sysSet.domain.Coordinationline;
import com.smp.sysSet.domain.Coordinationlinesim;
import com.smp.sysSet.domain.Coordinationperiod;
import com.smp.sysSet.domain.Coordinationperiodcontrol;
import com.smp.sysSet.domain.Greenspeed;
import com.smp.sysSet.domain.Signal;
import java.util.List;

public abstract interface ICoordinationLineService
{
  public abstract String Insert(Coordinationline paramCoordinationline)
    throws Exception;

  public abstract String Update(Coordinationline paramCoordinationline)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract Coordinationline FindById(Integer paramInteger)
    throws Exception;

  public abstract List<Coordinationline> FindAll()
    throws Exception;

  public abstract List<Signal> FindByLineId(Integer paramInteger)
    throws Exception;

  public abstract String SaveItem(Integer paramInteger, List<Coordinationcorss> paramList)
    throws Exception;

  public abstract List<Coordinationcorss> FindItemById(Integer paramInteger)
    throws Exception;

  public abstract List<Coordinationperiod> FindPeriodBylineAndSpeed(Integer paramInteger, Double paramDouble)
    throws Exception;

  public abstract String SaveAllPeriod(Integer paramInteger, List<Coordinationperiod> paramList)
    throws Exception;

  public abstract String SaveTypePeriod(Integer paramInteger1, Integer paramInteger2, List<Coordinationperiod> paramList)
    throws Exception;

  public abstract String SaveWeekPeriod(Integer paramInteger1, Integer paramInteger2, List<Coordinationperiod> paramList)
    throws Exception;

  public abstract String SaveHolidayPeriod(Integer paramInteger1, Integer paramInteger2, List<Coordinationperiod> paramList)
    throws Exception;

  public abstract String SaveSpecialPeriod(Integer paramInteger, List<Coordinationperiod> paramList)
    throws Exception;

  public abstract List<Coordinationperiod> FindPeriod(Integer paramInteger)
    throws Exception;

  public abstract List<Coordinationperiod> FindPeriodByType(Integer paramInteger1, Integer paramInteger2)
    throws Exception;

  public abstract List<Coordinationperiod> FindPeriodByWeek(Integer paramInteger1, Integer paramInteger2)
    throws Exception;

  public abstract List<Coordinationperiod> FindPeriodByHolidayDay(Integer paramInteger1, Integer paramInteger2)
    throws Exception;

  public abstract List<Coordinationperiod> FindPeriodBySpecial(Integer paramInteger)
    throws Exception;

  public abstract Coordinationperiod FindPeriodByID(Integer paramInteger)
    throws Exception;

  public abstract String InsertSchemeAndSim(Integer paramInteger, List<Coordinationperiodcontrol> paramList, Coordinationlinesim paramCoordinationlinesim)
    throws Exception;

  public abstract String InsertScheme(Integer paramInteger, List<Coordinationperiodcontrol> paramList)
    throws Exception;

  public abstract String UpdateScheme(Integer paramInteger, List<Coordinationperiodcontrol> paramList)
    throws Exception;

  public abstract List<Coordinationperiodcontrol> FindAllScheme(Integer paramInteger)
    throws Exception;

  public abstract String DeleteSchemeAndSim(Integer paramInteger)
    throws Exception;

  public abstract List<Object[]> FindSchemeByPeriod(Integer paramInteger1, Integer paramInteger2)
    throws Exception;

  public abstract List<Coordinationperiodcontrol> FindSchemeBySpeed(Integer paramInteger, double paramDouble)
    throws Exception;

  public abstract List<Greenspeed> FindSpeed(Integer paramInteger)
    throws Exception;

  public abstract String InsertSim(Integer paramInteger, Coordinationlinesim paramCoordinationlinesim)
    throws Exception;

  public abstract String UpdateSim(Integer paramInteger, Coordinationlinesim paramCoordinationlinesim)
    throws Exception;

  public abstract List<Coordinationlinesim> FindAllSim(Integer paramInteger)
    throws Exception;

  public abstract String SetStandardScheme(Integer paramInteger1, Integer paramInteger2)
    throws Exception;

  public abstract String WriteStandardScheme(Integer paramInteger)
    throws Exception;
}

