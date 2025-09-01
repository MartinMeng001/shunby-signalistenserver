package com.smp2.annuniatorService.toolsZX._5U;

import java.util.List;

import org.apache.struts2.ServletActionContext;

import com.alibaba.fastjson.JSONObject;
import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.serviceImpl.SignalschemeService;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownControlSchemeConfigurationEntry;
import communicate.ownCommand.ownCurrentControlSchemeEntry;

public class CMD_5U_007_CurrentControlScheme_get extends RequestCmdOperationObject {
	public CMD_5U_007_CurrentControlScheme_get() {
		super("GetCurrentControlScheme", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.CurrentControlScheme.getIndex());
	}

	protected int getSchemeIdStartIndex2(int sigid, int mode) {
		int id = sigid;	//Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
		if (mode == 8)
			return 449;
		if (mode == 9)
			return 450;
		try {
			List<Signalscheme> schemes = new SignalschemeService().findModeHeaderIndex(id);

			if (schemes != null) {
				for (int i = 0; i < schemes.size(); i++) {
					Signalscheme signalscheme = schemes.get(i);
					if (mode == signalscheme.getControlmode())
						return signalscheme.getSchemeid();
				}

			}
		} catch (Exception e) {
			System.out.println("getSchemeIdStartIndex2 exception:" + e.toString());
		}

		return 0;
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		int sigid = param.getIntValue("SIGID");
		int mode = param.getIntValue("mode");
		//ownCurrentControlSchemeEntry rtn = (ownCurrentControlSchemeEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1,
		//		5000);
		JSONObject rtnmap1 = wsClient.getCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		ownCurrentControlSchemeEntry rtn = Parse_get(rtnmap1);
		if(rtn==null) {	
			return null;
		}else if(rtn.retry==1) {// 数据有错误重试一次
			rtnmap1 = wsClient.getCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
			rtn = Parse_get(rtnmap1);
			if(rtn == null)return null;
		}
		JSONObject rtnmap = this.entry2JsonObj(rtn, sigid, mode, signalIP, wsClient);
		rtnmap.put("resultA", rtnmap1);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownCurrentControlSchemeEntry rtn, int sigid, int mode, String signalIP, WebSocketClientStart wsClient) throws Exception {
		JSONObject jsonobj = new JSONObject();
		if (rtn.getSucceed()) {
//			if (Integer.valueOf(rtn.DailyPlanNo) == 0) {
//				jsonobj.put("dayplanno", "--");
//				jsonobj.put("schemeno", "--");
//				jsonobj.put("phaseno", "--");
//				jsonobj.put("modeno", "--");
//				jsonobj.put("phasenums", "--");
//				jsonobj.put("dayplannums", "--");
//				jsonobj.put("schedulemode", "--");
//				jsonobj.put("dayplancur", "--");
//				jsonobj.put("prior", "--");
//			} else {
				jsonobj.put("dayplanno", Integer.valueOf(rtn.DailyPlanNo));
				jsonobj.put("schemeno", Integer.valueOf(rtn.CurrentSchemeNo));
				jsonobj.put("phaseno", Integer.valueOf(rtn.CurrentPhaseNo));
				jsonobj.put("modeno", Integer.valueOf(rtn.CurrentControlMode.getIndex()));
				jsonobj.put("phasenums", Integer.valueOf(rtn.PhaseNums));
				jsonobj.put("dayplannums", Integer.valueOf(rtn.DayPlanNums));
				jsonobj.put("schedulemode", Integer.valueOf(rtn.SchemduleMode));
				jsonobj.put("dayplancur", Integer.valueOf(rtn.DayPlanCur));
				jsonobj.put("prior", Integer.valueOf(rtn.CurrentControlPrioity.getIndex()));
//			}
			ownControlSchemeConfigurationEntry.ownControlSchemeControlMode QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(0);
			if (rtn.CurrentControlMode.getPriority() == 1) {
				int curMode = rtn.CurrentControlMode.getIndex();
				int schemeidBeginIndex = 0;
				if (curMode == 6)
					schemeidBeginIndex = getSchemeIdStartIndex2(sigid, 8); // 灭灯
				else if (curMode == 7)
					schemeidBeginIndex = getSchemeIdStartIndex2(sigid, 9); // 黄闪
				else if (curMode == 8)
					schemeidBeginIndex = getSchemeIdStartIndex2(sigid, 0); // 全红
				else if (curMode == 9)
					schemeidBeginIndex = getSchemeIdStartIndex2(sigid, 6); // 区域协调
				else
					schemeidBeginIndex = getSchemeIdStartIndex2(sigid, curMode);
				jsonobj.put("schemeidFrom", schemeidBeginIndex);
				switch (rtn.CurrentControlMode.getIndex()) {
				case 0:
					jsonobj.put("mode", "退出");
					break;
				case 1:
					jsonobj.put("mode", "定时");
					QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(1);
					break;
				case 2:
					jsonobj.put("mode", "感应");
					QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(2);
					break;
				case 3:
					jsonobj.put("mode", "绿波带");
					QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(3);
					break;
				case 4:
					jsonobj.put("mode", "区域协调");
					QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(4);
					break;
				case 5:
					jsonobj.put("mode", "自适应");
					QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(5);
					break;
				case 6:
					jsonobj.put("mode", "灭灯");
					break;
				case 7:
					jsonobj.put("mode", "黄闪控制");
					break;
				case 8:
					jsonobj.put("mode", "全红控制");
					break;
				case 9:
					jsonobj.put("mode", "线协调感应");
					QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(6);
					break;
				default:
					jsonobj.put("mode", "");
					break;
				}

			} else if (rtn.CurrentControlMode.getPriority() == 4)
				jsonobj.put("mode", "本地控制");
			else if (rtn.CurrentControlMode.getPriority() == 2) {
				jsonobj.put("mode", "中心控制");
				System.out.println("中心控制 index="+rtn.CurrentControlMode.getIndex());
				switch (rtn.CurrentControlMode.getIndex()) {
				case 6:
					QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(1);
					break;
				case 7:
					QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(2);
					break;
				case 8:
					QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(3);
					break;
				case 9:
					QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(4);
					break;
				case 10:
					QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(5);
					break;
				case 11:
					QueryMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.IndexOf(6);
				break;
				}
			}
			else if (rtn.CurrentControlMode.getPriority() == 3) {
				jsonobj.put("mode", "优先信号");
			}

			
			// System.out.printf("QueryMode:%d\r\n", rtn.CurrentControlMode.getIndex());
			
			if (mode == 1) {
				System.out.println("QueryMode="+QueryMode.name()+ " CurrentSchemeNo="+rtn.CurrentSchemeNo);
				CMD_5U_008_ControlSchemeConfiguration_get rtn2 = new CMD_5U_008_ControlSchemeConfiguration_get(QueryMode, rtn.CurrentSchemeNo);
				JSONObject objitem = rtn2.setData(signalIP, wsClient);
				jsonobj.put("mp", objitem);
			}else {
				JSONObject rtnmap = new JSONObject();
				rtnmap.put("PhaseGreenTime", "");
				rtnmap.put("GreenFlashTime", "");
				rtnmap.put("YellowTime", "");
				rtnmap.put("YellowFlashTime", "");
				rtnmap.put("ExtinguishedYellow", "");
				rtnmap.put("PedestrianGreenFlashTime", "");
				rtnmap.put("PedestrianEarlyTime", "");
				rtnmap.put("PedestrianSlowTime", "");
				rtnmap.put("PedestrianGreenTime", "");
				rtnmap.put("PhaseDifference", "");
				rtnmap.put("cycle", 0);
				rtnmap.put("mincycle", 0);
				rtnmap.put("maxcycle", 0);
				jsonobj.put("mp", rtnmap);
			}
			jsonobj.put("success", "ok");
		} else {
			jsonobj.put("success", "");
		}
		return jsonobj;
	}

	public ownCurrentControlSchemeEntry Parse_get(JSONObject param) throws Exception {
		//System.out.println("ownCurrentControlScheme JSONObject = "+param.toJSONString());
		try {
			byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
			ownCurrentControlSchemeEntry ret = new ownCurrentControlSchemeEntry(deviceResultBuffer);
			if (param != null && param.getJSONArray("Bytes") != null) {
				byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
				ret = new ownCurrentControlSchemeEntry(tmp);
				if (ret.getSucceed()) {
					ret.DailyPlanNo = (tmp[2] & 0xFF);
					ret.CurrentControlPrioity = ownCurrentControlSchemeEntry.ownControlPriority.IndexOf(tmp[3] & 0xFF);
					ret.CurrentControlMode = ownCurrentControlSchemeEntry.ownControlMode
							.IndexOf(ret.CurrentControlPrioity.getIndex(), tmp[4] & 0xFF);
					ret.CurrentSchemeNo = (tmp[5] & 0xFF);
					if (tmp.length >= 7) {
						ret.CurrentPhaseNo = (tmp[6] & 0xFF);
						ret.DayPlanNums = (tmp[8] & 0xFF);
						ret.PhaseNums = (tmp[7] & 0xFF);
						ret.SchemduleMode = (tmp[9] & 0xFF);
						ret.DayPlanCur = (tmp[10] & 0xFF);
						// 检查方案有效性
						int maxlen = 0;
						switch(ret.CurrentControlMode.getIndex()) {
						case 1: maxlen = 5+19*ret.PhaseNums; break;
						case 2: maxlen = 5+25*ret.PhaseNums; break;
						case 3:  maxlen = 5+21*ret.PhaseNums; break;
						}
						if(maxlen > 0) {
							if(maxlen != tmp.length) ret.retry = 1;
						}
					}
				}
	
				return ret;
			}
			return ret;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public JSONObject Parse_get1(JSONObject param) throws Exception {
		return param;
//		System.out.println("ownCurrentControlScheme JSONObject = "+param.toJSONString());
//		ownCurrentControlSchemeEntry rtn = Parse_get(param);
//		JSONObject rtnmap = this.entry2JsonObj(rtn, sigid, mode, signalIP, wsClient);
//		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
//		ownCurrentControlSchemeEntry ret = new ownCurrentControlSchemeEntry(deviceResultBuffer);
//		if (param != null && param.getJSONArray("Bytes") != null) {
//			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
//			ret = new ownCurrentControlSchemeEntry(tmp);
//			if (ret.getSucceed()) {
//				ret.DailyPlanNo = (tmp[2] & 0xFF);
//				ret.CurrentControlPrioity = ownCurrentControlSchemeEntry.ownControlPriority.IndexOf(tmp[3] & 0xFF);
//				ret.CurrentControlMode = ownCurrentControlSchemeEntry.ownControlMode
//						.IndexOf(ret.CurrentControlPrioity.getIndex(), tmp[4] & 0xFF);
//				ret.CurrentSchemeNo = (tmp[5] & 0xFF);
//				if (tmp.length >= 7) {
//					ret.CurrentPhaseNo = (tmp[6] & 0xFF);
//					ret.DayPlanNums = (tmp[8] & 0xFF);
//					ret.PhaseNums = (tmp[7] & 0xFF);
//					ret.SchemduleMode = (tmp[9] & 0xFF);
//					ret.DayPlanCur = (tmp[10] & 0xFF);
//				}
//			}
//
//			return ret;
//		}
//		return ret;
	}
}
