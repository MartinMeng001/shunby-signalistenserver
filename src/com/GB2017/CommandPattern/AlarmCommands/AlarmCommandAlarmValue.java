package com.GB2017.CommandPattern.AlarmCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;
import com.alibaba.fastjson.JSONObject;

public class AlarmCommandAlarmValue extends NtcIPCommand {
    public AlarmCommandAlarmValue(GB2017Mediator mediator) {
        super("15.2.3.0", "AlarmValue", mediator);
    }

    @Override
    public boolean parse(byte[] data) {
        try{
            this.alarmValue = byteArray2Int(data, 1);
            this.gb2017Mediator.sendMessage("15.", 3, this.alarmValue, this.getName());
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
    public boolean isValid(int alarmType){
        if(super.isValid()==false) return false;
        if(alarmType==0x10){
            if(this.alarmValue<=0 || this.alarmValue>192) return false;
            return true;
        }
        if(alarmType==0x30){
            if(this.alarmValue<=0 || this.alarmValue>64) return false;
            return true;
        }
        if(alarmType==0x40){
            if(this.alarmValue<=0 || this.alarmValue>255) return false;
            return true;
        }
        if(alarmType==0x60){
            if(this.alarmValue==0x10 || this.alarmValue==0x11 || this.alarmValue==0x12 || this.alarmValue==0x13) return true;
            if(this.alarmValue==0x20 || this.alarmValue==0x21 || this.alarmValue==0x22) return true;
            if(this.alarmValue==0x30 || this.alarmValue==0x31 || this.alarmValue==0x32) return true;
            if(this.alarmValue==0x40 || this.alarmValue==0x50 || this.alarmValue==0x60) return true;
            if(this.alarmValue==0x70 || this.alarmValue==0x71 || this.alarmValue==0x72 || this.alarmValue==0x74 || this.alarmValue==0x78) return true;
            if(this.alarmValue==0x79 || this.alarmValue==0x7A || this.alarmValue==0x7B || this.alarmValue==0x7C) return true;
            System.out.println("[GB2017EXT]ALARMVALUE ErrorVal="+this.alarmValue);
            return false;
        }
        System.out.println("[GB2017EXT]ALARMVALUE ErrorType="+alarmType);
        return false;
    }

    @Override
    public boolean getResult(JSONObject obj) {
        return super.getResult(obj);
    }
    public boolean getResult(JSONObject obj, int alarmType){
        if(isValid(alarmType)==false) return false;
        switch (alarmType){
            case 0x10:
                obj.put("AlarmLightGroup", getAlarmLightInfo(alarmType));
                return true;
            case 0x30:
                obj.put("AlarmDetector", alarmValue);
                return true;
            case 0x40:
                obj.put("AlarmDevice", getAlarmDeviceInfo(alarmType));
                return true;
            case 0x60:
                obj.put("AlarmEnvironment", getAlarmEnvironmentInfo());
                return true;
        }
        return false;
    }
    protected JSONObject getAlarmLightInfo(int alarmType){
        if(isValid(alarmType)==false) return null;
        int lightGroup = (alarmValue/3)+1;
        int lightColor = alarmValue%3;
        JSONObject ret = new JSONObject();
        ret.put("alarmLightGroup", lightGroup);
        ret.put("alarmLightColor", getColorByValue(lightColor));
        return ret;
    }
    protected String getAlarmDeviceInfo(int alarmType) {
        if (isValid(alarmType)) return null;
        if (alarmValue >= 1 && alarmValue <= 10) return "AlarmByControlBoard";
        if (alarmValue >= 11 && alarmValue <= 40) {
            String ret = String.format("AlarmByPhaseBoard:%d", alarmValue - 10);
            return ret;
        }
        if (alarmValue >= 41 && alarmValue <= 60) {
            String ret = String.format("AlarmByDetectBoard:%d", alarmValue - 40);
            return ret;
        }
        return "";
    }
    protected String getAlarmEnvironmentInfo(){
        if(alarmValue==0x10) return "电压异常";
        if(alarmValue==0x11) return "电压过高";
        if(alarmValue==0x12) return "电压过低";
        if(alarmValue==0x13) return "断电";
        if(alarmValue==0x20) return "温度异常";
        if(alarmValue==0x21) return "温度过高";
        if(alarmValue==0x22) return "温度过低";
        if(alarmValue==0x30) return "湿度异常";
        if(alarmValue==0x31) return "湿度过高";
        if(alarmValue==0x32) return "湿度过低";
        if(alarmValue==0x40) return "烟雾报警";
        if(alarmValue==0x50) return "震动报警";
        if(alarmValue==0x60) return "水浸报警";
        if(alarmValue==0x70) return "开关门报警";
        if(alarmValue==0x71) return "前门打开报警";
        if(alarmValue==0x72) return "后门打开报警";
        if(alarmValue==0x74) return "左侧门打开报警";
        if(alarmValue==0x78) return "右侧门打开报警";
        if(alarmValue==0x79) return "前门关闭报警";
        if(alarmValue==0x7A) return "后门关闭报警";
        if(alarmValue==0x7B) return "左侧门关闭报警";
        if(alarmValue==0x7C) return "右侧门关闭报警";
        if(alarmValue==255) return "黄闪报警";
        return "";
    }
    protected String getColorByValue(int value){
        if(value==1) return "red";
        if(value==2) return  "yellow";
        if(value==0) return "green";
        return "";
    }
    private int alarmValue;
    private boolean isValid = false;
}
