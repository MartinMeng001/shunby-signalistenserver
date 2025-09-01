package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.A2GreenlosingChanextendDAO;
import com.smp.sysSet.domain.A2GreenlosingChanextend;
import com.smp.sysSet.service.IA2GreenlosingChanextendService;

public class A2GreenlosingChanextendService implements IA2GreenlosingChanextendService {

	@Override
	public Long save2(A2GreenlosingChanextend param) throws Exception {
		// TODO Auto-generated method stub
		if(A2GreenlosingChanextendDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())==null) return 0L;
		return A2GreenlosingChanextendDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(param);
	}
	@Override
	public String save(A2GreenlosingChanextend param) throws Exception {
	     try
	     {
	    	 A2GreenlosingChanextendDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(param);
	       return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("A2GreenlosingChanextendService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 A2GreenlosingChanextend transientInstance = A2GreenlosingChanextendDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 A2GreenlosingChanextendDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(A2GreenlosingChanextend param) throws Exception {
	     try
	     {
	    	 A2GreenlosingChanextendDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(param);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<A2GreenlosingChanextend> findAll() throws Exception {
	     try {
	    	 return A2GreenlosingChanextendDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<A2GreenlosingChanextend> findBetween(int fromindex, int toindex) throws Exception {
	     try {
	    	 //return A2GreenlosingChanextendDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromindex, toindex);
    	 }catch (Exception ex) {
    		 System.out.println("A2GreenlosingChanextendService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

}
