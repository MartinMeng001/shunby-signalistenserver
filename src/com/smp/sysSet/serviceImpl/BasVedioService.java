 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.sysSet.dalImpl.BasVideoDao;
 import com.smp.sysSet.domain.BasVideo;
 import com.smp.sysSet.service.IBasVedioService;
 import java.util.List;
 import java.util.Set;
 
 public class BasVedioService
   implements IBasVedioService
 {
   public List<BasVideo> FindById(Integer id)
     throws Exception
   {
     return BasVideoDao.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).FindById(id);
   }
 
   public void Update(Set<BasVideo> basVideo) throws Exception
   {
     try
     {
       for (BasVideo item : basVideo)
         BasVideoDao.getFromApplicationContext(
           ApplicationContextFactory.CreateInstance()).Update(
           item);
     }
     catch (Exception localException)
     {
     }
   }
 }
