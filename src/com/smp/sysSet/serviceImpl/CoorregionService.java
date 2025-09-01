 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.CommonDAO;
 import com.smp.sysSet.dalImpl.CoordinationareaDAO;
 import com.smp.sysSet.dalImpl.CoorregionDAO;
 import com.smp.sysSet.dalImpl.CoorregionperiodDAO;
 import com.smp.sysSet.dalImpl.CoorregionperiodcontrolDAO;
 import com.smp.sysSet.dalImpl.CoorregionsimDAO;
 import com.smp.sysSet.domain.Coordinationarea;
 import com.smp.sysSet.domain.Coorregion;
 import com.smp.sysSet.domain.Coorregionperiod;
 import com.smp.sysSet.domain.Coorregionperiodcontrol;
 import com.smp.sysSet.domain.Coorregionsim;
 import com.smp.sysSet.domain.Greenspeed;
 import com.smp.sysSet.domain.Signal;
 import com.smp.sysSet.service.ICoorregionService;
 import java.util.Iterator;
 import java.util.List;
 
 public class CoorregionService
   implements ICoorregionService
 {
   public String Insert(Coorregion persistentInstance)
     throws Exception
   {
     CoorregionDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).save(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Update(Coorregion persistentInstance) throws Exception
   {
     CoorregionDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).update(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Delete(Integer areaid) throws Exception
   {
     Coorregion region = FindById(areaid);
     region.setIsactive("0");
     CoorregionDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).update(region);
     return ErrorInfo.GetErrorMessage(1);
   }
   public String DeleteCross(Integer areaid) throws Exception {
     CoorregionDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).deleteCross(areaid);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public Coorregion FindById(Integer areaid) throws Exception {
     return CoorregionDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findById(areaid);
   }
 
   public List<Coorregion> FindAll() throws Exception
   {
     return CoorregionDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findAll();
   }
 
   public List<Signal> FindSingnalById(Integer areaid)
     throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Find("select a.* from Signal a join coordinationarea c on c.crossid = a.crossid where rid=" + String.valueOf(areaid), 1);
   }
 
   public String SaveItem(Integer areaid, List<Coordinationarea> Instances)
     throws Exception
   {
     Iterator iter = Instances.iterator();
     while (iter.hasNext())
     {
       CoordinationareaDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty((Coordinationarea)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Coordinationarea> FindItemById(Integer areaid) throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Find("select a.* from CoordinationArea a join coorregion c on c.rid = a.rid where  c.rid=" + String.valueOf(areaid), 15);
   }
 
   public String SaveAllPeriod(Integer areaid, List<Coorregionperiod> Instances)
     throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String SaveTypePeriod(Integer areaid, Integer type, List<Coorregionperiod> Instances) throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String SaveWeekPeriod(Integer areaid, Integer week, List<Coorregionperiod> Instances) throws Exception
   {
     Iterator iter = Instances.iterator();
     while (iter.hasNext())
     {
       CoorregionperiodDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty((Coorregionperiod)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String SaveHolidayPeriod(Integer areaid, Integer HolidayId, List<Coorregionperiod> Instances) throws Exception
   {
     Iterator iter = Instances.iterator();
     while (iter.hasNext())
     {
       CoorregionperiodDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty((Coorregionperiod)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String SaveSpecialPeriod(Integer areaid, List<Coorregionperiod> Instances) throws Exception
   {
     Iterator iter = Instances.iterator();
     while (iter.hasNext())
     {
       CoorregionperiodDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty((Coorregionperiod)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Coorregionperiod> FindPeriod(Integer areaid) throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Find("select a.* from Coorregionperiod a join coorregion c on c.rid = a.rid where  c.rid=" + String.valueOf(areaid), 17);
   }
 
   public Coorregionperiod FindPeriodByID(Integer periodid)
     throws Exception
   {
     return CoorregionperiodDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findById(periodid);
   }
 
   public List<Coorregionperiod> FindPeriodByType(Integer areaid, Integer type)
     throws Exception
   {
     return null;
   }
 
   public List<Coorregionperiod> FindPeriodByWeek(Integer areaid, Integer week) throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Find("select a.* from Coorregionperiod a join coorregion c on c.rid = a.rid where  c.rid=" + String.valueOf(areaid) + " and a.dayweek=" + String.valueOf(week) + " order by a.seq asc", 17);
   }
 
   public List<Coorregionperiod> FindPeriodByHolidayDay(Integer areaid, Integer HolidayId)
     throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Find("select a.* from Coorregionperiod a join coorregion c on c.rid = a.rid where  c.rid=" + String.valueOf(areaid) + " and a.Holidayid=" + String.valueOf(HolidayId) + " order by a.seq asc", 17);
   }
 
   public List<Coorregionperiod> FindPeriodBySpecial(Integer areaid)
     throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Find("select a.* from Coorregionperiod a join coorregion c on c.rid = a.rid where  c.rid=" + String.valueOf(areaid) + " and a.Specialperiodid > 0" + " order by a.seq asc", 17);
   }
 
   public String InsertSchemeAndSim(Integer areaid, List<Coorregionperiodcontrol> Instances, Coorregionsim persistentInstance)
     throws Exception
   {
     Iterator iter = Instances.iterator();
     while (iter.hasNext())
     {
       CoorregionperiodcontrolDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty((Coorregionperiodcontrol)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String InsertScheme(Integer areaid, List<Coorregionperiodcontrol> Instances) throws Exception
   {
     Iterator iter = Instances.iterator();
     while (iter.hasNext())
     {
       CoorregionperiodcontrolDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty((Coorregionperiodcontrol)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String UpdateScheme(Integer areaid, List<Coorregionperiodcontrol> Instances) throws Exception
   {
     Iterator iter = Instances.iterator();
     while (iter.hasNext())
     {
       CoorregionperiodcontrolDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty((Coorregionperiodcontrol)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Coorregionperiodcontrol> FindAllScheme(Integer areaid) throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Find("select e.*, s.* from Coorregionperiodcontrol e join signal s on e.sigid = s.sigid join coorregionPeriod a on a.itemid = e.itemid join coorregion c on c.rid = a.rid where  c.rid=" + String.valueOf(areaid), 18);
   }
 
   public List<Object[]> FindSchemeByPeriod(Integer areaid, Integer periodid)
     throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Find("select e.* , s.* from Coorregionperiodcontrol e join signal s on e.sigid = s.sigid join coorregionPeriod a on a.itemid = e.itemid join coorregion c on c.rid = a.rid where  c.rid=" + String.valueOf(areaid) + " and e.itemid=" + String.valueOf(periodid), 18);
   }
 
   public List<Coorregionperiodcontrol> FindSchemeBySpeed(Integer areaid, double speed)
     throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Find("select distinct e.* , s.* from Coorregionperiodcontrol e join signal s on e.sigid = s.sigid join coorregionPeriod a on a.itemid = e.itemid join coorregion c on c.rid = a.rid where  c.rid=" + String.valueOf(areaid) + " and speed=" + String.valueOf(speed), 18);
   }
 
   public List<Greenspeed> FindSpeed(Integer areaid)
     throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Find("select distinct a.speed coorregionPeriod a  join coorregion c on c.rid = a.rid where  c.rid=" + String.valueOf(areaid), 9);
   }
 
   public String DeleteSchemeAndSim(Integer areaid)
     throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String InsertSim(Integer areaid, Coorregionsim persistentInstance)
     throws Exception
   {
     CoorregionsimDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).save(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String UpdateSim(Integer areaid, Coorregionsim persistentInstance) throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Coorregionsim> FindAllSim(Integer areaid) throws Exception
   {
     return CoorregionsimDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("coorregion", new CoorregionService().FindById(areaid));
   }
 
   public String SetStandardScheme(Integer areaid, Integer SIMNo)
     throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String WriteStandardScheme(Integer areaid)
     throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 }

