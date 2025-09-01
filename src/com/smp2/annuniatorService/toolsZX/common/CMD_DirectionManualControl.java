package com.smp2.annuniatorService.toolsZX.common;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.common.ArrayParser;
import com.smp.sysSet.action.BasicGuardDefAction;
import com.smp.sysSet.action.LightGroupsAction;
import com.smp.test.LogTestServer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;
import com.smp2.annuniatorService.toolsZX.GB2017.CMD_GB2017_Action;
import com.smp2.annuniatorService.toolsZX.HLYY2017.CMD_HLYY2017_Action;
import com.smp2.collections.StatusSetAllDevices;

public class CMD_DirectionManualControl  extends RequestCmdOperationObject {
	public CMD_DirectionManualControl(ManualControlType type) {
		super("DirectionManualControl");
		ControlType = type.toString();
	}
	public CMD_DirectionManualControl() {
		super("DirectionManualControl");
		//ControlType = type.toString();
	}
	
	public String ControlType = "";
	public int CtrlTime = 0;	// 0, 时间不由平台指定，>0，执行平台指定的秒数
	public int PhaseNo = 0;	// 0, 相当于驻相，大于0，步进到指定相位
	public List<ItemControlCustom> customParam;
	public List<Integer> Channels = new ArrayList<Integer>();
	private static BasicGuardDefAction guardDefAction = new BasicGuardDefAction();
	public class ItemControlCustom{
		public String Direction = "";	// West East South North
		public String Lane = "";			// Left Go Right Sidewalk[5U], Foot1[4U], Foot2[4U], NonDrive[4U]
	}
	public enum ManualControlType {

		Unknown(-1, "未知"),
		Cancel(0, "取消"),
        East_West_Straight(1, "东西直"),
        East_West_Left(2, "东西左"),
        East_West_StraightLeft(3, "东西直左"),
        South_North_Straight(4, "南北直"),
        South_North_Left(5, "南北左"),
        South_North_StraightLeft(6, "南北直左"),
        East_All(7, "东全放"),
        West_All(8, "西全放"),
        South_All(9, "南全放"),
        North_All(10, "北全放"),
        Cancel_SPECIAL_GUARD(50, "取消特定管控"),
        YELLOW_FLASH(51, "黄闪"),
        ALL_RED(52, "全红"),
        OFF_LIGHT(53, "灭灯"),
        STEP_ACTION(54, "步进"),
        STEP_AUTO(55, "步进-自动"),
        STEP_HALF(56, "步进-半步"),
        STEP_TO_STAGE(57, "步进-指定相位"),
        Cancel_STEP_TO_STAGE(58, "取消步进-指定相位"),
        Cancel_STOP_PHASE(60, "取消驻相"),
        STOP_PHASE(61, "驻相"),
        REBOOT_HARD(62, "硬重启"),
        REBOOT_SOFT(63, "软重启"), 
        ChannelControl(99, "自定义通道控制"),
        Custom_Direction_Lane(100, "自定义管控");
		
        private int idx;
        private String name;

        private ManualControlType(int Index, String Name) {
            this.idx = Index;
            this.name = Name;
        }

        public void setIndex(int Index) {
            this.idx = Index;
        }

        public int getIndex() {
            return this.idx;
        }

        public void setName(String Name) {
            this.name = Name;
        }

        public String getName() {
            return this.name;
        }
        public static ManualControlType IndexOf(int Index) {
        	switch(Index) {
        	case 0: return Cancel;
        	case 1: return East_West_Straight;
        	case 2: return East_West_Left;
        	case 3: return East_West_StraightLeft;
        	case 4: return South_North_Straight;
        	case 5: return South_North_Left;
        	case 6: return South_North_StraightLeft;
        	case 7: return East_All;
        	case 8: return West_All;
        	case 9: return South_All;
        	case 10: return North_All;
        	case 50: return Cancel_SPECIAL_GUARD;
        	case 51: return YELLOW_FLASH;
        	case 52: return ALL_RED;
        	case 53: return OFF_LIGHT;
        	case 54: return STEP_ACTION;
        	case 55: return STEP_AUTO;
        	case 56: return STEP_HALF;
        	case 57: return STEP_TO_STAGE;
        	case 58: return Cancel_STEP_TO_STAGE;
        	case 60: return Cancel_STOP_PHASE;
        	case 61: return STOP_PHASE;
        	case 62: return REBOOT_HARD;
        	case 63: return REBOOT_SOFT;
        	case 99: return ChannelControl;
        	case 100: return Custom_Direction_Lane;
        	}
        	return Unknown;
        }
    }
	
	
	
	public JSONObject setCustomControlData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		//System.out.println("setCustomControlData ip="+signalIP);
		//System.out.println("setCustomControlData param="+param.toJSONString());
		LogTestServer.WriteRunLog("[GUARD]CustomControlData - "+signalIP);
		ManualControlType ctrlType = ManualControlType.IndexOf(100);
		ControlType = ctrlType.toString();
		CtrlTime = param.getIntValue("period");
		
		int type = StatusSetAllDevices.getSignalTypeByIP(signalIP);
		if(type==100) {	// GB2017管控
			int sigid = StatusSetAllDevices.getSigidByIP(signalIP);		
			if(ctrlType.idx == 0) {	// 取消管控
				System.out.println("[GB2017]signalIP-"+signalIP+" : cancel guard");
				JSONObject obj = makeGB2017CancelGuardObject();
				JSONObject ret = CMD_GB2017_Action.getCommandPipeObject(obj, signalIP, wsClient);
				//JSONArray okarray = ret.getJSONObject("DataItem").getJSONArray("Success");
				JSONArray errarray = ret.getJSONObject("DataItem").getJSONArray("Error");
				if(errarray.size()>0) {
					ret.put("success", "");
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : cancel guard,failed");
				}else {
					ret.put("success", "ok");
					updateGuard2Status(0, true, signalIP);
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : cancel guard,success");
				}			
				return ret;
			}else if(ctrlType.idx == 100){
				System.out.println("[GB2017]signalIP-"+signalIP+" : guarded");
				JSONArray channels = param.getJSONArray("rows");
				JSONObject obj = makeGB2017GuardObject(sigid, channels, CtrlTime);
				JSONObject ret = CMD_GB2017_Action.getCommandPipeObject(obj, signalIP, wsClient);
				JSONArray errarray = ret.getJSONObject("DataItem").getJSONArray("Error");
				if(errarray.size()>0) {
					ret.put("success", "");
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : guard-self,failed");
				}else {
					ret.put("success", "ok");
					updateGuard2Status(100, false, signalIP);
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : guard-self,success");
				}	
				return ret;
			}
		}
		if(type==102) {	// 华录易云信号机
			JSONObject ret = CMD_HLYY2017_Action.HLYYGuard(ctrlType.idx, 0, signalIP, wsClient);
			//JSONArray okarray = ret.getJSONObject("DataItem").getJSONArray("Success");
			JSONArray errarray = ret.getJSONObject("DataItem").getJSONArray("Error");
			if(errarray.size()>0) {
				ret.put("success", "");
				if(ctrlType.idx==0) LogTestServer.WriteRunLog("[HLYY]signalIP-"+signalIP+" : cancel guard,failed");
				else LogTestServer.WriteRunLog("[HLYY]signalIP-"+signalIP+" : guard-self,failed");
			}else {
				ret.put("success", "ok");
				if(ctrlType.idx==0) {
					updateGuard2Status(0, true, signalIP);
					LogTestServer.WriteRunLog("[HLYY]signalIP-"+signalIP+" : cancel guard,success");
				}else {
					updateGuard2Status(100, false, signalIP);
					LogTestServer.WriteRunLog("[HLYY]signalIP-"+signalIP+" : guard-self,success");
				}
			}			
			return ret;
		}
		setCustomGuardParams(param.getJSONArray("rows"));
		JSONObject rtnmap = wsClient.getCmdAnswer_common(this, signalIP, 1, 5000);
		JSONObject rtnmap2 = new JSONObject();
		System.out.println("CMD_DirectionManualControl CustomGuard result="+rtnmap.toJSONString());
		rtnmap2.put("ErrorInfo", rtnmap.getString("ErrorInfo"));
		int result = rtnmap.getIntValue("Success");
		if(result==1) {
			updateGuard2Status(100, false, signalIP);
			rtnmap2.put("success", "ok");	
		}else {
			rtnmap2.put("success", "");
			LogTestServer.WriteRunLog("CustomControlData - "+rtnmap2.toJSONString());
		}
		rtnmap2.put("direction", ControlType);
		return rtnmap2;
	}
	public JSONObject setChannelControlCommon(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		LogTestServer.WriteRunLog("[GUARD]ChannelControlCommon - "+signalIP);
		ManualControlType ctrlType = ManualControlType.IndexOf(99);
		ControlType = ctrlType.toString();
		CtrlTime = param.getIntValue("period");
		setChannelGuardParams(param.getJSONArray("rows"));
		int type = StatusSetAllDevices.getSignalTypeByIP(signalIP);
		if(type==100) {	// GB2017管控
			int sigid = StatusSetAllDevices.getSigidByIP(signalIP);		
			if(ctrlType.idx == 0) {	// 取消管控
				System.out.println("[GB2017]signalIP-"+signalIP+" : cancel guard");
				JSONObject obj = makeGB2017CancelGuardObject();
				JSONObject ret = CMD_GB2017_Action.getCommandPipeObject(obj, signalIP, wsClient);
				//JSONArray okarray = ret.getJSONObject("DataItem").getJSONArray("Success");
				JSONArray errarray = ret.getJSONObject("DataItem").getJSONArray("Error");
				if(errarray.size()>0) {
					ret.put("success", "");
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : cancel guard,failed");
				}else {
					ret.put("success", "ok");
					updateGuard2Status(0, true, signalIP);
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : cancel guard,success");
				}			
				return ret;
			}else if(ctrlType.idx == 99){
				System.out.println("[GB2017]signalIP-"+signalIP+" : channels guarded");
				JSONArray channels = param.getJSONArray("rows");
				JSONObject obj = makeGB2017GuardObject(channels, CtrlTime);
				JSONObject ret = CMD_GB2017_Action.getCommandPipeObject(obj, signalIP, wsClient);
				JSONArray errarray = ret.getJSONObject("DataItem").getJSONArray("Error");
				if(errarray.size()>0) {
					ret.put("success", "");
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : guard-self,failed");
				}else {
					ret.put("success", "ok");
					updateGuard2Status(100, false, signalIP);
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : guard-self,success");
				}	
				return ret;
			}
		}
		JSONObject rtnmap = wsClient.getCmdAnswer_common(this, signalIP, 1, 5000);
		JSONObject rtnmap2 = new JSONObject();
		System.out.println("CMD_DirectionManualControl ChannelControl result="+rtnmap.toJSONString());
		rtnmap2.put("ErrorInfo", rtnmap.getString("ErrorInfo"));
		int result = rtnmap.getIntValue("Success");
		if(result==1) {
			updateGuard2Status(100, false, signalIP);
			rtnmap2.put("success", "ok");	
		}else {
			rtnmap2.put("success", "");
			LogTestServer.WriteRunLog("ChannelControlCommon - "+rtnmap2.toJSONString());
		}
		rtnmap2.put("direction", ControlType);
		return rtnmap2;
	}
	protected void setCustomGuardParams(JSONArray allitems) {
		if(customParam==null) customParam = new ArrayList<>();
		customParam.clear();
		if(allitems==null)return;
		System.out.println("setCustomGuardParams allitems="+allitems.size());
		for(int i=0;i<allitems.size();i++) {
			ItemControlCustom item = new ItemControlCustom();
			item.Direction = ((JSONObject)allitems.get(i)).getString("Direction");
			item.Lane = ((JSONObject)allitems.get(i)).getString("Lane");
			customParam.add(item);
		}
		System.out.println("setCustomGuardParams customParam="+customParam.size());
	}
	protected void setChannelGuardParams(JSONArray allitems) {
		if(Channels==null) Channels = new ArrayList<>();
		Channels.clear();
		if(allitems==null) return;
		for(int i=0;i<allitems.size();i++) {
			Channels.add(allitems.getInteger(i));
		}
	}
	public JSONObject setData1(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		int direction = param.getIntValue("mode");
		CtrlTime = param.getIntValue("period");
		System.out.println("CMD_DirectionManualControl mode="+direction);
		ManualControlType ctrlType = ManualControlType.IndexOf(direction);
		ControlType = ctrlType.toString();
		JSONObject rtnmap = wsClient.getCmdAnswer_common(this, signalIP, 1, 5000);
		JSONObject rtnmap2 = new JSONObject();
		System.out.println("CMD_DirectionManualControl result="+rtnmap.toJSONString());
		int result = rtnmap.getIntValue("Success");
		rtnmap2.put("ErrorInfo", rtnmap.getString("ErrorInfo"));
		if(ctrlType == ManualControlType.REBOOT_HARD || ctrlType == ManualControlType.REBOOT_SOFT) {
			if(result==1) {
				updateGuard2Status(0, true, signalIP);
				rtnmap2.put("success", "ok");	
			}
		}else {
			if(result==1) {
				updateGuard2Status(direction, direction==0?true:false, signalIP, CtrlTime);
				rtnmap2.put("success", "ok");	
			}
			else //rtnmap2.put("success", "");	// 如果取消管控失败，可能处于特殊管控状态，需要调用特殊管控解除功能
			{
				if(direction==0) {
					try {
						int result2 = cancelSpecialGuard(signalIP, wsClient);
						if(result==0 && result2==1) {
							updateGuard2Status(direction, direction==0?true:false, signalIP);
							rtnmap2.put("success", "ok");
						}
						int result3 = cancelStopPhaseGuard(signalIP, wsClient);
						if(result==0 && result3==1) {
							updateGuard2Status(direction, direction==0?true:false, signalIP);
							rtnmap2.put("success", "ok");
						}	
					}catch(Exception e) {
						System.out.println(e.toString());
					}
				}
			}
		}
		rtnmap2.put("direction", ControlType);
		//LogTestServer.WriteRunLog("setData1 - "+signalIP+" "+rtnmap2.toJSONString());
		return rtnmap2;
	}
	// 临空对接专用接口
	public JSONObject setDataLinKong(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		System.out.println(param.toJSONString());
		PhaseNo = 0;
		int direction = param.getIntValue("mode");
		switch(direction) {
		case 0: break;
		case 1:
		case 2:
		case 3:
		case 4:
		case 5:
		case 6:
		case 7:
		case 8:
		case 9:
		case 10:
		case 11:
		case 12:
		case 13:
		case 14:
		case 15:
		case 16:
		case 17:
		case 18:
		case 19:
		case 20:
			PhaseNo = direction;
			direction = ManualControlType.STEP_TO_STAGE.idx;
			break;
		case 21: direction = ManualControlType.East_West_Straight.idx; break;
		case 22: direction = ManualControlType.East_West_Left.idx; break;
		case 24: direction = ManualControlType.South_North_Straight.idx; break;
		case 25: direction = ManualControlType.South_North_Left.idx; break;
		case 27: direction = ManualControlType.East_All.idx; break;
		case 28: direction = ManualControlType.West_All.idx; break;
		case 29: direction = ManualControlType.South_All.idx; break;
		case 30: direction = ManualControlType.North_All.idx; break;
		default: break;
		}

//		if(direction == ManualControlType.STEP_TO_STAGE.idx || direction == ManualControlType.Cancel_STEP_TO_STAGE.idx) {
//			if(direction == ManualControlType.Cancel_STEP_TO_STAGE.idx) {
//				PhaseNo = 255;
//			}else if(param.containsKey("PhaseNo")) {
//				PhaseNo = param.getIntValue("PhaseNo");
//			}else {
//				PhaseNo = 0;
//			}
//			System.out.println("PhaseNo="+PhaseNo);
//		}
		CtrlTime = param.getIntValue("period");
		System.out.println("CMD_DirectionManualControl mode="+direction);
		ManualControlType ctrlType = ManualControlType.IndexOf(direction);
		ControlType = ctrlType.toString();
		int directionnow = StatusSetAllDevices.getGuardStatusFromPlatform(signalIP);
		JSONObject rtnmap2 = new JSONObject();
		if(direction==0 && quitLogic(directionnow, signalIP, wsClient)==1) {
			rtnmap2.put("success", "ok");	
		}else {
			JSONObject rtnmap = wsClient.getCmdAnswer_common(this, signalIP, 1, 5000);
			int result = rtnmap.getIntValue("Success");
			if(ctrlType == ManualControlType.REBOOT_HARD || ctrlType == ManualControlType.REBOOT_SOFT) {
				if(result==1) {
					updateGuard2Status(0, true, signalIP);
					rtnmap2.put("success", "ok");	
				}
			}else {
				if(result==1) {
					updateGuard2Status(direction, direction==0?true:false, signalIP);
					rtnmap2.put("success", "ok");	
				}
				else rtnmap2.put("success", "");
			}
			rtnmap2.put("ErrorInfo", rtnmap.getString("ErrorInfo"));
			System.out.println("CMD_DirectionManualControl Normal result="+rtnmap.toJSONString());
		}
		rtnmap2.put("direction", ControlType);
		//LogTestServer.WriteRunLog("setDataLinKong - "+signalIP+" "+rtnmap2.toJSONString());
		return rtnmap2;
	}
	protected JSONObject makeGB2017GuardObject(int sigid, int guardtype, int delay) {
		JSONObject ret = new JSONObject();
		try {
			LightGroupsAction lightAct = new LightGroupsAction();
			JSONArray array = lightAct.getGuardChannels(sigid, guardtype);
			ret.put("command", "Order_Center_CustomChannels");
			ret.put("value", 1);
			ret.put("delay", delay);		// 0~255, 0为一直控，不为0则为自动管控，最多控255s
			ret.put("channels", array);
			ret.put("index", 101);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return ret;
	}
	protected JSONObject makeGB2017GuardObject(int sigid, JSONArray guardlst, int delay) {
		JSONObject ret = new JSONObject();
		try {
			LightGroupsAction lightAct = new LightGroupsAction();
			JSONArray array = lightAct.getGuardChannels(sigid, guardlst);
			ret.put("command", "Order_Center_CustomChannels");
			ret.put("value", 1);
			ret.put("delay", delay);
			ret.put("channels", array);
			ret.put("index", 101);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return ret;
	}
	protected JSONObject makeGB2017GuardObject(JSONArray array, int delay) {
		JSONObject ret = new JSONObject();
		try {
			ret.put("command", "Order_Center_CustomChannels");
			ret.put("value", 1);
			ret.put("delay", delay);
			ret.put("channels", array);
			ret.put("index", 101);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return ret;
	}
	protected JSONObject makeGB2017GuardObject(String command, int delay) {
		JSONObject ret = new JSONObject();
		try {
			ret.put("command", command);
			ret.put("value", 1);
			ret.put("delay", delay);
			ret.put("channels", "");
			ret.put("index", 101);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return ret;
	}
	protected JSONObject makeGB2017CancelGuardObject() {
		JSONObject ret = new JSONObject();
		try {
			ret.put("command", "Order_Cancel");
			ret.put("value", 1);
			ret.put("delay", 0);
			ret.put("index", 101);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return ret;
	}
	protected JSONObject makeGB2017SpecialPhase(int phase) {
		JSONObject ret = new JSONObject();
		try {
			ret.put("index", 101);
			ret.put("PhaseStage", phase);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return ret;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		System.out.println(param.toJSONString());
		PhaseNo = 0;
		int sigid = StatusSetAllDevices.getSigidByIP(signalIP);	
		int direction = param.getIntValue("mode");
		int force = param.getIntValue("force");
		int type = StatusSetAllDevices.getSignalTypeByIP(signalIP);
		LogTestServer.WriteRunLog("[GUARD]setData CMD_DirectionManualControl-"+signalIP+" : mode="+direction);
		if(sigid>0) {
			String channels = null;
			if(param.containsKey("ctrlID")) {
				int ctrlID = param.getIntValue("ctrlID");
				channels = guardDefAction.getCustomChannels(sigid, ctrlID);
			}else {
				channels = guardDefAction.getCustomChannels(sigid, direction);
			}
			
			if(channels!=null) {
				System.out.println("channels:"+channels);			
				JSONArray array = ArrayParser.parseString2JSON(channels, type);
				if(array==null || array.size()==0);
				else {
					direction = 99;
					param.put("mode", 99);
					param.put("rows", array);
					System.out.println(param);
					return setCustomControlData(param, signalIP, wsClient);
				}
			}
		}
		if(direction == ManualControlType.STEP_TO_STAGE.idx || direction == ManualControlType.Cancel_STEP_TO_STAGE.idx) {
			if(direction == ManualControlType.Cancel_STEP_TO_STAGE.idx) {
				PhaseNo = 255;
			}else if(param.containsKey("PhaseNo")) {
				PhaseNo = param.getIntValue("PhaseNo");
			}else {
				PhaseNo = 0;
			}
			System.out.println("PhaseNo="+PhaseNo);
		}
		CtrlTime = param.getIntValue("period");

		ManualControlType ctrlType = ManualControlType.IndexOf(direction);
		ControlType = ctrlType.toString();
		
		if(type==100) {	// GB2017管控
				
			if(ctrlType.idx == 0) {	// 取消管控
				System.out.println("[GB2017]signalIP-"+signalIP+" : cancel guard");
				JSONObject obj = makeGB2017CancelGuardObject();
				JSONObject ret = CMD_GB2017_Action.getCommandPipeObject(obj, signalIP, wsClient);
				//JSONArray okarray = ret.getJSONObject("DataItem").getJSONArray("Success");
				JSONArray errarray = ret.getJSONObject("DataItem").getJSONArray("Error");
				if(errarray.size()>0) {
					ret.put("success", "");
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : cancel guard,failed");
				}else {
					ret.put("success", "ok");
					updateGuard2Status(0, true, signalIP);
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : cancel guard,success");
				}			
				return ret;
			}else if(ctrlType.idx == 57){	// 按阶段管控
				System.out.println("[GB2017]signalIP-"+signalIP+" : phase guard");
				JSONObject obj = makeGB2017SpecialPhase(PhaseNo);

				JSONObject ret = CMD_GB2017_Action.getCenterControlObject(obj, signalIP, wsClient);
				JSONArray errarray = ret.getJSONObject("DataItem").getJSONArray("Error");
				if(errarray.size()>0) {
					ret.put("success", "");
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : stage guard,failed");
				}else {
					ret.put("success", "ok");
					updateGuard2Status(ctrlType.idx, PhaseNo, false, signalIP);
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : stage guard,success, phaseNo="+PhaseNo);
				}			
				return ret;
			}else if(ctrlType.idx == 99){
				System.out.println("[GB2017]signalIP-"+signalIP+" : channels guarded");
				JSONArray channels = param.getJSONArray("rows");
				JSONObject obj = makeGB2017GuardObject(channels, CtrlTime);
				JSONObject ret = CMD_GB2017_Action.getCommandPipeObject(obj, signalIP, wsClient);
				JSONArray errarray = ret.getJSONObject("DataItem").getJSONArray("Error");
				if(errarray.size()>0) {
					ret.put("success", "");
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : channel guard,failed");
				}else {
					ret.put("success", "ok");
					updateGuard2Status(direction, false, signalIP);
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : channel guard,success");
				}	
				return ret;
			}else {
				JSONObject obj = null;
				System.out.println("[GB2017]signalIP-"+signalIP+" : guarded");
				if(ctrlType.idx == 51) obj = makeGB2017GuardObject("Order_Flash", 0);	//黄闪
				else if(ctrlType.idx == 52) obj = makeGB2017GuardObject("Order_Red", 0);	//全红
				else if(ctrlType.idx == 53) obj = makeGB2017GuardObject("Order_Off", 0);	//灭灯
				else if(ctrlType.idx == 54) obj = makeGB2017GuardObject("Order_Step", 0);	//步进
				else if(ctrlType.idx == 61) obj = makeGB2017GuardObject("Order_StopPhase", 0);	//驻相
				else if(ctrlType.idx == 63) obj = makeGB2017GuardObject("Order_Reboot", 0);	//软重启
				else if(ctrlType.idx == 62) obj = makeGB2017GuardObject("Order_Center_HardwareReboot", 0);	//硬重启
				else if(ctrlType.idx == 1) obj = makeGB2017GuardObject("Order_Center_EWGo", CtrlTime);	//
				else if(ctrlType.idx == 2) obj = makeGB2017GuardObject("Order_Center_EWLeft", CtrlTime);	//
				else if(ctrlType.idx == 4) obj = makeGB2017GuardObject("Order_Center_SNGo", CtrlTime);	//
				else if(ctrlType.idx == 5) obj = makeGB2017GuardObject("Order_Center_SNLeft", CtrlTime);	//
				else if(ctrlType.idx == 7) obj = makeGB2017GuardObject("Order_Center_EastAll", CtrlTime);	//
				else if(ctrlType.idx == 8) obj = makeGB2017GuardObject("Order_Center_WestAll", CtrlTime);	//
				else if(ctrlType.idx == 9) obj = makeGB2017GuardObject("Order_Center_SouthAll", CtrlTime);	//
				else if(ctrlType.idx == 10) obj = makeGB2017GuardObject("Order_Center_NorthAll", CtrlTime);	//
				else obj = makeGB2017GuardObject(sigid, ctrlType.idx, CtrlTime);
				JSONObject ret = CMD_GB2017_Action.getCommandPipeObject(obj, signalIP, wsClient);
				JSONArray errarray = ret.getJSONObject("DataItem").getJSONArray("Error");
				if(errarray.size()>0) {
					ret.put("success", "");
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : guard,failed "+obj.getString("command"));
				}else {
					ret.put("success", "ok");
					updateGuard2Status(direction, false, signalIP);
					LogTestServer.WriteRunLog("[GB2017]signalIP-"+signalIP+" : guard,success "+obj.getString("command"));
				}	
				return ret;
			}
		}
		if(type==102) {	// 华录易云信号机
			JSONObject ret = CMD_HLYY2017_Action.HLYYGuard(ctrlType.idx, PhaseNo, signalIP, wsClient);
			//JSONArray okarray = ret.getJSONObject("DataItem").getJSONArray("Success");
			JSONArray errarray = ret.getJSONObject("DataItem").getJSONArray("Error");
			if(errarray.size()>0) {
				ret.put("success", "");
				if(ctrlType.idx==0) LogTestServer.WriteRunLog("[HLYY]signalIP-"+signalIP+" : cancel guard,failed");
				else LogTestServer.WriteRunLog("[HLYY]signalIP-"+signalIP+" : guard,failed");
			}else {
				ret.put("success", "ok");
				if(ctrlType.idx==0) {
					updateGuard2Status(0, true, signalIP);
					LogTestServer.WriteRunLog("[HLYY]signalIP-"+signalIP+" : cancel guard,success");
				}else {
					updateGuard2Status(direction, false, signalIP);
					LogTestServer.WriteRunLog("[HLYY]signalIP-"+signalIP+" : guard,success");
				}
			}			
			return ret;
		}
		int directionnow = StatusSetAllDevices.getGuardStatusFromPlatform(signalIP);
		JSONObject rtnmap2 = new JSONObject();
		if(force==1) {	// 强制使用当前指令取消，不自动尝试其它取消
			JSONObject rtnmap = wsClient.getCmdAnswer_common(this, signalIP, 1, 5000);
			int result = rtnmap.getIntValue("Success");
			if(result==1) {
				rtnmap2.put("success", "ok");
				rtnmap2.put("ErrorInfo", "");
			}else {
				rtnmap2.put("success", "");
				rtnmap2.put("ErrorInfo", rtnmap.getString("ErrorInfo"));
			}
			//rtnmap.put("ErrorInfo", rtnmap.getString("ErrorInfo"));
			System.out.println("CMD_DirectionManualControl Normal result="+rtnmap.toJSONString());
		}else if(direction==0 && quitLogic(directionnow, signalIP, wsClient)==1) {
			rtnmap2.put("success", "ok");	
		}else {
			JSONObject rtnmap = wsClient.getCmdAnswer_common(this, signalIP, 1, 5000);
			int result = rtnmap.getIntValue("Success");
			if(ctrlType == ManualControlType.REBOOT_HARD || ctrlType == ManualControlType.REBOOT_SOFT) {
				if(result==1) {
					updateGuard2Status(0, true, signalIP);
					rtnmap2.put("success", "ok");	
				}
			}else {
				if(result==1) {
					if(ctrlType == ManualControlType.STEP_TO_STAGE) {
						updateGuard2Status(ctrlType.idx, PhaseNo, false, signalIP);
					}else if(ctrlType == ManualControlType.Cancel_STEP_TO_STAGE){
						updateGuard2Status(0, true, signalIP);
					}else {
						updateGuard2Status(direction, direction==0?true:false, signalIP);
					}
					rtnmap2.put("success", "ok");	
				}
				else rtnmap2.put("success", "");
			}
			rtnmap2.put("ErrorInfo", rtnmap.getString("ErrorInfo"));
			System.out.println("CMD_DirectionManualControl Normal result="+rtnmap.toJSONString());
		}
		rtnmap2.put("direction", ControlType);
		LogTestServer.WriteRunLog("setData - "+signalIP+" "+rtnmap2.toJSONString());
		return rtnmap2;
	}
	protected int quitLogic(int currentType, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if(currentType>ManualControlType.Cancel_SPECIAL_GUARD.idx && currentType<=ManualControlType.STEP_HALF.idx) {
			int result = cancelSpecialGuard(signalIP, wsClient);
			if(result==0 || result==1) {
				System.out.println("CMD_DirectionManualControl cancelSpecialGuard");
				updateGuard2Status(0, true, signalIP);
				return 1;
			}
		}
		else if(currentType == ManualControlType.STOP_PHASE.idx) {
			int result = cancelStopPhaseGuard(signalIP, wsClient);
			if(result==0 || result==1) {
				System.out.println("CMD_DirectionManualControl cancelStopPhaseGuard");
				updateGuard2Status(0, true, signalIP);
				return 1;
			}
		}else if(currentType == ManualControlType.Cancel_STEP_TO_STAGE.idx) {
			int result = cancelStepToStageGuard(signalIP, wsClient);
			if(result==0 || result==1) {
				System.out.println("CMD_DirectionManualControl Cancel_STEP_TO_STAGE");
				updateGuard2Status(0, true, signalIP);
				return 1;
			}
		}
		return 0;
	}
	protected int cancelSpecialGuard(String signalIP, WebSocketClientStart wsClient) throws Exception{
		ControlType = ManualControlType.Cancel_SPECIAL_GUARD.toString();
		JSONObject rtnmap = wsClient.getCmdAnswer_common(this, signalIP, 1, 5000);
		int result = rtnmap.getIntValue("Success");
		return result;
	}
	protected int cancelStopPhaseGuard(String signalIP, WebSocketClientStart wsClient) throws Exception{
		ControlType = ManualControlType.Cancel_STOP_PHASE.toString();
		JSONObject rtnmap = wsClient.getCmdAnswer_common(this, signalIP, 1, 2000);
		int result = rtnmap.getIntValue("Success");
		return result;
	}
	protected int cancelStepToStageGuard(String signalIP, WebSocketClientStart wsClient) throws Exception{
		ControlType = ManualControlType.Cancel_STEP_TO_STAGE.toString();
		PhaseNo = 255;	// 
		JSONObject rtnmap = wsClient.getCmdAnswer_common(this, signalIP, 1, 2000);
		int result = rtnmap.getIntValue("Success");
		return result;
	}
	protected int guardDirectionConv(int direction) {
		switch(direction) {
		case 1: return 1;
		case 2: return 3;
		case 3: return 13;
		case 4: return 2;
		case 5: return 4;
		case 6: return 14;
		case 7: return 5;
		case 8: return 6;
		case 9: return 7;
		case 10: return 8;
		case 50:
    	case 51: 
    	case 52:
    	case 53:
    	case 54:
    	case 55:
    	case 56:
    	case 57:
    	case 58:
    	case 60:
    	case 61: return direction;
    	case 100: return 101;
		}
		return 0;
	}
	protected void updateGuard2Status(int direction, boolean bequit, String signalIP) {
		int dir = guardDirectionConv(direction);
		StatusSetAllDevices.setGuardStatusFromPlatform(dir, bequit, signalIP);
	}
	protected void updateGuard2Status(int direction, int stepPhase, boolean bequit, String signalIP) {
		int dir = guardDirectionConv(direction);
		StatusSetAllDevices.setGuardStatusFromPlatform(dir, stepPhase, bequit, signalIP);
	}
	protected void updateGuard2Status(int direction, boolean bequit, String signalIP, int period) {
		int dir = guardDirectionConv(direction);
		StatusSetAllDevices.setGuardStatusFromPlatform(dir, bequit, signalIP, period);
	}
	public String test(int direction, String signalIP, WebSocketClientStart wsClient) throws Exception {
		JSONObject retobj = new JSONObject();
		JSONObject obj = new JSONObject();
		obj.put("mode", direction);
		obj.put("period", 0);
		JSONObject rtnmap = setData(obj, signalIP, wsClient);
		retobj.put("INPUT", obj);
		retobj.put("OUTPUT", rtnmap);
		return rtnmap.toJSONString();
	}
}