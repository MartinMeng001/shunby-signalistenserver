 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignalphaselabDAO;
 import com.smp.sysSet.domain.Signalphaselab;
 import com.smp.sysSet.service.ISignalPhaseLabService;
 import java.util.List;
 
 public class SignalPhaseLabService
   implements ISignalPhaseLabService
 {
   public String Insert(Signalphaselab transientInstance)
     throws Exception
   {
     SignalphaselabDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(transientInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Update(Signalphaselab persistentInstance) throws Exception
   {
     SignalphaselabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).update(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Delete(Integer id) throws Exception
   {
     SignalphaselabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).delete(FindById(id));
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public Signalphaselab FindById(Integer id) throws Exception
   {
     return SignalphaselabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findById(id);
   }
 
   public List<Signalphaselab> FindAll() throws Exception
   {
     return SignalphaselabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findAll();
   }
 
   public List<Signalphaselab> FindByCondition(String shape, String phaseName) throws Exception
   {
     return SignalphaselabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByCondition(shape, phaseName);
   }
 }
