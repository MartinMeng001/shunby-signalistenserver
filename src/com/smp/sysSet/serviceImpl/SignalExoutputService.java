 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignalexoutputDAO;
 import com.smp.sysSet.domain.Signalexoutput;
 import com.smp.sysSet.service.ISignalExoutputService;
 import java.util.Iterator;
 import java.util.List;
 
 public class SignalExoutputService
   implements ISignalExoutputService
 {
   public String Update(List<Signalexoutput> persistentInstances)
     throws Exception
   {
     Iterator iter = persistentInstances.iterator();
     while (iter.hasNext())
     {
       SignalexoutputDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty((Signalexoutput)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String UpdateOne(Signalexoutput persistentInstances) throws Exception {
     SignalexoutputDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).DeleteSignalExoutputTime(persistentInstances.getItemid());
     SignalexoutputDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
 
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Write(Integer id) throws Exception
   {
     String haswrite = "1";
     Iterator iter = FindBySingalId(id).iterator();
     while (iter.hasNext())
     {
       Signalexoutput persistentInstances = (Signalexoutput)iter.next();
       persistentInstances.setHaswrite(haswrite);
       SignalexoutputDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Signalexoutput> FindBySingalId(Integer id) throws Exception
   {
     return SignalexoutputDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
   }
 
   public Signalexoutput FindById(Integer id) throws Exception {
     return SignalexoutputDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findById(id);
   }
 }
