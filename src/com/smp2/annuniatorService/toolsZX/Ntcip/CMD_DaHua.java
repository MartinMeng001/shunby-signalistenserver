package com.smp2.annuniatorService.toolsZX.Ntcip;

import java.util.ArrayList;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.action.DaHuaNtcIPAction;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_DaHua extends RequestCmdOperationObject {
	public CMD_DaHua() {
		super("cmdDaHua");
	}
	
	public int OperationType;	// 0xA0=Get,0xA1=GetNext,0xA2=GetResponse,0xA3=Set,0xA4=Trap
	public Vector<_DataItem_DaHua> OidEntry = new Vector<>();
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(param==null) { System.out.println("DaHuaNtcIP - param is null"); return null;}
		if(wsClient==null) { System.out.println("DaHuaNtcIP - wsClient is null"); return null;}
		int sigid = param.getIntValue("SIGID");
		System.out.println(param.toJSONString()+" IP="+signalIP);
		if(sigid==-1) {
			System.out.println("DaHuaNtcIP - sigid error");
			return null;
		}
		String type = param.getString("type");
		
		if("get".equals(type)) {
			OperationType=0xA0;
			JSONObject ret = new JSONObject();
			if(param.containsKey("object")) {
				String obj = param.getString("object");
				DaHua_Receiver receiver = new DaHua_Receiver();
				DaHuaNtcIPAction dbAction = new DaHuaNtcIPAction();
				if("channel".equals(obj)||"all".equals(obj))getChannelsParams(sigid, signalIP, wsClient, receiver, dbAction);
				if("iomap".equals(obj)||"all".equals(obj))getIOMapControlParams(sigid, signalIP, wsClient, receiver, dbAction);
				if("pattern".equals(obj)||"all".equals(obj))getPatternParams(sigid, signalIP, wsClient, receiver, dbAction);
				if("sequence".equals(obj)||"all".equals(obj))getSequenceParams(sigid, signalIP, wsClient, receiver, dbAction);
				if("overlap".equals(obj)||"all".equals(obj))getOverlapParams(sigid, signalIP, wsClient, receiver, dbAction);
				if("phaselist".equals(obj)||"all".equals(obj))getPhaselistParams(sigid, signalIP, wsClient, receiver, dbAction);
				if("dayplan".equals(obj)||"all".equals(obj))getDayplanParams(sigid, signalIP, wsClient, receiver, dbAction);
				if("weekplan".equals(obj)||"all".equals(obj))getDayplanTableParams(sigid, signalIP, wsClient, receiver, dbAction);
				if("schedule".equals(obj)||"all".equals(obj))getScheduleParams(sigid, signalIP, wsClient, receiver, dbAction);
				if("timebase".equals(obj)||"all".equals(obj))getTimebaseParams(sigid, signalIP, wsClient, receiver, dbAction);
			}else if(param.containsKey("database")) {
				String obj = param.getString("database");
				DaHuaNtcIPAction dbAction = new DaHuaNtcIPAction();
				if("schedule".equals(obj))dbAction.getScheduleObject(sigid);
			}
			ret.put("success", "ok");
			return ret;
		}else if("set".equals(type)) {
			OperationType=0xA3;
			//String cmdlist = param.getString("cmdlist");
			int result = 1;
			if(param.containsKey("action"))
				GuardControl(signalIP, wsClient);
			else {
				if(param.containsKey("UID")) {
					DaHua_Receiver receiver = new DaHua_Receiver();
					DaHuaNtcIPAction dbAction = new DaHuaNtcIPAction();
					String uid = param.getString("UID");
//					saveData(signalIP, wsClient);
					if(saveData(sigid, signalIP, uid, wsClient, receiver, dbAction)==0) result=0;
				}
			}		
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			if(rtnmap==null) return null;
			JSONObject ret = new JSONObject();
			if(result==1)ret.put("success", "ok");
			else ret.put("success", "");
			return ret;
		}
		
		return null;
	}
	// Max128
	protected void getPatternParams(int sigid, String signalIP, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return;
			}
			for(int i=0;i<128;i++) {
				receiver.readPattern(10, i, OidEntry);
				JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
				if("noError".equals(rtnmap.getString("ErrorDescription"))) {
					dbAction.setAllDataBySigid(sigid, rtnmap.getJSONArray("OidEntry"));
				}else {
					System.out.println("Error:"+rtnmap.getString("ErrorDescription")+" errorIndex:"+rtnmap.getIntValue("ErrorStatus"));
					for(_DataItem_DaHua item: OidEntry) {
						System.out.println("[OID]"+item.OidName+" value:"+item.OidValue);
					}
					break;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected int setPatternParams(int sigid, String signalIP, String uid, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return -2;
			}
			for(int i=0;i<128;i++) {
				receiver.readPattern(10, i, OidEntry);
				OidEntry = dbAction.getAllDataBySpecList(sigid, OidEntry, uid);
				if(OidEntry==null) {
					System.out.println("pattern list return null");
					OidEntry = new Vector<>();
					return -3;
				}
				JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
				if(rtnmap==null) {
					for(_DataItem_DaHua item: OidEntry) {
						System.out.println("[OID]"+item.OidName+" value:"+item.OidValue);
					}
					return 0;
				}
				for(_DataItem_DaHua item: OidEntry) {
					System.out.println("[PATTERN]"+i+" "+item.OidName+" value:"+item.OidValue);
				}
//				if("noError".equals(rtnmap.getString("ErrorDescription"))) {
//					dbAction.setAllDataBySigid(sigid, rtnmap.getJSONArray("OidEntry"));
//				}else {
//					System.out.println("Error:"+rtnmap.getString("ErrorDescription")+" errorIndex:"+rtnmap.getIntValue("ErrorStatus"));
//					for(_DataItem_DaHua item: OidEntry) {
//						System.out.println("[OID]"+item.OidName+" value:"+item.OidValue);
//					}
//					break;
//				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return 1;
	}
	// Max48 Channels
	protected void getChannelsParams(int sigid, String signalIP, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return;
			}
			for(int i=0;i<48;i++) {
				receiver.readChannel(10, i, OidEntry);
				JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
				if("noError".equals(rtnmap.getString("ErrorDescription"))) {
					dbAction.setAllDataBySigid(sigid, rtnmap.getJSONArray("OidEntry"));
				}else {
					System.out.println("Error:"+rtnmap.getString("ErrorDescription")+" errorIndex:"+rtnmap.getIntValue("ErrorStatus"));
					for(_DataItem_DaHua item: OidEntry) {
						System.out.println("[OID]"+item.OidName+" value:"+item.OidValue);
					}
					break;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void setChannelsParams(int sigid, String signalIP, String uid, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return;
			}
			for(int i=0;i<48;i++) {
				receiver.readChannel(10, i, OidEntry);
				OidEntry = dbAction.getAllDataBySpecList(sigid, OidEntry, uid);
				if(OidEntry==null) {
					System.out.println("channel list return null");
					OidEntry = new Vector<>();
					return;
				}
				JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
				if("noError".equals(rtnmap.getString("ErrorDescription"))) {
					dbAction.setAllDataBySigid(sigid, rtnmap.getJSONArray("OidEntry"));
				}else {
					System.out.println("Error:"+rtnmap.getString("ErrorDescription")+" errorIndex:"+rtnmap.getIntValue("ErrorStatus"));
					for(_DataItem_DaHua item: OidEntry) {
						System.out.println("[OID]"+item.OidName+" value:"+item.OidValue);
					}
					break;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	// Max 16 IOMapControl
	// 1.3.6.1.4.1.1206.4.2.1.13.3.1.1.idx.dir idx0~15, dir 0~3, type 1~12 
	protected void getIOMapControlParams(int sigid, String signalIP, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return;
			}
			for(int i=1;i<=13;i++) {
				if(i==13)i=102;
				receiver.readIOMapControl(10, i, 0, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);
				receiver.readIOMapControl(10, i, 1, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);
				receiver.readIOMapControl(10, i, 2, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);
				receiver.readIOMapControl(10, i, 3, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void setIOMapControlParams(int sigid, String signalIP, String uid, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return;
			}
			for(int i=1;i<=13;i++) {
				if(i==13)i=102;
				receiver.readIOMapControl(10, i, 0, OidEntry);
				if(writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid)==0) break;	
				receiver.readIOMapControl(10, i, 1, OidEntry);
				if(writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid)==0) break;	
				receiver.readIOMapControl(10, i, 2, OidEntry);
				if(writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid)==0) break;	
				receiver.readIOMapControl(10, i, 3, OidEntry);
				if(writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid)==0) break;	
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	// Max 108 Sequence, 目前限制到64个
	protected void getSequenceParams(int sigid, String signalIP, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return;
			}
			for(int i=0;i<108;i++) {//108
				if(i>64) break;
				receiver.readSequence(10, i, 0, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);
				receiver.readSequence(10, i, 1, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);
				receiver.readSequence(10, i, 2, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);
				receiver.readSequence(10, i, 3, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected int setSequenceParams(int sigid, String signalIP, String uid, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return -2;
			}
			int ret = 1;
			for(int i=0;i<108;i++) {//108
				if(i>64) break;
				receiver.readSequence(10, i, 0, OidEntry);
				int result = writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid);
				if(result==0) { ret = 0; break;	}
				else if(result<0) break;
				receiver.readSequence(10, i, 1, OidEntry);
				result = writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid);
				if(result==0) { ret = 0; break;	}
				else if(result<0) break;
				receiver.readSequence(10, i, 2, OidEntry);
				result = writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid);
				if(result==0) { ret = 0; break;	}
				else if(result<0) break;
				receiver.readSequence(10, i, 3, OidEntry);
				result = writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid);
				if(result==0) { ret = 0; break;	}
				else if(result<0) break;
				
				for(_DataItem_DaHua item: OidEntry) {
					System.out.println("[SEQUENCE]"+i+" "+item.OidName+" value:"+item.OidValue);
				}
			}
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return 0;
	}
	// Overlap 共108，目前限制20
	protected void getOverlapParams(int sigid, String signalIP, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return;
			}
			for(int i=0;i<108;i++) {
				if(i>20) break;
				receiver.readOverlap(10, i, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);				
			}

		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected int setOverlapParams(int sigid, String signalIP, String uid, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return -2;
			}
			int ret = 1;
			for(int i=0;i<108;i++) {
				if(i>20) break;
				receiver.readOverlap(10, i, OidEntry);
				int result = writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid);
				if(result==0) { ret = 0; break;	}
				else if(result<0) break;
				for(_DataItem_DaHua item: OidEntry) {
					System.out.println("[OVERLAP]"+i+" "+item.OidName+" value:"+item.OidValue);
				}
			}
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return 0;
	}
	// Phaselist, Max 255, limit to 127 now
	protected void getPhaselistParams(int sigid, String signalIP, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return;
			}
			for(int i=0;i<128;i++) {
				receiver.readPhaselist(10, i, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected int setPhaselistParams(int sigid, String signalIP, String uid, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return -2;
			}
			int ret = 1;
			for(int i=0;i<128;i++) {
				receiver.readPhaselist(10, i, OidEntry);
				int result = writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid);
				if(result==0) { ret = 0; break;	}
				else if(result<0) break;
				for(_DataItem_DaHua item: OidEntry) {
					System.out.println("[PHASELIST]"+i+" "+item.OidName+" value:"+item.OidValue);
				}
			}
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return 0;
	}
	// Dayplan 共224，目前限制100个
	protected void getDayplanParams(int sigid, String signalIP, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return;
			}
			for(int i=0;i<224;i++) {
				if(i>100) break;
				receiver.readDayplan(10, i, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);				
			}

		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected int setDayplanParams(int sigid, String signalIP, String uid, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return -2;
			}
			int ret = 1;
			for(int i=0;i<224;i++) {
				if(i>100) break;
				String nums = dbAction.getDataItemByOID(sigid, getDayplanOID(i, 2, 1));
				if(nums==null) break;
				receiver.readDayplan(10, i, Integer.parseInt(nums), OidEntry);
				int result = writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid);
				if(result==0) { ret = 0; break;	}
				else if(result<0) break;
				for(_DataItem_DaHua item: OidEntry) {
					System.out.println("[DAYPLAN]"+i+" "+item.OidName+" value:"+item.OidValue);
				}
			}
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return 0;
	}
	// DayplanTable 共40
	protected void getDayplanTableParams(int sigid, String signalIP, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return;
			}
			for(int i=0;i<40;i++) {//40
				receiver.readDayplanTable(10, i, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);				
			}
			System.out.println("getDayplanTableParams done");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected int setDayplanTableParams(int sigid, String signalIP, String uid, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return -2;
			}
			int ret = 1;
			for(int i=0;i<40;i++) {
				receiver.readDayplanTable(10, i, OidEntry);
				int result = writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid);
				if(result==0) { ret = 0; break;	}
				else if(result<0) break;
				for(_DataItem_DaHua item: OidEntry) {
					System.out.println("[WEEKPLAN]"+i+" "+item.OidName+" value:"+item.OidValue);
				}
			}
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return 0;
	}
	// Schedule 共120
	protected void getScheduleParams(int sigid, String signalIP, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return;
			}
			for(int i=0;i<120;i++) {
				receiver.readSchedule(10, i, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);				
			}

		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected int setScheduleParams(int sigid, String signalIP, String uid, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return -2;
			}
			int ret = 1;
			for(int i=0;i<120;i++) {
				receiver.readSchedule(10, i, OidEntry);
				int result = writeCommonItem(sigid, signalIP, wsClient, receiver, dbAction, uid);
				if(result==0) { ret = 0; break;	}
				else if(result<0) break;
				for(_DataItem_DaHua item: OidEntry) {
					System.out.println("[SCHEDULE]"+i+" "+item.OidName+" value:"+item.OidValue);
				}
			}
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return 0;
	}
	// Timebase 224
	protected void getTimebaseParams(int sigid, String signalIP, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			if(receiver == null) {
				System.out.println("Error: DaHuaReceiver is null");
				return;
			}
			for(int i=0;i<224;i++) {
				receiver.readTimebase(10, i, OidEntry);
				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);				
			}

		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void setTimebaseParams(int sigid, String signalIP, String uid, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
//		try {
//			if(receiver == null) {
//				System.out.println("Error: DaHuaReceiver is null");
//				return;
//			}
//			for(int i=0;i<224;i++) {
//				receiver.readTimebase(10, i, OidEntry);
//				readCommonItem(sigid, signalIP, wsClient, receiver, dbAction);				
//			}
//
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
	}
	protected void readCommonItem(int sigid, String signalIP, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			if("noError".equals(rtnmap.getString("ErrorDescription"))) {
				dbAction.setAllDataBySigid(sigid, rtnmap.getJSONArray("OidEntry"));
			}else {
				System.out.println("Error:"+rtnmap.getString("ErrorDescription")+" errorIndex:"+rtnmap.getIntValue("ErrorStatus"));
				System.out.println(rtnmap.toJSONString());
				for(_DataItem_DaHua item: OidEntry) {
					System.out.println("[OID]"+item.OidName+" value:"+item.OidValue);
				}
				//break;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected int writeCommonItem(int sigid, String signalIP, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction, String uid) {
		try {
			OidEntry = dbAction.getAllDataBySpecList(sigid, OidEntry, uid);
			if(OidEntry==null) {
				System.out.println("Commonitem list return null");
				OidEntry = new Vector<>();
				return -3;
			}
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			if("noError".equals(rtnmap.getString("ErrorDescription"))) {
				//dbAction.setAllDataBySigid(sigid, rtnmap.getJSONArray("OidEntry"));
			}else {
				System.out.println("Error:"+rtnmap.getString("ErrorDescription")+" errorIndex:"+rtnmap.getIntValue("ErrorStatus"));
				System.out.println(rtnmap.toJSONString());
				for(_DataItem_DaHua item: OidEntry) {
					System.out.println("[OID]"+item.OidName+" value:"+item.OidValue);
				}
				return 0;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return 1;
	}
	
	protected void setPacket1(String signalIP, WebSocketClientStart wsClient) {
		try {
			OidEntry.clear();
			setDataItem("1.3.6.1.4.1.1206.4.2.1.12.1.0", "07", 0x02);	// cabinet
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			System.out.println("setPacket1.ret="+rtnmap.toJSONString());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void setPacket2(String signalIP, WebSocketClientStart wsClient) {
		try {
			OidEntry.clear();
			setDataItem("1.3.6.1.4.1.1206.4.2.1.3.3.0", "01 2C", 0x02);	// 开始设置 unit BACKUP TIME PARAMS
			setDataItem("1.3.6.1.4.1.1206.4.2.1.3.10.0", "00 96", 0x02);	// 开始设置 unit Control
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			System.out.println("setPacket2.ret="+rtnmap.toJSONString());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	// 
	
	protected void setPacket2_1(String signalIP, WebSocketClientStart wsClient) {
		try {
			OidEntry.clear();
			setDataItem("1.3.6.1.4.1.1206.4.2.1.3.54.0", "01", 0x02);	// 设置14包后，或者开始设置pattern之前，不确定是否影响保存
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			System.out.println("setPacket2_1.ret="+rtnmap.toJSONString());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void setPacket3(String signalIP, WebSocketClientStart wsClient) {
		try {
			OidEntry.clear();
			// 设置参数段1
			setDataItem("1.3.6.1.4.1.1206.4.2.1.4.7.1.1.0", "01", 0x02);	
			setDataItem("1.3.6.1.4.1.1206.4.2.1.4.7.1.2.0", "38", 0x02);
			setDataItem("1.3.6.1.4.1.1206.4.2.1.4.7.1.3.0", "10", 0x02);
			setDataItem("1.3.6.1.4.1.1206.4.2.1.4.7.1.4.0", "01", 0x02);
			setDataItem("1.3.6.1.4.1.1206.4.2.1.4.7.1.5.0", "01", 0x02);
			setDataItem("1.3.6.1.4.1.1206.4.2.1.4.7.1.6.0", "01", 0x02);
			String crossname = new String("测试方案1");
			_DataItem_DaHua item = new _DataItem_DaHua();
			item.OidName = "1.3.6.1.4.1.1206.4.2.1.4.7.1.101.0";
			item.OidValue=byte2String(crossname.getBytes("UTF-8"));
			item.OidValueType=0x04;
			System.out.println(item.OidValue);
			OidEntry.add(item);	
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			System.out.println("setPacket3.ret="+rtnmap.toJSONString());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void setPacket4(String signalIP, WebSocketClientStart wsClient) {
		try {
			OidEntry.clear();
			setDataItem("1.3.6.1.4.1.1206.4.2.1.12.1.0", "07", 0x02);	// cabinet
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			System.out.println("setPacket4.ret="+rtnmap.toJSONString());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void setPacket5(String signalIP, WebSocketClientStart wsClient) {
		try {
			OidEntry.clear();
			setDataItem("1.3.6.1.4.1.1206.4.2.1.3.10.0", "00 97", 0x02);	// cabinet
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			System.out.println("setPacket5.ret="+rtnmap.toJSONString());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	protected JSONObject parseData(JSONArray array) {
		if(array==null) {
			System.out.println("No NtcIP data response");
			return null;
		}
		for(int i=0;i<array.size();i++) {
			JSONObject item = array.getJSONObject(i);
			System.out.println(item.toJSONString());
		}
		return null;
	}
	protected int setupData() {
		return 0;
	}
	protected int makeCommandList(String cmdlist) {
		return 0;
	}
	
	protected void testCrossName() {
		OidEntry.clear();
		_DataItem_DaHua item = new _DataItem_DaHua();
		item.OidName = "1.3.6.1.4.1.1206.4.2.1.4.7.1.101.0";
		item.OidValue="";
		item.OidValueType=0;
		OidEntry.add(item);
		
//		_DataItem_DaHua item2 = new _DataItem_DaHua();
//		item2.OidName = "1.3.6.1.4.1.1206.4.2.6.3.1.0";
//		item2.OidValue="";
//		item2.OidValueType=0;
//		
//		OidEntry.add(item2);
	}
	protected void setSignalTime() {
		try {
			OidEntry.clear();
//			String crossname = new String("测试方案1");
//			_DataItem_DaHua item = new _DataItem_DaHua();
//			item.OidName = "1.3.6.1.4.1.1206.4.2.1.4.7.1.101.0";
//			item.OidValue=byte2String(crossname.getBytes("UTF-8"));
//			item.OidValueType=0x04;
//			OidEntry.add(item);
//			
			_DataItem_DaHua item2 = new _DataItem_DaHua();
			item2.OidName = "1.3.6.1.4.1.1206.4.2.6.3.1.0";
			item2.OidValue="65 4c fd 6d";
			item2.OidValueType=0x04;
			OidEntry.add(item2);
			
			//System.out.println(item.OidValue);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void saveData(String signalIP, WebSocketClientStart wsClient) {
		try {
			OidEntry.clear();
			setPacket1(signalIP, wsClient);	//SaveCabinet();	1
			setPacket2(signalIP, wsClient); //SaveUnit();		1
			SaveIOMap(signalIP, wsClient, 1); SaveIOMap(signalIP, wsClient, 2); SaveIOMap(signalIP, wsClient, 3); SaveIOMap(signalIP, wsClient, 4);	// 91
			SaveChannel(signalIP, wsClient);	// 8	error code: 87
			setPacket2_1(signalIP, wsClient);	// 1 非必须，不报错
			SavePatern(signalIP, wsClient);		// 2	error code: 81
			SaveSequence(signalIP, wsClient);	// 2	error code: 81
			SaveOverlap(signalIP, wsClient);	// 2	error code: 81
			SavePhaseList(signalIP, wsClient);	// 2	error code: 86
			SaveDayplan(signalIP, wsClient);	// 1	error code: 95
			SaveDayplanTable(signalIP, wsClient);	// 1	error code: 84
			SaveScheduleTable(signalIP, wsClient);	// 1	error code: 83
			SaveTimeBaseActionTable(signalIP, wsClient);	// 1	error code: 85
			setPacket4(signalIP, wsClient);	// 1
			setPacket5(signalIP, wsClient);	// 1
//			// 设置参数段1
//			String crossname = new String("测试方案1");
//			_DataItem_DaHua item = new _DataItem_DaHua();
//			item.OidName = "1.3.6.1.4.1.1206.4.2.1.4.7.1.101.0";
//			item.OidValue=byte2String(crossname.getBytes("UTF-8"));
//			item.OidValueType=0x04;
//			OidEntry.add(item);	
//			
//			setDataItem("1.3.6.1.4.1.1206.4.2.1.3.54.0", "01");	// 设置14包后，或者开始设置pattern之前，不确定是否影响保存
//			// 设置参数段2
//			setDataItem("1.3.6.1.4.1.1206.4.2.1.12.1.0", "04 A7");	// cabinet
//			setDataItem("1.3.6.1.4.1.1206.4.2.1.3.10.0", "00 97");	// 结束设置 unit 保存
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected int saveData(int sigid, String signalIP, String uid, WebSocketClientStart wsClient, DaHua_Receiver receiver, DaHuaNtcIPAction dbAction) {
		try {
			OidEntry.clear();
			setPacket1(signalIP, wsClient);	//SaveCabinet();	1
			setPacket2(signalIP, wsClient); //SaveUnit();		1
			SaveIOMap(signalIP, wsClient, 1); SaveIOMap(signalIP, wsClient, 2); SaveIOMap(signalIP, wsClient, 3); SaveIOMap(signalIP, wsClient, 4);	// 91
			SaveChannel(signalIP, wsClient);	// 8	error code: 87
			setPacket2_1(signalIP, wsClient);	// 1 非必须，不报错
			if(setPatternParams(sigid, signalIP, uid, wsClient, receiver, dbAction)==0) return 0;		// 2	error code: 81
			if(setSequenceParams(sigid, signalIP, uid, wsClient, receiver, dbAction)==0) return 0;	// 2	error code: 81
			if(setOverlapParams(sigid, signalIP, uid, wsClient, receiver, dbAction)==0) return 0;	// 2	error code: 81
			if(setPhaselistParams(sigid, signalIP, uid, wsClient, receiver, dbAction)==0) return 0;	// 2	error code: 86
			if(setDayplanParams(sigid, signalIP, uid, wsClient, receiver, dbAction)==0) return 0;	// 1	error code: 95
			if(setDayplanTableParams(sigid, signalIP, uid, wsClient, receiver, dbAction)==0) return 0;	// 1	error code: 84
			if(setScheduleParams(sigid, signalIP, uid, wsClient, receiver, dbAction)==0) return 0;	// 1	error code: 83
			SaveTimeBaseActionTable(signalIP, wsClient);	// 1	error code: 85
			setPacket4(signalIP, wsClient);	// 1
			setPacket5(signalIP, wsClient);	// 1
//			// 设置参数段1
		}catch(Exception e) {
			e.printStackTrace();
		}
		return 1;
	}
	
	protected void SaveIOMap(String signalIP, WebSocketClientStart wsClient, int index) {
		try {
			OidEntry.clear();
			if(index==1) setIOMap01();
			else if(index==2) setIOMap02();
			else if(index==3) setIOMap03();
			else if(index==4) setIOMap04();
			else return;
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			System.out.println("SaveIOMap.ret="+rtnmap.toJSONString());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void SaveChannel(String signalIP, WebSocketClientStart wsClient) {
		try {
			ArrayList<String> data1 = new ArrayList<>();

			for(int i=0;i<8;i++) {
				OidEntry.clear();
				data1.clear();
				if(i==0) {data1.add("01");data1.add("02");data1.add("02");data1.add("11");data1.add("03");data1.add("00");data1.add("02");}
				if(i==1) {data1.add("02");data1.add("04");data1.add("02");data1.add("11");data1.add("01");data1.add("00");data1.add("02");}
				if(i==2) {data1.add("03");data1.add("06");data1.add("02");data1.add("11");data1.add("07");data1.add("00");data1.add("02");}
				if(i==3) {data1.add("04");data1.add("08");data1.add("02");data1.add("11");data1.add("05");data1.add("00");data1.add("02");}
				if(i==4) {data1.add("05");data1.add("01");data1.add("02");data1.add("10");data1.add("03");data1.add("00");data1.add("01");}
				if(i==5) {data1.add("06");data1.add("03");data1.add("02");data1.add("10");data1.add("01");data1.add("00");data1.add("01");}
				if(i==6) {data1.add("07");data1.add("05");data1.add("02");data1.add("10");data1.add("07");data1.add("00");data1.add("01");}
				if(i==7) {data1.add("08");data1.add("07");data1.add("02");data1.add("10");data1.add("05");data1.add("00");data1.add("01");}
				setChannel(i, data1);
				JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
				System.out.println("SaveChannel.ret="+rtnmap.toJSONString());
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void SavePatern(String signalIP, WebSocketClientStart wsClient) {
		try {
			ArrayList<String> data1 = new ArrayList<>();

			for(int i=0;i<2;i++) {
				OidEntry.clear();
				data1.clear();
				if(i==0) {data1.add("01");data1.add("38");data1.add("13");data1.add("01");data1.add("01");data1.add("01");data1.add("测试方案2");}
				if(i==1) {data1.add("02");data1.add("00 BC");data1.add("00");data1.add("02");data1.add("02");data1.add("01");data1.add("周期方案2");}

				setPattern(i, data1);
				JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
				System.out.println("SavePattern.ret="+rtnmap.toJSONString());
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void SaveSequence(String signalIP, WebSocketClientStart wsClient) {
		try {
			ArrayList<String> data1 = new ArrayList<>();
			ArrayList<String> data2 = new ArrayList<>();

			for(int i=0;i<2;i++) {
				OidEntry.clear();
				data1.clear();
				data2.clear();
				if(i==0) {
					data2.add("01");data2.add("00");data2.add("00");
					data1.add("01");data1.add("01 01 00 00 00 00 00 00 01 03 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");
					data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");data1.add("00 00 00 00 00");data1.add("05 00 00 00 05");data1.add("00 00 00 00 00");
					data1.add("3C 00 00 00 3C");data1.add("0A 00 00 00 0A");data1.add("03 00 00 00 03");data1.add("00 00 00 00 00");data1.add("03 00 00 00 03");
					data1.add("00 00 00 00 00");data1.add("0E 00 00 00 1E");data1.add("00 00 00 00 00");data1.add("05 00 00 00 05");data1.add("05 00 00 00 05");
					data1.add("00 00 00 00 00");
					data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");
					setSequence(i, 0, data1, data2);
					data1.clear();
					data1.add("02");data1.add("01 02 00 00 00 00 00 00 01 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");
					data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");data1.add("00 00 00 00 00");data1.add("05 00 00 00 05");data1.add("00 00 00 00 00");
					data1.add("3C 00 00 00 3C");data1.add("0A 00 00 00 0A");data1.add("03 00 00 00 03");data1.add("00 00 00 00 00");data1.add("03 00 00 00 03");
					data1.add("00 00 00 00 00");data1.add("0E 00 00 00 1E");data1.add("00 00 00 00 00");data1.add("05 00 00 00 05");data1.add("05 00 00 00 05");
					data1.add("00 00 00 00 00");
					data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");
					setSequence(i, 1, data1, data2);
					data1.clear();
					data1.add("03");data1.add("01 05 00 00 00 00 00 00 01 07 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");
					data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");data1.add("00 00 00 00 00");data1.add("05 00 00 00 05");data1.add("00 00 00 00 00");
					data1.add("3C 00 00 00 3C");data1.add("0A 00 00 00 0A");data1.add("03 00 00 00 03");data1.add("00 00 00 00 00");data1.add("03 00 00 00 03");
					data1.add("00 00 00 00 00");data1.add("0E 00 00 00 1E");data1.add("00 00 00 00 00");data1.add("05 00 00 00 05");data1.add("05 00 00 00 05");
					data1.add("00 00 00 00 00");
					data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");
					setSequence(i, 2, data1, data2);					
				}
				if(i==1) {
					data2.add("02");data2.add("00");data2.add("00");
					data1.add("01");data1.add("01 01 01 02 00 00 00 00 01 03 01 04 00 00 00 00 01 05 01 06 00 00 00 00 01 07 01 08 00 00 00 00");
					data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00");data1.add("05 05 00 00 05 05 00 00 05 05 00 00 05 05");data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");
					data1.add("3C 3C 00 00 3C 3C 00 00 3C 3C 00 00 3C 3C");data1.add("0A 0A 00 00 0A 0A 00 00 0A 0A 00 00 0A 0A");data1.add("03 03 00 00 03 03 00 00 03 03 00 00 03 03");data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");data1.add("03 03 00 00 03 03 00 00 03 03 00 00 03 03");
					data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");data1.add("0E 0F 00 00 10 11 00 00 12 13 00 00 14 15");data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");data1.add("05 05 00 00 05 05 00 00 05 05 00 00 05 05");data1.add("05 05 00 00 05 05 00 00 05 05 00 00 05 05");
					data1.add("00 00 00 00 00");
					data1.add("00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00");
					setSequence(i, 0, data1, data2);
				}
				JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
				System.out.println("SaveSequence.ret="+rtnmap.toJSONString());
			}

		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void SaveOverlap(String signalIP, WebSocketClientStart wsClient) {
		try {
			ArrayList<String> data1 = new ArrayList<>();

			for(int i=0;i<2;i++) {
				OidEntry.clear();
				data1.clear();
				if(i==0) {data1.add("01");}
				if(i==1) {data1.add("02");}

				setOverlap(i, data1);
				JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
				System.out.println("SaveOverlap.ret="+rtnmap.toJSONString());
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void SavePhaseList(String signalIP, WebSocketClientStart wsClient) {
		try {
			ArrayList<String> data1 = new ArrayList<>();

			for(int i=0;i<2;i++) {
				OidEntry.clear();
				data1.clear();
				if(i==0) {data1.add("01");data1.add("01");data1.add("14 00 00 00 24");data1.add("02");data1.add("14 00 00 00 24");data1.add("03");data1.add("14 00 00 00 24");data1.add("04");data1.add("14 00 00 00 24");}
				if(i==1) {data1.add("02");data1.add("01");data1.add("14 15 00 00 16 17 00 00 18 19 00 00 1A 1B");data1.add("00");data1.add("00");data1.add("00");data1.add("00");data1.add("00");data1.add("00");}

				setPhaseList(i, data1);
				JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
				System.out.println("SavePhaseList.ret="+rtnmap.toJSONString());
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void SaveDayplan(String signalIP, WebSocketClientStart wsClient) {
		try {
			ArrayList<String> data1 = new ArrayList<>();

			for(int i=0;i<1;i++) {
				OidEntry.clear();
				data1.clear();
				if(i==0) {data1.add("01");data1.add("01");data1.add("00");data1.add("00");data1.add("01");data1.add("01");data1.add("01");data1.add("31");}

				setDayplan(i, data1);
				JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
				System.out.println("SaveDayplan.ret="+rtnmap.toJSONString());
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void SaveDayplanTable(String signalIP, WebSocketClientStart wsClient) {
		try {
			OidEntry.clear();
			setDayplanTable();
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			System.out.println("SaveDayplan.ret="+rtnmap.toJSONString());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void SaveScheduleTable(String signalIP, WebSocketClientStart wsClient) {
		try {
			OidEntry.clear();
			setScheduleTable();
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 10000);
			System.out.println("SaveScheduleTable.ret="+rtnmap.toJSONString());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void SaveTimeBaseActionTable(String signalIP, WebSocketClientStart wsClient) {
		try {
			OidEntry.clear();
			setTimeBaseActionTable();
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			System.out.println("SaveScheduleTable.ret="+rtnmap.toJSONString());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void GuardControl(String signalIP, WebSocketClientStart wsClient) {		
		try {
			OidEntry.clear();
			setGuard(1, 1);
			JSONObject rtnmap = wsClient.getCmdAnswer_NtcIP(this, signalIP, 1, 5000);
			System.out.println("SaveScheduleTable.ret="+rtnmap.toJSONString());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	protected void setCrossName() {
		try {
			OidEntry.clear();
		
			String crossname = new String("测试方案1");
			_DataItem_DaHua item = new _DataItem_DaHua();
			item.OidName = "1.3.6.1.4.1.1206.4.2.1.4.7.1.101.0";
			item.OidValue=byte2String(crossname.getBytes("UTF-8"));
			item.OidValueType=0x04;
			OidEntry.add(item);			
			
			
			System.out.println(item.OidValue);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	protected void writeDataTestBasic() {
		OidEntry.clear();


	}
	// 格式：
	// 1.3.6.1.4.1.1206.4.2.1.13.3.1.1.idx.dir idx0~15, dir 0~3, type 1~12 
	// 东
	protected void setIOMap01() {		
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.2.0", "01", 0x02);	//01	z
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.2.0", "00", 0x02);	//00
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.2.0", "04", 0x02);	//04
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.2.0", "00", 0x02);	//00
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.2.0", "00", 0x04);	//00
		
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.2.1", "02", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.2.1", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.2.1", "02", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.2.1", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.2.1", "00", 0x04);
		
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.2.2", "03", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.2.2", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.2.2", "02", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.2.2", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.2.2", "00", 0x04);
		
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.2.3", "04", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.2.3", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.2.3", "01", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.2.3", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.2.3", "00", 0x04);
		
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.1.2.1", "03", 0x02);	
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.2.2.1", "04", 0x02);	
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.6.2.1", "31", 0x04);	
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.11.2.1", "04", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.12.2.1", "00", 0x02);
	}
	// 北
	protected void setIOMap02() {
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.1.0.1", "01", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.2.0.1", "03", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.0.0", "05", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.0.0", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.0.0", "04", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.0.0", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.0.0", "00", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.0.1", "06", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.0.1", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.0.1", "02", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.0.1", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.0.1", "00", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.0.2", "07", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.0.2", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.0.2", "01", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.0.2", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.0.2", "00", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.6.0.1", "32", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.11.0.1", "03", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.12.0.1", "00", 0x02);
	}
	// 西
	protected void setIOMap03() {
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.1.6.1", "07", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.2.6.1", "04", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.6.0", "08", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.6.0", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.6.0", "04", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.6.0", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.6.0", "00", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.6.1", "09", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.6.1", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.6.1", "02", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.6.1", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.6.1", "00", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.6.2", "0A", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.6.2", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.6.2", "02", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.6.2", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.6.2", "00", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.6.3", "0B", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.6.3", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.6.3", "01", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.6.3", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.6.3", "00", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.6.6.1", "33", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.11.6.1", "04", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.12.6.1", "00", 0x02);
	}
	// 南
	protected void setIOMap04() {
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.1.4.1", "05", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.2.4.1", "03", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.4.0", "0C", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.4.0", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.4.0", "04", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.4.0", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.4.0", "00", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.4.1", "0D", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.4.1", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.4.1", "02", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.4.1", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.4.1", "00", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.3.4.2", "0E", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.4.4.2", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.5.4.2", "01", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.9.4.2", "00", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.10.4.2", "00", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.6.4.1", "34", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.11.4.1", "03", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.1.13.3.1.12.4.1", "00", 0x02);
	}
	protected void setDayplanTable() {	// 周调度
		setDataItem("1.3.6.1.4.1.1206.4.2.6.3.3.51.1.1.0", "01", 0x02);
		setDataItem("1.3.6.1.4.1.1206.4.2.6.3.3.51.1.2.0", "D6 DC B7 BD B0 B8 31", 0x04);
		setDataItem("1.3.6.1.4.1.1206.4.2.6.3.3.51.1.3.0", "01 01 01 01 01 01 01", 0x04);
	}
	protected void setScheduleTable() {
		setDataItem("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.1.0", "01", 0x02);		// timeBaseScheduleNumber
		setDataItem("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.2.0", "1F FE", 0x02);	// timeBaseScheduleMonth
		setDataItem("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.3.0", "00", 0x02);		// timeBaseScheduleWeekDay
		setDataItem("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.4.0", "FF FF FF FE", 0x02);		// timeBaseScheduleDate
		setDataItem("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.5.0", "01", 0x02);		// timeBaseScheduleDayPlan
		setDataItem("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.8.0", "01", 0x02);		// Unknown8-timeBaseScheduleDayPlan
		setDataItem("1.3.6.1.4.1.1206.4.2.6.3.3.2.1.101.0", "01", 0x02);	// Unknown101-timeBaseScheduleDayPlan
	}
	protected void setTimeBaseActionTable() {
		setDataItem("1.3.6.1.4.1.1206.4.2.1.5.3.1.1.0", "01", 0x02);	// timebaseActionNumber 01
		setDataItem("1.3.6.1.4.1.1206.4.2.1.5.3.1.2.0", "01", 0x02);	// timebaseActionPattern 01(scheduleManagement-VarlanePatternNumber-cyclePlanId-cyclePlanNum-varPlanId)
		setDataItem("1.3.6.1.4.1.1206.4.2.1.5.3.1.3.0", "00", 0x02);	// timebaseAuxiliaryFunction 00
		setDataItem("1.3.6.1.4.1.1206.4.2.1.5.3.1.4.0", "00", 0x02);	// timebaseSpecialFunction 00, 该参数配置文件中没有体现
		
		setDataItem("1.3.6.1.4.1.1206.4.2.1.5.3.1.1.1", "02", 0x02);	// timebaseActionNumber 01
		setDataItem("1.3.6.1.4.1.1206.4.2.1.5.3.1.2.1", "02", 0x02);	// timebaseActionPattern 01(scheduleManagement-VarlanePatternNumber-cyclePlanId-cyclePlanNum-varPlanId)
		setDataItem("1.3.6.1.4.1.1206.4.2.1.5.3.1.3.1", "00", 0x02);	// timebaseAuxiliaryFunction 00
		setDataItem("1.3.6.1.4.1.1206.4.2.1.5.3.1.4.1", "00", 0x02);	// timebaseSpecialFunction 00, 该参数配置文件中没有体现
		//setDataItem("1.3.6.1.4.1.1206.4.2.1.5.3.1.101.0", "00", 0x02);	// unknown 00，该参数在配置文件中没有体现
	}
	/*
	 * [01,02,02,11,03,00,02]
	 * [02,04,02,11,01,00,02]
	 * [03,06,02,11,07,00,02]
	 * [04,08,02,11,05,00,02]
	 * [07,01,02,10,03,00,01]
	 * [06,03,02,10,01,00,01]
	 * [07,05,02,10,07,00,01]
	 * [08,07,02,10,05,00,01]
	 */

	protected void setChannel(int idx, ArrayList<String> data) {
		if(data.size()<7) return;
		setDataItem(getChannelOID(idx, 1), data.get(0), 0x02);
		setDataItem(getChannelOID(idx, 2), data.get(1), 0x02);
		setDataItem(getChannelOID(idx, 3), data.get(2), 0x02);
		setDataItem(getChannelOID(idx, 6), data.get(3), 0x02);
		setDataItem(getChannelOID(idx, 7), data.get(4), 0x02);
		setDataItem(getChannelOID(idx, 101), data.get(5), 0x02);
		setDataItem(getChannelOID(idx, 102), data.get(6), 0x02);
	}

	/*
	 * [01,38,13,01,01,01,"测试方案1"]
	 * [02,00 BC,00,02,02,01,"周期方案2"]
	 * 1,2,3,4,5,6,9,101,102,103,104,105,106,107
	 */
	protected void setPattern(int idx, ArrayList<String> data) {
		try {
			setDataItem(getPatternOID(idx, 1), data.get(0), 0x02);
			setDataItem(getPatternOID(idx, 2), data.get(1), 0x02);
			setDataItem(getPatternOID(idx, 3), data.get(2), 0x02);
			setDataItem(getPatternOID(idx, 4), data.get(3), 0x02);
			setDataItem(getPatternOID(idx, 5), data.get(4), 0x02);
			setDataItem(getPatternOID(idx, 6), data.get(5), 0x02);
			setDataItem(getPatternOID(idx, 101), byte2String(data.get(6).getBytes("UTF-8")), 0x04);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	/*	// 
	 * [{int:01},{int:00},{int:00}] 1.0.1,102.0.1,117.0.1
	 * [{int:01},{string:01.01.00.00.00.00.00.00.01.03.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00},{string:00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00},{string:00.00.00.00.00},
	 * {string:05.00.00.00.05},{string:00.00.00.00.00},{string:3C.00.00.00.3C},{string:0A.00.00.00.0A},{string:03.00.00.00.03},{string:00.00.00.00.00},{string110:03.00.00.00.03},
	 * {string111:00.00.00.00.00},{string112:0E.00.00.00.1E},{string113:00.00.00.00.00},{string114:05.00.00.00.05},{string115:05.00.00.00.05},{string116:00.00.00.00.00},
	 * {string118:00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00}]
	 * 
	 * [{int:02},{string:01.02.00.00.00.00.00.00.01.04.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00},{string:00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00},{string:00.00.00.00.00},
	 * {string:05.00.00.00.05},{string:00.00.00.00.00},{string:3C.00.00.00.3C},{string:0A.00.00.00.0A},{string:03.00.00.00.03},{string:00.00.00.00.00},{string110:03.00.00.00.03},
	 * {string111:00.00.00.00.00},{string112:0E.00.00.00.1E},{string113:00.00.00.00.00},{string114:05.00.00.00.05},{string115:05.00.00.00.05},{string116:00.00.00.00.00},
	 * {string118:00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00}]
	 *
	 * [{int:03},{string:01.05.00.00.00.00.00.00.01.07.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00},{string:00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00},{string:00.00.00.00.00},
	 * {string:05.00.00.00.05},{string:00.00.00.00.00},{string:3C.00.00.00.3C},{string:0A.00.00.00.0A},{string:03.00.00.00.03},{string:00.00.00.00.00},{string110:03.00.00.00.03},
	 * {string111:00.00.00.00.00},{string112:0E.00.00.00.1E},{string113:00.00.00.00.00},{string114:05.00.00.00.05},{string115:05.00.00.00.05},{string116:00.00.00.00.00},
	 * {string118:00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00}]
	 * 
	 * [{int:02},{int:00},{int:00}]
	 * [{int:01},{string:01.01.01.02.00.00.00.00.01.03.01.04.00.00.00.00.01.05.01.06.00.00.00.00.01.07.01.08.00.00.00.00},{string:00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00},{string:00.00.00.00.00.00.00.00.00.00.00.00.00.00},
	 * {string:05.05.00.00.05.05.00.00.05.05.00.00.05.05},{string:00.00.00.00.00.00.00.00.00.00.00.00.00.00},{string:3C.3C.00.00.3C.3C.00.00.3C.3C.00.00.3C.3C},{string:0A.0A.00.00.0A.0A.00.00.0A.0A.00.00.0A.0A},{string:03.03.00.00.03.03.00.00.03.03.00.00.03.03},{string:00.00.00.00.00.00.00.00.00.00.00.00.00.00},{string110:03.03.00.00.03.03.00.00.03.03.00.00.03.03},
	 * {string111:00.00.00.00.00.00.00.00.00.00.00.00.00.00},{string112:0E.0F.00.00.10.11.00.00.12.13.00.00.14.15},{string113:00.00.00.00.00.00.00.00.00.00.00.00.00.00},{string114:05.05.00.00.05.05.00.00.05.05.00.00.05.05},{string115:05.05.00.00.05.05.00.00.05.05.00.00.05.05},{string116:00.00.00.00.00.00.00.00.00.00.00.00.00.00},
	 * {string118:00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00.00}]
	 * 
	 */
	    
	protected void setSequence(int idx, int ringid, ArrayList<String> data, ArrayList<String> dataB) {
		try {
			if(ringid==0) {
				setDataItem(getSequenceOID(idx, 1, 1), dataB.get(0), 0x02);
				setDataItem(getSequenceOID(idx, 102, 1), dataB.get(1), 0x02);
				setDataItem(getSequenceOID(idx, 117, 1), dataB.get(2), 0x02);
			}
			setDataItem(getSequenceOID(idx, 2, ringid), data.get(0), 0x02);
			setDataItem(getSequenceOID(idx, 3, ringid), data.get(1), 0x04);
			setDataItem(getSequenceOID(idx, 6, ringid), data.get(2), 0x04);
			setDataItem(getSequenceOID(idx, 103, ringid), data.get(3), 0x04);
			setDataItem(getSequenceOID(idx, 104, ringid), data.get(4), 0x04);
			setDataItem(getSequenceOID(idx, 105, ringid), data.get(5), 0x04);
			setDataItem(getSequenceOID(idx, 106, ringid), data.get(6), 0x04);
			setDataItem(getSequenceOID(idx, 107, ringid), data.get(7), 0x04);
			setDataItem(getSequenceOID(idx, 108, ringid), data.get(8), 0x04);
			setDataItem(getSequenceOID(idx, 109, ringid), data.get(9), 0x04);
			setDataItem(getSequenceOID(idx, 110, ringid), data.get(10), 0x04);
			setDataItem(getSequenceOID(idx, 111, ringid), data.get(11), 0x04);
			setDataItem(getSequenceOID(idx, 112, ringid), data.get(12), 0x04);
			setDataItem(getSequenceOID(idx, 113, ringid), data.get(13), 0x04);
			setDataItem(getSequenceOID(idx, 114, ringid), data.get(14), 0x04);
			setDataItem(getSequenceOID(idx, 115, ringid), data.get(15), 0x04);
			setDataItem(getSequenceOID(idx, 116, ringid), data.get(16), 0x04);
			setDataItem(getSequenceOID(idx, 118, ringid), data.get(17), 0x04);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	/*
	 * [01],[02]
	 */
	protected void setOverlap(int idx, ArrayList<String> data) {
		//if(data.size()<7) return;
		setDataItem(getOverlapOID(idx, 1), data.get(0), 0x02);
	}

	/*
	 * [{int:01},{int:01},{string:14.00.00.00.24},{int:02},{string:14.00.00.00.24},{int:03},{string:14.00.00.00.24},{int:04},{string:14.00.00.00.24}]
	 * [{int:02},{int:01},{string:14.15.00.00.16.17.00.00.18.19.00.00.1A.1B},{int:00},{string:},{int:00},{string:},{int:00},{string:}]
	 */
	protected void setPhaseList(int idx, ArrayList<String> data) {
		if(data.size()<9) return;
		setDataItem(getPhaseListOID(idx, 1, 1), data.get(0), 0x02);
		setDataItem(getPhaseListOID(idx, 102, 0), data.get(1), 0x02);
		setDataItem(getPhaseListOID(idx, 103, 0), data.get(2), 0x04);
		setDataItem(getPhaseListOID(idx, 102, 1), data.get(3), 0x02);
		setDataItem(getPhaseListOID(idx, 103, 1), data.get(4), 0x04);
		setDataItem(getPhaseListOID(idx, 102, 2), data.get(5), 0x02);
		setDataItem(getPhaseListOID(idx, 103, 2), data.get(6), 0x04);
		setDataItem(getPhaseListOID(idx, 102, 3), data.get(7), 0x02);
		setDataItem(getPhaseListOID(idx, 103, 3), data.get(8), 0x04);
	}

	/*
	 * [{int:01},{int:01},{int:00},{int:00},{int:01},{int:01},{int:01},{string:31}]
	 * 
	 */
	protected void setDayplan(int idx, ArrayList<String> data) {
		if(data.size()<8) return;
		setDataItem(getDayplanOID(idx, 1, 1), data.get(0), 0x02);
		setDataItem(getDayplanOID(idx, 2, 1), data.get(1), 0x02);
		setDataItem(getDayplanOID(idx, 3, 0), data.get(2), 0x02);
		setDataItem(getDayplanOID(idx, 4, 0), data.get(3), 0x02);
		setDataItem(getDayplanOID(idx, 5, 0), data.get(4), 0x02);
		setDataItem(getDayplanOID(idx, 6, 0), data.get(5), 0x02);
		setDataItem(getDayplanOID(idx, 102, 0), data.get(6), 0x02);
		setDataItem(getDayplanOID(idx, 103, 0), data.get(7), 0x04);
	}
	
	protected void setGuard(int idx, int color) {
		String channel = String.format("%02X", idx);
		String colorset = String.format("%02X", color);
		setDataItem(getChannelGuardOID(idx), channel, 0x02);
		setDataItem(getChannelGuardColorOID(idx), colorset, 0x02);
	}
	
	protected String getChannelOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.8.2.1.%d.%d", type, idx);
		return ret;
	}
	protected String getPatternOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.4.7.1.%d.%d", type, idx);
		return ret;
	}
	// type:[2,3,6,103,104,105,106,107,108,109,110,111,112,113,114,115,116,118][1,102,117]
	protected String getSequenceOID(int idx, int type, int ringid) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.7.3.1.%d.%d.%d", type, idx, ringid);
		return ret;
	}
	protected String getOverlapOID(int idx, int type) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.9.5.1.1.%d.%d", idx, type);
		return ret;
	}
	// type:[]
	protected String getPhaseListOID(int idx, int type, int ringid) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.4.9.1.%d.%d.%d", type, idx, ringid);
		return ret;
	}
	protected String getDayplanOID(int idx, int type, int ringid) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.6.3.3.5.1.%d.%d.%d", type, idx, ringid);
		return ret;
	}
	protected String getChannelGuardOID(int idx) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.8.5.1.1.%d", idx);
		return ret;
	}
	protected String getChannelGuardColorOID(int idx) {
		String ret = String.format("1.3.6.1.4.1.1206.4.2.1.8.5.1.2.%d", idx);
		return ret;
	}
	
	protected void setDataItem(String oid, String value, int type) {
		_DataItem_DaHua item = new _DataItem_DaHua();
		item.OidName = oid;
		item.OidValue=value;
		item.OidValueType=type;
		OidEntry.add(item);
	}
	
	protected String byte2String(byte[] data) {
		if(data == null) return null;
		StringBuilder hexString = new StringBuilder();
		for(byte b: data) {
			hexString.append(String.format("%02X ", b));
		}
		return hexString.toString();
	}
}
