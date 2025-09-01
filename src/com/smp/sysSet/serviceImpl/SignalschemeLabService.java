 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignalschemelabDAO;
 import com.smp.sysSet.domain.Signalschemelab;
 import com.smp.sysSet.service.ISignalschemeLabService;
 import java.util.List;
 
 public class SignalschemeLabService
   implements ISignalschemeLabService
 {
   public String Insert(Signalschemelab transientInstance)
     throws Exception
   {
     SignalschemelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).save(transientInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Update(Signalschemelab persistentInstance) throws Exception
   {
     SignalschemelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Delete(Integer id) throws Exception
   {
     SignalschemelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).delete(FindById(id));
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public Signalschemelab FindById(Integer id) throws Exception
   {
     return SignalschemelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findById(id);
   }
 
   public List<Signalschemelab> FindAll() throws Exception
   {
     return SignalschemelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findAll();
   }
 
   public List<Signalschemelab> FindByCondition(String shape, String schemeName) throws Exception
   {
     return SignalschemelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByCondition(shape, schemeName);
   }
 }
