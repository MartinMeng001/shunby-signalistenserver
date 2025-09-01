package com.GB2017.CommandPattern.TrafficDataCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class TrafficDataCommandGreenLosingChannel extends NtcIPCommand{

	public TrafficDataCommandGreenLosingChannel(GB2017Mediator mediator) {
		super("14.3.2.0", "TrafficGreenLosingChannel", mediator);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean parse(byte[] data) {
		// TODO Auto-generated method stub
        try{
            this.channelGreenLosing = data;
            this.gb2017Mediator.sendMessage("14.3", 2, this.channelGreenLosing, this.getName());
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
        if(channelGreenLosing==null) return false;
        if(channelGreenLosing.length!=64) return false;
        return true;
	}

	private byte[] channelGreenLosing;
}
