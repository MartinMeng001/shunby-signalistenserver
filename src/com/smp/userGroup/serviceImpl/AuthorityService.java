package com.smp.userGroup.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
//import com.smp.common.DALCreateFactory;
//import com.smp.userGroup.dao.IAuthorityDal;
import com.smp.userGroup.daoImpl.PubActorandareaDAO;
import com.smp.userGroup.daoImpl.PubActorandmoduleDAO;
//import com.smp.userGroup.daoImpl.PubUserDAO;
import com.smp.userGroup.domain.PubActorandarea;
import com.smp.userGroup.domain.PubActorandmodule;
//import com.smp.userGroup.service.IAuthorityService;

public class AuthorityService {

	public String AddAreaAuthority(List<PubActorandarea> modelArea) throws Exception {
		// TODO Auto-generated method stub
		return PubActorandareaDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).AddAreaAuthority(modelArea);
	}

	public String AddBusinessAuthority(List<PubActorandmodule> actorandModel) throws Exception{
		// TODO Auto-generated method stub
		return PubActorandmoduleDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).AddBusinessAuthority(actorandModel);
	}

}
