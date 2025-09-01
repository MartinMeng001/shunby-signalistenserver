package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.BasicCrossLaneDAO;
import com.smp.sysSet.domain.BasicCrosslane;
import com.smp.sysSet.service.IBasicCrossLaneService;

public class BasicCrossLaneService implements IBasicCrossLaneService{
    @Override
	public String save(BasicCrosslane param) throws Exception {
	     try
	     {
	    	 BasicCrossLaneDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(param);
	       return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("BasicCrossLaneService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 BasicCrosslane transientInstance = BasicCrossLaneDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 BasicCrossLaneDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(BasicCrosslane param) throws Exception {
	     try
	     {
	    	 BasicCrossLaneDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(param);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<BasicCrosslane> findAll() throws Exception {
	     try {
	    	 return BasicCrossLaneDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BasicCrosslane> findBetween(int fromindex, int toindex) throws Exception {
	     try {
	    	 //return BasicCrossLaneDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromindex, toindex);
    	 }catch (Exception ex) {
    		 System.out.println("BasicCrossLaneService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

    @Override
	public List<BasicCrosslane> findByCrossid(int crossid) throws Exception {
	     try {
	    	 return BasicCrossLaneDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findByCrossid(crossid);
    	 }catch (Exception ex) {
    		 System.out.println("BasicCrossLaneService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}
}
