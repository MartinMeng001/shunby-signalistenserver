package com.smp.userGroup.service;

import java.util.ArrayList;

import com.smp.userGroup.domain.PubActor;
import com.smp.userGroup.domain.PubUser;

public interface IUserService {
	public String AddUser(PubUser model);
	public String UpdateUser(PubUser model);
	public String DelUser(int userId);
	public ArrayList<PubUser>  GetList();
	public PubUser GetModel(int modelID);
	public String AddUserWithAuthority(PubUser model,String idList);
	public String UpdateUserWithAuthority(PubUser model,String idList);
}
