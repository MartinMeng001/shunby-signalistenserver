 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignaldayplanlabDAO;
 import com.smp.sysSet.domain.Signaldayplanlab;
 import com.smp.sysSet.service.ISignaldayplanLabService;
 import java.util.List;
 
 public class SignaldayplanLabService
   implements ISignaldayplanLabService
 {
   public String Insert(Signaldayplanlab transientInstance)
     throws Exception
   {
     SignaldayplanlabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).save(transientInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Update(Signaldayplanlab persistentInstance) throws Exception
   {
     SignaldayplanlabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).update(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Delete(Integer id) throws Exception
   {
     SignaldayplanlabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).delete(FindById(id));
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public Signaldayplanlab FindById(Integer id) throws Exception
   {
     return SignaldayplanlabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findById(id);
   }
 
   public List<Signaldayplanlab> FindAll() throws Exception
   {
     return SignaldayplanlabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findAll();
   }
 
   public List<Signaldayplanlab> FindByCondition(String shape, String dayplanName) throws Exception
   {
     return SignaldayplanlabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByCondition(shape, dayplanName);
   }
 }
