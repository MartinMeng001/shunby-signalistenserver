 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.dalImpl.DetectiondataDAO;
 import com.smp.sysSet.domain.Detectiondata;
 import com.smp.sysSet.service.IDetectionDataService;
 import java.util.List;
 import java.util.Map;
 
 public class DetectionDataService implements IDetectionDataService
 {
   public String Insert(Detectiondata transientInstance) throws Exception
   {
     DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(transientInstance);
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Detectiondata> FindAll() throws Exception
   {
     return DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
   }
 
   public List<Object[]> Query(String sigids, String fromdate, String todate, int page, int rows) throws Exception {
     return DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).GetDetailQuery(sigids, fromdate, todate, page, rows);
   }
   
    public List<Object[]> QueryWithMinute(String sigids, String fromdate, String todate, int page, int rows) throws Exception {
     return DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).GetDetailQueryWithMinute(sigids, fromdate, todate, page, rows);
   }
   public List<Object[]> QueryAsType(String sigids, String fromdate, String todate, int type) throws Exception {
	     return DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).GetDetailAsType(sigids, fromdate, todate, type);
	   }
   public List<Object[]> QueryAsType1(String sigids, String fromdate, String todate) throws Exception {
	     return DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).GetDetailAsType1(sigids, fromdate, todate);
	   }
   public List<Object[]> QueryByMode(String sigids, String fromdate, String todate, int page, int rows, int mode) throws Exception {
     return DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).GetDetailQueryByMode(sigids, fromdate, todate, page, rows, mode);
   }
   public int QueryTotal(String sigids, String fromdate, String todate) throws Exception
   {
     return DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).GetDetailQueryTotal(sigids, fromdate, todate);
   }
   public List<Object[]> QueryMaxCountsByMode2(String sigids, String fromdate, String todate, int mode, int reqnums) throws Exception
   {
     return DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).GetDetailQueryMaxCountsByMode2(sigids, fromdate, todate, mode, reqnums);
   } 
   public List<Object[]> QueryMaxCountsByMode(String sigids, String fromdate, String todate, int mode, int reqnums) throws Exception
   {
     return DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).GetDetailQueryMaxCountsByMode(sigids, fromdate, todate, mode, reqnums);
   }   
   public int QueryTotalByMode(String sigids, String fromdate, String todate, int mode) throws Exception
   {
     return DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).GetDetailQueryTotalByMode(sigids, fromdate, todate, mode);
   }   
    public int QueryTotalWithMinute(String sigids, String fromdate, String todate) throws Exception
   {
      return DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).GetDetailQueryTotal(sigids, fromdate, todate);
   }
   public List<Map> GetPeriod(String sigids, String fromdate, String todate) throws Exception
   {
     return DetectiondataDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).GetPeriod(sigids, fromdate, todate);
   }
 }
