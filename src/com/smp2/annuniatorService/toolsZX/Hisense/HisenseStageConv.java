package com.smp2.annuniatorService.toolsZX.Hisense;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class HisenseStageConv {
	
    public JSONObject addDataObject(JSONObject dataobj, int schemeno){
//    	if(parseChannelObject(dataobj)==0) return null;
//    	if(parseGreenTimeBySchemeObj(dataobj, schemeno)==0) return null;
//    	return getResult();
    	if(dataobj==null) return null;
    	//System.out.println(dataobj.toJSONString());    	
    	if(parseSequenceTable2(dataobj, schemeno)==0) return null;
    	if(parsePhaseTable2(dataobj, schemeno)==0) return null;
    	if(parseChannelObject2(dataobj)==0) return null;
    	return getResult2();
    }
    protected int parseChannelObject(JSONObject dataobj){
        stagetemp.clear();
        JSONArray channelarray = dataobj.getJSONArray("ChannelTable");
        if(channelarray==null) return 0;
        for(int i=0;i<channelarray.size();i++){
            JSONObject channelobj = channelarray.getJSONObject(i);
            if(channelobj==null) return 0;
            int stagenum = channelobj.getIntValue("ControlSource");
            if(checkStageNum(stagenum)==0){	// 新阶段
                ChannelItem channel = new ChannelItem();
                //channel.index = channelobj.getInteger("ControlSource");
                channel.direction = channelobj.getString("ChannelDirection");
                channel.lane = channelobj.getString("ChannelLaneType");
                channel.laneType = channelobj.getString("ControlType");
                StageItem stageitem = new StageItem();
                stageitem.index = channelobj.getInteger("ControlSource");
                stageitem.channels.add(channel);
                stagetemp.add(stageitem);
            }else{	// 阶段已存在
                ChannelItem channel = new ChannelItem();
                //channel.index = channelobj.getInteger("ControlSource");
                channel.direction = channelobj.getString("ChannelDirection");
                channel.lane = channelobj.getString("ChannelLaneType");
                channel.laneType = channelobj.getString("ControlType");
                StageItem stageitem = getStageItemByStageNum(stagenum);
                stageitem.channels.add(channel);
                stagetemp.add(stageitem);
            }           
        }
        System.out.println("stagetemp to String");
        System.out.println(stagetemp.toString());
        return 1;
    }
    protected int parseChannelObject2(JSONObject dataobj){
    	JSONArray channelarray = dataobj.getJSONArray("ChannelTable");
        for(int i=0;i<channelarray.size();i++){
            JSONObject channelobj = channelarray.getJSONObject(i);
            int phase = channelobj.getInteger("ControlSource");
            scheme.setChannel(phase, channelobj);
        }
        return 1;
    }
    protected int parseGreenTimeBySchemeObj(JSONObject dataobj, int schemeno){
    	JSONArray schemes = dataobj.getJSONArray("SchemeTable");
        JSONArray phases = getSchemeArrayBySchemeNo(schemes, schemeno);
        if(phases==null) return 0;
        for(int i=0;i<phases.size();i++){
            JSONObject item = phases.getJSONObject(i);
            setGreenTime2Stage(item);
        }
        System.out.println("parseGreenTimeBySchemeObj stagetemp");
        System.out.println(stagetemp.toString());
        return 1;
    }
    protected int parsePhaseTable2(JSONObject dataobj, int schemeno) {
    	JSONArray schemes = dataobj.getJSONArray("SchemeTable");
    	JSONArray phases = getSchemeArrayBySchemeNo(schemes, schemeno);
    	if(phases==null) return 0;
    	for(int i=0;i<phases.size();i++) {
    		JSONObject obj = phases.getJSONObject(i);
        	int greentime = obj.getIntValue("splitTime");
        	int splitphase = obj.getIntValue("splitPhase");
        	scheme.setStageTime(splitphase, greentime);
    	}
    	return 1;
    }
    protected int parseSequenceTable2(JSONObject dataobj, int schemeno) {
    	scheme.circles.clear();
    	JSONArray schemes = dataobj.getJSONArray("SchemeTable");
    	JSONArray sequences = getSequenceArrayBySchemeNo(schemes, schemeno);
    	
    	//JSONArray sequences = dataobj.getJSONArray("SequenceTable");
    	if(sequences==null) return 0;
    	for(int i=0;i<sequences.size();i++) {
    		JSONObject item = sequences.getJSONObject(i);
    		if(item==null)continue;
    		scheme.setCircle(i+1, item.getJSONArray("sequenceData"));
    	}
    	return 1;
    }
    protected int parseSequenceTable2(JSONObject dataobj) {
    	scheme.circles.clear();
    	JSONArray sequences = dataobj.getJSONArray("SequenceTable");
    	if(sequences==null) return 0;
    	for(int i=0;i<sequences.size();i++) {
    		JSONObject item = sequences.getJSONObject(i);
    		if(item==null)continue;
    		scheme.setCircle(i+1, item.getJSONArray("sequenceData"));
    	}
    	return 1;
    }
    protected int parseSequenceTable(JSONObject dataobj) {
    	JSONArray sequences = dataobj.getJSONArray("SequenceTable");
    	if(sequences==null) return 0;
    	for(int i=0;i<sequences.size();i++) {
    		JSONObject item = sequences.getJSONObject(i);
    	}
    	return 1;
    }
    
    protected void parseSquenceTableItem(JSONObject dataobj) {
    	int ringnum = dataobj.getIntValue("sequenceRingNumber");
    	JSONArray seqs = dataobj.getJSONArray("sequenceData");
    	if(seqs==null) return;
    	for(int i=0;i<seqs.size();i++) {
    		int phase = seqs.getIntValue(i);
    		setRingInfo(ringnum, i+1, phase);
    	}
    }
    protected int checkStageNum(int stagenum){
    	for(int i=0;i<stagetemp.size();i++) {
    		StageItem item = stagetemp.get(i);
    		if(item.index==stagenum) return 1;
    	}
        return 0;
    }
    protected StageItem getStageItemByStageNum(int stagenum){
        StageItem item = null;
    	for(int i=0;i<stagetemp.size();i++) {
    		item = stagetemp.get(i);
    		if(item.index==stagenum) return item;
    	}
        return item;
    } 
    protected JSONArray getSequenceArrayBySchemeNo(JSONArray dataobj, int schemeno) {
    	if(dataobj==null) return null;
    	for(int i=0;i<dataobj.size();i++) {
    		JSONObject obj = dataobj.getJSONObject(i);
    		if(obj.getIntValue("SchemeNo")==schemeno) {
    			return obj.getJSONArray("SequenceTable");
    		}
    	}
    	return null;
    }
    protected JSONArray getSchemeArrayBySchemeNo(JSONArray dataobj, int schemeno) {
    	if(dataobj==null) return null;
    	for(int i=0;i<dataobj.size();i++) {
    		JSONObject obj = dataobj.getJSONObject(i);
    		if(obj.getIntValue("SchemeNo")==schemeno) {
    			return obj.getJSONArray("SplitTable");
    		}
    	}
    	return null;
    }
    protected void setGreenTime2Stage(JSONObject obj) {
    	int greentime = obj.getIntValue("splitTime");
    	int splitphase = obj.getIntValue("splitPhase");
    	if(greentime==0) return;
    	if(splitphase==0) return;
    	for(int i=0;i<stagetemp.size();i++) {
    		StageItem item = stagetemp.get(i);
    		if(item.index==splitphase) {
    			item.stagetime = greentime;
    			return;
    		}
    	}
    }
    protected void setRingInfo(int ringnum, int ringseq, int phaseno) {
    	StageItem item = getStageItemByStageNum(phaseno);
    	if(item==null) return;
    	item.ringNumber = ringnum;
    	item.ringSeq = ringseq;
    }
    protected JSONObject getResult4Channel(ChannelItem item) {
    	JSONObject obj = new JSONObject();
    	obj.put("direction", item.direction);
    	obj.put("lane", item.lane);
    	obj.put("lantType", item.laneType);
    	return obj;
    }
    protected JSONObject getResult4Stage(StageItem item) {
    	JSONObject obj = new JSONObject();
    	obj.put("index", item.index);
    	obj.put("stagetime", item.stagetime);
    	JSONArray array = new JSONArray();
    	for(int i=0;i<item.channels.size();i++) {
    		JSONObject objitem = getResult4Channel(item.channels.get(i));
    		array.add(objitem);
    	}
    	obj.put("channels", array);
    	return obj;
    }
    protected JSONObject getResult() {
    	JSONObject ret = new JSONObject();
    	JSONArray stages = new JSONArray();
    	for(int i=0;i<stagetemp.size();i++) {
    		StageItem stage = stagetemp.get(i);
    		JSONObject item = getResult4Stage(stage);
    		stages.add(item);
    	}
    	ret.put("stages", stages);
    	System.out.println("getResult = "+ret.toJSONString());
    	return ret;
    }
    protected JSONObject getResult2() {
    	if(scheme==null) return null;
    	JSONObject ret = new JSONObject();
    	JSONArray circles = new JSONArray();
    	for(int i=0;i<scheme.circles.size();i++) {
    		JSONObject obj = getCircle(scheme.circles.get(i));
    		circles.add(obj);
    	}
    	ret.put("index", scheme.index);
    	ret.put("circles", circles);
    	System.out.println("getResult2 = "+ret.toJSONString());
    	return ret;
    }
    protected JSONObject getCircle(Circle circle) {
    	JSONObject obj = new JSONObject();
    	obj.put("ringNum", circle.ringNumber);
    	JSONArray phases = new JSONArray();
    	for(int i=0;i<circle.circleitems.size();i++) {
    		JSONObject item = getCircleItem(circle.circleitems.get(i));
    		phases.add(item);
    	}
    	obj.put("phases", phases);
    	return obj;
    }
    protected JSONObject getCircleItem(CircleItem circleitem) {
    	JSONObject obj = new JSONObject();
    	obj.put("phaseNum", circleitem.phaseNum);
    	obj.put("ringSeq", circleitem.ringSeq);
    	obj.put("greentime", circleitem.stagetime);
    	JSONArray channels = new JSONArray();
    	for(int i=0;i<circleitem.channels.size();i++) {
    		JSONObject channel = getResult4Channel(circleitem.channels.get(i));
    		channels.add(channel);
    	}
    	obj.put("channels", channels);
    	return obj;
    }

    private ArrayList<ArrayList<StageItem>> stages = new ArrayList<>();
    private List<StageItem> stagetemp = new ArrayList<>();
    private Scheme scheme = new Scheme();
	public class ChannelItem{
	    public String direction;
	    public String lane;
	    public String laneType;
	};
	public class StageItem{
	    public int index;		// 相位号
	    public int stagetime;
	    public int ringNumber;	// 环号
	    public int ringSeq;		// 环序号，以此为阶段号
	    public List<ChannelItem> channels = new ArrayList<>();
	}
	public class Scheme{
		public int index;
		public List<Circle> circles = new ArrayList<>();
		public void setChannel(int phase, JSONObject channelitem) {
			CircleItem circleitem = getCircleItemByPhaseNum(phase);
			if(circleitem==null) return;
			//circleitem.stagetime = stagetime;
			ChannelItem channel = new ChannelItem();
			channel.direction = channelitem.getString("ChannelDirection");
			channel.lane = channelitem.getString("ChannelLaneType");
			channel.laneType = channelitem.getString("ControlType");
			circleitem.channels.add(channel);
		}
		public void setStageTime(int phase, int stagetime) {
			CircleItem circleitem = getCircleItemByPhaseNum(phase);
			if(circleitem==null) return;
			circleitem.stagetime = stagetime;
		}
		protected CircleItem getCircleItemByPhaseNum(int phase) {
			CircleItem item = null;
			for(int i=0;i<circles.size();i++) {
				Circle circle = circles.get(i);
				for(int j=0;j<circle.circleitems.size();j++) {
					if(circle.circleitems.get(j).phaseNum==phase) {
						item = circle.circleitems.get(j);
						break;
					}
				}
			}
			return item;
		}
		public void setCircle(int circleNum, JSONArray circleSeq) {
			if(circleSeq==null)return;
			if(circleSeq.size()==0) return;
			Circle circle = getCircleByCircleNum(circleNum);
			if(circle==null) {
				circle = new Circle();
				circle.ringNumber = circleNum;
				circle.circleitems.clear();
				for(int i=0;i<circleSeq.size();i++) {
					CircleItem item = new CircleItem();
					item.channels.clear();
					item.ringSeq=i+1;
					item.phaseNum=circleSeq.getIntValue(i);
					circle.circleitems.add(item);
				}
				circles.add(circle);
			}else {
				circle.ringNumber = circleNum;
				circle.circleitems.clear();
				for(int i=0;i<circleSeq.size();i++) {
					CircleItem item = new CircleItem();
					item.channels.clear();
					item.ringSeq=i+1;
					item.phaseNum=circleSeq.getIntValue(i);
					circle.circleitems.add(item);
				}
			}
		}
		Circle getCircleByCircleNum(int circleNum){
			Circle circle = null;
			for(int i=0;i<circles.size();i++) {
				if(circles.get(i).ringNumber==circleNum) {
					circle=circles.get(i);
					break;
				}
			}
			return circle;
		}
	}
	public class Circle{
		public int ringNumber;
		public List<CircleItem> circleitems = new ArrayList<>();
	}	
	public class CircleItem{
		public int ringSeq;
		public int phaseNum;
		public int stagetime;
		public List<ChannelItem> channels = new ArrayList<>();
	}
}
