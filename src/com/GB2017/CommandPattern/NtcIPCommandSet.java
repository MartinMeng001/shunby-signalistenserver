package com.GB2017.CommandPattern;

import com.GB2017.CommandPattern.AlarmCommands.AlarmCommandAlarmType;
import com.GB2017.CommandPattern.AlarmCommands.AlarmCommandAlarmValue;
import com.GB2017.CommandPattern.AlarmCommands.AlarmCommandCounts;
import com.GB2017.CommandPattern.AlarmCommands.AlarmCommandIndex;
import com.GB2017.CommandPattern.AlarmCommands.AlarmTime;
import com.GB2017.CommandPattern.BaseClass.GB2017Object;
import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.CommandPattern.GB2017Objects.AlarmObject;
import com.GB2017.CommandPattern.GB2017Objects.TrafficDataSumObject;
import com.GB2017.CommandPattern.GB2017Objects.TroubleObject;
import com.GB2017.CommandPattern.TrafficDataCommands.TrafficDataCommandAvgSpeed;
import com.GB2017.CommandPattern.TrafficDataCommands.TrafficDataCommandFlow;
import com.GB2017.CommandPattern.TrafficDataCommands.TrafficDataCommandIndex;
import com.GB2017.CommandPattern.TrafficDataCommands.TrafficDataCommandOccupy;
import com.GB2017.CommandPattern.TroubleCommands.TroubleCommandAction;
import com.GB2017.CommandPattern.TroubleCommands.TroubleCommandDetails;
import com.GB2017.CommandPattern.TroubleCommands.TroubleCommandIndex;
import com.GB2017.CommandPattern.TroubleCommands.TroubleCommandTime;
import com.GB2017.CommandPattern.TroubleCommands.TroubleCommandType;
import com.GB2017.MediatorPattern.MediatorGB2017.MediatorAlarmObject;
import com.GB2017.MediatorPattern.MediatorGB2017.MediatorTrafficFlowDataObject;
import com.GB2017.MediatorPattern.MediatorGB2017.MediatorTroubleObject;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class NtcIPCommandSet {
    public NtcIPCommandSet(){
        commands.clear();
    }
    private List<NtcIPCommand> commands = new ArrayList<>();
    public void addCommand(NtcIPCommand command){
        if(command.isValid()==false) return;
        if(existedCommand(command)) return;
        commands.add(command);
    }
    public JSONObject parseJSONArray(JSONArray array, AlarmObject alarmObj){
        commands.clear();
        initAlarmObjCommands(alarmObj);
        //System.out.println("[NTCIP]parseJSONArray array size="+array.size());
        for(int i=0;i<array.size();i++){
            JSONObject obj = array.getJSONObject(i);
            //System.out.println(obj.toJSONString());
            parseJSONObject(obj);
        }
        return getResult();
    }
    public JSONObject parseJSONArray(JSONArray array, GB2017Object gb2017Obj, String type){
        commands.clear();
        if("Trouble".equals(type))initTroubleObjCommands((TroubleObject)gb2017Obj);
        else if("TrafficDataSum".equals(type))initTrafficSumDataObjCommands((TrafficDataSumObject)gb2017Obj);
        else return null;
        //System.out.println("[NTCIP]parseJSONArray array size="+array.size());
        for(int i=0;i<array.size();i++){
            JSONObject obj = array.getJSONObject(i);
            //System.out.println(obj.toJSONString());
            parseJSONObject(obj);
        }
        return getResult();
    }
    public boolean parseJSONObject(JSONObject obj){
        if(obj==null) return false;
        String oid = obj.getString("OID");
        if(obj == null) return false;
        for (NtcIPCommand cmd: commands){
            if(cmd.equals(oid)){
                return cmd.parse(oid, obj.getString("Value"));
            }
        }
        return false;
    }
    public JSONObject getResult(){
        int failedCounts = 0;
        JSONObject obj = new JSONObject();
        for(NtcIPCommand cmd: commands){
            if(cmd.getResult(obj)==false) failedCounts++;
        }
        JSONObject result = new JSONObject();
        result.put("FailedCounts", failedCounts);
        result.put("result", obj);
        //System.out.println(result.toJSONString());
        return result;
    }
    public void initAlarmObjCommands(AlarmObject alarmObj){
    	MediatorAlarmObject mediatorAlarmObj = new MediatorAlarmObject(alarmObj);
        commands.add(new AlarmCommandCounts(mediatorAlarmObj));
        commands.add(new AlarmCommandIndex(mediatorAlarmObj));
        commands.add(new AlarmCommandAlarmType(mediatorAlarmObj));
        commands.add(new AlarmCommandAlarmValue(mediatorAlarmObj));
        commands.add(new AlarmTime(mediatorAlarmObj));
        //commands.add(new TroubleDetails());
    }
    public void initTroubleObjCommands(TroubleObject troubleObj){
    	MediatorTroubleObject mediatorTroubleObj = new MediatorTroubleObject(troubleObj);
        commands.add(new TroubleCommandIndex(mediatorTroubleObj));
        commands.add(new TroubleCommandType(mediatorTroubleObj));
        commands.add(new TroubleCommandAction(mediatorTroubleObj));
        commands.add(new TroubleCommandDetails(mediatorTroubleObj));
        commands.add(new TroubleCommandTime(mediatorTroubleObj));
        //commands.add(new TroubleDetails());
    }
    public void initTrafficSumDataObjCommands(TrafficDataSumObject datasumObj){
    	MediatorTrafficFlowDataObject mediatorObj = new MediatorTrafficFlowDataObject(datasumObj);
        commands.add(new TrafficDataCommandIndex(mediatorObj));
        commands.add(new TrafficDataCommandFlow(mediatorObj));
        commands.add(new TrafficDataCommandOccupy(mediatorObj));
        commands.add(new TrafficDataCommandAvgSpeed(mediatorObj));
        //commands.add(new TrafficDataCommandTime(mediatorObj));
        //commands.add(new TroubleDetails());
    }
    protected boolean existedCommand(NtcIPCommand command){
        for(NtcIPCommand cmd: commands){
            if(cmd.equals(command)) return true;
        }
        return false;
    }
}
