package com.GB2017.CommandPattern.TroubleCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;
import com.alibaba.fastjson.JSONObject;

public class TroubleCommandIndex extends NtcIPCommand {
	public TroubleCommandIndex(GB2017Mediator mediator) {
		super("16.2.1.0", "TroubleIndex", mediator);
	}

	@Override
	public boolean parse(byte[] data) {
		// TODO Auto-generated method stub
		try {
			System.out.println("[GB2017]TroubleIndex COMMAND");
			this.troubleIndex = byteArray2Int(data, 4);
			this.gb2017Mediator.sendMessage("16.", 1, this.troubleIndex, this.getName());
			return true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean isValid() {
        if(super.isValid()==false) return false;
        if(troubleIndex<0) return false;
        return true;
	}

	@Override
	public boolean getResult(JSONObject obj) {
		// TODO Auto-generated method stub
		return super.getResult(obj);
	}
	private int troubleIndex;
}
