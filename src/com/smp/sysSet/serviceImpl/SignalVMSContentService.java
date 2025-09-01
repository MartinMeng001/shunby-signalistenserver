 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignalvmscontentDAO;
 import com.smp.sysSet.domain.Signalvmscontent;
 import com.smp.sysSet.service.ISignalVMSContentService;
 import java.util.Iterator;
 import java.util.List;
 
 public class SignalVMSContentService
   implements ISignalVMSContentService
 {
   public String Update(List<Signalvmscontent> persistentInstances)
     throws Exception
   {
     Iterator iter = persistentInstances.iterator();
     while (iter.hasNext())
     {
       SignalvmscontentDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).update((Signalvmscontent)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Write(Integer id) throws Exception
   {
     String haswrite = "1";
     Iterator iter = FindBySingalId(id).iterator();
     while (iter.hasNext())
     {
       Signalvmscontent persistentInstances = (Signalvmscontent)iter.next();
       persistentInstances.setHaswrite(haswrite);
       SignalvmscontentDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Signalvmscontent> FindBySingalId(Integer id) throws Exception
   {
     return SignalvmscontentDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
   }
 }
