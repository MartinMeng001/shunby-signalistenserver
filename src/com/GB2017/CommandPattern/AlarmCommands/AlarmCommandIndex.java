package com.GB2017.CommandPattern.AlarmCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;
import com.alibaba.fastjson.JSONObject;

public class AlarmCommandIndex extends NtcIPCommand {
    public AlarmCommandIndex(GB2017Mediator mediator) {
        super("15.2.1.0", "AlarmIndex", mediator);
    }

    @Override
    public boolean parse(byte[] data) {
        try{
            this.alarmIndex = byteArray2Int(data, 4);
            this.gb2017Mediator.sendMessage("15.", 1, this.alarmIndex, this.getName());
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean isValid() {
        if(super.isValid()==false) return false;
        if(alarmIndex<0) return false;
        return true;
    }

    @Override
    public boolean getResult(JSONObject obj) {
        if(isValid()==false) return false;
        obj.put(this.getName(), alarmIndex);
        return true;
    }
    private int alarmIndex;
}
