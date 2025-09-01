package com.GB2017.MediatorPattern.MediatorGB2017;

import com.GB2017.CommandPattern.GB2017Objects.AlarmObject;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class MediatorAlarmObject extends GB2017Mediator {

	public MediatorAlarmObject(AlarmObject alarmObj) {
		super("AlarmObjectMediator");
		this.alarmObj = alarmObj;
		initMediator();
	}

	@Override
	public void initMediator() {
		// TODO Auto-generated method stub
		gb2017Objects.clear();
		gb2017Objects.put("15.", alarmObj);
	}
	public AlarmObject alarmObj;
}
