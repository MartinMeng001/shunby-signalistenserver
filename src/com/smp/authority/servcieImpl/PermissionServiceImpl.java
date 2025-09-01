package com.smp.authority.servcieImpl;

import java.util.ArrayList;
import java.util.List;

import com.smp.authority.dao.PermissionDao;
import com.smp.authority.daoImpl.PermissionDaoImpl;
import com.smp.authority.service.PermissionService;
import com.smp.common.ApplicationContextFactory;
import com.smp.userGroup.daoImpl.PubUserDAO;
import com.smp.userGroup.domain.PubActor;
import com.smp.userGroup.domain.PubUser;
import com.smp.userGroup.domain.SysModule;
import com.smp.userGroup.domain.SysModuleevent;

public class PermissionServiceImpl{


	private PermissionDao permissDao;
	
	public PermissionServiceImpl()
	{
		
	}
	public List<SysModuleevent> GetEventList(int userID,int ModuleID)
	{
		List<SysModuleevent> eventList = new ArrayList<SysModuleevent>();
		eventList = PermissionDaoImpl.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).GetEventList(userID, ModuleID);
		return eventList;
	}
	public String GetEventTextList(int eventID)
	{
		SysModuleevent sysmoudle = PermissionDaoImpl.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).GetEventTextList(eventID);
		return sysmoudle.getEvent();
	}
	public int GetModuleID(String Module) {
		SysModule sysmoudle = PermissionDaoImpl.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).GetModuleID(Module);
		return sysmoudle.getModuleId();
	}
	public PubUser GetUserID(String username) {
	    PubUser puser =  PermissionDaoImpl.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).GetUserID(username);
	    return puser;
	}
	public String GetUserName(int userid) {
	    PubUser puser =  PermissionDaoImpl.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).GetUserName(userid);
	    return puser.getLoginname();
	}
	public int GetEventID(String Event) {
		SysModuleevent sysmoudleevent = PermissionDaoImpl.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).GetEventID(Event);
		return sysmoudleevent.getEventId();
	}
	public int UniqueField(String tableName,String fieldName,String fieldValue){
		return PermissionDaoImpl.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).UniqueField(tableName, fieldName,fieldValue);
	}
}
