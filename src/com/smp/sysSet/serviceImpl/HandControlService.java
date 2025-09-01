 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.HandcontrolDAO;
 import com.smp.sysSet.domain.Handcontrol;
 import com.smp.sysSet.service.IHandControlService;
 
 public class HandControlService
   implements IHandControlService
 {
   public String Insert(Handcontrol transientInstance) throws Exception
   {
     HandcontrolDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).save(transientInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 }