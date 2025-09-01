package com.GB2017.CommandPattern.AlarmCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;
import com.alibaba.fastjson.JSONObject;

public class AlarmTime extends NtcIPCommand {

    public AlarmTime(GB2017Mediator mediator) {
        super("15.2.4.0", "AlarmTime", mediator);
    }

    @Override
    public boolean parse(byte[] data) {
        try {
            if(data.length!=7) return false;
            this.alarmTime = timeByte2String(data, 7);
            this.gb2017Mediator.sendMessage("15.", 4, this.alarmTime, this.getName(), 0);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean isValid() {
        return super.isValid();
    }

    @Override
    public JSONObject getResult() {
        return super.getResult();
    }

    @Override
    public boolean getResult(JSONObject obj) {
        if(isValid()==false) return false;
        obj.put(this.getName(), this.alarmTime);
        return true;
    }

    private String alarmTime;
}
