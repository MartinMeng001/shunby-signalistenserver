package com.smp2.annuniatorService.toolsZX.Ntcip.Json2Oid;

import java.util.Arrays;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.Ntcip.NtcIPBasicItem;

public class PhaseItemBasic {
	public PhaseItemBasic(String oid){
        this.oid = oid;
        reset();
    }
    private byte[] data = new byte[16];
    private int patternNo;
    private int ringNo;
    private String oid;
    protected void reset(){
        Arrays.fill(data, (byte)0);
    }
    protected void setItem(int barrierNo, int gridNo, byte value){
        if(barrierNo<1 || barrierNo>4) return;
        if(gridNo<1 || gridNo>4) return;
        int idx = 4*(barrierNo-1) + (gridNo-1);
        if(idx<0 || idx>15) return;
        this.data[idx] = value;
    }
    protected String getOid(String oid, int patternNo, int ringNo){
        String ret = String.format("%s.%d.%d", oid, patternNo-1, ringNo-1);
        return ret;
    }
    public int setObjectData(int patternNo, int ringNo, JSONArray obj, String key, List<NtcIPBasicItem> sequenceLst){
        reset();
        if(obj==null) return 0;
        if(obj.size()==0) return 0;
        if(key==null) return 0;
        if(key.length()==0) return 0;
        this.patternNo = patternNo;
        this.ringNo = ringNo;
        for(int i=0;i<obj.size();i++){
            JSONObject item = obj.getJSONObject(i);
            if("standardTime".equals(key)){
                int barrierNo = item.getInteger("barrierNo");
                JSONArray subitems = item.getJSONArray("phases");
                for (int j = 0; j < subitems.size(); j++) {
                    JSONObject item2 = subitems.getJSONObject(j);
                    int gridNo = item2.getInteger("gridNo");
                    int greentime = item2.getInteger("greenTime");
                    int greenflash = item2.getInteger("greenFlashTime");
                    int yellow = item2.getInteger("yellowTime");
                    int red = item2.getInteger("redclearTime");
                    int startyellow = item2.getInteger("startYellowTime");
                    setItem(barrierNo, gridNo, (byte)(greentime+yellow+red+startyellow+greenflash));
                }
            }else if("headCoilNoCarTime".equals(key) || "tailCoilNoCarTime".equals(key)){
                int barrierNo = item.getInteger("barrierNo");
                JSONArray subitems = item.getJSONArray("phases");
                for (int j = 0; j < subitems.size(); j++) {
                    JSONObject item2 = subitems.getJSONObject(j);
                    int gridNo = item2.getInteger("gridNo");
                    float value = item2.getFloatValue(key);
                    byte datav = (byte)(int)(value*10);
                    setItem(barrierNo, gridNo, datav);
                }
            }else {
                int barrierNo = item.getInteger("barrierNo");
                JSONArray subitems = item.getJSONArray("phases");
                for (int j = 0; j < subitems.size(); j++) {
                    JSONObject item2 = subitems.getJSONObject(j);
                    int gridNo = item2.getInteger("gridNo");
                    setItem(barrierNo, gridNo, item2.getByte(key));
                }
            }
        }
        sequenceLst.add(getNtcIPItem());
        return 1;
    }
    public int setOriginalData(int patternNo, String oid, String value){
        reset();
        this.patternNo = patternNo;
        for(int i=0;i<4;i++){
            String oidfull = getOid(this.oid, this.patternNo, i+1);
            if(oidfull.equals(oid)){
                String[] total = value.split(" ");
                for(int j=0;j<total.length;j++){
                    this.data[j] = (byte)Integer.parseInt(total[j]);
                }
                break;
            }
        }
        return 1;
    }

    public NtcIPBasicItem getNtcIPItem(){
        NtcIPBasicItem item = new NtcIPBasicItem();
        item.oid = getOid(this.oid, this.patternNo, this.ringNo);
        item.toValue(data, 0x04);
        return item;
    }
}
