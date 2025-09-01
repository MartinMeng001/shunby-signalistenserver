package com.smp.userGroup.dao;

import java.util.ArrayList;

import com.smp.userGroup.domain.SysModule;
import com.smp.userGroup.domain.SysModuleevent;

public interface IModuleeventDao {
	public ArrayList<SysModuleevent>  GetList();
	public SysModuleevent GetModel(int modelID);
	public ArrayList<SysModuleevent>  GetListByActorID(int actorid);
}
