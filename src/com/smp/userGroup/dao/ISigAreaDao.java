package com.smp.userGroup.dao;

import java.util.ArrayList;

import com.smp.userGroup.domain.SigArea;
import com.smp.userGroup.domain.SysModuleevent;

public interface ISigAreaDao {

	public ArrayList<SigArea>  GetList();
	public SigArea GetModel(int modelID);
	public ArrayList<SigArea>  GetListByActorID(int actorid);
}
