 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignalvideoDAO;
 import com.smp.sysSet.domain.Signalvideo;
 import com.smp.sysSet.service.ISignalVideoService;
 import java.util.Iterator;
 import java.util.List;
 
 public class SignalVideoService
   implements ISignalVideoService
 {
   public String Update(List<Signalvideo> persistentInstances)
     throws Exception
   {
     Iterator iter = persistentInstances.iterator();
     while (iter.hasNext())
     {
       SignalvideoDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).update((Signalvideo)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Write(Integer id) throws Exception
   {
     String haswrite = "1";
     Iterator iter = FindBySingalId(id).iterator();
     while (iter.hasNext())
     {
       Signalvideo persistentInstances = (Signalvideo)iter.next();
       persistentInstances.setHaswrite(haswrite);
       SignalvideoDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Signalvideo> FindBySingalId(Integer id) throws Exception
   {
     return SignalvideoDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
   }
 }
