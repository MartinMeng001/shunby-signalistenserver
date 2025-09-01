package com.smp.userGroup.dao;

import java.util.ArrayList;

import com.smp.userGroup.domain.SysModule;


public interface IModuleDao {
	public ArrayList<SysModule>  GetList();
	public SysModule GetModel(int modelID);
	public ArrayList<SysModule>  GetListByActorID(int actorid);
}
