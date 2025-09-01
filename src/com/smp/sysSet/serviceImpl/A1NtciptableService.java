package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.A1NtciptableDAO;
import com.smp.sysSet.domain.A1Ntciptable;
import com.smp.sysSet.service.IA1NtciptableService;

public class A1NtciptableService implements IA1NtciptableService {

	@Override
	public String save(A1Ntciptable param) throws Exception {
	     try
	     {
	    	 A1NtciptableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(param);
	    	 return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("OID="+param.getOid()+" Value="+param.getValuejson());
	    	 e.printStackTrace();
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 A1Ntciptable transientInstance = A1NtciptableDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 A1NtciptableDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(A1Ntciptable param) throws Exception {
	     try
	     {
	    	 A1NtciptableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(param);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<A1Ntciptable> findAll() throws Exception {
	     try {
	    	 return A1NtciptableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<A1Ntciptable> findBetween(int fromindex, int toindex) throws Exception {
	     try {
	    	 //return A1NtciptableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromindex, toindex);
    	 }catch (Exception ex) {
    		 System.out.println("A1NtciptableService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public A1Ntciptable findItem(int sigid, String oid) throws Exception {
		// TODO Auto-generated method stub
	     try {
	    	 return A1NtciptableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findItem(sigid, oid);
    	 }catch (Exception ex) {
    		 System.out.println("A1NtciptableService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

}
