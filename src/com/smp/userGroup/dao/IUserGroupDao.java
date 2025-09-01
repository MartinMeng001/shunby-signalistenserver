package com.smp.userGroup.dao;

import java.util.ArrayList;

import com.smp.userGroup.domain.PubActor;

public interface IUserGroupDao {
	public String AddUserGroup(PubActor model);
	public String UpdateUserGroup(PubActor model);
	public String DelUserGroup(int actour_ID);
	public ArrayList<PubActor>  GetList();
	public PubActor GetModel(int actour_ID);
	public ArrayList<PubActor> GetHaveUser(int userID);
	
}
