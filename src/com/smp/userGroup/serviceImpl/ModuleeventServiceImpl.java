package com.smp.userGroup.serviceImpl;

import java.util.ArrayList;

import com.smp.common.ApplicationContextFactory;
import com.smp.userGroup.daoImpl.SysModuleeventDAO;
import com.smp.userGroup.domain.SysModuleevent;


public class ModuleeventServiceImpl {
	
	@SuppressWarnings("unchecked")
	public ArrayList<SysModuleevent> GetList() throws Exception {
		// TODO Auto-generated method stub
		return (ArrayList<SysModuleevent>) SysModuleeventDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findAll();
	}
	public SysModuleevent GetModel(int modelID) throws Exception 
	{
		return SysModuleeventDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findById(modelID);
	}
	public ArrayList<SysModuleevent>  GetListByActorID(int actorid) throws Exception 
	{
		return SysModuleeventDAO.getFromApplicationContext(
				 ApplicationContextFactory.CreateInstance()).GetListByActorID(actorid);
	}
}
