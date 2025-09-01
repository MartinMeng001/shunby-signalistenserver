 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.SignaleventDAO;
 import com.smp.sysSet.domain.Signalevent;
 import com.smp.sysSet.service.ISignaleventService;
 import java.util.Date;
 import java.util.List;
 
 public class SignaleventService
   implements ISignaleventService
 {
   public String Insert(Signalevent transientInstance)
     throws Exception
   {
	  
      SignaleventDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).save(transientInstance);
      return ErrorInfo.GetErrorMessage(1);
   }
    public String Update(Signalevent transientInstance) throws Exception{
        SignaleventDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(transientInstance);
        return ErrorInfo.GetErrorMessage(1);
   }
   public List<Signalevent> FindAll()
     throws Exception
   {
     return SignaleventDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findAll();
   }
 
   public List<Signalevent> FindBySingalId(Integer signalid)
     throws Exception
   {
     return SignaleventDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(signalid));
   }
   public Signalevent FindByEventId(Integer eventid){
       return SignaleventDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(eventid);
   }
   public List<Signalevent> FindByCondition(Date fromdate, Date todate) throws Exception {
     return SignaleventDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).FindByCondition(fromdate, todate);
   }
 
   public List<Signalevent> FindByDate(Date alertdate) throws Exception {
     return SignaleventDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByProperty("eventtime", alertdate);
   }
 
   public List<Signalevent> FindByType(int eventno, int eventchildno) throws Exception
   {
     return SignaleventDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).FindByType(eventno, eventchildno);
   }
   public int IsCanInsert(int sigid, int eventno, int eventchildno, String eventContent, Date eventTime) throws Exception {
     return SignaleventDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).IsCanInsert(sigid, eventno, eventchildno, eventContent, eventTime);
   }
 }
