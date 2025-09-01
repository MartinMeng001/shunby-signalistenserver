package com.smp.userGroup.service;

import java.util.ArrayList;

import com.smp.userGroup.domain.SysModule;
import com.smp.userGroup.domain.SysModuleevent;

public interface IModuleService {
	public ArrayList<SysModule>  GetList();
	public SysModule GetModel(int modelID);
	public ArrayList<SysModule>  GetListByActorID(int actorid);
}
