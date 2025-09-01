package com.smp2.annuniatorService.toolsZX.GB2017;

import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_GB2017 extends RequestCmdOperationObject {
	public CMD_GB2017() {
		super("cmd2017");
	}

	public int CrossID;
	public int DataFrameSeq;
	public int DataFrameType;
	public int HostID;
	public int SignalID;
	public int Version;
	public int Transaction;// 0：事务无关 1：开启事务 2：关闭事务 3：开启+关闭事务
	public Vector<_DataItem> DataItem = new Vector<_DataItem>();// 长度>=1

	public class _DataItem {
		public String OID;
		public String Value;
	}
	
	protected int getTransacton(String value) {
		if("None".equals(value)) return 0;
		else if("Open".equals(value)) return 1;
		else if("Close".equals(value)) return 2;
		else if("Once".equals(value)) return 3;
		else if("Discard".equals(value)) return 4;
		return 0;
	}
	
	protected int parseDataObject(JSONObject param) throws Exception{
		int ret = 0;
		DataItem.clear();
		CrossID = 1;
		DataFrameSeq = 1;	
		HostID=8;
		SignalID=1;
		Version=256;
//		
		if(param.containsKey("getOIDs")) {
			Transaction=0;
			DataFrameType = 16;
			JSONArray array = param.getJSONArray("getOIDs");
			if(array==null || array.size()==0) return 0;
			for(int i=0;i<array.size();i++) {
				_DataItem item = new _DataItem();
				item.OID = array.getString(i);
				item.Value="";
				DataItem.add(item);
			}
			ret=1;
		}
		if(param.containsKey("get90OIDs")) {	// 范围查询
			Transaction=0;
			//DataFrameType = 16;
			DataFrameType = 144;
			JSONArray array = param.getJSONArray("get90OIDs");
			if(array==null || array.size()==0) return 0;
			for(int i=0;i<array.size();i++) {
				_DataItem item = new _DataItem();
				item.OID = array.getString(i);
				item.Value="";
				DataItem.add(item);
			}
			ret=1;
		}
		if(param.containsKey("get10OIDs")) {	// 4字节OID
			Transaction=0;
			//DataFrameType = 16;
			DataFrameType = 17;
			JSONArray array = param.getJSONArray("get10OIDs");
			if(array==null || array.size()==0) return 0;
			for(int i=0;i<array.size();i++) {
				_DataItem item = new _DataItem();
				item.OID = array.getString(i);
				item.Value="";
				DataItem.add(item);
			}
			ret=1;
		}
		if(param.containsKey("setOIDs")) {
//			if(param.containsKey("Transaction")) {
//				Transaction = getTransacton(param.getString("Transaction"));
//				System.out.println("Transaction = "+Transaction);
//			}
//			else Transaction=0;
			DataFrameType = 48;
			//DataFrameType = 144;
			JSONArray array = param.getJSONArray("setOIDs");
			if(array==null || array.size()==0) return 0;
			for(int i=0;i<array.size();i++) {
				_DataItem item = new _DataItem();
				item.OID = array.getJSONObject(i).getString("OID");
				item.Value=array.getJSONObject(i).getString("value");
				DataItem.add(item);
			}
			ret=1;
		}
		return ret;
	}
	public void setTransaction(JSONObject object) throws Exception{
		Transaction = 0;
		if(object.containsKey("Transaction")) {
			Transaction = getTransacton(object.getString("Transaction"));
			System.out.println("Transaction = "+Transaction);
		}
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(param==null) return null;
		if(wsClient==null) return null;
		System.out.println("setData = "+param.toJSONString());
		if(parseDataObject(param)==0) return null;
		JSONObject rtnmap = wsClient.getCmdAnswer_GB2017(this, signalIP, 1, 5000);
		if(rtnmap!=null) {
			System.out.println("setData ret = "+rtnmap.toJSONString());
			int result = rtnmap.getIntValue("ErrorCode");
			rtnmap.put("SuccessKeys", rtnmap.remove("Success"));
			switch(result) {
			case -1: rtnmap.put("success", "ok"); break;
			case 0x10: rtnmap.put("success", "值错误"); break;
			case 0x11: rtnmap.put("success", "值长度错误"); break;
			case 0x12: rtnmap.put("success", "值越界"); break;
			case 0x20: rtnmap.put("success", "值只读"); break;
			case 0x30: rtnmap.put("success", "值不存在"); break;
			case 0x40: rtnmap.put("success", "值一般错误"); break;
//			case 0x41: rtnmap.put("success", "相位绿信比配置错误"); break;
//			case 0x42: rtnmap.put("success", "行人相位绿信比配置错误"); break;
//			case 0x43: rtnmap.put("success", "相位过渡类型配置错误"); break;
//			case 0x44: rtnmap.put("success", "行人相位过渡类型配置错误"); break;
//			case 0x45: rtnmap.put("success", "扩展相位配置错误"); break;
//			case 0x46: rtnmap.put("success", "扩展相位感应参数超限"); break;
//			case 0x47: rtnmap.put("success", "相位屏障时间配置错误"); break;
			case 0x50: rtnmap.put("success", "控制失败"); break;
			default: rtnmap.put("success", ""); break;
			}
		}else {
			rtnmap = new JSONObject();
			rtnmap.put("success", "");
		}
//		if(result == -1) {
//			rtnmap.put("success", "ok");
//			//rtnmap.put("systime", getSysDatetime());
//		}else {
//			switch(result)
//			rtnmap.put("success", "");
//			//rtnmap.put("systime", getSysDatetime());
//		}
		return rtnmap;
	}
//	public JSONObject setDataSimple(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
//		if(param==null) return null;
//		if(wsClient==null) return null;
//		System.out.println("setData = "+param.toJSONString());
//		//if(parseDataObject(param)==0) return null;
//		JSONObject rtnmap = wsClient.getCmdAnswer_GB2017(this, signalIP, 1, 5000);
//		if(rtnmap!=null)
//			System.out.println("setData ret = "+rtnmap.toJSONString());
//		int result = rtnmap.getIntValue("ErrorCode");
//		rtnmap.put("SuccessKeys", rtnmap.remove("Success"));
//		switch(result) {
//		case -1: rtnmap.put("success", "ok"); break;
//		case 0x10: rtnmap.put("success", "值错误"); break;
//		case 0x11: rtnmap.put("success", "值长度错误"); break;
//		case 0x12: rtnmap.put("success", "值越界"); break;
//		case 0x20: rtnmap.put("success", "值只读"); break;
//		case 0x30: rtnmap.put("success", "值不存在"); break;
//		case 0x40: rtnmap.put("success", "值一般错误"); break;
//		case 0x50: rtnmap.put("success", "控制失败"); break;
//		default: rtnmap.put("success", ""); break;
//		}
////		if(result == -1) {
////			rtnmap.put("success", "ok");
////			//rtnmap.put("systime", getSysDatetime());
////		}else {
////			switch(result)
////			rtnmap.put("success", "");
////			//rtnmap.put("systime", getSysDatetime());
////		}
//		return rtnmap;
//	}

}
