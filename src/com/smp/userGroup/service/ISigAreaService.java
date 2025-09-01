package com.smp.userGroup.service;

import java.util.ArrayList;

import com.smp.userGroup.domain.SigArea;
import com.smp.userGroup.domain.SysModule;

public interface ISigAreaService {
	public ArrayList<SigArea>  GetList();
	public SigArea GetModel(int modelID);
	public ArrayList<SigArea>  GetListByActorID(int actorid);
}
