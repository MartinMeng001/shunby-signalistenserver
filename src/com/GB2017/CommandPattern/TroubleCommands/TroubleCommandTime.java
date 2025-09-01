package com.GB2017.CommandPattern.TroubleCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class TroubleCommandTime extends NtcIPCommand {

	public TroubleCommandTime(GB2017Mediator mediator) {
		super("16.2.3.0", "TroubleTime", mediator);
		// TODO Auto-generated constructor stub
	}

    @Override
    public boolean parse(byte[] data) {
        try {
            if(data.length!=7) return false;
            this.troubleTime = timeByte2String(data, 7);
            this.gb2017Mediator.sendMessage("15.", 4, this.troubleTime, this.getName(), 0);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
	private String troubleTime;
}
