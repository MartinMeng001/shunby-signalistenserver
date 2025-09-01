 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.CommonDAO;
 import com.smp.sysSet.dalImpl.SignallightsruleDAO;
 import com.smp.sysSet.domain.Signallightsrule;
 import com.smp.sysSet.service.ISignallightsruleService;
 import java.util.Iterator;
 import java.util.List;
 
 public class SignallightsruleService
   implements ISignallightsruleService
 {
   public String Set(List<Signallightsrule> persistentInstances)
     throws Exception
   {
     Iterator iter = persistentInstances.iterator();
     while (iter.hasNext())
     {
       SignallightsruleDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty((Signallightsrule)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Clear(Integer id) throws Exception {
     CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).Execute("delete from signallightsrule where sigid=" + String.valueOf(id));
 
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Clear(Integer id, String sql) throws Exception {
     CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).Execute(sql + String.valueOf(id));
 
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String exec(String sql) throws Exception {
     CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).Execute(sql);
 
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Write(Integer id) throws Exception
   {
     String haswrite = "1";
     Iterator iter = FindBySingalId(id).iterator();
     while (iter.hasNext())
     {
       Signallightsrule persistentInstances = (Signallightsrule)iter.next();
       persistentInstances.setHaswrite(haswrite);
       SignallightsruleDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Signallightsrule> FindBySingalId(Integer id) throws Exception
   {
     return SignallightsruleDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
   }
 }
