package com.smp.sysSet.serviceImpl;

import java.util.Date;
import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.AlphaAnalysisResultDAO;
import com.smp.sysSet.domain.AlphaAnalysisResult;
import com.smp.sysSet.service.IAlphaAnalysisResultService;

public class AlphaAnalysisResultService implements IAlphaAnalysisResultService {

	@Override
	public String save(AlphaAnalysisResult paramAnalysisResult) throws Exception {	
	     try
	     {
	       AlphaAnalysisResultDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(paramAnalysisResult);
	       return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("AlphaAnalysisResultService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
		// TODO Auto-generated method stub
		//return null;
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 AlphaAnalysisResult transientInstance = AlphaAnalysisResultDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	       AlphaAnalysisResultDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
		// TODO Auto-generated method stub
		//return null;
	}

	@Override
	public String Update(AlphaAnalysisResult paramAnalysisResult) throws Exception {
	     try
	     {
	    	 AlphaAnalysisResultDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(paramAnalysisResult);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
		// TODO Auto-generated method stub
		//return null;
	}

	@Override
	public List<AlphaAnalysisResult> findAll() throws Exception {
	     try {
	    	 return AlphaAnalysisResultDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<AlphaAnalysisResult> findBetween(Date fromdate, Date todate) throws Exception {
	     try {
	    	 return AlphaAnalysisResultDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromdate, todate);
    	 }catch (Exception ex) {
    		 System.out.println("AlphaAnalysisResultService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

//	@Override
//	public List<AlphaAnalysisResult> findBetween(String fromdate, String todate) throws Exception {
//		// TODO Auto-generated method stub
//		return null;
//	}
}
