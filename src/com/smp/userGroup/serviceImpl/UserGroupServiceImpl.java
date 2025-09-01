package com.smp.userGroup.serviceImpl;

import java.util.ArrayList;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;

import com.smp.userGroup.daoImpl.PubActorDAO;
import com.smp.userGroup.domain.PubActor;

public class UserGroupServiceImpl{

	
	public String AddPubActor(PubActor model) throws Exception {
		// TODO Auto-generated method stub
		 PubActorDAO.getFromApplicationContext(
					ApplicationContextFactory.CreateInstance()).save(model);
		return ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR);	
	}

	public String DelPubActor(int actorId) throws Exception {
		// TODO Auto-generated method stub
		PubActor model =  PubActorDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findById(actorId);
		 PubActorDAO.getFromApplicationContext(
					ApplicationContextFactory.CreateInstance()).delete(model);
		return ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR);	
	}

	@SuppressWarnings("unchecked")
	public ArrayList<PubActor> GetList() throws Exception {
		// TODO Auto-generated method stub
		ArrayList<PubActor>  mdlList = (ArrayList<PubActor>)  PubActorDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findAll();
		return mdlList;
	}

	public PubActor GetModel(int actorId) throws Exception {
		// TODO Auto-generated method stub
		return  PubActorDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findById(actorId);
	}

	public String UpdatePubActor(PubActor model) throws Exception {
		// TODO Auto-generated method stub
		 PubActorDAO.getFromApplicationContext(
					ApplicationContextFactory.CreateInstance()).update(model);
		return ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR);	
	}
	public ArrayList<PubActor> GetHaveUser(int userID)
	{
		return  PubActorDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).GetHaveUser(userID);
	}

}
