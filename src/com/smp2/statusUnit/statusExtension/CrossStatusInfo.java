package com.smp2.statusUnit.statusExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.statusUnit.statusExtension.basicTrafficItem.BasicCarFlowUnit;
import com.smp2.statusUnit.statusExtension.basicTrafficItem.BasicTrafficAnalysisItem;

public class CrossStatusInfo {
	// 路面整体交通状况评估结果，等级分为0~10，评估依据没5分钟路口整体过车数和排队长度，登级越高，拥堵越严重
	// 先判断排队长度，排队长度>30, 则等级至少为5级，长度大于150米，等级为10
	// 基于排队长度的基础等级0~5级过车数越多等级越高，5~10级过车数越少等级越高
	// 0~5级判断标准
	// 0级，整体小于100辆车
	// 1级，整体小于500辆车
	// 2级，整体小于1000辆车
	// 3级，整体小于1500辆车
	// 4级，整体小于2000辆车
	// 5级，整体高于2000辆车
	// 6~10级判断标准
	// 6级，整体小于2000辆车
	// 7级，整体小于1500辆车
	// 8级，整体小于1000辆车
	// 9级，整体小于500辆车
	// 10级，排队长度大于150米或整体小于200辆车
	private int trafficStatus;	
	private int totalcars;
	//private List<BasicTrafficAnalysisItem> crossAllDetectors = new ArrayList<>(64);
	private Vector<BasicTrafficAnalysisItem> crossAllDetectors = new Vector<>();//(64)
	
	public CrossStatusInfo() {
		//crossAllDetectors.clear();
		//crossAllDetectors.s
		crossAllDetectors.clear();
		crossAllDetectors.setSize(64);
		for(int i=0;i<64;i++) {
			BasicTrafficAnalysisItem item = new BasicTrafficAnalysisItem(i+1);
			crossAllDetectors.set(i, item);
		}
		trafficStatus = 0;
	}
	public void setCarFlowDataZXJson(JSONObject jsondata) {
		JSONArray dataarray = jsondata.getJSONArray("DetectionData");
		for(int i=0;i<dataarray.size();i++) {
			JSONObject objitem = (JSONObject)dataarray.get(i);
			int detno = objitem.getIntValue("DetectorNo");
			setCarFlowDataItemZXJson(detno, objitem);
		}
	}
	public void setQueueLengthZXJson(JSONObject jsondata) {
		JSONArray dataarray = jsondata.getJSONArray("DetectionData");
		for(int i=0;i<dataarray.size();i++) {
			JSONObject objitem = (JSONObject)dataarray.get(i);
			int detno = objitem.getIntValue("DetectorNo");
			setQueueLengthItemZXJson(detno, objitem);
		}
	}
	public int getCurrentTrafficStatus() {
		return getLevelLogic();
	}
	public JSONObject info2JSONObject() {
		JSONObject jsondata = new JSONObject();
		jsondata.put("level", trafficStatus);
		jsondata.put("totalcars", totalcars);
		return jsondata;
	}
	protected void setCarFlowDataItemZXJson(int detno, JSONObject jsondata) {
		if(detno<1) return ;
		BasicCarFlowUnit item = new BasicCarFlowUnit(detno);
		item.setCarFlowData(detno, jsondata.getIntValue("AvgFlow"));
		crossAllDetectors.get(detno-1).setCarFlowItem(item);
	}
	protected void setQueueLengthItemZXJson(int detno, JSONObject jsondata) {
		if(detno<1) return ;
		crossAllDetectors.get(detno-1).setQueueLength(jsondata.getIntValue("QueueLength"));
	}
	protected int getLevelLogic() {
		int sumall = 0;
		int maxqueue = 0;
		for(int i=0;i<64;i++) {
			if(crossAllDetectors.get(i).beValid==false) continue;
			sumall += crossAllDetectors.get(i).getCarFlowData();
			int queuelen = crossAllDetectors.get(i).getQueueLength();
			if(maxqueue < queuelen) maxqueue = queuelen;
		}
		if(maxqueue>150) trafficStatus = 10;
		else if(maxqueue > 30) trafficStatus = 5;
		else trafficStatus = 0;
		if(trafficStatus == 0) {	// 0 非常空闲
			if(sumall > 2000) trafficStatus = 5;		// 轻度拥堵
			else if(sumall >1500) trafficStatus = 4;	// 非常多
			else if(sumall >1000) trafficStatus = 3;	// 较多
			else if(sumall >500) trafficStatus = 2;	// 正常
			else if(sumall >100) trafficStatus = 1;	// 空闲
		}else if(trafficStatus == 5){
			if(sumall > 2000) trafficStatus = 6;		// 轻度拥堵，车辆通行正常
			else if(sumall >1500) trafficStatus = 7;	// 一般拥堵，车辆通行正常，车速略低
			else if(sumall >1000) trafficStatus = 8;	// 较为拥堵，车辆大多数时间可正常通行
			else if(sumall >500) trafficStatus = 9;	// 非常拥堵，车辆可缓慢通行
			else if(sumall >100) trafficStatus = 10;	// 极度拥堵，车辆几乎不能正常通行
		}
		totalcars = sumall;
		return trafficStatus;
	}
}
