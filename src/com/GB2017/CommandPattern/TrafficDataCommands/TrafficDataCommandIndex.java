package com.GB2017.CommandPattern.TrafficDataCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class TrafficDataCommandIndex extends NtcIPCommand {

	public TrafficDataCommandIndex(GB2017Mediator mediator) {
		super("14.2.1.0", "TrafficDataDetectorIdx", mediator);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean parse(byte[] data) {
        try{
            this.trafficDataDetectorIdx = byteArray2Int(data, 1);
            this.gb2017Mediator.sendMessage("14.2", 1, this.trafficDataDetectorIdx, this.getName());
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
        if(trafficDataDetectorIdx<0) return false;
        return true;
	}

	private int trafficDataDetectorIdx;
}
