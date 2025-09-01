 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.BasCrossDAO;
 import com.smp.sysSet.domain.BasCross;
 import com.smp.sysSet.service.IBasCrossService;
 import java.util.List;
 
 public class BasCrossService
   implements IBasCrossService
 {
   public String save(BasCross transientInstance)
     throws Exception
   {
     try
     {
       BasCrossDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).save(
         transientInstance);
       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
     }
     return ErrorInfo.GetErrorMessage(2);
   }
 
   public String delete(Integer id) throws Exception
   {
     try
     {
       BasCross transientInstance = BasCrossDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).findById(id.intValue());
       transientInstance.setIsactive("0");
       BasCrossDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).update(
         transientInstance);
       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
     }
     return ErrorInfo.GetErrorMessage(2);
   }
 
   public String deleteChannel(Integer CrossID) throws Exception
   {
     try
     {
       BasCrossDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).deleteChannel(CrossID);
       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
     }
     return ErrorInfo.GetErrorMessage(2);
   }
 
   public String Update(BasCross persistentInstance) throws Exception
   {
     try
     {
       BasCrossDAO.getFromApplicationContext(
         ApplicationContextFactory.CreateInstance()).update(
         persistentInstance);
       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
     }
     return ErrorInfo.GetErrorMessage(2);
   }
 
   public BasCross findById(Integer id) throws Exception
   {
     try {
       return BasCrossDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(id.intValue());
     } catch (Exception ex) {
       ex.printStackTrace();
     }return null;
   }
 
   public List<BasCross> findAll() throws Exception
   {
     try {
       return BasCrossDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
     }
     catch (Exception ex) {
       ex.printStackTrace();
     }return null;
   }
 
   public List findAllWithSignal() throws Exception
   {
     try
     {
       return BasCrossDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAllWithSignal();
     }
     catch (Exception ex) {
       ex.printStackTrace();
     }return null;
   }
 
   public List findAllWithsbAndownSignal()
     throws Exception
   {
     try
     {
       return BasCrossDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAllWithSbAndOwnSignal();
     }
     catch (Exception ex) {
       ex.printStackTrace();
     }return null;
   }
 
   public List<BasCross> findByIDS(String ids) throws Exception
   {
     try
     {
       return BasCrossDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findByIDS(ids);
     }
     catch (Exception ex) {
       ex.printStackTrace();
     }return null;
   }
 
   public List findByRegionID(int id) throws Exception
   {
     return BasCrossDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).findByRegionID(id);
   }
 
   public String getSignalIpByCrossid(int crossid) {
     String sql = "select s.sigid from bas_cross c,signal s where c.crossid=s.crossid and c.isactive=1 and c.crossid=" + crossid;
     try {
       List list = new CommonService().execSQLQuery(sql, null);
       return list.get(0).toString();
     }
     catch (Exception localException) {
     }
     return null;
   }
 
   public void deleteChannelizationByCrossid(int crossid) throws Exception
   {
     String sql = "delete bas_channelization c where c.crossid=" + crossid;
     new CommonService().execSQL(sql);
   }
 }
