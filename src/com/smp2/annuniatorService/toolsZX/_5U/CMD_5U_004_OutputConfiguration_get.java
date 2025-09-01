package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signallights;
import com.smp.sysSet.serviceImpl.SignallightsService;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownOutputConfigurationEntry;

public class CMD_5U_004_OutputConfiguration_get extends RequestCmdOperationObject {
	public CMD_5U_004_OutputConfiguration_get() {
		super("GetOutputConfiguration", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.OutputConfiguration.getIndex());
	}

	private void resetlight(Signallights model, String direction, String light) {
		model.setDirection(light.equals("0") ? "" : direction);
		model.setLights(light.equals("0") ? "" : light);
		model.setAvailable(light.equals("0") ? "0" : "1");
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		int sigid = param.getIntValue("SIGID");
		ownOutputConfigurationEntry rtn = (ownOutputConfigurationEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn, sigid);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownOutputConfigurationEntry rtn, int sigid) throws Exception {
		JSONObject ret = new JSONObject();
		boolean personlight = false;
		if (rtn.getSucceed()) {
			List<Signallights> modellist = new SignallightsService().FindBySingalId(Integer.valueOf(sigid));
			for (int i = 0; i < 32; i++) {
				((Signallights) modellist.get(i)).setDirection("");
				((Signallights) modellist.get(i)).setLights("");
				((Signallights) modellist.get(i)).setAvailable("0");
			}
			String direction = "1";
			resetlight((Signallights) modellist.get(0), direction, String.valueOf(rtn.NorthPassage1.getIndex()));
			resetlight((Signallights) modellist.get(1), direction, String.valueOf(rtn.NorthPassage2.getIndex()));
			resetlight((Signallights) modellist.get(2), direction, String.valueOf(rtn.NorthPassage3.getIndex()));
			resetlight((Signallights) modellist.get(3), direction, String.valueOf(rtn.NorthPassage4.getIndex()));
			resetlight((Signallights) modellist.get(4), direction, String.valueOf(rtn.NorthPassage5.getIndex()));
			resetlight((Signallights) modellist.get(5), direction, String.valueOf(rtn.NorthPassage6.getIndex()));
			resetlight((Signallights) modellist.get(6), direction, String.valueOf(rtn.NorthPassage7.getIndex()));
			resetlight((Signallights) modellist.get(7), direction, String.valueOf(rtn.NorthPassage8.getIndex()));
			
			direction = "4";
			resetlight((Signallights) modellist.get(8), direction, String.valueOf(rtn.EastPassage1.getIndex()));
			resetlight((Signallights) modellist.get(9), direction, String.valueOf(rtn.EastPassage2.getIndex()));
			resetlight((Signallights) modellist.get(10), direction, String.valueOf(rtn.EastPassage3.getIndex()));
			resetlight((Signallights) modellist.get(11), direction, String.valueOf(rtn.EastPassage4.getIndex()));
			resetlight((Signallights) modellist.get(12), direction, String.valueOf(rtn.EastPassage5.getIndex()));
			resetlight((Signallights) modellist.get(13), direction, String.valueOf(rtn.EastPassage6.getIndex()));
			resetlight((Signallights) modellist.get(14), direction, String.valueOf(rtn.EastPassage7.getIndex()));
			resetlight((Signallights) modellist.get(15), direction, String.valueOf(rtn.EastPassage8.getIndex()));

			direction = "7";
			resetlight((Signallights) modellist.get(16), direction, String.valueOf(rtn.SouthPassage1.getIndex()));
			resetlight((Signallights) modellist.get(17), direction, String.valueOf(rtn.SouthPassage2.getIndex()));
			resetlight((Signallights) modellist.get(18), direction, String.valueOf(rtn.SouthPassage3.getIndex()));
			resetlight((Signallights) modellist.get(19), direction, String.valueOf(rtn.SouthPassage4.getIndex()));
			resetlight((Signallights) modellist.get(20), direction, String.valueOf(rtn.SouthPassage5.getIndex()));
			resetlight((Signallights) modellist.get(21), direction, String.valueOf(rtn.SouthPassage6.getIndex()));
			resetlight((Signallights) modellist.get(22), direction, String.valueOf(rtn.SouthPassage7.getIndex()));
			resetlight((Signallights) modellist.get(23), direction, String.valueOf(rtn.SouthPassage8.getIndex()));

			direction = "A";
			resetlight((Signallights) modellist.get(24), direction, String.valueOf(rtn.WestPassage1.getIndex()));
			resetlight((Signallights) modellist.get(25), direction, String.valueOf(rtn.WestPassage2.getIndex()));
			resetlight((Signallights) modellist.get(26), direction, String.valueOf(rtn.WestPassage3.getIndex()));
			resetlight((Signallights) modellist.get(27), direction, String.valueOf(rtn.WestPassage4.getIndex()));
			resetlight((Signallights) modellist.get(28), direction, String.valueOf(rtn.WestPassage5.getIndex()));
			resetlight((Signallights) modellist.get(29), direction, String.valueOf(rtn.WestPassage6.getIndex()));
			resetlight((Signallights) modellist.get(30), direction, String.valueOf(rtn.WestPassage7.getIndex()));
			resetlight((Signallights) modellist.get(31), direction, String.valueOf(rtn.WestPassage8.getIndex()));

			ArrayList<Object> al = new ArrayList<>();
			Map<String, Object> rtnmap = new HashMap<>();
			for (int i = 0; i < modellist.size(); i++) {
				Map<String, Object> m = new HashMap<>();
				m.put("itemid", Long.valueOf(((Signallights) modellist.get(i)).getItemid()));
				m.put("code", ((Signallights) modellist.get(i)).getCode() == null ? ""
						: ((Signallights) modellist.get(i)).getCode());
				m.put("seq", ((Signallights) modellist.get(i)).getSeq() == null ? ""
						: ((Signallights) modellist.get(i)).getSeq());
				m.put("lights", ((Signallights) modellist.get(i)).getLights() == null ? ""
						: ((Signallights) modellist.get(i)).getLights());
				m.put("direction", ((Signallights) modellist.get(i)).getDirection() == null ? ""
						: ((Signallights) modellist.get(i)).getDirection());
				m.put("haswrite", ((Signallights) modellist.get(i)).getHaswrite() == null ? ""
						: ((Signallights) modellist.get(i)).getHaswrite());
				m.put("available", ((Signallights) modellist.get(i)).getAvailable() == null ? ""
						: ((Signallights) modellist.get(i)).getAvailable());
				if(personlight == false) {
					if("4".equals(((Signallights) modellist.get(i)).getLights()))personlight = true;
				}
				al.add(m);
			}
			if(personlight)rtnmap.put("haveperson", "1");
			else rtnmap.put("haveperson", "0");
			rtnmap.put("total", Integer.valueOf(al.size()));
			rtnmap.put("rows", al);

			ret.putAll(rtnmap);
			ret.put("success", "ok");
		} else {

			ret.put("success", "");
		}
		return ret;
	}

	public ownOutputConfigurationEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownOutputConfigurationEntry ret = new ownOutputConfigurationEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownOutputConfigurationEntry(tmp);
			if (ret.getSucceed()) {
				ret.NorthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[2] & 0xFF);
				ret.NorthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[3] & 0xFF);
				ret.NorthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[4] & 0xFF);
				ret.NorthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[5] & 0xFF);
				ret.NorthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[6] & 0xFF);
				ret.NorthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[7] & 0xFF);
				ret.NorthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[8] & 0xFF);
				ret.NorthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[9] & 0xFF);

				ret.EastPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[10] & 0xFF);
				ret.EastPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[11] & 0xFF);
				ret.EastPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[12] & 0xFF);
				ret.EastPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[13] & 0xFF);
				ret.EastPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[14] & 0xFF);
				ret.EastPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[15] & 0xFF);
				ret.EastPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[16] & 0xFF);
				ret.EastPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[17] & 0xFF);

				ret.SouthPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[18] & 0xFF);
				ret.SouthPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[19] & 0xFF);
				ret.SouthPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[20] & 0xFF);
				ret.SouthPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[21] & 0xFF);
				ret.SouthPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[22] & 0xFF);
				ret.SouthPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[23] & 0xFF);
				ret.SouthPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[24] & 0xFF);
				ret.SouthPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[25] & 0xFF);

				ret.WestPassage1 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[26] & 0xFF);
				ret.WestPassage2 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[27] & 0xFF);
				ret.WestPassage3 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[28] & 0xFF);
				ret.WestPassage4 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[29] & 0xFF);
				ret.WestPassage5 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[30] & 0xFF);
				ret.WestPassage6 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[31] & 0xFF);
				ret.WestPassage7 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[32] & 0xFF);
				ret.WestPassage8 = ownOutputConfigurationEntry.ownDirectionMode.IndexOf(tmp[33] & 0xFF);
			}

			return ret;
		}
		return ret;
	}
}
