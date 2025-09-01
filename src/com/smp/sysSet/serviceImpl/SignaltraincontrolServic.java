 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignaltraincontrolDAO;
 import com.smp.sysSet.domain.Signaltraincontrol;
 
 public class SignaltraincontrolServic
 {
   public String save(Signaltraincontrol transientInstance)
     throws Exception
   {
     try
     {
       SignaltraincontrolDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).saveorupdate(transientInstance);
       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
     }
     return ErrorInfo.GetErrorMessage(2);
   }
 
   public Signaltraincontrol findById(Integer id)
     throws Exception
   {
     try
     {
       return SignaltraincontrolDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).findById(id); } catch (Exception e) {
     }
     return null;
   }
 }
