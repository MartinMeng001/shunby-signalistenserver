package com.smp2.annuniatorService.toolsZX.Jari2007;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_Jari_StageTimingTable_set extends RequestCmdOperationObject  {
	public CMD_Jari_StageTimingTable_set() {
		super("SetStageTimingTable", (byte) Jari2007_common.JariCommandType.SetUpAnswer.getIndex(),
				(byte) Jari2007_common.JariOperationObjectType.StageTimingTable.getIndex());
	}

	public List<StageTimingParam> StageTable = new ArrayList<StageTimingParam>();// 长度必须为16
	public int StageTableNo = 0;
	public class StageTimingParam {
		
		public int GreenTime = 0;
		public int YellowTime = 0;
		public int RedTime = 0;
		public String OptionParam = "";// "NonSensing"; "Sensing" "DoubleRing"
		public PhaseParam PassPhase = new PhaseParam();

		public void setPassPhase2(String direction, String lane, boolean bPass) {
			DirectionParam directionParam = null;
			if ("North".equals(direction))
				directionParam = PassPhase.North;
			else if ("South".equals(direction))
				directionParam = PassPhase.South;
			else if ("West".equals(direction))
				directionParam = PassPhase.West;
			else if ("East".equals(direction))
				directionParam = PassPhase.East;
			else if ("Extend".equals(direction))
				directionParam = PassPhase.Extend;

			if (directionParam != null) {
				if ("Left".equals(lane))
					directionParam.Left = bPass ? 1 : 0;
				else if ("Straight".equals(lane))
					directionParam.Straight = bPass ? 1 : 0;
				else if ("Right".equals(lane))
					directionParam.Right = bPass ? 1 : 0;
				else if ("Pedestrian".equals(lane))
					directionParam.Pedestrian = bPass ? 1 : 0;
				else if ("Phase1".equals(lane))
					directionParam.Phase1 = bPass ? 1 : 0;
				else if ("Phase2".equals(lane))
					directionParam.Phase2 = bPass ? 1 : 0;
				else if ("Phase3".equals(lane))
					directionParam.Phase3 = bPass ? 1 : 0;
				else if ("Phase4".equals(lane))
					directionParam.Phase4 = bPass ? 1 : 0;
				else if ("Phase5".equals(lane))
					directionParam.Phase5 = bPass ? 1 : 0;
				else if ("Phase6".equals(lane))
					directionParam.Phase6 = bPass ? 1 : 0;
				else if ("Phase7".equals(lane))
					directionParam.Phase7 = bPass ? 1 : 0;
				else if ("Phase8".equals(lane))
					directionParam.Phase8 = bPass ? 1 : 0;
			}
		}
		public void setPassPhase(JSONObject item) {
			PassPhase.North.Left = item.getJSONObject("North").getIntValue("Left");	// 1 - 放行，0 - 不放行
			PassPhase.North.Pedestrian = item.getJSONObject("North").getIntValue("Pedestrian");
			PassPhase.North.Right = item.getJSONObject("North").getIntValue("Right");
			PassPhase.North.Straight = item.getJSONObject("North").getIntValue("Straight");
			
			PassPhase.East.Left = item.getJSONObject("East").getIntValue("Left");
			PassPhase.East.Pedestrian = item.getJSONObject("East").getIntValue("Pedestrian");
			PassPhase.East.Right = item.getJSONObject("East").getIntValue("Right");
			PassPhase.East.Straight = item.getJSONObject("East").getIntValue("Straight");
			
			PassPhase.South.Left = item.getJSONObject("South").getIntValue("Left");
			PassPhase.South.Pedestrian = item.getJSONObject("South").getIntValue("Pedestrian");
			PassPhase.South.Right = item.getJSONObject("South").getIntValue("Right");
			PassPhase.South.Straight = item.getJSONObject("South").getIntValue("Straight");
			
			PassPhase.West.Left = item.getJSONObject("West").getIntValue("Left");
			PassPhase.West.Pedestrian = item.getJSONObject("West").getIntValue("Pedestrian");
			PassPhase.West.Right = item.getJSONObject("West").getIntValue("Right");
			PassPhase.West.Straight = item.getJSONObject("West").getIntValue("Straight");
			
			PassPhase.Extend.Phase1 = item.getJSONObject("Extend").getIntValue("Phase1");
			PassPhase.Extend.Phase2 = item.getJSONObject("Extend").getIntValue("Phase2");
			PassPhase.Extend.Phase3 = item.getJSONObject("Extend").getIntValue("Phase3");
			PassPhase.Extend.Phase4 = item.getJSONObject("Extend").getIntValue("Phase4");
			PassPhase.Extend.Phase5 = item.getJSONObject("Extend").getIntValue("Phase5");
			PassPhase.Extend.Phase6 = item.getJSONObject("Extend").getIntValue("Phase6");
			PassPhase.Extend.Phase7 = item.getJSONObject("Extend").getIntValue("Phase7");
			PassPhase.Extend.Phase8 = item.getJSONObject("Extend").getIntValue("Phase8");
			
			//System.out.println("setPassPhase" + JSON.toJSONString(PassPhase));
		}		
	}


	public class PhaseParam {
		public DirectionParam North = new DirectionParam();
		public DirectionParam South = new DirectionParam();
		public DirectionParam West = new DirectionParam();
		public DirectionParam East = new DirectionParam();
		public DirectionParam Extend = new DirectionParam();
	}

	public class DirectionParam {
		public int Left = 0;
		public int Straight = 0;
		public int Right = 0;
		public int Pedestrian = 0;
		public int Phase1 = 0;
		public int Phase2 = 0;
		public int Phase3 = 0;
		public int Phase4 = 0;
		public int Phase5 = 0;
		public int Phase6 = 0;
		public int Phase7 = 0;
		public int Phase8 = 0;
	}

	public JSONObject Parse_Jari2007(JSONObject param, String RspType) {
		try {
			if("ERR".equals(RspType)) {
				param.put("success", "");
			} else {
				param.put("success", "ok");
			}
		} catch (Exception e) {
			param.put("success", "");
			System.out.println("Parse_Jari2007 err : " + e.toString());
		}
		return param;
	}
	
	protected void jsonobj2params(JSONObject param) {
		StageTable.clear();
		JSONArray array = param.getJSONArray("rows");
		if(array == null) return;
		
		for(int i=0;i<16;i++) {
			StageTimingParam item = new StageTimingParam();
			if(i>=array.size()) {
				StageTable.add(item);
			}else {
				JSONObject obj = array.getJSONObject(i);
				if(i==0)StageTableNo = obj.getIntValue("StageTableNo");
				item.GreenTime = obj.getIntValue("GreenTime");
				item.YellowTime = obj.getIntValue("YellowTime");
				item.RedTime = obj.getIntValue("RedTime");
				item.OptionParam = obj.getString("OptionParam");
				item.setPassPhase(obj.getJSONObject("PassPhase"));
				StageTable.add(item);
			}
		}
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_Jari2007(this, signalIP, 4, 8000);
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
