package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbGetFlowEntry;

public class CMD_4U_F5_SetCarCheckSwitch extends RequestCmdOperationObject {
	public CMD_4U_F5_SetCarCheckSwitch() {
		super("SetCarCheckSwitch");
	}

	public CarCheck_Lane_4U East=new CarCheck_Lane_4U();
	public CarCheck_Lane_4U West=new CarCheck_Lane_4U();
	public CarCheck_Lane_4U South=new CarCheck_Lane_4U();
	public CarCheck_Lane_4U North=new CarCheck_Lane_4U();

	protected void setCheckLane(CarCheck_Lane_4U dir, JSONObject obj) {
		if(obj==null) return;System.out.println(obj);
		dir.Left = obj.getIntValue("Left");//System.out.println("CMD_4U_F5_SetCarCheckSwitch setCheckLane - 001");
		dir.Go = obj.getIntValue("Go");//System.out.println("CMD_4U_F5_SetCarCheckSwitch setCheckLane - 002");
		dir.Right = obj.getIntValue("Right");//System.out.println("CMD_4U_F5_SetCarCheckSwitch setCheckLane - 003");
		dir.NonDrive = obj.getIntValue("NonDrive");//System.out.println("CMD_4U_F5_SetCarCheckSwitch setCheckLane - 004");
		dir.Reserve = obj.getIntValue("Reserve");//System.out.println("CMD_4U_F5_SetCarCheckSwitch setCheckLane - 005");
		dir.Foot1 = obj.getIntValue("Foot1");//System.out.println("CMD_4U_F5_SetCarCheckSwitch setCheckLane - 006");
		dir.Foot2 = obj.getIntValue("Foot2");//System.out.println("CMD_4U_F5_SetCarCheckSwitch setCheckLane - 007");
	}
	
	protected void jsonobj2params(JSONObject param) {
		if(param==null) return;System.out.println(param);
		East.reset();
		West.reset();
		South.reset();
		North.reset();
		setCheckLane(East, param.getJSONObject("East"));//System.out.println("CMD_4U_F5_SetCarCheckSwitch jsonobj2params - 001");
		setCheckLane(West, param.getJSONObject("West"));//System.out.println("CMD_4U_F5_SetCarCheckSwitch jsonobj2params - 002");
		setCheckLane(South, param.getJSONObject("South"));//System.out.println("CMD_4U_F5_SetCarCheckSwitch jsonobj2params - 003");
		setCheckLane(North, param.getJSONObject("North"));//System.out.println("CMD_4U_F5_SetCarCheckSwitch jsonobj2params - 004");
	}
	public JSONObject entry2JsonObj(sbGetFlowEntry entry) throws Exception {
		JSONObject rtnmap = new JSONObject();
        if(entry.getSucceed()){
            rtnmap.put("success", "ok");
	    } else {
	            rtnmap.put("success", "");
	    }
		return rtnmap;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null; //System.out.println("CMD_4U_F5_SetCarCheckSwitch - 001");
		jsonobj2params(param.getJSONObject("Data"));//System.out.println("CMD_4U_F5_SetCarCheckSwitch - 002");
		wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		JSONObject ret = new JSONObject();
		ret.put("success", "ok");
		return ret;
	}
	public class CarCheck_Lane_4U {
		public CarCheck_Lane_4U() {
			reset();
		}
		public void reset() {
			Left = 0;
			Go = 0;
			Right = 0;
			NonDrive = 0;
			Reserve = 0;
			Foot1 = 0;
			Foot2 = 0;
		}
		public int Left;
		public int Go;
		public int Right;
		public int NonDrive;
		public int Reserve;
		public int Foot1;
		public int Foot2;
	}
}
