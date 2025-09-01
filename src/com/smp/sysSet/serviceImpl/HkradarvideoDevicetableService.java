package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.HkradarvideoDevicetableDAO;
import com.smp.sysSet.domain.HkradarvideoDevicetable;
import com.smp.sysSet.service.IHkradarvideoDevicetableService;

public class HkradarvideoDevicetableService implements IHkradarvideoDevicetableService {

	   private HkradarvideoDevicetableDAO ladarDAO = new HkradarvideoDevicetableDAO();
	   
	   public HkradarvideoDevicetableDAO getLadarDAO() { return this.ladarDAO; }
	 
	   public void setLadarDAO(HkradarvideoDevicetableDAO ladarDAO) {
	     this.ladarDAO = ladarDAO;
	   }
	   
	@Override
	public String save(HkradarvideoDevicetable param) throws Exception {
	     try
	     {
	    	 ladarDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(param);
	       return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("HkradarvideoDevicetableService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 HkradarvideoDevicetable transientInstance = HkradarvideoDevicetableDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 ladarDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(HkradarvideoDevicetable param) throws Exception {
	     try
	     {
	    	 ladarDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(param);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<HkradarvideoDevicetable> findAll() throws Exception {
	     try {
	    	 return ladarDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<HkradarvideoDevicetable> findBetween(int fromindex, int toindex) throws Exception {
	     try {
	    	 //return HkradarvideoDevicetableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromindex, toindex);
    	 }catch (Exception ex) {
    		 System.out.println("HkradarvideoDevicetableService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

}
