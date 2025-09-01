 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignalphaseDAO;
 import com.smp.sysSet.domain.Signalphase;
 import com.smp.sysSet.service.ISignalPhaseService;
 import java.util.Iterator;
 import java.util.List;
 
 public class SignalPhaseService
   implements ISignalPhaseService
 {
   public String Update(List<Signalphase> persistentInstances)
     throws Exception
   {
     Iterator iter = persistentInstances.iterator();
     while (iter.hasNext())
     {
       SignalphaseDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).update((Signalphase)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Write(Integer id) throws Exception
   {
     String haswrite = "1";
     Iterator iter = FindBySingalId(id).iterator();
     while (iter.hasNext())
     {
       Signalphase persistentInstances = (Signalphase)iter.next();
       persistentInstances.setHaswrite(haswrite);
       SignalphaseDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Signalphase> FindBySingalId(Integer id) throws Exception
   {
     return SignalphaseDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
   }
 
   public String updatePhaseCode(Integer Sigid) throws Exception {
     SignalphaseDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).updatePhaseCode(Sigid);
     return ErrorInfo.GetErrorMessage(1);
   }
 }
