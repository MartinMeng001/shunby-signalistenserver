package com.GB2017.CommandPattern.TroubleCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class TroubleCommandDetails extends NtcIPCommand {

	public TroubleCommandDetails(GB2017Mediator mediator) {
		super("16.2.5.0", "TroubleDetails", mediator);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean parse(byte[] data) {
        try{
            this.troubledetails = data;
            this.gb2017Mediator.sendMessage("16.", 5, this.troubledetails, this.getName());
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
	}
	private byte[] troubledetails;
}
