package com.smp2.annuniatorService.toolsZX.Ntcip.Json2Oid;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.Ntcip.NtcIPBasicItem;

public class Pattern2Oids {
	private List<NtcIPBasicItem> allOids_Pattern = new ArrayList<>();
    private List<NtcIPBasicItem> allOids_Sequence = new ArrayList<>();
    private List<NtcIPBasicItem> allOids_Overlap = new ArrayList<>();
    private List<NtcIPBasicItem> allOids_PhaseList = new ArrayList<>();

    public int parsePatternObject(JSONArray patternArray){
        if(patternArray==null) return 0;
        if(patternArray.size()==0) return 0;
        allOids_Pattern.clear();
        allOids_Sequence.clear();
        allOids_Overlap.clear();
        allOids_PhaseList.clear();
        for(int i=0;i<patternArray.size();i++){
            JSONObject obj = patternArray.getJSONObject(i);
            int idx = obj.getInteger("cyclePlanId");    // 方案号
            if(idx<1) continue;
            setPatternItemNumber(idx-1, idx);
            setPatternItemCycle(idx-1, obj.getInteger("cycle"), obj.getInteger("barrierType"));
            setPatterItemCoordEnable(idx-1, obj.getBoolean("coordEnable")?1:0);
            setPatternItemName(idx-1, obj.getString("cyclePlanName"));
            setPatternItemPhaseDiff(idx-1, obj.getInteger("offset"));
            setPatternItemSycnPoint(idx-1, 1);
            setPatternItemCyclePlanId(idx-1, idx);
            setPatternItemPatternIndex(idx-1, idx);
            setPatternItemQueTime(idx-1, obj.getInteger("sequenceQueTime"));
            PatternPhaseItem4Oid phaseitem = new PatternPhaseItem4Oid(idx);
            phaseitem.parseRingData(obj.getJSONArray("rings"), idx, allOids_Sequence, allOids_PhaseList);
            setOverlapLst(idx, obj.getJSONArray("overlaps"));
        }
        printResult();
        return 1;
    }
    protected void setOverlapLst(int patternNo, JSONArray overlap){
        if(overlap==null) return;
        if(overlap.size()==0) return;
        setOverlapItemIdx(patternNo-1, patternNo);
        for(int i=0;i<overlap.size();i++){
            JSONObject obj = overlap.getJSONObject(i);
            int overlapNum = obj.getInteger("overlapNum");
            JSONArray phasesArray = obj.getJSONArray("includedPhases");
            JSONArray timeArray = obj.getJSONArray("startDelayTime");
            byte[] phases = new byte[phasesArray.size()];
            for(int j=0;j<phasesArray.size();j++) phases[j] = phasesArray.getByte(j);
            byte[] delaytimes = new byte[timeArray.size()];
            for(int j=0;j<timeArray.size();j++) delaytimes[j] = timeArray.getByte(j);
            setOverlapItemNumber(patternNo-1, overlapNum);
            setOverlapItemMainPhases(patternNo-1, overlapNum, phases);
            setOverlapItemDelayTimes(patternNo-1, overlapNum, delaytimes);
        }
    }
    public void printResult(){
        for(NtcIPBasicItem item : allOids_Pattern){
            System.out.println(item.oid);
            System.out.println(item.getValue());
        }
        System.out.println("");
        for(NtcIPBasicItem item : allOids_Sequence){
            System.out.println(item.oid);
            System.out.println(item.getValue());
        }
        System.out.println("");
        for(NtcIPBasicItem item : allOids_PhaseList){
            System.out.println(item.oid);
            System.out.println(item.getValue());
        }
        System.out.println("");
        for(NtcIPBasicItem item : allOids_Overlap){
            System.out.println(item.oid);
            System.out.println(item.getValue());
        }
        System.out.println("");
    }
    public List<NtcIPBasicItem> getPatternResult(){
    	return allOids_Pattern;
    }
    public List<NtcIPBasicItem> getSequenceResult(){
    	return allOids_Sequence;
    }
    public List<NtcIPBasicItem> getPhaseListResult(){
    	return allOids_PhaseList;
    }
    public List<NtcIPBasicItem> getOverlapResult(){
    	return allOids_Overlap;
    }
    protected void setOverlapItemIdx(int idx, int overlapIdx){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.9.5.1.1.%d.1", idx);
        ntcipitem.toValue(overlapIdx, 1);
        allOids_Overlap.add(ntcipitem);
    }
    protected void setOverlapItemNumber(int idx, int overlapNum){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.9.5.1.2.%d.%d", idx, overlapNum-1);
        ntcipitem.toValue(overlapNum, 1);
        allOids_Overlap.add(ntcipitem);
    }
    protected void setOverlapItemMainPhases(int idx, int overlapNum, byte[] phases){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.9.5.1.3.%d.%d", idx, overlapNum-1);
        ntcipitem.toValue(phases, 0x04);
        allOids_Overlap.add(ntcipitem);
    }
    protected void setOverlapItemDelayTimes(int idx, int overlapNum, byte[] times){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.9.5.1.4.%d.%d", idx, overlapNum-1);
        ntcipitem.toValue(times, 0x04);
        allOids_Overlap.add(ntcipitem);
    }
    protected void setPatternItemNumber(int idx, int patternNum){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.4.7.1.1.%d", idx);
        ntcipitem.toValue(patternNum, 1);
        allOids_Pattern.add(ntcipitem);
    }
    protected void setPatternItemCycle(int idx, int cycle, int batteryType){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.4.7.1.2.%d", idx);
        int cyc = cycle;
        if(batteryType==2) cyc |= 0x008000;
        ntcipitem.toValue(cyc, 3);
        allOids_Pattern.add(ntcipitem);
    }
    protected void setPatterItemCoordEnable(int idx, int enable){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.7.3.1.102.%d.1", idx);
        ntcipitem.toValue(enable, 1);
        allOids_Pattern.add(ntcipitem);
    }
    protected void setPatternItemName(int idx, String name){
        //System.out.println("setPatternItemName idx="+idx+" name="+name);
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.4.7.1.101.%d", idx);
        ntcipitem.toStringValueUtf8(name);
        allOids_Pattern.add(ntcipitem);
    }
    protected void setPatternItemPhaseDiff(int idx, int offset){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.4.7.1.3.%d", idx);
        ntcipitem.toValue(offset, 1);
        allOids_Pattern.add(ntcipitem);
    }
    protected void setPatternItemSycnPoint(int idx, int val){   // 默认1
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.4.7.1.6.%d", idx);
        ntcipitem.toValue(val, 1);
        allOids_Pattern.add(ntcipitem);
    }
    protected void setPatternItemCyclePlanId(int idx, int planid){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.4.7.1.5.%d", idx);
        ntcipitem.toValue(planid, 1);
        allOids_Pattern.add(ntcipitem);
    }
    protected void setPatternItemPatternIndex(int idx, int patternIdx){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.4.7.1.4.%d", idx);
        ntcipitem.toValue(patternIdx, 1);
        allOids_Pattern.add(ntcipitem);
    }
    protected void setPatternItemQueTime(int idx, int value){
        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.7.3.1.117.%d.1", idx);
        ntcipitem.toValue(value, 1);
        allOids_Pattern.add(ntcipitem);
    }
}
