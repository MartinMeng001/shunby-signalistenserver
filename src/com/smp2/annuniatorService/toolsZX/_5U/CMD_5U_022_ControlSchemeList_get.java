package com.smp2.annuniatorService.toolsZX._5U;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;
import com.smp.common.Common;
import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.serviceImpl.SignalschemeService;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownControlSchemeConfigurationEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
import communicate.ownCommand.ownControlSchemeListEntry;

public class CMD_5U_022_ControlSchemeList_get extends RequestCmdOperationObject {
	public CMD_5U_022_ControlSchemeList_get(ownControlSchemeControlMode _ControlMode) {
		super("GetControlSchemeList", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ControlSchemeList.getIndex());
		SchemeControlMode = _ControlMode.getIndex();
	}
	public CMD_5U_022_ControlSchemeList_get() {
		super("GetControlSchemeList", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.ControlSchemeList.getIndex());
	}

	public int SchemeControlMode = 0;

	protected void jsonobj2params(JSONObject param) {
		SchemeControlMode = param.getIntValue("CTRLMODE");
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
		jsonobj2params(param);
		int sigid = param.getIntValue("SIGID");
		ownControlSchemeListEntry rtn = (ownControlSchemeListEntry) wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn, sigid, param, signalIP, wsClient);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownControlSchemeListEntry rtn1, int id, JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		JSONObject rtnmap = new JSONObject();
		List<Signalscheme> signalschemelist = ResetSchemeAvailable(new SignalschemeService().FindBySingalId(Integer.valueOf(id)));

		
		if (rtn1.getSucceed()) {
			ArrayList<Object> al = new ArrayList<>();
			for (int index = 0; index < rtn1.SchemeCount; index++) {
				Map<String, Object> item = new HashMap<>();
				ownControlSchemeListEntry.ownScheme scheme = (ownControlSchemeListEntry.ownScheme) rtn1.Schemes.get(index);

				Integer schemeindex = GetSchemeIndexByNoAndSource(Integer.valueOf(scheme.SchemeNo), scheme.SchemeControlMode, signalschemelist);
				int schemeDBid = ((Signalscheme) signalschemelist.get(schemeindex)).getSchemeid();
				Integer SchemeNo = Integer.valueOf(scheme.SchemeNo);

				CMD_5U_008_ControlSchemeConfiguration_get schemeGet = new CMD_5U_008_ControlSchemeConfiguration_get(scheme.SchemeControlMode, SchemeNo);
				schemeGet.setData(schemeDBid, id, signalIP, wsClient);
				item.put("index", schemeindex);
				item.put("schemeDBid", schemeDBid);
				item.put("schemeNo", SchemeNo);
				al.add(item);
			}
			rtnmap.put("rows", al.toArray());
			rtnmap.put("success", "ok");
		}else {
			rtnmap.put("success", "");
		}
		
		return rtnmap;
	}

	public ownControlSchemeListEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownControlSchemeListEntry ret = new ownControlSchemeListEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownControlSchemeListEntry(tmp);
			if (ret.getSucceed()) {
				ret.SchemeCount = byteArrayToInt(new byte[] { (byte) (tmp[2] & 0xFF), (byte) (tmp[3] & 0xFF) });
				int i = 4;
				while (i < tmp.length) {
					ownControlSchemeListEntry.ownScheme p = ret.NewScheme();

					p.SchemeNo = (tmp[i] & 0xFF);
					p.SchemeControlMode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode
							.IndexOf(tmp[(i + 1)] & 0xFF);
					ret.Schemes.add(p);
					i += 2;
				}
			}

			return ret;
		}
		return ret;
	}

	private List<Signalscheme> ResetSchemeAvailable(List<Signalscheme> signalschemelist) throws Exception {
		for (int i = 0; i < signalschemelist.size(); i++) {
			((Signalscheme) signalschemelist.get(i)).setavailable("0");
		}
		return signalschemelist;
	}

	private Integer GetSchemeIndexByNoAndSource(Integer schemeno,
			ownControlSchemeConfigurationEntry.ownControlSchemeControlMode Mode, List<Signalscheme> signalschemelist)
			throws Exception {
		Integer index = Integer.valueOf(0);
		for (int i = 0; i < signalschemelist.size(); i++) {
			if (((Signalscheme) signalschemelist.get(i)).getSchemeno() == schemeno) {
				int WriteCode = ((Signalscheme) signalschemelist.get(i)).getWritecode().intValue();
				ownControlSchemeConfigurationEntry.ownControlSchemeControlMode controlmode = ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.None;
				new Common();
				controlmode = WriteCode <= Common.TimingEndNO
						? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Timing
						: controlmode;
				new Common();
				if (WriteCode >= Common.SensingStartNO)
					new Common();
				controlmode = WriteCode <= Common.SensingEndNO
						? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.Sensing
						: controlmode;
				new Common();
				if (WriteCode >= Common.LineCoordinationStartNO)
					new Common();
				controlmode = WriteCode <= Common.LineCoordinationEndNO
						? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordination
						: controlmode;
				new Common();
				if (WriteCode >= Common.RegionalCoordinationStartNO)
					new Common();
				controlmode = WriteCode <= Common.RegionalCoordinationEndNO
						? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.RegionalCoordination
						: controlmode;
				new Common();
				if (WriteCode >= Common.AdaptiveControlStartNO)
					new Common();
				controlmode = WriteCode <= Common.AdaptiveControlEndNO
						? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.AdaptiveControl
						: controlmode;
				new Common();
				if (WriteCode >= Common.LineCoordinationInductionStartNO)
					new Common();
				controlmode = WriteCode <= Common.LineCoordinationInductionEndNO
						? ownControlSchemeConfigurationEntry.ownControlSchemeControlMode.LineCoordinationInduction
						: controlmode;

				if (Mode == controlmode) {
					index = Integer.valueOf(i);
					break;
				}
			}
		}
		return index;
	}
}
