package com.GB2017.CommandPattern.TrafficDataCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class TrafficDataCommandGreenLosingDirection extends NtcIPCommand {

	public TrafficDataCommandGreenLosingDirection(String oid, String name, GB2017Mediator mediator) {
		super("14.3.3.0", "TrafficGreenLosingDirection", mediator);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean parse(byte[] data) {
		// TODO Auto-generated method stub
        try{
            this.directionGreenLosing = data;
            this.gb2017Mediator.sendMessage("16.3", 3, this.directionGreenLosing, this.getName());
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
	}

	@Override
	public boolean isValid() {
		// TODO Auto-generated method stub
        if(super.isValid()==false) return false;
        if(directionGreenLosing==null) return false;
        if(directionGreenLosing.length!=96) return false;
        return true;
	}

	private byte[] directionGreenLosing;
}
