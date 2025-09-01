package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.GuardDevicesTableDAO;
import com.smp.sysSet.domain.Guarddevicestable;
import com.smp.sysSet.service.IGuardDevicestableService;

public class GuardDevicestableService implements IGuardDevicestableService {

	@Override
	public String save(Guarddevicestable param) throws Exception {
	     try
	     {
	    	 GuardDevicesTableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(param);
	       return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("GuardDevicestableService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 Guarddevicestable transientInstance = GuardDevicesTableDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 GuardDevicesTableDAO.getFromApplicationContext(
	         ApplicationContextFactory.CreateInstance()).delete(
	         transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String Update(Guarddevicestable param) throws Exception {
	     try
	     {
	    	 GuardDevicesTableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(param);
	       return "ok"; 
	     } catch (Exception e) {
	     }
	     return "";
	}

	@Override
	public List<Guarddevicestable> findAll() throws Exception {
	     try {
	    	 return GuardDevicesTableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Guarddevicestable> findBetween(int fromindex, int toindex) throws Exception {
	     try {
	    	 return null;
	    	 //return GuardDevicesTableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromindex, toindex);
    	 }catch (Exception ex) {
    		 System.out.println("GuardDevicestableService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

    @Override
	public List<Guarddevicestable> findByCrossid(int crossid) throws Exception {
	     try {
	    	 return GuardDevicesTableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findByCrossid(crossid);
    	 }catch (Exception ex) {
    		 System.out.println("GuardDevicestableService findBetween exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Guarddevicestable findByDeviceId(String deviceid) throws Exception {
	     try {
	    	 return GuardDevicesTableDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findByDeviceId(deviceid);
    	 }catch (Exception ex) {
    		 System.out.println("GuardDevicestableService findByDeviceId exception: "+ex.toString());
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
	}
    
}

