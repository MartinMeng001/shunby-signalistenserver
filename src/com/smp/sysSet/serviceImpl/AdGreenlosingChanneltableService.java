package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.common.MyApplicationContextUtil;
import com.smp.sysSet.dalImpl.AdGreenlosingChanneltableDAO;
import com.smp.sysSet.domain.AdGreenlosingChanneltable;
import com.smp.sysSet.service.IAdGreenlosingChanneltableService;

public class AdGreenlosingChanneltableService implements IAdGreenlosingChanneltableService {

	@Override
	public String save(AdGreenlosingChanneltable param) throws Exception {
	     try
	     {
	    	 AdGreenlosingChanneltableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(param);
	       return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("AdGreenlosingChanneltableService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 AdGreenlosingChanneltable transientInstance = AdGreenlosingChanneltableDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 AdGreenlosingChanneltableDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(AdGreenlosingChanneltable param) throws Exception {
	     try
	     {
	    	 AdGreenlosingChanneltableDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).update(param);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<AdGreenlosingChanneltable> findAll() throws Exception {
	     try {
	    	 return AdGreenlosingChanneltableDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<AdGreenlosingChanneltable> findBetween(int fromindex, int toindex) throws Exception {
	     try {
	    	 //return AdGreenlosingChanneltableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromindex, toindex);
    	 }catch (Exception ex) {
    		 System.out.println("AdGreenlosingChanneltableService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

}
