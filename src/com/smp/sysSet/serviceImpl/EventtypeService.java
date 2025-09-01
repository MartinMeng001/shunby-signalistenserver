 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.sysSet.dalImpl.EventtypeDAO;
 import com.smp.sysSet.domain.Eventtype;
 import com.smp.sysSet.service.IEventtypeService;
 import java.util.List;
 
 public class EventtypeService
   implements IEventtypeService
 {
   public Eventtype FindByCode(Short code)
     throws Exception
   {
     List trnlist = EventtypeDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByCode(code);
     return (Eventtype)trnlist.get(0);
   }
 
   public List<Eventtype> FindAll() throws Exception
   {
     return EventtypeDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findAll();
   }
 
   public Eventtype FindByID(int id) throws Exception {
     return EventtypeDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findById(Integer.valueOf(id));
   }
   public Eventtype FindByChildNo(int no, int childno) throws Exception {
     return EventtypeDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).FindByChildNo(no, childno);
   }
 }
