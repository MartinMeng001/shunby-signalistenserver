 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignaldayschedulelabDAO;
 import com.smp.sysSet.domain.Signaldayschedulelab;
 import com.smp.sysSet.service.ISignalHolidayscheduleLabService;
 import java.util.List;
 
 public class SignalHolidayscheduleLabService
   implements ISignalHolidayscheduleLabService
 {
   public String Insert(Signaldayschedulelab transientInstance)
     throws Exception
   {
     SignaldayschedulelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).save(transientInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Update(Signaldayschedulelab persistentInstance) throws Exception
   {
     SignaldayschedulelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).update(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Delete(Integer id) throws Exception
   {
     SignaldayschedulelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).delete(FindById(id));
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public Signaldayschedulelab FindById(Integer id) throws Exception
   {
     return SignaldayschedulelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findById(id);
   }
 
   public List<Signaldayschedulelab> FindAll() throws Exception
   {
     return SignaldayschedulelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findAll();
   }
 
   public List<Signaldayschedulelab> FindByCondition(String shape, String strategytitle)
     throws Exception
   {
     return SignaldayschedulelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByCondition(shape, strategytitle);
   }
 }
