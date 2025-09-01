package com.smp.authority.dao;

import java.util.List;

import com.smp.userGroup.domain.PubUser;
import com.smp.userGroup.domain.SysModule;
import com.smp.userGroup.domain.SysModuleevent;

public interface PermissionDao {
	public List<SysModuleevent> GetEventList(int userID,int ModuleID);
	public SysModuleevent GetEventTextList(int eventID);
	public SysModule GetModuleID(String Module);
	public PubUser GetUserID(String username);
	public SysModuleevent GetEventID(String Event);
	public PubUser GetUserName(int userid);
	public int UniqueField(String tableName,String fieldName,String fieldValue);
}
