package com.smp.sysSet.serviceImpl;

import java.util.Date;
import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.A2GreenlosingChanbasicDAO;
import com.smp.sysSet.domain.A2GreenlosingChanbasic;
import com.smp.sysSet.service.IA2GreenlosingChanbasicService;

public class A2GreenlosingChanbasicService implements IA2GreenlosingChanbasicService {

	@Override
	public String save(A2GreenlosingChanbasic param) throws Exception {
	     try
	     {
	    	 A2GreenlosingChanbasicDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(param);
	       return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("A2GreenlosingChanbasicService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 A2GreenlosingChanbasic transientInstance = A2GreenlosingChanbasicDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 A2GreenlosingChanbasicDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(A2GreenlosingChanbasic param) throws Exception {
	     try
	     {
	    	 A2GreenlosingChanbasicDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(param);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<A2GreenlosingChanbasic> findAll() throws Exception {
	     try {
	    	 return A2GreenlosingChanbasicDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<A2GreenlosingChanbasic> findBetween(int fromindex, int toindex) throws Exception {
	     try {
	    	 Date begin = new Date(123, 6, 27, 0, 0, 0);
	    	 Date end = new Date();
	    	 return A2GreenlosingChanbasicDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(begin, end);
    	 }catch (Exception ex) {
    		 System.out.println("A2GreenlosingChanbasicService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

}
