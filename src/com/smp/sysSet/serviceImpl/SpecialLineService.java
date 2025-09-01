 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.Common;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.CommonDAO;
 import com.smp.sysSet.dalImpl.SpeciallineDAO;
 import com.smp.sysSet.dalImpl.SpecialservicecontrolDAO;
 import com.smp.sysSet.dalImpl.SpecialservicecrossDAO;
 import com.smp.sysSet.domain.Signal;
 import com.smp.sysSet.domain.Specialline;
 import com.smp.sysSet.domain.Specialservicecontrol;
 import com.smp.sysSet.domain.Specialservicecross;
 import com.smp.sysSet.service.ISpecialLineService;
 import java.util.Iterator;
 import java.util.List;
 
 public class SpecialLineService implements ISpecialLineService
 {
   public String Insert(Specialline persistentInstance) throws Exception
   {
           SpeciallineDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(persistentInstance);
           return ErrorInfo.GetErrorMessage(1);
   }
   public String Merge(Specialline persistentInstance) throws Exception {
           SpeciallineDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).merge(persistentInstance);
           return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Update(Specialline persistentInstance) throws Exception
   {
           SpeciallineDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(persistentInstance);
           return ErrorInfo.GetErrorMessage(1);
   }
 
   public String Delete(Integer lineid) throws Exception
   {
           SpeciallineDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).delete(FindById(lineid));
           return ErrorInfo.GetErrorMessage(1);
   }
   public String DeleteCrossAndRoute(Integer lineid) throws Exception {
           SpeciallineDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).deleteCrossAndRoute(lineid);
           return ErrorInfo.GetErrorMessage(1);
   }
 
   public Specialline FindById(Integer lineid) throws Exception
   {
           return SpeciallineDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(lineid);
   }
 
   public List<Specialline> FindAll() throws Exception
   {
           return SpeciallineDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
   }
 
   public List<Signal> FindByLineId(Integer lineid) throws Exception
   {
           return CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).Find("select a.* from Signal a join SpecialServiceCross c on c.crossid = a.crossid where c.sid=" + String.valueOf(lineid), 1);
   }
   
   public String DeleteItem(List<Specialservicecross> Instances) throws Exception{
        Iterator niter = Instances.iterator();
           while (niter.hasNext()){
                   SpecialservicecrossDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).delete((Specialservicecross)niter.next());
           }
           return ErrorInfo.GetErrorMessage(1);
   }
   public String SaveItem(Integer lineid, List<Specialservicecross> Instances) throws Exception
   {
           Iterator niter = Instances.iterator();
           while (niter.hasNext()){
                   SpecialservicecrossDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).attachDirty((Specialservicecross)niter.next());
           }
           return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Specialservicecross> FindItemById(Integer lineid) throws Exception
   {
           return (List)SpeciallineDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(lineid).getSpecialservicecrosses();
   }
 
   public String InsertControl(Integer lineid, List<Specialservicecontrol> Instances) throws Exception
   {
           Iterator niter = Instances.iterator();
           while (niter.hasNext()) {
                   SpecialservicecontrolDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).attachDirty((Specialservicecontrol)niter.next());
           }
           return ErrorInfo.GetErrorMessage(1);
   }
 
   public String UpdateControl(Integer lineid, List<Specialservicecontrol> Instances) throws Exception
   {
           Iterator niter = Instances.iterator();
           while (niter.hasNext()){
                   SpecialservicecontrolDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).attachDirty((Specialservicecontrol)niter.next());
           }
           return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Specialservicecontrol> FindAllControl(Integer lineid) throws Exception
   {
           return Common.SetConvertList(SpeciallineDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(lineid).getSpecialservicecontrols());
   }
 
   public String WriteControl(Integer lineid) throws Exception
   {
           return ErrorInfo.GetErrorMessage(1);
   }
 }
