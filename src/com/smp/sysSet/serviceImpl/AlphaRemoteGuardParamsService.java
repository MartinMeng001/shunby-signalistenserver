package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.common.MyApplicationContextUtil;
import com.smp.sysSet.dalImpl.AlphaRemoteGuardParamsDAO;
import com.smp.sysSet.dalImpl.CommonDAO;
import com.smp.sysSet.domain.AlphaRemoteGuardParams;
import com.smp.sysSet.service.IAlphaRemoteGuardParamsService;

public class AlphaRemoteGuardParamsService implements IAlphaRemoteGuardParamsService {
	//private AlphaRemoteGuardParamsDAO CommonDAO =new AlphaRemoteGuardParamsDAO();
	@Override
	public String save(AlphaRemoteGuardParams remoteGuardParamsItem) throws Exception {
	     try
	     {
	    	 AlphaRemoteGuardParamsDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).save(remoteGuardParamsItem);
	    	 return ErrorInfo.GetErrorMessage(1); 
	     } catch (Exception e) {
	    	 System.out.println("AlphaRemoteGuardParamsService save exception: "+e.toString());
	     }
	     return ErrorInfo.GetErrorMessage(2);
		// TODO Auto-generated method stub
		//return null;
	}

	@Override
	public List<AlphaRemoteGuardParams> findAll() throws Exception {
	     try {
	    	 return AlphaRemoteGuardParamsDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).findAll();
    	 }catch (Exception ex) {
    		 ex.printStackTrace();
    		 //throw ex;
    	 }//return null;
		// TODO Auto-generated method stub
		return null;
		// TODO Auto-generated method stub
		//return null;
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
	     try
	     {
	    	 AlphaRemoteGuardParams transientInstance = AlphaRemoteGuardParamsDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).findById(paramInteger.intValue());
	       //transientInstance.setIsactive("0");
	    	 AlphaRemoteGuardParamsDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).delete(transientInstance);
	       return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
		// TODO Auto-generated method stub
		//return null;
	}

	@Override
	public String Update(AlphaRemoteGuardParams remoteGuardParamsItem) throws Exception {
	     try
	     {
	    	 AlphaRemoteGuardParamsDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).save(remoteGuardParamsItem);
	    	 return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
	     }
	     return ErrorInfo.GetErrorMessage(2);
		// TODO Auto-generated method stub
		//return null;
	}

	@Override
	public AlphaRemoteGuardParams queryItemByDeviceId(String deviceId) throws Exception {
		try {
			//if(CommonDAO.getFromApplicationContext(MyApplicationContextUtil.getContext())==null)System.out.println("can't find context");
			AlphaRemoteGuardParams transientInstance = AlphaRemoteGuardParamsDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).findItemByDeviceId(deviceId);
			return transientInstance;
		}catch(Exception e) {
			System.out.println("queryItemByDeviceId exception="+e.toString());
		}
		//return ErrorInfo.GetErrorMessage(2);
		// TODO Auto-generated method stub
		 return null;
	}

	@Override
	public AlphaRemoteGuardParams likeItemByDeviceId(String deviceId) throws Exception {
		try {
			//if(CommonDAO.getFromApplicationContext(MyApplicationContextUtil.getContext())==null)System.out.println("can't find context");
			AlphaRemoteGuardParams transientInstance = AlphaRemoteGuardParamsDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).likeItemByDeviceId(deviceId);
			return transientInstance;
		}catch(Exception e) {
			System.out.println("queryItemByDeviceId exception="+e.toString());
		}
		//return ErrorInfo.GetErrorMessage(2);
		// TODO Auto-generated method stub
		 return null;
	}

	@Override
	public List<AlphaRemoteGuardParams> queryItemsByPerson(String personName) throws Exception {
		try {
			return AlphaRemoteGuardParamsDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).findItemsByPerson(personName);
		}catch(Exception e) {
			
		}
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<AlphaRemoteGuardParams> queryItemsByUnit(String unitName) throws Exception {
		try {
			return AlphaRemoteGuardParamsDAO.getFromApplicationContext(MyApplicationContextUtil.getContext()).findItemsByUnit(unitName);
		}catch(Exception e) {
			
		}
		// TODO Auto-generated method stub
		return null;
	}

}
