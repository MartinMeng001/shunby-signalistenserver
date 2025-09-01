package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownConflictRulesEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_024_ConflictRules_get extends RequestCmdOperationObject {
	public CMD_5U_024_ConflictRules_get() {
		super("GetConflictRules", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ConflictRules.getIndex());
	}

	public ownConflictRulesEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownConflictRulesEntry ret = new ownConflictRulesEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownConflictRulesEntry(tmp);
			if (ret.getSucceed()) {
				for (int i = 2; i < tmp.length; i++) {
					ownConflictRulesEntry.Direction tmpMasterDirection = ownConflictRulesEntry.Direction
							.IndexOf((i - 2) / 32);
					ownConflictRulesEntry.Lanes tmpMasterLights = ownConflictRulesEntry.Lanes.IndexOf((i - 2) % 32 / 4);
					ownConflictRulesEntry.Direction tmpValidDirection = ownConflictRulesEntry.Direction
							.IndexOf((i - 2) % 4);
					byte tmpbyte = (byte) (tmp[i] & 0xFF);

					for (int j = 1; j <= 8; j++) {
						boolean flag = BitValue(tmpbyte, j);
						if (flag) {
							ownConflictRulesEntry.ConflicRule t = ret.NewConflicRule();
							t.MasterDirection = tmpMasterDirection;
							t.MasterLight = tmpMasterLights;
							t.ValidDirection = tmpValidDirection;
							t.ValidLight = ownConflictRulesEntry.Lanes.IndexOf(j - 1);
							ret.ConflicRules.add(t);
						}
					}
				}
			}
			return ret;
		}
		return ret;
	}

	public JSONObject entry2JsonObj(ownConflictRulesEntry rtn, int id) throws Exception {
		JSONObject rtnmap = new JSONObject();
		ArrayList<Object> al = new ArrayList<>();
		if (rtn.getSucceed()) {
			// List<Signallights> arrlist = new
			// SignallightsService().FindBySingalId(Integer.valueOf(id));
			for (int i = 0; i < rtn.ConflicRules.size(); i++) {
				String mDirection = "1";
				mDirection = ((ownConflictRulesEntry.ConflicRule) rtn.ConflicRules
						.get(i)).MasterDirection == ownConflictRulesEntry.Direction.North ? "1" : mDirection;
				mDirection = ((ownConflictRulesEntry.ConflicRule) rtn.ConflicRules
						.get(i)).MasterDirection == ownConflictRulesEntry.Direction.East ? "4" : mDirection;
				mDirection = ((ownConflictRulesEntry.ConflicRule) rtn.ConflicRules
						.get(i)).MasterDirection == ownConflictRulesEntry.Direction.South ? "7" : mDirection;
				mDirection = ((ownConflictRulesEntry.ConflicRule) rtn.ConflicRules
						.get(i)).MasterDirection == ownConflictRulesEntry.Direction.West ? "A" : mDirection;

				String vDirection = "1";
				vDirection = ((ownConflictRulesEntry.ConflicRule) rtn.ConflicRules
						.get(i)).ValidDirection == ownConflictRulesEntry.Direction.North ? "1" : vDirection;
				vDirection = ((ownConflictRulesEntry.ConflicRule) rtn.ConflicRules
						.get(i)).ValidDirection == ownConflictRulesEntry.Direction.East ? "4" : vDirection;
				vDirection = ((ownConflictRulesEntry.ConflicRule) rtn.ConflicRules
						.get(i)).ValidDirection == ownConflictRulesEntry.Direction.South ? "7" : vDirection;
				vDirection = ((ownConflictRulesEntry.ConflicRule) rtn.ConflicRules
						.get(i)).ValidDirection == ownConflictRulesEntry.Direction.West ? "A" : vDirection;

				Integer mlane = Integer
						.valueOf(((ownConflictRulesEntry.ConflicRule) rtn.ConflicRules.get(i)).MasterLight.getIndex());
				Integer vlane = Integer
						.valueOf(((ownConflictRulesEntry.ConflicRule) rtn.ConflicRules.get(i)).ValidLight.getIndex());
				String mlaneno = "";
				String vlaneno = "";

				mlaneno = mDirection.equals("1") ? String.valueOf(mlane.intValue() + 1) : mlaneno;// ((Signallights)arrlist.get(mlane.intValue())).getLights()
				mlaneno = mDirection.equals("4") ? String.valueOf(mlane.intValue() + 9) : mlaneno;// ((Signallights)arrlist.get(mlane.intValue()
																									// + 8)).getLights()
				mlaneno = mDirection.equals("7") ? String.valueOf(mlane.intValue() + 17) : mlaneno;// ((Signallights)arrlist.get(mlane.intValue()
																									// +
																									// 16)).getLights()
				mlaneno = mDirection.equals("A") ? String.valueOf(mlane.intValue() + 25) : mlaneno;// ((Signallights)arrlist.get(mlane.intValue()
																									// +
																									// 24)).getLights()

				vlaneno = vDirection.equals("1") ? String.valueOf(vlane.intValue() + 1) : vlaneno;// ((Signallights)arrlist.get(vlane.intValue())).getLights()
				vlaneno = vDirection.equals("4") ? String.valueOf(vlane.intValue() + 9) : vlaneno;// ((Signallights)arrlist.get(vlane.intValue()
																									// + 8)).getLights()
				vlaneno = vDirection.equals("7") ? String.valueOf(vlane.intValue() + 17) : vlaneno;// ((Signallights)arrlist.get(vlane.intValue()
																									// +
																									// 16)).getLights()
				vlaneno = vDirection.equals("A") ? String.valueOf(vlane.intValue() + 25) : vlaneno;// ((Signallights)arrlist.get(vlane.intValue()
																									// +
																									// 24)).getLights()

				Map<String, Object> m = new HashMap<>();
				m.put("itemid", "''");
				m.put("lights", mlaneno == null ? "" : mlaneno);
				m.put("direction", mDirection == null ? "" : mDirection);
				m.put("validlights", vlaneno == null ? "" : vlaneno);
				m.put("validdirection", vDirection == null ? "" : vDirection);

				m.put("haswrite", "1");

				al.add(m);
			}

			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		rtnmap.put("total", Integer.valueOf(rtn.ConflicRules.size()));
		rtnmap.put("rows", al);
		return rtnmap;
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
		int sigid = param.getIntValue("SIGID");
		ownConflictRulesEntry rtn = (ownConflictRulesEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn, sigid);
		return rtnmap;
	}
}
