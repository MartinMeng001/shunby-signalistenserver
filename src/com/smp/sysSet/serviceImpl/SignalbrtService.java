 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignalbrtDAO;
 import com.smp.sysSet.domain.Signalbrt;
 import com.smp.sysSet.service.ISignalbrtService;
 import java.util.List;
 
 public class SignalbrtService
   implements ISignalbrtService
 {
   public String save(Signalbrt transientInstance)
     throws Exception
   {
     try
     {
       SignalbrtDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).save(
         transientInstance);
       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
     }
     return ErrorInfo.GetErrorMessage(2);
   }
 
   public String delete(Integer id)
     throws Exception
   {
     try
     {
       Signalbrt transientInstance = SignalbrtDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).findById(id);
       SignalbrtDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).delete(transientInstance);
       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
     }
     return ErrorInfo.GetErrorMessage(2);
   }
 
   public String Update(Signalbrt persistentInstance)
     throws Exception
   {
     try
     {
       SignalbrtDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).update(
         persistentInstance);
       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
     }
     return ErrorInfo.GetErrorMessage(2);
   }
 
   public Signalbrt findById(Integer id) throws Exception
   {
     try {
       return SignalbrtDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(id);
     } catch (Exception ex) {
       ex.printStackTrace();
     }return null;
   }
 
   public List<Signalbrt> findAll() throws Exception
   {
     try {
       return SignalbrtDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
     }
     catch (Exception ex) {
       ex.printStackTrace();
     }return null;
   }
 
   public List findAllWithSignal(Integer sigid)
     throws Exception
   {
     try
     {
       return SignalbrtDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(sigid));
     }
     catch (Exception ex) {
       ex.printStackTrace();
     }return null;
   }
 
   public int findByUniqueProperty(Signalbrt instance)
     throws Exception
   {
     try
     {
       return SignalbrtDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findByUniqueProperty(instance).intValue();
     }
     catch (Exception ex) {
       ex.printStackTrace();
     }return 0;
   }
 
   public boolean isRouteIdExist(Integer sigid, Integer signalbrtid, Integer brtline)
   {
     try {
       return SignalbrtDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).isRouteIdExist(sigid, signalbrtid, brtline);
     } catch (Exception e) {
       e.printStackTrace();
     }return true;
   }
 }

