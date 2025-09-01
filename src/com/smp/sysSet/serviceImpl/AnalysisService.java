 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.sysSet.dalImpl.CommonDAO;
 import com.smp.sysSet.service.IAnalysisService;
 import java.util.List;
 import java.util.Map;
 
 public class AnalysisService
   implements IAnalysisService
 {
   public List<Map> analysis(String sigids, String grouptype, String fromdate, String todate, String disfromdate, String distodate)
     throws Exception
   {
     try
     {
       return CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).Analysis(sigids, grouptype, fromdate, todate, disfromdate, distodate);
     } catch (Exception ex) {
       ex.printStackTrace();
     }return null;
   }
 
   public List<Map> analysisperiod(String sigids, String grouptype, String fromdate, String todate)
     throws Exception
   {
     try
     {
       return CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).AnalysisPeriod(sigids, grouptype, fromdate, todate);
     } catch (Exception ex) {
       ex.printStackTrace();
     }return null;
   }
 
   public String signalCopy(String sourceid, String goalids)
     throws Exception
   {
     try
     {
       return CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).SingleDataToAnotherSingle(sourceid, goalids);
     } catch (Exception ex) {
       ex.printStackTrace();
     }return null;
   }
 }
