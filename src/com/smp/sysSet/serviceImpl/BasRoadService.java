 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.BasRoadDAO;
 import com.smp.sysSet.domain.BasRoad;
 import com.smp.sysSet.service.IBasRoadService;
 import java.util.List;
 
 public class BasRoadService
   implements IBasRoadService
 {
   public String Insert(BasRoad transientInstance)
     throws Exception
   {
     BasRoadDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).save(transientInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Update(BasRoad persistentInstance) throws Exception {
     BasRoadDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).update(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Delete(Integer id) throws Exception {
     BasRoadDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).delete(FindById(id));
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public BasRoad FindById(Integer id) throws Exception {
     return BasRoadDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findById(id);
   }
 
   public List<BasRoad> FindAll() throws Exception {
     return BasRoadDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findAll();
   }
 }
