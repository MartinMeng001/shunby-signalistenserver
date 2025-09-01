package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.AlphaAlarmPhoneNumberDAO;
import com.smp.sysSet.domain.AlphaAlarmPhoneNumber;
import com.smp.sysSet.service.IAlphaAlarmPhoneNumberService;

public class AlphaAlarmPhoneNumberService implements IAlphaAlarmPhoneNumberService {

	@Override
	public String save(AlphaAlarmPhoneNumber paramAnalysisResult) throws Exception {
	     try
	     {
	    	 System.out.println("paramAnalysisResult.getPhoneNumber() = " + paramAnalysisResult.getPhoneNumber());
	    	 System.out.println("paramAnalysisResult.getAllowCrossList() = " + paramAnalysisResult.getAllowCrossList());
	    	 System.out.println("paramAnalysisResult.getAllowRegionList() = " + paramAnalysisResult.getAllowRegionList());
	    	 System.out.println("paramAnalysisResult.getAllowTypeList() = " + paramAnalysisResult.getAllowTypeList());
	    	 AlphaAlarmPhoneNumberDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(paramAnalysisResult);
	       return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("AlphaAlarmPhoneNumberService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 AlphaAlarmPhoneNumber transientInstance = AlphaAlarmPhoneNumberDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 AlphaAlarmPhoneNumberDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(AlphaAlarmPhoneNumber paramAnalysisResult) throws Exception {
	     try
	     {
	    	 AlphaAlarmPhoneNumberDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(paramAnalysisResult);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<AlphaAlarmPhoneNumber> findAll() throws Exception {
	     try {
	    	 return AlphaAlarmPhoneNumberDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<AlphaAlarmPhoneNumber> findBetween(int fromindex, int toindex) throws Exception {
	     try {
	    	 return AlphaAlarmPhoneNumberDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromindex, toindex);
    	 }catch (Exception ex) {
    		 System.out.println("AlphaAlarmPhoneNumberService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

}
