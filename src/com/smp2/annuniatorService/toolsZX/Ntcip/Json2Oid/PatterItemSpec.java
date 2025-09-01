package com.smp2.annuniatorService.toolsZX.Ntcip.Json2Oid;

import java.util.Arrays;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.Ntcip.NtcIPBasicItem;

public class PatterItemSpec {
	public PatterItemSpec(String oid){
        this.oid = oid;
        reset();
    }
    private byte[] data = new byte[32];
    private int patternNo;
    private int ringNo;
    private String oid;
    protected void reset(){
        Arrays.fill(data, (byte)0);
    }
    protected void setItem(int barrierNo, int gridNo, byte value1, byte value2){
        if(barrierNo<1 || barrierNo>4) return;
        if(gridNo<1 || gridNo>4) return;
        int idx = 4*(barrierNo-1) + (gridNo-1);
        if(idx<0 || idx>15) return;
        this.data[2*idx] = value1;
        this.data[2*idx+1] = value2;
    }
    protected String getOid(String oid, int patternNo, int ringNo){
        String ret = String.format("%s.%d.%d", oid, patternNo-1, ringNo-1);
        return ret;
    }
    public void setObjectData(int patternNo, int ringNo, JSONArray obj, String key1, String key2, List<NtcIPBasicItem> sequenceLst){
        reset();
        if(obj==null) return;
        if(obj.size()==0) return;
        if(key1==null || key2==null) return;
        if(key1.length()==0 || key2.length()==0) return;
        this.patternNo = patternNo;
        this.ringNo=ringNo;
        for(int i=0;i<obj.size();i++){
            JSONObject item = obj.getJSONObject(i);
            int barrierNo = item.getInteger("barrierNo");
            JSONArray subitems = item.getJSONArray("phases");
            for(int j=0;j<subitems.size();j++){
                JSONObject item2 = subitems.getJSONObject(j);
                int gridNo = item2.getInteger("gridNo");
                setItem(barrierNo, gridNo, item2.getByte(key1), item2.getByte(key2));
            }
        }
        sequenceLst.add(getNtcIPItem());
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
