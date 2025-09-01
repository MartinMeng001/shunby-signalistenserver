 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.CommonDAO;
 import com.smp.sysSet.dalImpl.SignaldayscheduleDAO;
 import com.smp.sysSet.domain.Signaldayschedule;
 import com.smp.sysSet.service.ISignalWeekscheduleService;
 import java.util.Iterator;
 import java.util.List;
 
 public class SignalWeekscheduleService
   implements ISignalWeekscheduleService
 {
   public String Update(List<Signaldayschedule> persistentInstance)
     throws Exception
   {
     Iterator iter = persistentInstance.iterator();
     while (iter.hasNext())
     {
       SignaldayscheduleDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).update((Signaldayschedule)iter.next());
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Write(Integer id) throws Exception
   {
     String haswrite = "1";
     Iterator iter = FindBySingalId(id).iterator();
     while (iter.hasNext())
     {
       Signaldayschedule persistentInstances = (Signaldayschedule)iter.next();
       persistentInstances.setHaswrite(haswrite);
       SignaldayscheduleDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
     }
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Signaldayschedule> FindBySingalId(Integer id) throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Find("select a.* from signaldayschedule a join signal c on c.sigid = a.sigid where a.isactive='1' and a.type = 0 and c.sigid=" + String.valueOf(id), 11);
   }
 
   public String updatePhaseCode(Integer Sigid) throws Exception {
     SignaldayscheduleDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).updateSchemeNo(Sigid);
     return ErrorInfo.GetErrorMessage(1);
   }
 }

