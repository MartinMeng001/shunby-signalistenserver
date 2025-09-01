package com.smp.sysSet.serviceImpl;

import java.util.Date;
import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.AlphaGuardLinesDAO;
import com.smp.sysSet.domain.AlphaGuardLines;
import com.smp.sysSet.service.IAlphaGuardLinesService;

public class AlphaGuardLinesService implements IAlphaGuardLinesService {

	@Override
	public String save(AlphaGuardLines paramGuardLines) throws Exception {
	     try
	     {
	    	 AlphaGuardLinesDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(paramGuardLines);
	    	 return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("AlphaGuardLinesService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 AlphaGuardLines transientInstance = AlphaGuardLinesDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById((long)paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 AlphaGuardLinesDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(AlphaGuardLines paramGuardLines) throws Exception {
	     try
	     {
	    	 AlphaGuardLinesDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(paramGuardLines);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<AlphaGuardLines> findAll() throws Exception {
	     try {
	    	 return AlphaGuardLinesDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<AlphaGuardLines> findBetween(Date fromdate, Date todate) throws Exception {
	     try {
	    	 return AlphaGuardLinesDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromdate, todate);
    	 }catch (Exception ex) {
    		 System.out.println("AlphaGuardLinesService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}
}
