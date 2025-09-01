package com.smp2.annuniatorService.toolsZX._5U;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Vector;

import com.alibaba.fastjson.JSONObject;
import com.smp.common.TimeHelper;
import com.smp.sysSet.domain.Specialline;
import com.smp.sysSet.domain.Specialservicecontrol;
import com.smp.sysSet.serviceImpl.SpecialLineService;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCenterSecretControlEntry;
import communicate.ownCommand.ownCenterSecretControlEntry.ownSecretRoute;
import communicate.ownCommand.ownCenterSecretControlSetAnswer;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;

public class CMD_5U_012_CenterSecretControl_set extends RequestCmdOperationObject {
	public CMD_5U_012_CenterSecretControl_set(ownCenterSecretControlEntry CenterSecretControl) {
		super("SetCenterSecretControl", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CenterSecretControl.getIndex());
		for (int i = 0; i < CenterSecretControl.Routes.size(); i++) {
			ownSecretRoute sr = CenterSecretControl.Routes.get(i);
			SecretRoute ele = new SecretRoute();
			ele.RouteNo = sr.routeNo;
			ele.RoutePhaseNo = sr.routePhaseNo;
			ele.BeginTime = toDateTimeStr(sr.routeBeginTime);
			ele.EndTime = toDateTimeStr(sr.routeEndTime);
			Routes.add(ele);
		}
	}

	public CMD_5U_012_CenterSecretControl_set() {
		super("SetCenterSecretControl", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CenterSecretControl.getIndex());
	}

	public Vector<SecretRoute> Routes = new Vector<SecretRoute>();

	public ownCommandAnswerBase Parse_set(JSONObject param) throws Exception {
		// byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0,
		// 0,0,0,0,0,0,0,0,0,0,0};
		int len = param.getJSONArray("Bytes").size();
		byte[] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
		return new ownCenterSecretControlSetAnswer(deviceResultBuffer);
	}

	public String toDateTimeStr(int sec) {
		long s = sec * 1000L;
		return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(s));
	}

	public class SecretRoute {
		public int RouteNo;
		public int RoutePhaseNo;
		public String BeginTime;
		public String EndTime;
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		ownCenterSecretControlEntry entry = jsonObj2Entry(param, signalIP, wsClient);
		entry2params(entry);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		// JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	public ownCenterSecretControlEntry jsonObj2Entry(JSONObject param, String signalIP, WebSocketClientStart wsClient)
			throws Exception {
		if (param == null)
			return null;
		int lineid = param.getIntValue("lineid");
		SpecialLineService SpeciallineService = new SpecialLineService();
		// Specialline line = SpeciallineService.FindById(Integer.valueOf(lineid));
		List<Specialservicecontrol> lists = SpeciallineService.FindAllControl(Integer.valueOf(lineid));
		ownCenterSecretControlEntry CenterSecretControl = new ownCenterSecretControlEntry();

		ownCenterSecretControlEntry.ownSecretRoute route = CenterSecretControl.NewRoute();
//	     CMD_5U_001_SignalBaseInformation_get cmd = new CMD_5U_001_SignalBaseInformation_get();
//	     JSONObject gtn = cmd.setData(param, signalIP, wsClient);
//	     if(gtn==null) return null;
//	 
//	       if ((gtn.RouteCount == this.configuredMaxSecretPhaseCount.intValue()) && (this.configuredMaxSecretPhaseCount.intValue() != 0)) {
//	         this.signal.deleteCenterSecretControl(((ownCenterSecretControlEntry.ownSecretRoute)gtn.Routes.get(0)).routeNo);
//	       }
		for (int i = 0; i < lists.size(); i++) {
			route.routeNo = i;
			route.routePhaseNo = ((Specialservicecontrol) lists.get(i)).getPrephaseno().shortValue();
			route.routeBeginTime = (int) TimeHelper
					.SignalDateInterval(((Specialservicecontrol) lists.get(i)).getPrephasetime());
			route.routeEndTime = (int) TimeHelper
					.SignalDateInterval(((Specialservicecontrol) lists.get(i)).getPrephaseclosetime());

			CenterSecretControl.Routes.add(route);

		}
		CenterSecretControl.RouteCount = lists.size();
		return CenterSecretControl;
	}

	protected void entry2params(ownCenterSecretControlEntry entry) {
		for (int i = 0; i < entry.Routes.size(); i++) {
			ownSecretRoute sr = entry.Routes.get(i);
			SecretRoute ele = new SecretRoute();
			ele.RouteNo = sr.routeNo;
			ele.RoutePhaseNo = sr.routePhaseNo;
			ele.BeginTime = toDateTimeStr(sr.routeBeginTime);
			ele.EndTime = toDateTimeStr(sr.routeEndTime);
			Routes.add(ele);
		}
	}
}
