package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTrainPriorityControlEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_037_TrainPriorityControl_get extends RequestCmdOperationObject {
	public CMD_5U_037_TrainPriorityControl_get() {
		super("GetTrainPriorityControl", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.TrainPriorityControl.getIndex());
	}

	public ownTrainPriorityControlEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownTrainPriorityControlEntry ret = new ownTrainPriorityControlEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownTrainPriorityControlEntry(tmp);
			if (ret.getSucceed()) {
				ret.TrainPriorityConfigurationed = BitValue(tmp[2] & 0xFF, 1);
				ret.TrainPriorityEnabled = BitValue(tmp[2] & 0xFF, 2);

				int i = 3;
				while (i < 57) {
					ownTrainPriorityControlEntry.trainScheme s = ret.newtrainScheme();
					s.trainschemeBefore = Integer.valueOf(tmp[i] & 0xFF);
					s.trainschemeIng = Integer.valueOf(tmp[(i + 1)] & 0xFF);
					s.trainschemeAfter = Integer.valueOf(tmp[(i + 2)] & 0xFF);
					ret.trainSchemes.add(s);
					i += 3;
				}
			}
			return ret;
		}
		return ret;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
//		if (param == null)
//			return null;
//		int sigid = param.getIntValue("SIGID");
		ownTrainPriorityControlEntry rtn = (ownTrainPriorityControlEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownTrainPriorityControlEntry rtn)
			throws Exception {
		JSONObject rtnmap = new JSONObject();

		if (rtn.getSucceed()) {
		       rtnmap.put("trainPriorityConfigurationed", Boolean.valueOf(rtn.TrainPriorityConfigurationed));
		       rtnmap.put("TrainPriorityEnabled", Boolean.valueOf(rtn.TrainPriorityEnabled));
		       ArrayList<Object> al = new ArrayList<>();
		       for (int i = 0; i < rtn.trainSchemes.size(); i++) {
		         Map<String, Object> m = new HashMap<>();
		         m.put("trainschemeBefore", ((ownTrainPriorityControlEntry.trainScheme)rtn.trainSchemes.elementAt(i)).trainschemeBefore);
		         m.put("trainschemeIng", ((ownTrainPriorityControlEntry.trainScheme)rtn.trainSchemes.elementAt(i)).trainschemeIng);
		         m.put("trainschemeAfter", ((ownTrainPriorityControlEntry.trainScheme)rtn.trainSchemes.elementAt(i)).trainschemeAfter);
		         al.add(m);
		       }
		 
		       rtnmap.put("rows", al);
		 
		       rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
}
