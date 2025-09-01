package com.smp.sysSet.action;

import com.alibaba.fastjson.JSONObject;

public class SingletonCommonAction {
	static public BasicCrossLaneAction baseCrossLaneAction = new BasicCrossLaneAction();
	static public BasicSignalphaseAction baseSignalphaseAction = new BasicSignalphaseAction();
	static public TrajectoryAction trajectoryAction = new TrajectoryAction();
	
	static public String getBasicDataLanes(String params, String signalIP) {
		JSONObject paramobj = JSONObject.parseObject(params); System.out.println("getBasicDataLanes - "+params);
		int crossid = paramobj.getIntValue("CrossId"); System.out.println("getBasicDataLanes - crossid = "+params);
		return baseCrossLaneAction.getCrossLanesAsFmt1ByCrossId(crossid);
	}
	
	static public String getBasicSignalPhase(String params, String signalIP) {
		JSONObject paramobj = JSONObject.parseObject(params); 
		int sigid = paramobj.getIntValue("sigid");
		int type = paramobj.getIntValue("type");	// 0=default, 1=add
		JSONObject paramitem = paramobj.getJSONObject("param");
		if(type==1) baseSignalphaseAction.addPhase(sigid, paramitem);
		return baseSignalphaseAction.getPhaseLstAsFmt1BySignalId(sigid);
	}
}
