 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
import com.smp.sysSet.dalImpl.BasCrossDAO;
import com.smp.sysSet.dalImpl.CommonDAO;
 import com.smp.sysSet.service.ICommonService;
 import java.util.List;
 
 public class CommonService
   implements ICommonService
 {
   private CommonDAO CommonDAO = new CommonDAO();
 
   public CommonDAO getCommonDAO()
   {
     return this.CommonDAO;
   }
 
   public void setCommonDAO(CommonDAO commonDAO) {
     this.CommonDAO = commonDAO;
   }

   public String UpdateSignalEvent(Integer sigleID, String eventcode, String eventno, Integer eventtime, String eventvalue, Integer solveTime, String evetChildNo, String eventContent)
     throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).UpdateSignalEvent(sigleID.intValue(), eventcode, eventno, eventtime.intValue(), 
       eventvalue, solveTime.intValue(), evetChildNo, eventContent);
   }
 
   public String UpdateDetectionData(String v_sigip, Object v_time, Object v_speed, Object v_flow, Object v_occupancy, Object v_density, Object v_vehiclelength, Object v_vehicletimespan, Object v_bigvehicle, Object v_middlevehicle, Object v_smallvehicle, Object v_detectno, Object v_queuelength, int isqueenlength)
     throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).UpdateDetectionData(v_sigip, v_time, v_speed, 
       v_flow, v_occupancy, v_density, 
       v_vehiclelength, v_vehicletimespan, v_bigvehicle, v_middlevehicle, 
       v_smallvehicle, v_detectno, v_queuelength, isqueenlength);
   }
 
   public String GreenWaveAlgorithm(int lineid, double pgreenspeed, String commonPeriod, String phaseDifference, String reverseSpeed)
     throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).GreenWaveAlgorithm(lineid, pgreenspeed, commonPeriod, phaseDifference, reverseSpeed);
   }
 
   public String updateCoordinatorIssued(int lineid) throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).updateCoordinatorIssued(lineid);
   }
 
   public String updateCoordinatorRegionIssued(int lineid) throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).updateCoordinatorRegionIssued(lineid);
   }
 
   public String UpdateCoordinationCorss(int vCid) throws Exception
   {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).UpdateCoordinationCorss(vCid);
   }
 
   public List execSQLQuery(String sql, List<Object> params) throws Exception {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).execSQLQuery(sql, params);
   }
 
   public void ExecuteSQLParams(String sql, List<Object> params) throws Exception {
     CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).ExecuteSQLParams(sql, params);
   }
 
   public List execSQLQuery(String sql, int page, int rows) throws Exception {
     return CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).execSQLQuery(sql, page, rows);
   }
 
   public void execSQL(String sql) throws Exception {
     CommonDAO.getFromApplicationContext(
       ApplicationContextFactory.CreateInstance()).Execute(sql);
   }
 
   public boolean isunique(String sql, List<Object> params) throws Exception
   {
     boolean isunique = true;
     try
     {
       List rtnlist = new CommonService().execSQLQuery(sql, params);
       if (rtnlist.size() > 0) {
         isunique = false;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     return isunique;
   }
 }
