package com.GB2017.CommandPattern.TrafficDataCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class TrafficDataCommandOccupy extends NtcIPCommand {

	public TrafficDataCommandOccupy(GB2017Mediator mediator) {
		super("14.2.3.0", "TrafficDataOccupy", mediator);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean parse(byte[] data) {
		// TODO Auto-generated method stub
		try{
            this.occupy = byteArray2Int(data, 1);
            this.gb2017Mediator.sendMessage("14.2", 3, this.occupy, this.getName());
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
        if(occupy<0) return false;
        return true;
	}

	private int occupy;	// 0~200, unit 0.5%
}
