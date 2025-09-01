package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.BasicSignalphaseDAO;
import com.smp.sysSet.domain.BasicSignalphase;
import com.smp.sysSet.service.IBasicSignalphaseService;

public class BasicSignalphaseService implements IBasicSignalphaseService{
    @Override
	public String save(BasicSignalphase param) throws Exception {
	     try
	     {
	    	 BasicSignalphaseDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(param);
	       return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("BasicSignalphaseService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 BasicSignalphase transientInstance = BasicSignalphaseDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 BasicSignalphaseDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(BasicSignalphase param) throws Exception {
	     try
	     {
	    	 BasicSignalphaseDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(param);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<BasicSignalphase> findAll() throws Exception {
	     try {
	    	 return BasicSignalphaseDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BasicSignalphase> findBetween(int fromindex, int toindex) throws Exception {
	     try {
	    	 //return BasicSignalphaseDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromindex, toindex);
    	 }catch (Exception ex) {
    		 System.out.println("BasicSignalphaseService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

    @Override
	public List<BasicSignalphase> findByCrossid(int crossid) throws Exception {
	     try {
	    	 return BasicSignalphaseDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findByCrossid(crossid);
    	 }catch (Exception ex) {
    		 System.out.println("BasicSignalphaseService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BasicSignalphase> findBySignalid(int sigid) throws Exception {
	     try {
	    	 return BasicSignalphaseDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBySignalid(sigid);
    	 }catch (Exception ex) {
    		 System.out.println("BasicSignalphaseService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}
}
