 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignalperiodscheduleDAO;
 import com.smp.sysSet.domain.Signalperiodschedule;
 import com.smp.sysSet.service.ISignalperiodscheduleService;
 import java.util.Iterator;
 import java.util.List;
 
 public class SignalperiodscheduleService
   implements ISignalperiodscheduleService
 {
   public String Update(List<Signalperiodschedule> persistentInstance)
     throws Exception
   {
     Iterator iter = persistentInstance.iterator();
     while (iter.hasNext())
     {
       SignalperiodscheduleDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).update((Signalperiodschedule)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String updateSchemeNo(Integer Sigid) throws Exception {
     SignalperiodscheduleDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).updateSchemeNo(Sigid);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Write(Integer id) throws Exception
   {
     String haswrite = "1";
     Iterator iter = FindBySingalId(id).iterator();
     while (iter.hasNext())
     {
       Signalperiodschedule persistentInstances = (Signalperiodschedule)iter.next();
       persistentInstances.setHaswrite(haswrite);
       SignalperiodscheduleDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
     }
     return ErrorInfo.GetErrorMessage(1);
   }
   public String updatePhaseCode(Integer Sigid) throws Exception {
     SignalperiodscheduleDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).updateSchemeNo(Sigid);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Signalperiodschedule> FindBySingalId(Integer id) throws Exception {
     return SignalperiodscheduleDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
   }
 }

