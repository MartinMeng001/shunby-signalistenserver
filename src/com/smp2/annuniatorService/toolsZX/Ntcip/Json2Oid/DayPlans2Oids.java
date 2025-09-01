package com.smp2.annuniatorService.toolsZX.Ntcip.Json2Oid;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.Ntcip.NtcIPBasicItem;

public class DayPlans2Oids {
	private List<NtcIPBasicItem> allOids = new ArrayList<>();

    public int parseDayplanObject(JSONArray dayplanArray){
        if(dayplanArray==null) return 0;
        if(dayplanArray.size()==0) return 0;
        allOids.clear();
        for(int i=0;i<dayplanArray.size();i++){
            JSONObject obj = dayplanArray.getJSONObject(i);
            int idx = obj.getInteger("dayPlanNumber");
            String name = obj.getString("dayPlanName");

            JSONArray actions = obj.getJSONArray("dayActions");
            if(actions==null) continue;
            if(actions.size()==0) continue;
            for(int j=0;j<actions.size();j++){
                JSONObject actObj = actions.getJSONObject(j);
                int schemeNo = actObj.getInteger("VarlanePatternNumber");
                int mode = actObj.getInteger("cyclePlanControlMode");
                int subidx = actObj.getInteger("actionNumber");
                if(subidx<1) continue;
                int hour = actObj.getInteger("beginHour");
                int minute = actObj.getInteger("beginMinute");
                setDayplanItemActionNo(idx-1, subidx-1, subidx);
                setDayplanItemSchemeNo(idx-1, subidx-1, schemeNo);
                setDayplanItemHour(idx-1, subidx-1, hour);
                setDayplanItemMinute(idx-1, subidx-1, minute);
                setDayplanItemControlMode(idx-1, subidx-1, mode);
            }
            setDayplanItemNumber(idx-1, idx);
            setDayplanItemEventNumber(idx-1, actions.size());
            setDayplanItemName(idx-1, name);
        }
        printResult();
        return 1;
    }
    public void printResult(){
        for(NtcIPBasicItem item : allOids){
            System.out.println(item.oid);
            System.out.println(item.getValue());
            System.out.println("");
        }
    }
    public List<NtcIPBasicItem> getResult(){
    	return allOids;
    }
    protected void setDayplanItemNumber(int idx, int dayplanNum){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.5.1.1.%d.1", idx);
        ntcipitem.toValue(dayplanNum, 1);
        allOids.add(ntcipitem);
    }
    protected void setDayplanItemEventNumber(int idx, int eventNum){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.5.1.2.%d.1", idx);
        ntcipitem.toValue(eventNum, 1);
        allOids.add(ntcipitem);
    }
    protected void setDayplanItemName(int idx, String name){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.5.1.103.%d.1", idx);
        ntcipitem.toStringValue(name);
        allOids.add(ntcipitem);
    }
    protected void setDayplanItemSchemeNo(int idx, int subidx, int schemeNo){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.5.1.5.%d.%d", idx, subidx);
        ntcipitem.toValue(schemeNo, 1);
        allOids.add(ntcipitem);
    }
    protected void setDayplanItemActionNo(int idx, int subidx, int actionNo){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.5.1.6.%d.%d", idx, subidx);
        ntcipitem.toValue(actionNo, 1);
        allOids.add(ntcipitem);
    }
    protected void setDayplanItemHour(int idx, int subidx, int hour){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.5.1.3.%d.%d", idx, subidx);
        ntcipitem.toValue(hour, 1);
        allOids.add(ntcipitem);
    }
    protected void setDayplanItemMinute(int idx, int subidx, int minute){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.5.1.4.%d.%d", idx, subidx);
        ntcipitem.toValue(minute, 1);
        allOids.add(ntcipitem);
    }
    protected void setDayplanItemControlMode(int idx, int subidx, int mode){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.5.1.102.%d.%d", idx, subidx);
        ntcipitem.toValue(mode, 2);
        allOids.add(ntcipitem);
    }
}
