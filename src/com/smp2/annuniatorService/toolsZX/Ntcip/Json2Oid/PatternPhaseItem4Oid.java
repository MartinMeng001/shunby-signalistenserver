package com.smp2.annuniatorService.toolsZX.Ntcip.Json2Oid;

import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.Ntcip.NtcIPBasicItem;

public class PatternPhaseItem4Oid {
	 public PatternPhaseItem4Oid(int patternNo){
	        this.patternNo = patternNo;
	    }
	    private int patternNo;
	    // Sequence
	    private PatterItemSpec PhaseNumOrder = new PatterItemSpec("1.3.6.1.4.1.1206.4.2.1.7.3.1.3");
	    private PhaseItemBasic startDelayTime = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.6");
	    private PhaseItemBasic beforeReduction = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.103");    // 尚不明确
	    private PhaseItemBasic minGreenTime = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.104");
	    private PhaseItemBasic earlyEndtime = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.105");    // 尚不明确
	    private PhaseItemBasic maxGreenTime = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.106");
	    private PhaseItemBasic addedIntial = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.107");
	    private PhaseItemBasic greenFlashTime = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.108");
	    private PhaseItemBasic startYellowTime = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.109");
	    private PhaseItemBasic yellowTime = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.110");
	    private PhaseItemBasic redClearTime = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.111");
	    private PhaseItemBasic greenTime = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.112");
	    private PhaseItemBasic phaseKeepState = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.113");
	    private PhaseItemBasic headCoilNoCarTime = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.114");
	    private PhaseItemBasic tailCoilNoCarTime = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.115");
	    private PhaseItemBasic freeEnable = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.7.3.1.116");

	    // PhaseList[SplitTable]
	    private PhaseItemBasic splitTime = new PhaseItemBasic("1.3.6.1.4.1.1206.4.2.1.4.9.1.103");

	    // 0A(1) 0F(1.5) 05(0.5) 相当于显示值*10

	    //private Pattern2Oids splitCoordPhase = new Pattern2Oids("1.3.6.1.4.1.1206.4.2.1.7.3.1.111");

	    // 从配置文件到数组值
	    public void parseRingData(JSONArray ringArray, int patternNo, List<NtcIPBasicItem> sequenceLst, List<NtcIPBasicItem> splitLst){
	        if(ringArray==null) return;
	        if(ringArray.size()==0) return;
	        if(sequenceLst==null || splitLst==null) return;
	        setSequencePattenNo(patternNo-1, patternNo, sequenceLst);
	        setSplitTablePatternNo(patternNo-1, patternNo, splitLst);
	        for(int i=0;i<ringArray.size();i++){
	            JSONObject obj = ringArray.getJSONObject(i);
	            int ringNo = obj.getInteger("ringNo");
	            setPatterItemSequenceData255(patternNo-1, ringNo-1, sequenceLst);
	            setSequenceRingNo(patternNo-1, ringNo, sequenceLst);

	            setSplitTableRingNo(patternNo-1, ringNo, splitLst);
	            addedIntial.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "addedInitial", sequenceLst);
	            beforeReduction.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "beforeReduction", sequenceLst);
	            earlyEndtime.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "earlyEndTime", sequenceLst);
	            freeEnable.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "freeEnable", sequenceLst);
	            greenFlashTime.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "greenFlashTime", sequenceLst);
	            greenTime.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "greenTime", sequenceLst);
	            headCoilNoCarTime.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "headCoilNoCarTime", sequenceLst);
	            tailCoilNoCarTime.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "tailCoilNoCarTime", sequenceLst);
	            maxGreenTime.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "maximumGreen", sequenceLst);
	            minGreenTime.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "minimumGreen", sequenceLst);
	            phaseKeepState.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "phaseKeepState", sequenceLst);
	            PhaseNumOrder.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "phaseOrder", "phaseNum", sequenceLst);
	            redClearTime.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "redclearTime", sequenceLst);
	            splitTime.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "standardTime", sequenceLst);
	            startDelayTime.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "startDelayTime", sequenceLst);
	            startYellowTime.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "startYellowTime", sequenceLst);
	            yellowTime.setObjectData(this.patternNo, ringNo, obj.getJSONArray("barriers"), "yellowTime", sequenceLst);
	        }
	    }
	    public void setRingData(JSONObject ringdata){
	        if(ringdata==null) return;
	        if(ringdata.containsKey("barriers")==false) return;
	        int ringNo = ringdata.getIntValue("ringNo");
	    }
	    protected void setSequencePattenNo(int idx, int patternNo, List<NtcIPBasicItem> sequenceLst){
	        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
	        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.7.3.1.1.%d.1", idx);
	        ntcipitem.toValue(patternNo, 1);
	        sequenceLst.add(ntcipitem);
	    }
	    protected void setSequenceRingNo(int idx, int ringNo, List<NtcIPBasicItem> sequenceLst){
	        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
	        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.7.3.1.2.%d.%d", idx, ringNo-1);
	        ntcipitem.toValue(ringNo, 1);
	        sequenceLst.add(ntcipitem);
	    }
	    protected void setSplitTablePatternNo(int idx, int patternNo, List<NtcIPBasicItem> splitLst){
	        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
	        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.4.9.1.1.%d.1", idx);
	        ntcipitem.toValue(patternNo, 1);
	        splitLst.add(ntcipitem);
	    }
	    protected void setSplitTableRingNo(int idx, int ringNo, List<NtcIPBasicItem> splitLst){
	        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
	        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.4.9.1.102.%d.%d", idx, ringNo-1);
	        ntcipitem.toValue(ringNo, 1);
	        splitLst.add(ntcipitem);
	    }
	    protected void setPatterItemSequenceData255(int idx, int ringNo, List<NtcIPBasicItem> sequenceLst){
	        byte[] data = new byte[256];
	        NtcIPBasicItem ntcipitem = new NtcIPBasicItem();
	        ntcipitem.oid = String.format("1.3.6.1.4.1.1206.4.2.1.7.3.1.118.%d.%d", idx, ringNo);
	        ntcipitem.toValue(data, 0x04);
	        sequenceLst.add(ntcipitem);
	    }
	    // 从数组值到配置文件

	    // 从数组值到OID
}
