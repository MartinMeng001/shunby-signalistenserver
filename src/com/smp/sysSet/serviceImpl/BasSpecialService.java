 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.BasSpecialDAO;
 import com.smp.sysSet.domain.BasSpecial;
 import com.smp.sysSet.domain.BasSpecialcross;
 import com.smp.sysSet.domain.BasSpecialitem;
 import com.smp.sysSet.domain.BasSpecialitemcontrol;
 import com.smp.sysSet.domain.Signal;
 import com.smp.sysSet.service.IBasSpecialService;
 import java.util.List;
 
 public class BasSpecialService
   implements IBasSpecialService
 {
   public String Insert(BasSpecial persistentInstance)
     throws Exception
   {
     BasSpecialDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).save(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Update(BasSpecial persistentInstance) throws Exception
   {
     BasSpecialDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).update(persistentInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Delete(Integer id) throws Exception
   {
     BasSpecialDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).delete(FindById(id));
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public BasSpecial FindById(Integer id) throws Exception
   {
     return BasSpecialDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findById(id);
   }
 
   public List<BasSpecial> FindAll() throws Exception
   {
     return BasSpecialDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findAll();
   }
 
   public List<Signal> FindBySpecialId(Integer Specialid)
     throws Exception
   {
     return null;
   }
 
   public String SaveItem(Integer Specialid, List<Signal> Instances) throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<BasSpecialcross> FindItemById(Integer Specialid) throws Exception
   {
     return null;
   }
 
   public String InsertPeriod(Integer Specialid, List<BasSpecialitem> Instances)
     throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String UpdatePeriod(Integer Specialid, List<BasSpecialitem> Instances) throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<BasSpecialitem> FindAllPeriod(Integer Specialid) throws Exception
   {
     return null;
   }
 
   public String InsertPeriodControl(Integer Specialid, List<BasSpecialitemcontrol> Instances)
     throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String UpdatePeriodControl(Integer Specialid, List<BasSpecialitemcontrol> Instances) throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<BasSpecialitemcontrol> FindAllPeriodControl(Integer Specialid) throws Exception
   {
     return null;
   }
 
   public String WriteControl(Integer Specialid)
     throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 }
