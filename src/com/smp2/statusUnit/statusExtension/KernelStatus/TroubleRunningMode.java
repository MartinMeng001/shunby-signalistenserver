package com.smp2.statusUnit.statusExtension.KernelStatus;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

// 支持的故障：正常故障，断电故障，校时检测故障
public class TroubleRunningMode {
	private Object _sync = new Object();
	private List<TroubleItem> latestTroubleArray = new ArrayList<>();
	private boolean troubleComm = false;
	private boolean troubleSignal = false;
	private boolean troublePower = false;
	private boolean troubleDetector = false;
	private boolean troubleNoCorrectConfig = false;
	public TroubleRunningMode() {
		latestTroubleArray.clear();
	}
	public void setNewTroubleItem(TroubleItem item) {
		synchronized(_sync) {
			setTroubleInfo(item);
		}
	}
	public boolean checkOfflineAsPowerOff() {
		synchronized(_sync) {
			removeInvalidTroubleItem();
			Iterator<TroubleItem> iter = latestTroubleArray.iterator();
			while(iter.hasNext()) {
				TroubleItem inItem = iter.next();
				if(inItem.checkOfflineReport()) return true;
			}
			return false;
		}
	}
	public String getLatestTroubleItemByFmt() {
		return "";
	}
	public int getValidTroubleCount() {
		synchronized(_sync) {
			removeInvalidTroubleItem();
			return latestTroubleArray.size();
		}
	}
	public TroubleItem getNewTroubleItem() {
		return new TroubleItem();
	}
	public int setTroubles(JSONObject param) throws Exception{
		JSONObject troubleObj = param.getJSONObject("TroubleStatus");
		if(troubleObj == null) return 0;
		//System.out.println("setTroubles "+troubleObj.toJSONString());
		this.troubleComm = troubleObj.getIntValue("CommunicateTrouble")==1; 
		this.troubleSignal = troubleObj.getIntValue("SignalTrouble")==1; 
		this.troublePower = troubleObj.getIntValue("PowerTrouble")==1; 
		this.troubleDetector = troubleObj.getIntValue("DetectorTrouble")==1; 
		this.troubleNoCorrectConfig = troubleObj.getIntValue("ConfigInfoTrouble")==1; 
		if(this.troubleComm)return 1;
		if(this.troubleDetector)return 1;
		if(this.troubleNoCorrectConfig)return 1;
		if(this.troublePower)return 1;
		if(this.troubleSignal)return 1;
		return 0;
	}
	public void setTroubles(boolean comm, boolean signal, boolean power, boolean detector, boolean configinfo) {
		this.troubleComm = comm; this.troubleSignal = signal; this.troublePower = power; this.troubleDetector = detector; this.troubleNoCorrectConfig = configinfo;
	}
	protected JSONArray troubles2JSONObjecttest() {
		JSONArray jsonarray = new JSONArray();
		//Iterator<TroubleItem> iter = latestTroubleArray.iterator();
		int count=0;
		while(true) {
			//TroubleItem inItem = iter.next();
			//if(inItem.beFixed==false) {
				JSONObject obj=new JSONObject();
				obj.put("info", "troubleinfo");
				obj.put("time", "2021-10-12 09:07:10");
				jsonarray.add(obj);
				count++;
				if(count>=5)break;
			//}
		}
		return jsonarray;
	}
	protected JSONArray troubles2JSONObject() {
		synchronized(_sync) {
			removeInvalidTroubleItem();
			JSONArray jsonarray = new JSONArray();
			Iterator<TroubleItem> iter = latestTroubleArray.iterator();
			int count=0;
			while(iter.hasNext()) {
				TroubleItem inItem = iter.next();
				if(inItem.beFixed==false) {
					//if(inItem.checkTimeOver()==true) continue;
					JSONObject obj=new JSONObject();
					obj.put("info", inItem.remarkInfo);
					obj.put("time", inItem.eventTime);
					jsonarray.add(obj);
					count++;
					if(count>=5)break;
				}
			}
			return jsonarray;
		}
	}
	public JSONObject info2JSONObject() {
		JSONObject jsondata = new JSONObject();
		jsondata.put("troubleCounts", latestTroubleArray.size());
		if(this.troubleComm)jsondata.put("troubleComm", "1"); else jsondata.put("troubleComm", "0");
		if(this.troubleDetector)jsondata.put("troubleDetector", "1"); else jsondata.put("troubleDetector", "0");
		if(this.troubleNoCorrectConfig)jsondata.put("troubleConfigError", "1"); else jsondata.put("troubleConfigError", "0");
		if(this.troublePower)jsondata.put("troublePower", "1"); else jsondata.put("troublePower", "0");
		if(this.troubleSignal)jsondata.put("troubleSignal", "1"); else jsondata.put("troubleSignal", "0");
		jsondata.put("rows", troubles2JSONObject());
		//jsondata.put("rows", troubles2JSONObjecttest());
		return jsondata;
	}
	public JSONObject info2JSONObjectDef() {
		JSONObject jsondata = new JSONObject();
		jsondata.put("troubleCounts", "");
		jsondata.put("troubleComm", "0");
		jsondata.put("troubleDetector", "0");
		jsondata.put("troubleConfigError", "0");
		jsondata.put("troublePower", "0");
		jsondata.put("troubleSignal", "0");
		jsondata.put("rows", "");
		//jsondata.put("rows", troubles2JSONObjecttest());
		return jsondata;
	}
	// 避免同一个故障多次记录，对同一个故障只记录最新的
	protected void setTroubleInfo(TroubleItem item) {
		Iterator<TroubleItem> iter = latestTroubleArray.iterator();
		while(iter.hasNext()) {
			TroubleItem inItem = iter.next();
			if(inItem.troubleType==item.troubleType) {
				if(inItem.troubleChildType==item.troubleChildType) {
					iter.remove();
					break;
				}
			}
		}
		latestTroubleArray.add(item);
	}
	protected void removeInvalidTroubleItem() {
		Iterator<TroubleItem> iter = latestTroubleArray.iterator();

		while(iter.hasNext()) {
			TroubleItem item = iter.next();
			if(item.checkTimeOver()) {
				iter.remove();
			}
		}
	}
	public class TroubleItem{
		public int troubleType;
		public int troubleChildType;
		public String eventTime;
		public String solveTime;
		public String remarkInfo;
		public boolean beFixed;
		public boolean beReported = false;
		public Date troubleRepTime;
		public boolean checkTimeOver() {
			Date now = new Date();
			long idletime = (long)(now.getTime() - troubleRepTime.getTime())/1000;
			if(beFixed) {
				if(idletime>30) return true;	// 故障恢复信息保留30s
			}else {
				if(idletime>300) return true;
			}
			return false;
		}
		public boolean checkOfflineReport() {
			if(beReported||beFixed) return false;
			Date now = new Date();
			long idletime = (long)(now.getTime() - troubleRepTime.getTime())/1000;
			if(troubleChildType==1 && troubleType==17) {
				if(idletime>240) {
					beReported = true;
					System.out.println("Found Offline As PowerOFF - "+remarkInfo);
					return true;
				}
			}
			return false;
		}		
	}

}
