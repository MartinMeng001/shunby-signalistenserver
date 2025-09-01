package com.smp.authority.service;

import java.util.List;

import com.smp.userGroup.domain.PubActor;
import com.smp.userGroup.domain.PubUser;
import com.smp.userGroup.domain.SysModule;
import com.smp.userGroup.domain.SysModuleevent;

public interface PermissionService {

	public List<SysModuleevent> GetEventList(int userID,int ModuleID);
	public String GetEventTextList(int eventID);
	public int GetModuleID(String Module);
	public PubUser GetUserID(String username);
	public int GetEventID(String Event);
	public String GetUserName(int userid);
	public int UniqueField(String tableName,String fieldName,String fieldValue);
	
}
