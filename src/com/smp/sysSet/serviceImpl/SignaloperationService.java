 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.sysSet.dalImpl.SignaloperationDAO;
 import com.smp.sysSet.domain.Signaloperation;
 import com.smp.sysSet.service.ISignaloperation;
 import java.util.List;
 
 public class SignaloperationService
   implements ISignaloperation
 {
   public List<Signaloperation> FindAll()
     throws Exception
   {
     return SignaloperationDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).FindAll();
   }
 
   public void Update(Signaloperation signaloperation) throws Exception
   {
     SignaloperationDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Update(signaloperation);
   }
 }
