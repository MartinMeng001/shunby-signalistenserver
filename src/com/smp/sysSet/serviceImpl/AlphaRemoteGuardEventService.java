package com.smp.sysSet.serviceImpl;

import java.util.Date;
import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.AlphaRemoteGuardEventDAO;
import com.smp.sysSet.domain.AlphaRemoteGuardEvent;
import com.smp.sysSet.service.IAlphaRemoteGuardEventService;

public class AlphaRemoteGuardEventService implements IAlphaRemoteGuardEventService {

	@Override
	public String save(AlphaRemoteGuardEvent remoteGuardEventItem) throws Exception {
	     try
	     {
	    	 AlphaRemoteGuardEventDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(remoteGuardEventItem);
	    	 return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("AlphaRemoteGuardEventService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
		// TODO Auto-generated method stub
		//return null;
	}

	@Override
	public List<AlphaRemoteGuardEvent> findAll() throws Exception {
	     try {
	    	 return AlphaRemoteGuardEventDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<AlphaRemoteGuardEvent> findBetween(Date fromdate, Date todate) throws Exception {
	     try {
	    	 return AlphaRemoteGuardEventDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromdate, todate);
    	 }catch (Exception ex) {
    		 System.out.println("AlphaRemoteGuardEventDAO findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 AlphaRemoteGuardEvent transientInstance = AlphaRemoteGuardEventDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById((long)paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 AlphaRemoteGuardEventDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
		// TODO Auto-generated method stub
		//return null;
	}

}
