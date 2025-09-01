package com.GB2017.CommandPattern.TrafficDataCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class TrafficDataCommandGreenLosingPhase extends NtcIPCommand{

	public TrafficDataCommandGreenLosingPhase(GB2017Mediator mediator) {
		super("14.3.1.0", "TrafficGreenLosingPhase", mediator);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean parse(byte[] data) {
		// TODO Auto-generated method stub
        try{
            this.phaseGreenLosing = data;
            this.gb2017Mediator.sendMessage("16.3", 1, this.phaseGreenLosing, this.getName());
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
        if(phaseGreenLosing==null) return false;
        if(phaseGreenLosing.length!=64) return false;
        return true;
	}

	private byte[] phaseGreenLosing;
}
