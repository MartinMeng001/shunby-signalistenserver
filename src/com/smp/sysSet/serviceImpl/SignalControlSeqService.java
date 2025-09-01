 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignalcontrolseqDAO;
 import com.smp.sysSet.domain.Signalcontrolseq;
 import com.smp.sysSet.service.ISignalControlSeqService;
 import java.util.Iterator;
 import java.util.List;
 
 public class SignalControlSeqService
   implements ISignalControlSeqService
 {
   public String Update(List<Signalcontrolseq> persistentInstances)
     throws Exception
   {
     Iterator iter = persistentInstances.iterator();
     while (iter.hasNext())
     {
       SignalcontrolseqDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty((Signalcontrolseq)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Write(Integer id) throws Exception
   {
     String haswrite = "1";
     Iterator iter = FindBySingalId(id).iterator();
     while (iter.hasNext())
     {
       Signalcontrolseq persistentInstances = (Signalcontrolseq)iter.next();
       persistentInstances.setHaswrite(haswrite);
       SignalcontrolseqDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Signalcontrolseq> FindBySingalId(Integer id) throws Exception
   {
     return SignalcontrolseqDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
   }
 
   public List<Signalcontrolseq> FindBySingalIdByType(Integer id, Integer type) throws Exception {
     return SignalcontrolseqDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByPropertyByType("signal", new SignalService().FindById(id), type);
   }
 }
