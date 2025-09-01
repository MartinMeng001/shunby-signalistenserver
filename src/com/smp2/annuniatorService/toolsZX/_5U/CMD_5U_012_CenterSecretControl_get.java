package com.smp2.annuniatorService.toolsZX._5U;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.common.TimeHelper;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCenterSecretControlEntry;
import communicate.ownCommand.ownCommandBase;

public class CMD_5U_012_CenterSecretControl_get extends RequestCmdOperationObject {
	public CMD_5U_012_CenterSecretControl_get(int QueryCount, int[] RouteNo) {
		super("GetCenterSecretControl", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CenterSecretControl.getIndex());
		for (int i = 0; i < QueryCount; i++) {
			RouteNoArray.add(RouteNo[i]);
		}
	}
	public CMD_5U_012_CenterSecretControl_get() {
		super("GetCenterSecretControl", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CenterSecretControl.getIndex());
	}
	public ArrayList<Integer> RouteNoArray = new ArrayList<Integer>();// 长度=0 表示查询所有

	public ownCenterSecretControlEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownCenterSecretControlEntry ret = new ownCenterSecretControlEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownCenterSecretControlEntry(tmp);
			if (ret.getSucceed()) {
				ret.RouteCount = (tmp[2] & 0xFF);
				int i = 3;
				while (i < tmp.length) {
					ownCenterSecretControlEntry.ownSecretRoute p = ret.NewRoute();

					p.routeNo = (tmp[i] & 0xFF);
					p.routePhaseNo = (tmp[(i + 1)] & 0xFF);
					p.routeBeginTime = byteArrayToInt(
							new byte[] { tmp[(i + 2)], tmp[(i + 3)], tmp[(i + 4)], tmp[(i + 5)] });
					p.routeEndTime = byteArrayToInt(
							new byte[] { tmp[(i + 6)], tmp[(i + 7)], tmp[(i + 8)], tmp[(i + 9)] });

					ret.Routes.add(p);
					i += 10;
				}
			}

			return ret;
		}
		return ret;
	}
	
	public JSONObject entry2JsonObj(ownCenterSecretControlEntry rtn) throws Exception{
		JSONObject rtnmap = new JSONObject();
		ArrayList<Map<String, Object>> al = new ArrayList<>();
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		if(rtn.getSucceed())
		{
			for (int i = 0; i < rtn.RouteCount; i++) 
			{
					Map<String, Object> m = new HashMap<>();
					m.put("routeNo", rtn.Routes.get(i).routeNo);
					m.put("routePhaseNo", rtn.Routes.get(i).routePhaseNo);
					m.put("routeBeginTime", format.format(TimeHelper.SignalDateEx(rtn.Routes.get(i).routeBeginTime)));
					m.put("routeEndTime", format.format(TimeHelper.SignalDateEx(rtn.Routes.get(i).routeEndTime)));
					al.add(m);
			}
			rtnmap.put("success", "ok");
		}else{
			rtnmap.put("success", "");
		}
		rtnmap.put("total", al.size());
		rtnmap.put("rows", al);
		return rtnmap;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
//		if(param==null) return null;
//		JSONArray array = param.getJSONArray("rows");
//		for (int i = 0; i < array.size(); i++) {
//			RouteNoArray.add(array.getInteger(i));
//		}
		ownCenterSecretControlEntry rtn = (ownCenterSecretControlEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
