package com.GB2017.CommandPattern.TrafficDataCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class TrafficDataCommandAvgSpeed extends NtcIPCommand {

	public TrafficDataCommandAvgSpeed(GB2017Mediator mediator) {
		super("14.2.4.0", "TrafficDataAvgSpeed", mediator);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public boolean parse(byte[] data) {
		// TODO Auto-generated method stub
        try{
            this.avgSpeed = byteArray2Int(data, 2);
            this.gb2017Mediator.sendMessage("14.2", 4, this.avgSpeed, this.getName());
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
        if(avgSpeed<0) return false;
        return true;
	}

	private int avgSpeed;	// 0~300 unit: km/h
}
