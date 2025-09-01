package com.smp.userGroup.serviceImpl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.userGroup.daoImpl.PubUserDAO;
import com.smp.userGroup.daoImpl.PubUserandactorDAO;
import com.smp.userGroup.domain.PubUser;
import com.smp.userGroup.domain.PubUserandactor;

public class UserServiceImpl{

	public int findUser(String username,String password) throws Exception
	{
		return PubUserDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findUser(username, password);		
	}
	
	public PubUser findById(int id) throws Exception
	{
		return PubUserDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findById(id);	
	}
	
	public String AddUser(PubUser model) throws Exception {
		// TODO Auto-generated method stub
		PubUserDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).save(model);
		return ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR);	
	}

	public String DelUser(int userId) throws Exception{
		// TODO Auto-generated method stub
		PubUser user = PubUserDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findById(userId);
		PubUserDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).delete(user);
		return ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR);	
	}

	@SuppressWarnings("unchecked")
	public ArrayList<PubUser> GetList() throws Exception{
		// TODO Auto-generated method stub
		ArrayList<PubUser>  mdlList = (ArrayList<PubUser>) PubUserDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findAll(); 
		return mdlList;
	}

	public PubUser GetModel(int modelID) throws Exception{
		// TODO Auto-generated method stub
		return PubUserDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findById(modelID);		
	}

	public String UpdateUser(PubUser model) throws Exception{
		// TODO Auto-generated method stub
		PubUserDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).update(model);
		return ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR);	
	}
	
	public String AddUserWithAuthority(PubUser model,String idList) throws Exception{
		// TODO Auto-generated method stub
		return PubUserDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).AddUserWithAuthority(model,idList);
	}
	public String UpdateUserWithAuthority(PubUser model,String idList) throws Exception{		
		// TODO Auto-generated method stub
		return PubUserDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).UpdateUserWithAuthority(model,idList);
	}
	
	public void DelUserWithAuthority(PubUserandactor model) throws Exception{
		// TODO Auto-generated method stub
		 PubUserandactorDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).delete(model);
	}
	
	public List findByLoginname(Object loginname) {
		return  PubUserDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findByLoginname(loginname);
	}
}
