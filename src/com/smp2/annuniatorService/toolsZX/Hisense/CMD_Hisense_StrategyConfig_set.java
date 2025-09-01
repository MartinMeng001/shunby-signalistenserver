package com.smp2.annuniatorService.toolsZX.Hisense;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Hisense_StrategyConfig_set extends RequestCmdOperationObject {
	public CMD_Hisense_StrategyConfig_set() {
		super("SetStrategyConfig");
		StrategyTable = new ArrayList<StrategyTable_item>();
	}

	public List<StrategyTable_item> StrategyTable;

	protected void setSplitTable(List<SplitTable_item> splitTable, JSONArray splitArray) {
		if(splitArray==null) return;
		if(splitTable==null) return;
		splitTable.clear();
		for(int i=0;i<splitArray.size();i++) {
			JSONObject obj = splitArray.getJSONObject(i);
			SplitTable_item item = new SplitTable_item();
			item.pedestrianSplitFlashColorMode = obj.getString("pedestrianSplitFlashColorMode");
			item.pedestrianSplitFlashTime = obj.getIntValue("pedestrianSplitFlashTime");
			item.pedestrianSplitGreenTime = obj.getIntValue("pedestrianSplitGreenTime");
			item.splitCoordPhase = obj.getIntValue("splitCoordPhase");
			item.splitCriticalPhase = obj.getIntValue("splitCriticalPhase");
			item.splitFixPhase = obj.getIntValue("splitFixPhase");
			item.splitMode = obj.getIntValue("splitMode");
			item.splitPhase = obj.getIntValue("splitPhase");
			item.splitReserve2 = obj.getIntValue("splitReserve2");
			item.splitTime = obj.getIntValue("splitTime");
			splitTable.add(item);
		}
	}
	protected void setPatternTable(List<PatternTable_item> patternTable, JSONArray patternArray) {
		if(patternArray == null) return;
		if(patternTable == null) return;
		patternTable.clear();
		for(int i=0;i<patternArray.size();i++) {
			JSONObject obj = patternArray.getJSONObject(i);
			PatternTable_item item = new PatternTable_item();
			item.CycleTime = obj.getIntValue("CycleTime");
			item.OffsetTime = obj.getIntValue("OffsetTime");
			item.SchemeName = obj.getString("SchemeName");
			item.SchemeNo = obj.getIntValue("SchemeNo");
			setSplitTable(item.SplitTable, obj.getJSONArray("SplitTable"));
			setSequenceTable(item.SequenceTable, obj.getJSONArray("SequenceTable"));
			patternTable.add(item);
			System.out.println("setPatternTable schemeNo="+item.SchemeNo);
		}
		
	}
	protected void setPatternTable(int index, List<PatternTable_item> patternTable, JSONObject obj) {
		if(obj == null) return;
		if(patternTable == null) return;
		//patternTable.clear();
		if(index > patternTable.size()) {
			PatternTable_item item = new PatternTable_item();
			item.CycleTime = obj.getIntValue("CycleTime");
			item.OffsetTime = obj.getIntValue("OffsetTime");
			item.SchemeName = obj.getString("SchemeName");
			item.SchemeNo = obj.getIntValue("SchemeNo");
			setSplitTable(item.SplitTable, obj.getJSONArray("SplitTable"));
			setSequenceTable(item.SequenceTable, obj.getJSONArray("SequenceTable"));

			patternTable.add(item);
		}else {
			PatternTable_item item = new PatternTable_item();
			item.CycleTime = obj.getIntValue("CycleTime");
			item.OffsetTime = obj.getIntValue("OffsetTime");
			item.SchemeName = obj.getString("SchemeName");
			item.SchemeNo = obj.getIntValue("SchemeNo");
			setSplitTable(item.SplitTable, obj.getJSONArray("SplitTable"));
			setSequenceTable(item.SequenceTable, obj.getJSONArray("SequenceTable"));
			patternTable.set(index-1, item);
		}
//		for(int i=0;i<patternTable.size();i++) {
//			if(i+1 < index) continue;
//			//JSONObject obj = patternArray.getJSONObject(i);
//			PatternTable_item item = new PatternTable_item();
//			item.CycleTime = obj.getIntValue("CycleTime");
//			item.OffsetTime = obj.getIntValue("OffsetTime");
//			item.SchemeName = obj.getString("SchemeName");
//			item.SchemeNo = obj.getIntValue("SchemeNo");
//			setSplitTable(item.SplitTable, obj.getJSONArray("SplitTable"));
//			patternTable.add(item);
//			break;
//		}
	}
	protected void setPhaseConcurrency(List<Integer> phaseConcurrency, JSONArray concurrencyArray) {
		if(concurrencyArray==null) return;
		if(phaseConcurrency==null) return;
		phaseConcurrency.clear();
		for(int i=0;i<concurrencyArray.size();i++) {
			phaseConcurrency.add(concurrencyArray.getInteger(i));
		}
	}
	protected void setPhaseTable(List<PhaseTable_item> phaseTable, JSONArray phaseArray) {
		if(phaseTable==null) return;
		if(phaseArray==null) return;
		phaseTable.clear();
		for(int i=0;i<phaseArray.size();i++) {
			JSONObject obj = phaseArray.getJSONObject(i);
			PhaseTable_item item = new PhaseTable_item();
			item.phaseMinimumGreen = obj.getIntValue("phaseMinimumGreen");
			item.phaseNumber = obj.getIntValue("phaseNumber");
			item.phaseOptions_13 = obj.getIntValue("phaseOptions_13");
			item.phasePedestrianClear = obj.getIntValue("phasePedestrianClear");
			item.phaseRedClear = obj.getIntValue("phaseRedClear");
			item.phaseRing = obj.getIntValue("phaseRing");
			item.phaseSignalConvertedYellow = obj.getIntValue("phaseSignalConvertedYellow");
			item.phaseSignalConvertGreenFlash = obj.getIntValue("phaseSignalConvertGreenFlash");
			item.phaseWalk = obj.getIntValue("phaseWalk");
			item.phaseYellowChange = obj.getIntValue("phaseYellowChange");
			setPhaseConcurrency(item.phaseConcurrency, obj.getJSONArray("phaseConcurrency"));
			phaseTable.add(item);
		}
	}
	protected void setSequenceData(List<Integer> sequenceData, JSONArray sequenceArray) {
		if(sequenceArray==null) return;
		if(sequenceData==null) return;
		sequenceData.clear();
		for(int i=0;i<sequenceArray.size();i++) {
			sequenceData.add(sequenceArray.getInteger(i));
		}
	}
	protected void setSequenceTable(List<SequenceTable_item> sequenceTable, JSONArray sequenceArray) {
		if(sequenceArray==null) return;
		if(sequenceTable==null) return;
		sequenceTable.clear();
		for(int i=0;i<sequenceArray.size();i++) {
			JSONObject obj = sequenceArray.getJSONObject(i);
			SequenceTable_item item = new SequenceTable_item();
			item.sequenceRingNumber = obj.getIntValue("sequenceRingNumber");
			setSequenceData(item.sequenceData, obj.getJSONArray("sequenceData"));
			sequenceTable.add(item);
		}
	}
	protected void setOverlapIncludedPhases(List<Integer> OverlapIncludedPhases, JSONArray overlapIncludedPhaseArray) {
		if(overlapIncludedPhaseArray==null) return;
		if(OverlapIncludedPhases==null) return;
		OverlapIncludedPhases.clear();
		for(int i=0;i<overlapIncludedPhaseArray.size();i++) {
			OverlapIncludedPhases.add(overlapIncludedPhaseArray.getInteger(i));
		}
	}
	protected void setOverlapModifierPhases(List<Integer> OverlapModifierPhases, JSONArray overlapModifierPhaseArray) {
		if(overlapModifierPhaseArray==null) return;
		if(OverlapModifierPhases==null) return;
		OverlapModifierPhases.clear();
		for(int i=0;i<overlapModifierPhaseArray.size();i++) {
			OverlapModifierPhases.add(overlapModifierPhaseArray.getInteger(i));
		}
	}
	protected void setOverlapTable(List<OverlapTable_item> overlapTable, JSONArray overlapArray) {
		if(overlapArray == null) return;
		if(overlapTable == null) return;
		overlapTable.clear();
		for(int i=0;i<overlapArray.size();i++) {
			JSONObject obj = overlapArray.getJSONObject(i);
			OverlapTable_item item = new OverlapTable_item();
			item.overlapExTableDelayFlag = obj.getIntValue("overlapExTableDelayFlag");
			item.overlapGreenFlash = obj.getIntValue("overlapGreenFlash");
			item.overlapNumber = obj.getIntValue("overlapNumber");
			item.overlapTrailGreen = obj.getString("overlapTrailGreen");
			item.overlapTrailRed = obj.getIntValue("overlapTrailRed");
			item.overlapTrailYellow = obj.getIntValue("overlapTrailYellow");
			setOverlapIncludedPhases(item.overlapIncludedPhases, obj.getJSONArray("overlapIncludedPhases"));
			setOverlapModifierPhases(item.overlapModifierPhases, obj.getJSONArray("overlapModifierPhases"));
			overlapTable.add(item);
		}
	}
	protected void setChannelTable(List<ChannelTable_item> ChannelTable, JSONArray channelArray) {
		if(channelArray == null) return;
		if(ChannelTable == null) return;
		ChannelTable.clear();
		for(int i=0;i<channelArray.size();i++) {
			JSONObject obj = channelArray.getJSONObject(i);
			ChannelTable_item item = new ChannelTable_item();
			item.ChannelDirection = obj.getString("ChannelDirection");
			item.ChannelLaneType = obj.getString("ChannelLaneType");
			item.ChannelNumber = obj.getIntValue("ChannelNumber");
			item.ControlSource = obj.getIntValue("ControlSource");
			item.ControlType = obj.getString("ControlType");
			item.FlashType = obj.getString("FlashType");
			item.VariableFlag = obj.getString("VariableFlag");
			ChannelTable.add(item);
		}
	}
	protected void jsonobj2params(JSONObject param) {
		StrategyTable.clear();
		JSONArray array = param.getJSONArray("rows");
		for(int i=0;i<array.size();i++) {
			JSONObject obj = array.getJSONObject(i);
			StrategyTable_item item = new StrategyTable_item();
			item.StrategyNo = obj.getIntValue("StrategyNo");
			setPatternTable(item.SchemeTable, obj.getJSONArray("SchemeTable"));
			setPhaseTable(item.PhaseTable, obj.getJSONArray("PhaseTable"));
			
			setOverlapTable(item.OverlapTable, obj.getJSONArray("OverlapTable"));
			setChannelTable(item.ChannelTable, obj.getJSONArray("ChannelTable"));
			
			StrategyTable.add(item);
		}
	}

	public boolean initObj2params(JSONObject param) {
		if("ok".equals(param.getString("success"))==false) return false;
		StrategyTable.clear();
		//JSONArray array = param.getJSONObject("Param").getJSONArray("StrategyTable");
		JSONArray array = param.getJSONArray("StrategyTable");
		for(int i=0;i<array.size();i++) {
			JSONObject obj = array.getJSONObject(i);
			StrategyTable_item item = new StrategyTable_item();
			item.StrategyNo = obj.getIntValue("StrategyNo");
			setPatternTable(item.SchemeTable, obj.getJSONArray("SchemeTable"));
			setPhaseTable(item.PhaseTable, obj.getJSONArray("PhaseTable"));
			
			setOverlapTable(item.OverlapTable, obj.getJSONArray("OverlapTable"));
			setChannelTable(item.ChannelTable, obj.getJSONArray("ChannelTable"));
			
			StrategyTable.add(item);
		}
		return true;
	}
	
	protected boolean updateJsonobj2params(JSONObject param) {
		int tableid = param.getIntValue("StrategyNo");
		int beAdd = param.getIntValue("add");
		if(tableid<0 || tableid>3) return false;
		if(StrategyTable.size()>=4 && beAdd!=0) return false;	
		if(beAdd==1) {
			//System.out.println(param);
			StrategyTable_item item = makeNewItem2(param);
			item.StrategyNo = tableid;
			StrategyTable.add(item);
			//System.out.println(StrategyTable.toString());
		}
		else {
			StrategyTable_item item = updateItem(param);
			//StrategyTable.set(tableid, item);
		}
		return true;
	}
	protected StrategyTable_item makeNewItem(JSONObject obj) {
		StrategyTable_item item = new StrategyTable_item();
		item.StrategyNo = obj.getIntValue("StrategyNo");
		setPatternTable(item.SchemeTable, obj.getJSONArray("SchemeTable"));
		setPhaseTable(item.PhaseTable, obj.getJSONArray("PhaseTable"));
		
		setOverlapTable(item.OverlapTable, obj.getJSONArray("OverlapTable"));
		setChannelTable(item.ChannelTable, obj.getJSONArray("ChannelTable"));
		return item;
	}
	protected StrategyTable_item makeNewItem2(JSONObject obj) {
		StrategyTable_item item = new StrategyTable_item();
		item.StrategyNo = obj.getIntValue("StrategyNo");
		if(obj.getJSONArray("SchemeTable")!=null) {
			item.SchemeTable.clear();
			//int schemeno = obj.getIntValue("SchemeNo");
			setPatternTable(item.SchemeTable, obj.getJSONArray("SchemeTable"));
		}
		if(obj.getJSONArray("PhaseTable")!=null) {
			item.PhaseTable.clear();
			setPhaseTable(item.PhaseTable, obj.getJSONArray("PhaseTable"));
		}

		if(obj.getJSONArray("OverlapTable")!=null) {
			item.OverlapTable.clear();
			setOverlapTable(item.OverlapTable, obj.getJSONArray("OverlapTable"));
		}
		if(obj.getJSONArray("ChannelTable")!=null) {
			item.ChannelTable.clear();
			setChannelTable(item.ChannelTable, obj.getJSONArray("ChannelTable"));
		}
		return item;
	}
	protected StrategyTable_item updateItem(JSONObject obj) {
		int StrategyNo = obj.getIntValue("StrategyNo");
		StrategyTable_item item = StrategyTable.get(StrategyNo);
		if(item == null) return null;

		if(obj.getJSONObject("SchemeTable")!=null) {
			//item.SchemeTable.clear();
			int schemeno = obj.getIntValue("SchemeNo");
			setPatternTable(schemeno, item.SchemeTable, obj.getJSONObject("SchemeTable"));
		}
		if(obj.getJSONArray("PhaseTable")!=null) {
			item.PhaseTable.clear();
			setPhaseTable(item.PhaseTable, obj.getJSONArray("PhaseTable"));
		}

		if(obj.getJSONArray("OverlapTable")!=null) {
			item.OverlapTable.clear();
			setOverlapTable(item.OverlapTable, obj.getJSONArray("OverlapTable"));
		}
		if(obj.getJSONArray("ChannelTable")!=null) {
			item.ChannelTable.clear();
			setChannelTable(item.ChannelTable, obj.getJSONArray("ChannelTable"));
		}
		return item;
	}
	
	public JSONObject updateData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		if(updateJsonobj2params(param)==false) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 40000);
		return rtnmap;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 50000);
		return rtnmap;
	}
	/////////////////////////////////////////////////////////////

	public class StrategyTable_item {
		public StrategyTable_item() {
			StrategyNo = 0;// 0~3
			SchemeTable = new ArrayList<PatternTable_item>();
			PhaseTable = new ArrayList<PhaseTable_item>();
			
			OverlapTable = new ArrayList<OverlapTable_item>();
			ChannelTable = new ArrayList<ChannelTable_item>();
		}

		public int StrategyNo;// 0~3
		public List<PatternTable_item> SchemeTable;
		public List<PhaseTable_item> PhaseTable;
		//public List<SequenceTable_item> SequenceTable;
		public List<OverlapTable_item> OverlapTable;
		public List<ChannelTable_item> ChannelTable;
	}

	public class ChannelTable_item {
		public ChannelTable_item() {
			ChannelNumber = 0;
			ControlSource = 0;
			ControlType = "";
			FlashType = "";
			VariableFlag = "";
			ChannelDirection = "";
			ChannelLaneType = "";
		}

		public int ChannelNumber;
		public int ControlSource;
		public String ControlType;
		public String FlashType;
		public String VariableFlag;
		public String ChannelDirection;
		public String ChannelLaneType;
	}

	public class SplitTable_item {
		public int splitPhase;
		public int splitTime;
		//public String splitMode = "";
		public int splitMode=2;
		public int splitCoordPhase;
		public int splitCriticalPhase;
		public int splitFixPhase;
		public int pedestrianSplitGreenTime;
		public int pedestrianSplitFlashTime;
		public String pedestrianSplitFlashColorMode = "";
		public int splitReserve2;
	}

	public class PatternTable_item {
		public PatternTable_item() {
			SplitTable = new ArrayList<SplitTable_item>();
			SequenceTable = new ArrayList<SequenceTable_item>();
		}

		public int SchemeNo;
		public String SchemeName = "";
		public int CycleTime;
		public int OffsetTime;
		public List<SplitTable_item> SplitTable;
		public List<SequenceTable_item> SequenceTable;
	}

	public class PhaseTable_item {
		public PhaseTable_item() {
			phaseConcurrency = new ArrayList<Integer>();
		}

		public int phaseNumber;// 相位号 1~32
		public int phaseWalk;// 行人放行
		public int phasePedestrianClear;// 行人清空 秒
		public int phaseMinimumGreen;// 最小绿灯 秒
		public int phaseYellowChange;// 黄灯 秒
		public int phaseRedClear;// 全红 秒
		public int phaseOptions_13;// 是否保持行人放行
		public int phaseRing;// 环号 1~4
		public List<Integer> phaseConcurrency;// 并发相位
		public int phaseSignalConvertedYellow;// 红黄时间 秒
		public int phaseSignalConvertGreenFlash;// 绿闪时间 秒
	}

	public class SequenceTable_item {
		public SequenceTable_item() {
			sequenceData = new ArrayList<Integer>();
		}

		public int sequenceRingNumber;
		public List<Integer> sequenceData;
	}

	public class OverlapTable_item {
		public OverlapTable_item() {
			overlapIncludedPhases = new ArrayList<Integer>();
			overlapModifierPhases = new ArrayList<Integer>();
		}

		public int overlapNumber;// 跟随相位号
		public List<Integer> overlapIncludedPhases;// 跟随相位
		public List<Integer> overlapModifierPhases;// 修正相位
		public String overlapTrailGreen = "";// 清空模式 0-绿闪 1-红闪 2-黄闪 默认值-0
		public int overlapTrailYellow;// 黄灯时间 秒 默认值-100
		public int overlapTrailRed;// 红灯时间 秒 默认值-0
		public int overlapGreenFlash;// 清空时间 秒 默认值-0
		public int overlapExTableDelayFlag;// 延迟启亮 0-否 1-是 默认值-0
	}
}
