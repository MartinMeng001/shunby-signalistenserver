package com.GB2017.CommandPattern.TrafficDataCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class TrafficDataCommandFlow extends NtcIPCommand {

	public TrafficDataCommandFlow(GB2017Mediator mediator) {
		super("14.2.2.0", "TrafficDataFlow", mediator);
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public boolean parse(byte[] data) {
		// TODO Auto-generated method stub
        try{
            this.flow = byteArray2Int(data, 2);
            this.gb2017Mediator.sendMessage("14.2", 2, this.getSubIndex(), this.flow);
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
        if(flow<0) return false;
        return true;
	}

	private int flow;
}
