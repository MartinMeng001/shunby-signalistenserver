package com.smp.userGroup.service;

import java.util.ArrayList;

import com.smp.userGroup.domain.SigArea;
import com.smp.userGroup.domain.SysModuleevent;

public interface IModuleeventService {
	public ArrayList<SysModuleevent>  GetList();
	public SysModuleevent GetModel(int modelID);
	public ArrayList<SysModuleevent>  GetListByActorID(int actorid);
}
