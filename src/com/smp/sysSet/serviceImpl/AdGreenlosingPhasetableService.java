package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.common.MyApplicationContextUtil;
import com.smp.sysSet.dalImpl.AdGreenlosingPhasetableDAO;
import com.smp.sysSet.domain.AdGreenlosingPhasetable;
import com.smp.sysSet.service.IAdGreenlosingPhasetableService;

public class AdGreenlosingPhasetableService implements IAdGreenlosingPhasetableService {

	@Override
	public String save(AdGreenlosingPhasetable param) throws Exception {
	     try
	     {
	    	 AdGreenlosingPhasetableDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).save(param);
	    	 return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("AdGreenlosingPhasetableService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 AdGreenlosingPhasetable transientInstance = AdGreenlosingPhasetableDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 AdGreenlosingPhasetableDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(AdGreenlosingPhasetable param) throws Exception {
	     try
	     {
	    	 AdGreenlosingPhasetableDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).update(param);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public List<AdGreenlosingPhasetable> findAll() throws Exception {
	     try {
	    	 return AdGreenlosingPhasetableDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<AdGreenlosingPhasetable> findBetween(int fromindex, int toindex) throws Exception {
	     try {
	    	 //return AdGreenlosingPhasetableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromindex, toindex);
    	 }catch (Exception ex) {
    		 System.out.println("AdGreenlosingPhasetableService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

}
