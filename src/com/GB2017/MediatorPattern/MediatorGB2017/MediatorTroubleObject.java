package com.GB2017.MediatorPattern.MediatorGB2017;

import com.GB2017.CommandPattern.GB2017Objects.TroubleObject;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class MediatorTroubleObject extends GB2017Mediator {

	public MediatorTroubleObject(TroubleObject troubleObj) {
		super("TroubleObjectMediator");
		this.troubleObj = troubleObj;
		initMediator();
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void initMediator() {
		// TODO Auto-generated method stub
		gb2017Objects.clear();
		gb2017Objects.put("16.", troubleObj);
	}

	public TroubleObject troubleObj;
}
