package com.smp2.annuniatorService.toolsZX.Hisense;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Hisense_DayPlan_set extends RequestCmdOperationObject {
	public CMD_Hisense_DayPlan_set() {
		super("SetDayPlan");
	}

	public List<DayPlan_param_entry> DayPlanTable = new ArrayList<DayPlan_param_entry>();// 最大长度16

	public class DayPlan_param_entry {
		public DayPlan_param_entry() {
			dayPlanNumber = 0;
			dayPlanTimeinterval = new ArrayList<DayPlanTimeinterval_param_entry>();
		}

		public int dayPlanNumber;// 1~16
		public List<DayPlanTimeinterval_param_entry> dayPlanTimeinterval;// 最大长度64
	}

	public class DayPlanTimeinterval_param_entry {
		public DayPlanTimeinterval_param_entry() {
			dayPlanTime = "00:00";
			schemeNo = "0";
		}

		public String dayPlanTime;// eg. "08:08";
		public String schemeNo;// 1~32、AllRed、YellowFlash、Off
	}
	
	public boolean initObj2params(JSONObject param) {
		if("ok".equals(param.getString("success"))==false) return false;
		DayPlanTable.clear();
		JSONArray array = param.getJSONArray("DayPlanTable");
		for(int i=0;i<array.size();i++) {
			JSONObject obj = array.getJSONObject(i);
			DayPlan_param_entry item = new DayPlan_param_entry();
			item.dayPlanNumber = obj.getIntValue("dayPlanNumber");
			JSONArray timeintervalArray = obj.getJSONArray("dayPlanTimeinterval");
			item.dayPlanTimeinterval.clear();
			for(int j=0;j<timeintervalArray.size();j++) {
				JSONObject subobj = timeintervalArray.getJSONObject(j);
				DayPlanTimeinterval_param_entry subitem = new DayPlanTimeinterval_param_entry();
				subitem.dayPlanTime = subobj.getString("dayPlanTime");
				subitem.schemeNo = subobj.getString("schemeNo");
				item.dayPlanTimeinterval.add(subitem);
			}
			DayPlanTable.add(item);
		}
		return true;
	}
	
	
	protected void jsonobj2params(JSONObject param) {
		DayPlanTable.clear();
		JSONArray array = param.getJSONArray("rows");
		for(int i=0;i<array.size();i++) {
			JSONObject obj = array.getJSONObject(i);
			DayPlan_param_entry item = new DayPlan_param_entry();
			item.dayPlanNumber = obj.getIntValue("dayPlanNumber");
			JSONArray timeintervalArray = obj.getJSONArray("dayPlanTimeinterval");
			item.dayPlanTimeinterval.clear();
			for(int j=0;j<timeintervalArray.size();j++) {
				JSONObject subobj = timeintervalArray.getJSONObject(j);
				DayPlanTimeinterval_param_entry subitem = new DayPlanTimeinterval_param_entry();
				subitem.dayPlanTime = subobj.getString("dayPlanTime");
				subitem.schemeNo = subobj.getString("schemeNo");
				item.dayPlanTimeinterval.add(subitem);
			}
			DayPlanTable.add(item);
		}
	}
	protected boolean updateJsonobj2params(JSONObject param) {
		int tableid = param.getIntValue("dayPlanNumber");
		int beAdd = param.getIntValue("add");
		if(tableid<1 || tableid>16) return false;
		if(DayPlanTable.size()>=16 && beAdd!=0) return false;
		DayPlan_param_entry item = makeNewItem(param);
		if(beAdd==1) {
			item.dayPlanNumber = DayPlanTable.size()+1;
			DayPlanTable.add(item);
		}
		else DayPlanTable.set(tableid-1, item);
		return true;
	}
	protected DayPlan_param_entry makeNewItem(JSONObject obj) {
		DayPlan_param_entry item = new DayPlan_param_entry();
		item.dayPlanNumber = obj.getIntValue("dayPlanNumber");
		JSONArray timeintervalArray = obj.getJSONArray("dayPlanTimeinterval");
		item.dayPlanTimeinterval.clear();
		for(int j=0;j<timeintervalArray.size();j++) {
			JSONObject subobj = timeintervalArray.getJSONObject(j);
			DayPlanTimeinterval_param_entry subitem = new DayPlanTimeinterval_param_entry();
			subitem.dayPlanTime = subobj.getString("dayPlanTime");
			subitem.schemeNo = subobj.getString("schemeNo");
			item.dayPlanTimeinterval.add(subitem);
		}
		return item;
	}
	
	public JSONObject updateData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		if(updateJsonobj2params(param)==false) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 4000);
		return rtnmap;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Hisense(this, signalIP, 0, 4000);
		return rtnmap;
	}
}
