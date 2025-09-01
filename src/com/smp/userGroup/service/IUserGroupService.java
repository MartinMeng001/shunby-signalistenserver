package com.smp.userGroup.service;

import java.util.ArrayList;

import com.smp.userGroup.domain.PubActor;

public interface IUserGroupService {
	public String AddPubActor(PubActor model);
	public String UpdatePubActor(PubActor model) ;
	public String DelPubActor(int actor_id) ;
	public ArrayList<PubActor>  GetList();
    public PubActor GetModel(int actor_id);
    public ArrayList<PubActor> GetHaveUser(int userID);
	
}
