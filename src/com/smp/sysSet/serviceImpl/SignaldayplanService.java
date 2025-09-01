 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignaldayplanDAO;
 import com.smp.sysSet.domain.Signaldayplan;
 import com.smp.sysSet.service.ISignaldayplanService;
 import java.util.Iterator;
 import java.util.List;
 
 public class SignaldayplanService
   implements ISignaldayplanService
 {
   public String Insert(Signaldayplan persistentInstance)
     throws Exception
   {
     String isAvailable = "1";
     persistentInstance.setAvailable(isAvailable);
     SignaldayplanDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Update(Signaldayplan persistentInstance) throws Exception
   {
     SignaldayplanDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).DeleteSignalDayPlanPeriod(persistentInstance.getDayplanid());
     SignaldayplanDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
   public String updateSchemeNo(Integer Sigid) throws Exception {
     SignaldayplanDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).updateSchemeNo(Sigid);
     return ErrorInfo.GetErrorMessage(1);
   }

   public String Delete(Integer id) throws Exception
   {
     Signaldayplan persistentInstance = FindById(id);
     String NotisAvailable = "0";
     persistentInstance.setAvailable(NotisAvailable);
     SignaldayplanDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).update(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Write(Integer id) throws Exception
   {
     String haswrite = "1";
     Iterator iter = FindBySingalId(id).iterator();
     while (iter.hasNext())
     {
       Signaldayplan persistentInstances = (Signaldayplan)iter.next();
       persistentInstances.setHaswrite(haswrite);
       SignaldayplanDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public Signaldayplan FindById(Integer id) throws Exception
   {
     return SignaldayplanDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(id);
   }
 
   public List<Signaldayplan> FindBySingalId(Integer id) throws Exception
   {
     return SignaldayplanDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
   }
 
   public List<Signaldayplan> FindBySingalIdEx(Integer id) throws Exception {
     return SignaldayplanDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByPropertyEx("signal", new SignalService().FindById(id));
   }
 
   public List<Signaldayplan> findByPSignalAndAvailable(Integer id) throws Exception {
     return SignaldayplanDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByPropertyAndAvailable("signal", new SignalService().FindById(id));
   }
 }
