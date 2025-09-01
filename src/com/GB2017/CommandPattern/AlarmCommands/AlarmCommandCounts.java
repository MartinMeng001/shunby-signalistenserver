package com.GB2017.CommandPattern.AlarmCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;
import com.alibaba.fastjson.JSONObject;

public class AlarmCommandCounts extends NtcIPCommand {
	
    public AlarmCommandCounts(GB2017Mediator mediator) {
        super("15.1.0.0", "AlarmCounts", mediator);
    }
    
    @Override
    public boolean parse(byte[] data) {
        try {
            this.counts = byteArray2Int(data, 4);
            this.gb2017Mediator.sendMessage("15.", 0, this.counts, this.getName());
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean isValid() {
        if(super.isValid()==false) return false;
        if(counts<0) return false;
        return true;
    }

    @Override
    public JSONObject getResult() {
        return super.getResult();
    }

    @Override
    public boolean getResult(JSONObject obj) {
        if(isValid()==false) return false;
        obj.put(this.getName(), counts);
        return true;
    }

    private int counts;
}
