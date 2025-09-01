package com.GB2017.CommandPattern.AlarmCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;
import com.alibaba.fastjson.JSONObject;

public class AlarmCommandAlarmType extends NtcIPCommand {
    public AlarmCommandAlarmType(GB2017Mediator mediator) {
        super("15.2.2.0", "AlarmType", mediator);
    }

    @Override
    public boolean parse(byte[] data) {
        try{
            this.alarmType = byteArray2Int(data, 1);
            this.gb2017Mediator.sendMessage("15.", 2, this.getAlarmTypeInfo(), this.getName(), alarmType);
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
    public boolean getResult(JSONObject obj) {
        if(isValid()==false) return false;
        obj.put(this.getName(), this.getAlarmTypeInfo());
        return true;
    }
    protected String getAlarmTypeInfo(){
        switch (alarmType){
            case 0x10: return "Type_Alarm_Light";
            case 0x30: return "Type_Alarm_Detector";
            case 0x40: return "Type_Alarm_Device";
            case 0x60: return "Type_Alarm_Environment";
            default: return "AlarmType_Unknown:"+alarmType;
        }
    }
    private int alarmType;
}
