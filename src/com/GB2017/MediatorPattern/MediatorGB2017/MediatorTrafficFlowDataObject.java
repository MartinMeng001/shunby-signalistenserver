package com.GB2017.MediatorPattern.MediatorGB2017;

import com.GB2017.CommandPattern.GB2017Objects.TrafficDataSumObject;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class MediatorTrafficFlowDataObject extends GB2017Mediator {

	public MediatorTrafficFlowDataObject(TrafficDataSumObject sumdataObj) {
		super("MediatorTrafficFlowDataObject");
		this.sumdataObj = sumdataObj;
		initMediator();
		// TODO Auto-generated constructor stub
	}

	@Override
	public void initMediator() {
		// TODO Auto-generated method stub
		gb2017Objects.clear();
		gb2017Objects.put("14.2", sumdataObj);
	}

	public TrafficDataSumObject sumdataObj;
}
