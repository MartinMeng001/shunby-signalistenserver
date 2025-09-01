package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.A1NtciptableTempDAO;
import com.smp.sysSet.domain.A1NtciptableTemp;
import com.smp.sysSet.service.IA1NtciptableTempService;

public class A1NtciptableTempService implements IA1NtciptableTempService {

	@Override
	public String save(A1NtciptableTemp param) throws Exception {
	     try
	     {
	    	 A1NtciptableTempDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(param);
	       return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("A1NtciptableTempService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 A1NtciptableTemp transientInstance = A1NtciptableTempDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 A1NtciptableTempDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(A1NtciptableTemp param) throws Exception {
	     try
	     {
	    	 A1NtciptableTempDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(param);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<A1NtciptableTemp> findAll() throws Exception {
	     try {
	    	 return A1NtciptableTempDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<A1NtciptableTemp> findBetween(int fromindex, int toindex) throws Exception {
	     try {
	    	 //return A1NtciptableTempDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromindex, toindex);
    	 }catch (Exception ex) {
    		 System.out.println("A1NtciptableTempService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<A1NtciptableTemp> findAll(String guid) throws Exception {
	     try {
	    	 return A1NtciptableTempDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll(guid);
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

}

