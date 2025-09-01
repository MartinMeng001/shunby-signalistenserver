 package com.smp.sysSet.serviceImpl;
 
 import com.smp.common.ErrorInfo;
 import com.smp.sysSet.domain.Recommendhistory;
 import com.smp.sysSet.domain.Recommendrec;
 import com.smp.sysSet.domain.Signal;
 import com.smp.sysSet.service.IRecommendrecService;
 import java.util.List;
 
 public class RecommendrecService
   implements IRecommendrecService
 {
   public String Insert(Recommendrec persistentInstance)
     throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public List<Signal> FindRecommendsig(Integer recordid)
     throws Exception
   {
     return null;
   }
 
   public String SaveRecommendsig(Integer recordid, List<Signal> Instances) throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public String InsertRecommendhistory(Integer recordid, Recommendhistory Instances)
     throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 
   public Boolean HasHistory(Integer Specialid) throws Exception
   {
     return null;
   }
 
   public String ClearHistory(Integer Specialid) throws Exception
   {
     return ErrorInfo.GetErrorMessage(1);
   }
 }
