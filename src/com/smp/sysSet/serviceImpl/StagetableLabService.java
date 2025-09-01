 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.StagetablelabDAO;
 import com.smp.sysSet.domain.Stagetablelab;
 import com.smp.sysSet.service.IStagetableLabService;
 import java.util.List;
 
 public class StagetableLabService
   implements IStagetableLabService
 {
   public String Insert(Stagetablelab transientInstance)
     throws Exception
   {
     StagetablelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).save(transientInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Update(Stagetablelab persistentInstance) throws Exception
   {
     StagetablelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).update(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Delete(Integer id)
     throws Exception
   {
     StagetablelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).delete(FindById(id));
 
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public Stagetablelab FindById(Integer id) throws Exception
   {
     return StagetablelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findById(id);
   }
 
   public List<Stagetablelab> FindAll() throws Exception
   {
     return StagetablelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findAll();
   }
 
   public List<Stagetablelab> FindByCondition(String shape, String stageName) throws Exception
   {
     return StagetablelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByCondition(shape, stageName);
   }
 
   public List<Stagetablelab> FindByShape(String shape) throws Exception {
     return StagetablelabDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByShape(shape);
   }
 }
