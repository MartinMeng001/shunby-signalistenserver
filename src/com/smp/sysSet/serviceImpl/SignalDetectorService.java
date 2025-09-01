 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignaldetectorDAO;
 import com.smp.sysSet.domain.Signaldetector;
 import com.smp.sysSet.service.ISignalDetectorService;
 import java.util.Iterator;
 import java.util.List;
 
 public class SignalDetectorService
   implements ISignalDetectorService
 {
   public String Update(List<Signaldetector> persistentInstances)
     throws Exception
   {
     Iterator iter = persistentInstances.iterator();
     while (iter.hasNext())
     {
       SignaldetectorDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).update((Signaldetector)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Write(Integer id) throws Exception
   {
     String haswrite = "1";
     Iterator iter = FindBySingalId(id).iterator();
     while (iter.hasNext())
     {
       Signaldetector persistentInstances = (Signaldetector)iter.next();
       persistentInstances.setHaswrite(haswrite);
       
       SignaldetectorDAO.getFromApplicationContext(  ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Signaldetector> FindBySingalId(Integer id) throws Exception
   {
     return SignaldetectorDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
   }
 }
