 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignalDAO;
 import com.smp.sysSet.dalImpl.SignallightsDAO;
 import com.smp.sysSet.domain.Signallights;
 import com.smp.sysSet.service.ISignallightsService;
 import java.util.Iterator;
 import java.util.List;
 import org.springframework.context.ApplicationContext;
 
 public class SignallightsService
   implements ISignallightsService
 {
   private SignallightsDAO SignallightsDAO = new SignallightsDAO();
 
   public SignallightsDAO getSignallightsDAO() { return this.SignallightsDAO; }
 
   public void setSignallightsDAO(SignallightsDAO signallightsDAO)
   {
     this.SignallightsDAO = signallightsDAO;
   }
 
   public String Update(List<Signallights> persistentInstances) throws Exception {
     Iterator iter = persistentInstances.iterator();
     while (iter.hasNext())
     {
       SignallightsDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).update((Signallights)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Write(Integer id) throws Exception
   {
     String haswrite = "1";
     Iterator iter = FindBySingalId(id).iterator();
     while (iter.hasNext())
     {
       Signallights persistentInstances = (Signallights)iter.next();
       persistentInstances.setHaswrite(haswrite);
       SignallightsDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Signallights> FindBySingalId(Integer id) throws Exception
   {
     return SignallightsDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
   }
 
   public List<Signallights> FindBySingalIdForJob(Integer id, ApplicationContext context) throws Exception {
     return SignallightsDAO.getFromApplicationContext(context).findByProperty("signal", ((SignalService)context.getBean("SignalService")).getSignalDAO().findById(id));
   }
 }
