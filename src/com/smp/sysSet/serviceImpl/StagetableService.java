 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.StagetableDAO;
 import com.smp.sysSet.domain.Stagetable;
 import com.smp.sysSet.service.IStagetableService;
 import java.util.List;
 
 public class StagetableService
   implements IStagetableService
 {
   public String Insert(Stagetable transientInstance)
     throws Exception
   {
     StagetableDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).save(transientInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Update(Stagetable persistentInstance) throws Exception
   {
     StagetableDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).DeleteSignalStage(Integer.valueOf(persistentInstance.getStagetableid()));
     StagetableDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).save(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Delete(Integer id) throws Exception {
     StagetableDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).delete(FindById(id));
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public Stagetable FindById(Integer id) throws Exception {
     return StagetableDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findById(id);
   }
 
   public List<Stagetable> FindAll() throws Exception {
     return StagetableDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findAll();
   }
 
   public List<Stagetable> FindBySignal(Integer id) throws Exception
   {
     return StagetableDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
   }
 }
