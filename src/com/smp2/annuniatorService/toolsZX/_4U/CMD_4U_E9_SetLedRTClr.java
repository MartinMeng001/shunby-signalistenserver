package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbSetSignalStatusAnswer;
import communicate.sbCommand.sbSignalStatusEntry;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_E9_SetLedRTClr extends RequestCmdOperationObject {
	public CMD_4U_E9_SetLedRTClr(sbSignalStatusEntry entry) {
		super("SetLedRTClr");
		BuildCommandJson(entry);
	}

	public int CtrlTime;
	public OutDetect_Direction_4U LedColor = new OutDetect_Direction_4U();
	
	public sbStandardAnswer Parse_4U(JSONObject param) throws Exception {
		sbSetSignalStatusAnswer ret = new sbSetSignalStatusAnswer(null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbSetSignalStatusAnswer(tmp);

			return ret;
		}

		return ret;
	}

	public void BuildCommandJson(sbSignalStatusEntry _Entry) {
		CtrlTime = _Entry.ControlTime;
		
		String Direction = "";
		sbSignalStatusEntry.LightType LT = null;
		byte status = 0;

		for (int c = 0; c < 4; c++) {
			switch (c) {
			case 0: {
				Direction = "East";
				LT = _Entry.East;
				break;
			}
			case 1: {
				Direction = "West";
				LT = _Entry.West;
				break;
			}
			case 2: {
				Direction = "South";
				LT = _Entry.South;
				break;
			}
			case 3: {
				Direction = "North";
				LT = _Entry.North;
				break;
			}
			default: {
				Direction = "";
				LT = null;
				break;
			}
			}
			if (LT != null) {
				status = (byte) LT.RedLight.getCurrentStatus();
				for (int i = 0; i < 7; i++) {
					boolean val = ((status >> i) & 0x01) == 0x01;
					switch (i) {
					case 0: {
						if (val)
							SetLedColor(Direction, "Foot2", "RED", true);
						break;
					}
					case 1: {
						if (val)
							SetLedColor(Direction, "Left", "RED", true);
						break;
					}
					case 2: {
						if (val)
							SetLedColor(Direction, "Go", "RED", true);
						break;
					}
					case 3: {
						if (val)
							SetLedColor(Direction, "Right", "RED", true);
						break;
					}
					case 4: {
						if (val)
							SetLedColor(Direction, "NonDrive", "RED", true);
						break;
					}
					case 5: {
						if (val)
							SetLedColor(Direction, "Reserve", "RED", true);
						break;
					}
					case 6: {
						if (val)
							SetLedColor(Direction, "Foot1", "RED", true);
						break;
					}
					}
				}
				///////////////////////////////////////////////////////////
				status = (byte) LT.YellowLight.getCurrentStatus();
				for (int i = 0; i < 7; i++) {
					boolean val = ((status >> i) & 0x01) == 0x01;
					switch (i) {
					case 0: {
						if (val)
							SetLedColor(Direction, "Foot2", "YELLOW", true);
						break;
					}
					case 1: {
						if (val)
							SetLedColor(Direction, "Left", "YELLOW", true);
						break;
					}
					case 2: {
						if (val)
							SetLedColor(Direction, "Go", "YELLOW", true);
						break;
					}
					case 3: {
						if (val)
							SetLedColor(Direction, "Right", "YELLOW", true);
						break;
					}
					case 4: {
						if (val)
							SetLedColor(Direction, "NonDrive", "YELLOW", true);
						break;
					}
					case 5: {
						if (val)
							SetLedColor(Direction, "Reserve", "YELLOW", true);
						break;
					}
					case 6: {
						if (val)
							SetLedColor(Direction, "Foot1", "YELLOW", true);
						break;
					}
					}
				}
				///////////////////////////////////////////////////////////
				status = (byte) LT.GreenLight.getCurrentStatus();
				for (int i = 0; i < 7; i++) {
					boolean val = ((status >> i) & 0x01) == 0x01;
					switch (i) {
					case 0: {
						if (val)
							SetLedColor(Direction, "Foot2", "GREEN", true);
						break;
					}
					case 1: {
						if (val)
							SetLedColor(Direction, "Left", "GREEN", true);
						break;
					}
					case 2: {
						if (val)
							SetLedColor(Direction, "Go", "GREEN", true);
						break;
					}
					case 3: {
						if (val)
							SetLedColor(Direction, "Right", "GREEN", true);
						break;
					}
					case 4: {
						if (val)
							SetLedColor(Direction, "NonDrive", "GREEN", true);
						break;
					}
					case 5: {
						if (val)
							SetLedColor(Direction, "Reserve", "GREEN", true);
						break;
					}
					case 6: {
						if (val)
							SetLedColor(Direction, "Foot1", "GREEN", true);
						break;
					}
					}
				}
			}
		}
	}

	private void SetLedColor(String direction, String lane, String color, boolean detect)
	{
		OutDetect_Lane_4U d = null;
		if ("East".equals(direction))
			d = LedColor.East;
		else if ("West".equals(direction))
			d = LedColor.West;
		else if ("South".equals(direction))
			d = LedColor.South;
		else if ("North".equals(direction))
			d = LedColor.North;
		else
			return;

		OutDetect_LedColor_4U l = null;
		if ("Left".equals(lane))
			l = d.Left;
		else if ("Go".equals(lane))
			l = d.Go;
		else if ("Right".equals(lane))
			l = d.Right;
		else if ("NonDrive".equals(lane))
			l = d.NonDrive;
		else if ("Reserve".equals(lane))
			l = d.Reserve;
		else if ("Foot1".equals(lane))
			l = d.Foot1;
		else if ("Foot2".equals(lane))
			l = d.Foot2;
		else
			return;

		if ("RED".equals(color))
			l.RED = detect ? 1 : 0;
		else if ("YELLOW".equals(color))
			l.YELLOW = detect ? 1 : 0;
		else if ("GREEN".equals(color))
			l.GREEN = detect ? 1 : 0;
	}

	public class OutDetect_Direction_4U// 输出检测方向
	{
		public OutDetect_Direction_4U() {
			East = new OutDetect_Lane_4U();
			West = new OutDetect_Lane_4U();
			South = new OutDetect_Lane_4U();
			North = new OutDetect_Lane_4U();
		}

		public OutDetect_Lane_4U East;
		public OutDetect_Lane_4U West;
		public OutDetect_Lane_4U South;
		public OutDetect_Lane_4U North;
	}

	public class OutDetect_Lane_4U// 输出检测通道
	{
		public OutDetect_Lane_4U() {
			Left = new OutDetect_LedColor_4U();
			Go = new OutDetect_LedColor_4U();
			Right = new OutDetect_LedColor_4U();
			NonDrive = new OutDetect_LedColor_4U();
			Reserve = new OutDetect_LedColor_4U();
			Foot1 = new OutDetect_LedColor_4U();
			Foot2 = new OutDetect_LedColor_4U();
		}

		public OutDetect_LedColor_4U Left;
		public OutDetect_LedColor_4U Go;
		public OutDetect_LedColor_4U Right;
		public OutDetect_LedColor_4U NonDrive;
		public OutDetect_LedColor_4U Reserve;
		public OutDetect_LedColor_4U Foot1;
		public OutDetect_LedColor_4U Foot2;
	}

	public class OutDetect_LedColor_4U// 输出检测灯色
	{
		public OutDetect_LedColor_4U() {
			RED = 0;
			YELLOW = 0;
			GREEN = 0;
		}

		public int RED;
		public int YELLOW;
		public int GREEN;
	}
	
    public String getCommonStatus(int left, int right, int person, int bicycle, int go){
        String ret="";
        if(right==3)ret+="1";else ret+="0";
        if(left==3)ret+="1"; else ret+="0";
        if(go==3)ret+="1"; else ret+="0";
        if(person==3)ret+="1"; else ret+="0";
        if(bicycle==3)ret+="1";else ret+="0";   
        ret+="0";
        return ret;
    }
	
	public CMD_4U_E9_SetLedRTClr() {
		super("SetLedRTClr");
	}
	public JSONObject Parse_4U1(JSONObject params) throws Exception{
		sbStandardAnswer ret = Parse_4U(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	protected void jsonobj2params(JSONObject param) {
        int secs= param.getIntValue("controlsecond");
        int mode = -1;
        if(param.getInteger("guardtype")!=null){
            mode = param.getIntValue("guardtype");
        }
        //int mode = Integer.valueOf(map.get("guardtype").toString());
        //准备实时灯组状态  0/1/2/3/4/5 分别表示 不亮、 红、黄、绿、黄闪、绿闪
        int nls=param.getIntValue("nls");//0/1/2/3/4/5
        int nrs=param.getIntValue("nrs");//0/1/2/3/4/5
        int nms=param.getIntValue("nms");//0/1/2/3/4/5
        int nbs=param.getIntValue("nbs");//0/1/2/3/4/5
        int nss=param.getIntValue("nss");//0/1/2/3/4/5
        String nlight=getCommonStatus(nls, nrs, nms, nbs, nss);
        
        int sls=param.getIntValue("sls");//0/1/2/3/4/5
        int srs=param.getIntValue("srs");//0/1/2/3/4/5
        int sms=param.getIntValue("sms");//0/1/2/3/4/5
        int sbs=param.getIntValue("sbs");//0/1/2/3/4/5
        int sss=param.getIntValue("sss");//0/1/2/3/4/5
        String slight=getCommonStatus(sls, srs, sms, sbs, sss);

        //West
        int els=param.getIntValue("els");//0/1/2/3/4/5
        int ers=param.getIntValue("ers");//0/1/2/3/4/5
        int ems=param.getIntValue("ems");//0/1/2/3/4/5
        int ebs=param.getIntValue("ebs");//0/1/2/3/4/5
        int ess=param.getIntValue("ess");//0/1/2/3/4/5
        String elight=getCommonStatus(els, ers, ems, ebs, ess);
    
        //East
        int wls=param.getIntValue("wls");//0/1/2/3/4/5
        int wrs=param.getIntValue("wrs");//0/1/2/3/4/5
        int wms=param.getIntValue("wms");//0/1/2/3/4/5
        int wbs=param.getIntValue("wbs");//0/1/2/3/4/5
        int wss=param.getIntValue("wss");//0/1/2/3/4/5
        String wlight=getCommonStatus(wls, wrs, wms, wbs, wss);
		
        sbSignalStatusEntry e= new sbSignalStatusEntry();
        //nrs = 3; srs = 3;
        e.ControlTime = secs;
        e.South.RedLight.setLeft(nls==1);
        e.South.YellowLight.setLeft(nls==2);
        e.South.GreenLight.setLeft(nls==3);
        e.South.RedLight.setRight(nrs==1);
        e.South.YellowLight.setRight(nrs==2);
        e.South.GreenLight.setRight(nrs==3);
        e.South.RedLight.setSideWalk1(nms==1);
        e.South.YellowLight.setSideWalk1(nms==2);
        e.South.GreenLight.setSideWalk1(nms==3);
        e.South.RedLight.setSideWalk2(nms==1);
        e.South.YellowLight.setSideWalk2(nms==2);
        e.South.GreenLight.setSideWalk2(nms==3);
        e.South.RedLight.setNonMotorized(nbs==1);
        e.South.YellowLight.setNonMotorized(nbs==2);
        e.South.GreenLight.setNonMotorized(nbs==3);
        e.South.RedLight.setStraight(nss==1);
        e.South.YellowLight.setStraight(nss==2);
        e.South.GreenLight.setStraight(nss==3);
        e.South.RedLight.setAlternate(true);
        
        e.North.RedLight.setLeft(sls==1);
        e.North.YellowLight.setLeft(sls==2);
        e.North.GreenLight.setLeft(sls==3);
        e.North.RedLight.setRight(srs==1);
        e.North.YellowLight.setRight(srs==2);
        e.North.GreenLight.setRight(srs==3);
        e.North.RedLight.setSideWalk1(sms==1);
        e.North.YellowLight.setSideWalk1(sms==2);
        e.North.GreenLight.setSideWalk1(sms==3);
        e.North.RedLight.setSideWalk2(sms==1);
        e.North.YellowLight.setSideWalk2(sms==2);
        e.North.GreenLight.setSideWalk2(sms==3);
        e.North.RedLight.setNonMotorized(sbs==1);
        e.North.YellowLight.setNonMotorized(sbs==2);
        e.North.GreenLight.setNonMotorized(sbs==3);
        e.North.RedLight.setStraight(sss==1);
        e.North.YellowLight.setStraight(sss==2);
        e.North.GreenLight.setStraight(sss==3);
        e.North.RedLight.setAlternate(true);
        
        e.West.RedLight.setLeft(els==1);
        e.West.YellowLight.setLeft(els==2);
        e.West.GreenLight.setLeft(els==3);
        e.West.RedLight.setRight(ers==1);
        e.West.YellowLight.setRight(ers==2);
        e.West.GreenLight.setRight(ers==3);
        e.West.RedLight.setSideWalk1(ems==1);
        e.West.YellowLight.setSideWalk1(ems==2);
        e.West.GreenLight.setSideWalk1(ems==3);
        e.West.RedLight.setSideWalk2(ems==1);
        e.West.YellowLight.setSideWalk2(ems==2);
        e.West.GreenLight.setSideWalk2(ems==3);
        e.West.RedLight.setNonMotorized(ebs==1);
        e.West.YellowLight.setNonMotorized(ebs==2);
        e.West.GreenLight.setNonMotorized(ebs==3);
        e.West.RedLight.setStraight(ess==1);
        e.West.YellowLight.setStraight(ess==2);
        e.West.GreenLight.setStraight(ess==3);
        e.West.RedLight.setAlternate(true);
        
        e.East.RedLight.setLeft(wls==1);
        e.East.YellowLight.setLeft(wls==2);
        e.East.GreenLight.setLeft(wls==3);
        e.East.RedLight.setRight(wrs==1);
        e.East.YellowLight.setRight(wrs==2);
        e.East.GreenLight.setRight(wrs==3);
        e.East.RedLight.setSideWalk1(wms==1);
        e.East.YellowLight.setSideWalk1(wms==2);
        e.East.GreenLight.setSideWalk1(wms==3);
        e.East.RedLight.setSideWalk2(wms==1);
        e.East.YellowLight.setSideWalk2(wms==2);
        e.East.GreenLight.setSideWalk2(wms==3);
        e.East.RedLight.setNonMotorized(wbs==1);
        e.East.YellowLight.setNonMotorized(wbs==2);
        e.East.GreenLight.setNonMotorized(wbs==3);
        e.East.RedLight.setStraight(wss==1);
        e.East.YellowLight.setStraight(wss==2);
        e.East.GreenLight.setStraight(wss==3);
        e.East.RedLight.setAlternate(true);
		BuildCommandJson(e);
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
