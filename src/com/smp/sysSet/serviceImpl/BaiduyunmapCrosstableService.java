package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.BaiduYunMapCrossTableDAO;
import com.smp.sysSet.domain.BaiduyunmapCrosstable;
import com.smp.sysSet.service.IBaiduyunmapCrosstableService;

public class BaiduyunmapCrosstableService implements IBaiduyunmapCrosstableService {

	@Override
	public String save(BaiduyunmapCrosstable param) throws Exception {
	     try
	     {
	    	 BaiduYunMapCrossTableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(param);
	       return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("BaiduyunmapCrosstableService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 BaiduyunmapCrosstable transientInstance = BaiduYunMapCrossTableDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 BaiduYunMapCrossTableDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(BaiduyunmapCrosstable param) throws Exception {
	     try
	     {
	    	 BaiduYunMapCrossTableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(param);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<BaiduyunmapCrosstable> findAll() throws Exception {
	     try {
	    	 return BaiduYunMapCrossTableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BaiduyunmapCrosstable> findBetween(int fromindex, int toindex) throws Exception {
	     try {
	    	 //return BaiduYunMapCrossTableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromindex, toindex);
    	 }catch (Exception ex) {
    		 System.out.println("BaiduyunmapCrosstableService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

    @Override
	public List<BaiduyunmapCrosstable> findByCrossid(int crossid) throws Exception {
	     try {
	    	 return BaiduYunMapCrossTableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findByCrossid(crossid);
    	 }catch (Exception ex) {
    		 System.out.println("BaiduyunmapCrosstableService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}
}

