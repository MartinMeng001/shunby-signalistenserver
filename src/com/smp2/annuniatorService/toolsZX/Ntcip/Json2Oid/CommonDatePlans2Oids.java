package com.smp2.annuniatorService.toolsZX.Ntcip.Json2Oid;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.Ntcip.NtcIPBasicItem;

public class CommonDatePlans2Oids {
	private List<NtcIPBasicItem> allOids = new ArrayList<>();
    private int startIdx = 0;

    public int parseDayplanObject(JSONArray dayplanArray){
        if(dayplanArray==null) return 0;
        if(dayplanArray.size()==0) return 0;
        allOids.clear();
        startIdx = 0;
        for(int i=0;i<dayplanArray.size();i++){
            JSONObject obj = dayplanArray.getJSONObject(i);
            dateSplit(obj.getInteger("beginMonth"), obj.getInteger("beginDay"), obj.getInteger("endMonth"), obj.getInteger("endDay"), obj.getInteger("datePlanNumber"), obj.getInteger("weekPlanNumber"));
        }
        printResult();
        return startIdx;
    }
    public int parseSpecialDayplanObject(JSONArray dayplanArray, int startidx){
        if(dayplanArray==null) return 0;
        if(dayplanArray.size()==0) return 0;
        allOids.clear();
        startIdx = startidx;
        for(int i=0;i<dayplanArray.size();i++){
            JSONObject obj = dayplanArray.getJSONObject(i);
            dateSplit(obj.getInteger("beginMonth"), obj.getInteger("beginDay"), obj.getInteger("endMonth"), obj.getInteger("endDay"), obj.getInteger("datePlanNumber")+16, obj.getInteger("weekPlanNumber"));
        }
        printResult();
        return startIdx;
    }
    public void printResult(){
        for(NtcIPBasicItem item : allOids){
            System.out.println(item.oid);
            System.out.println(item.getValue());
            System.out.println("");
        }
        System.out.println("allOIDs size = "+startIdx);
    }
    public List<NtcIPBasicItem> getResult(){
    	return allOids;
    }
    protected int dateSplit(int beginMon, int beginDay, int endMon, int endDay, int dayplanNum, int weekplanNum){
        // 先确定月
        if(beginMon == endMon){
            int days = getDays4Month(beginMon);
            setMonth(startIdx, beginMon);
            setDays(startIdx, beginDay, endDay);
            setDayPlanItem(startIdx, dayplanNum, weekplanNum);
            startIdx++;
        }else{
            // setMonth-setDays
            int begin = beginMon;
            int end = endMon;
            if(beginDay>1){
                setMonth(startIdx, beginMon);
                setDays(startIdx, beginDay, getDays4Month(beginMon));
                setDayPlanItem(startIdx, dayplanNum, weekplanNum);
                startIdx++;
                begin = beginMon+1;
            }
            if(endDay<31){//getDays4Month(endMon)
                if(begin < endMon){
                    if(begin==endMon-1){
                        setMonth(startIdx, begin);
                        setDays(startIdx, 1, getDays4Month(begin));
                        setDayPlanItem(startIdx, dayplanNum, weekplanNum);
                    }else {
                        setMonths(startIdx, begin, endMon - 1);
                        setDay(startIdx, 0x0FE);
                        setDayPlanItem(startIdx, dayplanNum, weekplanNum);
                    }
                    begin=endMon;
                    startIdx++;
                }
                {
                    setMonth(startIdx, begin);
                    setDays(startIdx, 1, endDay);
                    setDayPlanItem(startIdx, dayplanNum, weekplanNum);
                    begin++;
                    startIdx++;
                }
            }else{
                if(begin==endMon){
                    setMonth(startIdx, begin);
                    setDays(startIdx, 1, getDays4Month(begin));
                    setDayPlanItem(startIdx, dayplanNum, weekplanNum);
                }else {
                    setMonths(startIdx, begin, endMon);
                    setDay(startIdx, 0x0FE);
                    setDayPlanItem(startIdx, dayplanNum, weekplanNum);
                }
                begin=endMon;
                startIdx++;
            }
        }
        return startIdx;
    }
    protected void setDayPlanItem(int idx, int dayplanNum, int weekplanNum){
        setScheduleItemIdx(idx);
        setDatePlanNumber(idx, dayplanNum);
        setWeekPlanNumber(idx, weekplanNum);
    }
    protected void setScheduleItemIdx(int idx){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.1.%d", idx);
        ntcipitem.toValue(idx+1, 1);
        allOids.add(ntcipitem);
    }
    protected void setDatePlanNumber(int idx, int dayplanNum){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.8.%d", idx);
        ntcipitem.toValue(dayplanNum, 1);
        allOids.add(ntcipitem);
    }
    protected void setWeekPlanNumber(int idx, int weekplanNum){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.101.%d", idx);
        ntcipitem.toValue(weekplanNum, 1);
        allOids.add(ntcipitem);
    }
    protected void setDayplanNumber(int idx){//没有使用，默认值1
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.5.%d", idx);
        ntcipitem.toValue(1, 1);
        allOids.add(ntcipitem);
    }
    protected void setMonth(int idx, int month){
        int value = 0x1 << month;
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.2.%d", idx);
        ntcipitem.toValue(value, 2);
        allOids.add(ntcipitem);
    }
    protected void setMonths(int idx, int begin, int end){
        if(begin<1 || begin>12) return;
        if(end<1 || end>12) return;
        if(begin>end) return;
        int value = 0;
        for(int i=begin;i<=end;i++){
            value |= (0x1<<i);
        }
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.2.%d", idx);
        ntcipitem.toValue(value, 2);
        allOids.add(ntcipitem);
    }
    protected void setDay(int idx, int day){
        int value = 0x1 << day;
        if(day==0x0FE)value = day;
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.4.%d", idx);
        ntcipitem.toValue(value, 1);
        allOids.add(ntcipitem);
    }
    protected void setDays(int idx, int begin, int end){
        if(begin<1 || begin>31) return;
        if(end<1 || end>31) return;
        if(begin>end) return;

        int value = 0;
        for(int i=begin;i<=end;i++){
            value |= (0x1<<i);
        }

        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.4.%d", idx);
        ntcipitem.toValue(value);
        allOids.add(ntcipitem);
    }
    protected int getDays4Month(int mon){
        int ret = 0;
        switch (mon){
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                ret = 31;
                break;
            case 2: ret=29; break;
            default:
                ret = 30;
                break;
        }
        return ret;
    }
}
