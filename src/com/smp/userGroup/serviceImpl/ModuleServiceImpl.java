package com.smp.userGroup.serviceImpl;

import java.util.ArrayList;

import com.smp.common.ApplicationContextFactory;

import com.smp.userGroup.daoImpl.SysModuleDAO;
import com.smp.userGroup.domain.SysModule;


public class ModuleServiceImpl {

	
	@SuppressWarnings("unchecked")
	public ArrayList<SysModule> GetList() throws Exception {
		// TODO Auto-generated method stub
		return (ArrayList<SysModule>) SysModuleDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findAll();
	}
	public SysModule GetModel(int modelID) throws Exception 
	{
		return SysModuleDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findById(modelID);
	}
	public ArrayList<SysModule> GetListByActorID(int actorid) throws Exception 
	{
		return SysModuleDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).GetListByActorID(actorid);
	}
}
