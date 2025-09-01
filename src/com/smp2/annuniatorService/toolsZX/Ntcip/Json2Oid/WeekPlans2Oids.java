package com.smp2.annuniatorService.toolsZX.Ntcip.Json2Oid;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.Ntcip.NtcIPBasicItem;

public class WeekPlans2Oids {
	private List<NtcIPBasicItem> allOids = new ArrayList<>();

    public int parseWeekPlansObject(JSONArray weekplanArray){
        if(weekplanArray==null) return 0;
        if(weekplanArray.size()==0) return 0;
        allOids.clear();
        for(int i=0;i<weekplanArray.size();i++){
            JSONObject obj = weekplanArray.getJSONObject(i);
            int idx = obj.getInteger("weekPlanNumber");
            JSONArray weeks = obj.getJSONArray("weekPlan");
            if(idx==0) continue;
            if(weeks.size()!=7) continue;
            int[] weekval = new int[7];
            for(int i2=0;i2<weeks.size();i2++){
                JSONObject objitem = weeks.getJSONObject(i2);
                int j = objitem.getInteger("weekNumber");
                if(j<1 || j>7) return 0;
                weekval[j-1] = objitem.getInteger("dayPlanNumber");
            }
            setWeekPlanItemName(idx-1, obj.getString("weekPlanName"));
            setWeekPlanItemNumber(idx-1, idx);
            setWeekPlanItemDayplan(idx-1, weekval[0], weekval[1], weekval[2], weekval[3], weekval[4],
                    weekval[5], weekval[6]);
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
    protected void setWeekPlanItemName(int idx, String name){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.51.1.2.%d", idx);
        ntcipitem.toStringValue(name);
        allOids.add(ntcipitem);
    }
    protected void setWeekPlanItemNumber(int idx, int weekplanNum){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.51.1.1.%d", idx);
        ntcipitem.toValue(weekplanNum, 1);
        allOids.add(ntcipitem);
    }
    protected void setWeekPlanItemDayplan(int idx, int mon, int tue, int wed, int thu, int fri, int sat, int sun){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.51.1.3.%d", idx);
        ntcipitem.toStringOrgValue(String.format("%02X %02X %02X %02X %02X %02X %02X",
                mon, tue, wed, thu, fri, sat, sun));
        allOids.add(ntcipitem);
    }
}
