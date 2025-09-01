package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownConflictRulesEntry;
import communicate.ownCommand.ownConflictRulesSetAnswer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_024_ConflictRules_set extends RequestCmdOperationObject {
	public CMD_5U_024_ConflictRules_set(ownConflictRulesEntry entry) {
		super("SetConflictRules",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ConflictRules.getIndex());
		
		try {
			for (int i = 0; i < 128; i++) {
				ownConflictRulesEntry.Direction tmpMasterDirection = ownConflictRulesEntry.Direction.IndexOf(i / 32);
				ownConflictRulesEntry.Lanes tmpMasterLights = ownConflictRulesEntry.Lanes.IndexOf(i % 32 / 4);
				ownConflictRulesEntry.Direction tmpValidDirection = ownConflictRulesEntry.Direction.IndexOf(i % 4);

				for (int j = 1; j <= 8; j++) {
					ownConflictRulesEntry.Lanes tmpValidLights = ownConflictRulesEntry.Lanes.IndexOf(j - 1);
					if (entry.IndexOf(tmpMasterDirection, tmpMasterLights, tmpValidDirection, tmpValidLights) >= 0) {
						ConflictRule_5U r = new ConflictRule_5U();
						r.MasterDirection = tmpMasterDirection.toString();
						r.MasterLane = tmpMasterLights.toString();
						r.ValidDirection = tmpValidDirection.toString();
						r.ValidLane = tmpValidLights.toString();
						ConflictRules.add(r);
					}
				}
			}
		} catch (Exception e) {

		}
	}
	public CMD_5U_024_ConflictRules_set() {
		super("SetConflictRules",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ConflictRules.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownConflictRulesEntry entry = jsonObj2Entry(param);
		entry2params(entry);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}	
	public ownConflictRulesEntry jsonObj2Entry(JSONObject param) throws Exception {
		JSONArray array = param.getJSONArray("signallithts");
		ownConflictRulesEntry ConflictRulesEntry = new ownConflictRulesEntry(new byte[] { 4 });
		for (Iterator<Object> iter = array.iterator(); iter.hasNext(); ) {
			JSONObject jsonObject = (JSONObject)iter.next();
		       ownConflictRulesEntry.ConflicRule e = ConflictRulesEntry.NewConflicRule();

		       ownConflictRulesEntry.Direction mdirection = ownConflictRulesEntry.Direction.North;
		       mdirection = jsonObject.getString("direction").equals("1") ? ownConflictRulesEntry.Direction.North : mdirection;
		       mdirection = jsonObject.getString("direction").equals("4") ? ownConflictRulesEntry.Direction.East : mdirection;
		       mdirection = jsonObject.getString("direction").equals("7") ? ownConflictRulesEntry.Direction.South : mdirection;
		       mdirection = jsonObject.getString("direction").equals("A") ? ownConflictRulesEntry.Direction.West : mdirection;
		 
		       ownConflictRulesEntry.Direction vdirection = ownConflictRulesEntry.Direction.North;
		       vdirection = jsonObject.getString("validdirection").equals("1") ? ownConflictRulesEntry.Direction.North : vdirection;
		       vdirection = jsonObject.getString("validdirection").equals("4") ? ownConflictRulesEntry.Direction.East : vdirection;
		       vdirection = jsonObject.getString("validdirection").equals("7") ? ownConflictRulesEntry.Direction.South : vdirection;
		       vdirection = jsonObject.getString("validdirection").equals("A") ? ownConflictRulesEntry.Direction.West : vdirection;
		 
		       ownConflictRulesEntry.Lanes mlane = ownConflictRulesEntry.Lanes.LaneOne;
		       mlane = mdirection == ownConflictRulesEntry.Direction.North ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getIntValue("lightno") - 1) : mlane;
		       mlane = mdirection == ownConflictRulesEntry.Direction.East ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getIntValue("lightno") - 9) : mlane;
		       mlane = mdirection == ownConflictRulesEntry.Direction.South ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getIntValue("lightno") - 17) : mlane;
		       mlane = mdirection == ownConflictRulesEntry.Direction.West ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getIntValue("lightno") - 25) : mlane;
		 
		       ownConflictRulesEntry.Lanes vlane = ownConflictRulesEntry.Lanes.LaneOne;
		       vlane = vdirection == ownConflictRulesEntry.Direction.North ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getIntValue("vlightno") - 1) : vlane;
		       vlane = vdirection == ownConflictRulesEntry.Direction.East ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getIntValue("vlightno") - 9) : vlane;
		       vlane = vdirection == ownConflictRulesEntry.Direction.South ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getIntValue("vlightno") - 17) : vlane;
		       vlane = vdirection == ownConflictRulesEntry.Direction.West ? ownConflictRulesEntry.Lanes.IndexOf(jsonObject.getIntValue("vlightno") - 25) : vlane;
		 
		       e.MasterDirection = mdirection;
		       e.ValidDirection = vdirection;
		       e.MasterLight = mlane;
		       e.ValidLight = vlane;
		 
		       ConflictRulesEntry.ConflicRules.add(e);
		}
		return ConflictRulesEntry;
	}
	protected void entry2params(ownConflictRulesEntry entry) {
		try {
			for (int i = 0; i < 128; i++) {
				ownConflictRulesEntry.Direction tmpMasterDirection = ownConflictRulesEntry.Direction.IndexOf(i / 32);
				ownConflictRulesEntry.Lanes tmpMasterLights = ownConflictRulesEntry.Lanes.IndexOf(i % 32 / 4);
				ownConflictRulesEntry.Direction tmpValidDirection = ownConflictRulesEntry.Direction.IndexOf(i % 4);

				for (int j = 1; j <= 8; j++) {
					ownConflictRulesEntry.Lanes tmpValidLights = ownConflictRulesEntry.Lanes.IndexOf(j - 1);
					if (entry.IndexOf(tmpMasterDirection, tmpMasterLights, tmpValidDirection, tmpValidLights) >= 0) {
						ConflictRule_5U r = new ConflictRule_5U();
						r.MasterDirection = tmpMasterDirection.toString();
						r.MasterLane = tmpMasterLights.toString();
						r.ValidDirection = tmpValidDirection.toString();
						r.ValidLane = tmpValidLights.toString();
						ConflictRules.add(r);
					}
				}
			}
		} catch (Exception e) {

		}
	}
	public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownConflictRulesSetAnswer(deviceResultBuffer);
	}
	public JSONObject Parse_set1(JSONObject params) throws Exception{
		ownCommandAnswerBase ret = Parse_set(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	
	public Vector<ConflictRule_5U> ConflictRules = new Vector<ConflictRule_5U>();
	
	public class ConflictRule_5U
    {
        public String MasterDirection;
        public String MasterLane;
        public String ValidDirection;
        public String ValidLane;
    }
}
