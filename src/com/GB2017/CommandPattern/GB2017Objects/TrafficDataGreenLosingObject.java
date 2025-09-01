package com.GB2017.CommandPattern.GB2017Objects;

import com.GB2017.CommandPattern.BaseClass.GB2017Object;

public class TrafficDataGreenLosingObject extends GB2017Object {

	public TrafficDataGreenLosingObject() {
		super("14.3", "TrafficDataGreenLosingObject");
		// TODO Auto-generated constructor stub
	}

	@Override
	public void receive(int type, byte[] value, String name) {
		// TODO Auto-generated method stub
		System.out.println("[GB2017]TrafficDataGreenLosingObject - "+name+" type="+type);
		
		switch(type) {
		case 1: tempItem.phaseGreenLosing = value; if(beValid==false)beValid=true; break;	
		case 2: tempItem.channelGreenLosing = value; if(beValid==false)beValid=true; break;	
		case 3: tempItem.directionGreenLosing = value; if(beValid==false)beValid=true; break;	
		}
	}

	private TrafficGreenLosingDataItem tempItem = new TrafficGreenLosingDataItem();
	public class TrafficGreenLosingDataItem{
		byte[] phaseGreenLosing;
		byte[] channelGreenLosing;
		byte[] directionGreenLosing;
	}
}
