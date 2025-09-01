package com.smp.sysSet.serviceImpl;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.CommonDAO;
import com.smp.sysSet.dalImpl.CoordinationcorssDAO;
import com.smp.sysSet.dalImpl.CoordinationlineDAO;
import com.smp.sysSet.dalImpl.CoordinationlinesimDAO;
import com.smp.sysSet.dalImpl.CoordinationperiodDAO;
import com.smp.sysSet.dalImpl.CoordinationperiodcontrolDAO;
import com.smp.sysSet.domain.Coordinationcorss;
import com.smp.sysSet.domain.Coordinationline;
import com.smp.sysSet.domain.Coordinationlinesim;
import com.smp.sysSet.domain.Coordinationperiod;
import com.smp.sysSet.domain.Coordinationperiodcontrol;
import com.smp.sysSet.domain.Greenspeed;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.service.ICoordinationLineService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CoordinationLineService
  implements ICoordinationLineService
{
  public String Insert(Coordinationline persistentInstance)
    throws Exception
  {
    CoordinationlineDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).save(persistentInstance);
    return ErrorInfo.GetErrorMessage(1);
  }

  public String Update(Coordinationline persistentInstance) throws Exception
  {
    CoordinationlineDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).update(persistentInstance);
    return ErrorInfo.GetErrorMessage(1);
  }

  public String Delete(Integer lineid) throws Exception
  {
    Coordinationline persistentInstance = FindById(lineid);
    persistentInstance.setIsactive("0");
    CoordinationlineDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).update(persistentInstance);
    return ErrorInfo.GetErrorMessage(1);
  }
  public String DeleteCrossAndRoute(Integer lineid) throws Exception {
    CoordinationlineDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).deleteCrossAndRoute(lineid);
    return ErrorInfo.GetErrorMessage(1);
  }

  public Coordinationline FindById(Integer lineid) throws Exception
  {
    return CoordinationlineDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findById(lineid);
  }

  public List<Coordinationline> FindAll() throws Exception
  {
    return CoordinationlineDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findAll();
  }

  public List<Signal> FindByLineId(Integer lineid)
    throws Exception
  {
    return CommonDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).Find("select e.* from Signal e  join CoordinationCorss a on a.crossid=e.crossid  where  a.cid=" + String.valueOf(lineid) + " order by Seq asc", 1);
  }

  public String SaveItem(Integer lineid, List<Coordinationcorss> Instances)
    throws Exception
  {
    Iterator iter = Instances.iterator();
    while (iter.hasNext())
    {
      CoordinationcorssDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).attachDirty((Coordinationcorss)iter.next());
    }
    return ErrorInfo.GetErrorMessage(1);
  }

  public List<Coordinationcorss> FindItemById(Integer lineid) throws Exception
  {
    return CommonDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).Find("select a.* from CoordinationCorss a join CoordinationLine c on c.cid = a.cid where  c.cid=" + String.valueOf(lineid) + "  order by Seq asc", 12);
  }

  public String SaveAllPeriod(Integer lineid, List<Coordinationperiod> Instances)
    throws Exception
  {
    return ErrorInfo.GetErrorMessage(1);
  }

  public String SaveTypePeriod(Integer lineid, Integer type, List<Coordinationperiod> Instances) throws Exception
  {
    return ErrorInfo.GetErrorMessage(1);
  }

  public String SaveWeekPeriod(Integer lineid, Integer week, List<Coordinationperiod> Instances) throws Exception
  {
    Iterator iter = Instances.iterator();
    while (iter.hasNext())
    {
      CoordinationperiodDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).attachDirty((Coordinationperiod)iter.next());
    }
    return ErrorInfo.GetErrorMessage(1);
  }

  public String SaveHolidayPeriod(Integer lineid, Integer HolidayId, List<Coordinationperiod> Instances) throws Exception
  {
    Iterator iter = Instances.iterator();
    while (iter.hasNext())
    {
      CoordinationperiodDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).attachDirty((Coordinationperiod)iter.next());
    }
    return ErrorInfo.GetErrorMessage(1);
  }

  public String SaveSpecialPeriod(Integer lineid, List<Coordinationperiod> Instances) throws Exception
  {
    Iterator iter = Instances.iterator();
    while (iter.hasNext())
    {
      CoordinationperiodDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).attachDirty((Coordinationperiod)iter.next());
    }
    return ErrorInfo.GetErrorMessage(1);
  }

  public List<Coordinationperiod> FindPeriod(Integer lineid)
    throws Exception
  {
    return CommonDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).Find("select a.* from CoordinationPeriod a join CoordinationLine c on c.cid = a.cid where  c.cid=" + String.valueOf(lineid) + " order by a.seq asc", 13);
  }

  public List<Coordinationperiod> FindPeriodBylineAndSpeed(Integer lineid, Double speed)
    throws Exception
  {
    Coordinationline line = FindById(lineid);
    return CoordinationperiodDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findByLineSpeed(line, speed);
  }

  public Coordinationperiod FindPeriodByID(Integer periodid)
    throws Exception
  {
    return CoordinationperiodDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findById(periodid);
  }

  public List<Coordinationperiod> FindPeriodByType(Integer lineid, Integer type)
    throws Exception
  {
    return CommonDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).Find("select a.* from CoordinationPeriod a join CoordinationLine c on c.cid = a.cid where  c.cid=" + String.valueOf(lineid) + " order by a.seq asc", 13);
  }

  public List<Coordinationperiod> FindPeriodByWeek(Integer lineid, Integer week)
    throws Exception
  {
    return CommonDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).Find("select a.* from CoordinationPeriod a join CoordinationLine c on c.cid = a.cid where  c.cid=" + String.valueOf(lineid) + " and a.dayweek=" + String.valueOf(week) + " order by a.seq asc ", 13);
  }

  public List<Coordinationperiod> FindPeriodByHolidayDay(Integer lineid, Integer HolidayId)
    throws Exception
  {
    return CommonDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).Find("select a.* from CoordinationPeriod a join CoordinationLine c on c.cid = a.cid where  c.cid=" + String.valueOf(lineid) + " and a.Holidayid=" + String.valueOf(HolidayId) + " order by a.seq asc", 13);
  }

  public List<Coordinationperiod> FindPeriodBySpecial(Integer lineid)
    throws Exception
  {
    return CommonDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).Find("select a.* from CoordinationPeriod a join CoordinationLine c on c.cid = a.cid where  c.cid=" + String.valueOf(lineid) + " and a.Specialperiodid > 0" + " order by a.seq asc", 13);
  }

  public String InsertSchemeAndSim(Integer lineid, List<Coordinationperiodcontrol> Instances, Coordinationlinesim persistentInstance)
    throws Exception
  {
    Iterator iter = Instances.iterator();
    while (iter.hasNext())
    {
      CoordinationperiodcontrolDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).attachDirty((Coordinationperiodcontrol)iter.next());
    }

    return ErrorInfo.GetErrorMessage(1);
  }

  public String InsertScheme(Integer lineid, List<Coordinationperiodcontrol> Instances) throws Exception
  {
    Iterator iter = Instances.iterator();
    while (iter.hasNext())
    {
      CoordinationperiodcontrolDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).attachDirty((Coordinationperiodcontrol)iter.next());
    }
    return ErrorInfo.GetErrorMessage(1);
  }

  public String UpdateScheme(Integer lineid, List<Coordinationperiodcontrol> Instances) throws Exception
  {
    Iterator iter = Instances.iterator();
    while (iter.hasNext())
    {
      CoordinationperiodcontrolDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).attachDirty((Coordinationperiodcontrol)iter.next());
    }
    return ErrorInfo.GetErrorMessage(1);
  }

  public List<Coordinationperiodcontrol> FindAllScheme(Integer lineid)
    throws Exception
  {
    return CommonDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).Find("select e.* from CoordinationPeriodControl e join CoordinationPeriod a on a.itemid = e.itemid join CoordinationLine c on c.cid = a.cid where  c.cid=" + String.valueOf(lineid), 14);
  }

  public List<Object[]> FindSchemeByPeriod(Integer lineid, Integer periodid)
    throws Exception
  {
    return CommonDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).Find("select e.*,s.* from signal s join  CoordinationPeriodControl e  on s.sigid = e.sigid join CoordinationPeriod a on a.itemid = e.itemid join CoordinationLine c on c.cid = a.cid where  c.cid=" + String.valueOf(lineid) + " and e.itemid=" + String.valueOf(periodid), 16);
  }

  public List<Coordinationperiodcontrol> FindSchemeBySpeed(Integer lineid, double speed)
    throws Exception
  {
    return CommonDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).Find("select distinct e.* from CoordinationPeriodControl e join CoordinationPeriod a on a.itemid = e.itemid join CoordinationLine c on c.cid = a.cid where  c.cid=" + String.valueOf(lineid) + " and speed=" + String.valueOf(speed), 14);
  }

  public List<Greenspeed> FindSpeed(Integer lineid)
    throws Exception
  {
    List list = CommonDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).Find("select distinct a.speed  from CoordinationPeriod a  join CoordinationLine c on c.cid = a.cid where  c.cid=" + String.valueOf(lineid), 9);
    List listGreenspeed = new ArrayList();
    Iterator iterater = list.iterator();
    while (iterater.hasNext())
    {
      Greenspeed greenspeed = new Greenspeed();
      greenspeed.setSpeed((Double)iterater.next());
      listGreenspeed.add(greenspeed);
    }
    return listGreenspeed;
  }

  public String DeleteSchemeAndSim(Integer lineid) throws Exception
  {
    return ErrorInfo.GetErrorMessage(1);
  }

  public String InsertSim(Integer lineid, Coordinationlinesim persistentInstance)
    throws Exception
  {
    CoordinationlinesimDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).save(persistentInstance);
    return ErrorInfo.GetErrorMessage(1);
  }

  public String UpdateSim(Integer lineid, Coordinationlinesim persistentInstance) throws Exception
  {
    return ErrorInfo.GetErrorMessage(1);
  }

  public List<Coordinationlinesim> FindAllSim(Integer lineid) throws Exception
  {
    return CoordinationlinesimDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findByProperty("coordinationline", new CoordinationLineService().FindById(lineid));
  }

  public String SetStandardScheme(Integer lineid, Integer SIMNo)
    throws Exception
  {
    return ErrorInfo.GetErrorMessage(1);
  }

  public String WriteStandardScheme(Integer lineid)
    throws Exception
  {
    return ErrorInfo.GetErrorMessage(1);
  }
}