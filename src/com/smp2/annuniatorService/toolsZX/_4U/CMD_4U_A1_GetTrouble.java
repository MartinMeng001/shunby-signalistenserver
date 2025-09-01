package com.smp2.annuniatorService.toolsZX._4U;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;

import org.springframework.context.ApplicationContext;

import com.alibaba.fastjson.JSONObject;
import com.smp.common.MyApplicationContextUtil;
import com.smp.common.TimeHelper;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbQueryAFaultEntry;

public class CMD_4U_A1_GetTrouble extends RequestCmdOperationObject {
	public CMD_4U_A1_GetTrouble(int faultNO) {
		super("GetTrouble");
		TroubleNo = faultNO;
	}

	public int TroubleNo;

	public sbQueryAFaultEntry Parse_4U(JSONObject param) throws Exception {
		//System.out.println("CMD_4U_A1_GetTrouble - "+param.toJSONString());
		int hastrouble = param.getIntValue("HasTrouble");
		if(hastrouble==0) return null;
		sbQueryAFaultEntry ret = new sbQueryAFaultEntry(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbQueryAFaultEntry(sbOperationObject.QueryAFault, tmp);

			if (ret.IsHasFaultCommand()) {
				ret.setFaultNo(TroubleNo);
				ret.setFaultType(sbQueryAFaultEntry.FaultType.IndexOf((ret.getDevBuffer()[4] & 0xff)));
				try {
					Calendar cal = Calendar.getInstance();
					cal.set(Integer.parseInt("20" + GetHexString(ret.getDevBuffer()[5]).trim()),
							Integer.parseInt(GetHexString((byte) (ret.getDevBuffer()[6] - 1)).trim()),
							Integer.parseInt(GetHexString(ret.getDevBuffer()[7]).trim()),
							Integer.parseInt(GetHexString(ret.getDevBuffer()[8]).trim()),
							Integer.parseInt(GetHexString(ret.getDevBuffer()[9]).trim()),
							Integer.parseInt(GetHexString(ret.getDevBuffer()[10]).trim()));

					ret.setFaultDateTime(cal.getTime());
				} catch (Exception ex) {
					Calendar cal = Calendar.getInstance();
					cal.set(1999, 10, 30, 0, 0, 0);
					ret.setFaultDateTime(cal.getTime());
				}
				ret.setFaultInfo(sbQueryAFaultEntry.FaultInfo
						.IndexOf(byteArrayToInt(new byte[] { ret.getDevBuffer()[11], ret.getDevBuffer()[12] })));
				sbQueryAFaultEntry.FaultInfo2 info2 = ret.getFaultInfo2(ret.getDevBuffer()[11], ret.getDevBuffer()[12],
						ret.getFaultType().getIndex());
				ret.setFaultInfo2(info2);
				try {
					Calendar cal = Calendar.getInstance();
					cal.set(Integer.parseInt("20" + GetHexString(ret.getDevBuffer()[13]).trim()),
							Integer.parseInt(GetHexString((byte) (ret.getDevBuffer()[14] - 1)).trim()),
							Integer.parseInt(GetHexString(ret.getDevBuffer()[15]).trim()),
							Integer.parseInt(GetHexString(ret.getDevBuffer()[16]).trim()),
							Integer.parseInt(GetHexString(ret.getDevBuffer()[17]).trim()),
							Integer.parseInt(GetHexString(ret.getDevBuffer()[18]).trim()));
					ret.setFaultSolveDateTime(cal.getTime());
				} catch (Exception ex) {
					Calendar cal = Calendar.getInstance();
					cal.set(1999, 10, 30, 0, 0, 0);
					ret.setFaultSolveDateTime(cal.getTime());
				}
			}

			return ret;
		}

		return ret;
	}
	public JSONObject Parse_4U1(JSONObject param) throws Exception {
		return param;
	}

	public String GetHexString(byte Src) {
		String dhs = "00" + Integer.toHexString((Src & 0xFF));
		return dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ";
	}

	public String GetHexString(byte[] buffer, int len) {
		String ret = "";
		for (int i = 0; i < len; i++) {
			ret = ret + GetHexString(buffer[i]);
		}
		return ret;
	}

	public Vector<sbQueryAFaultEntry> QueryAllFault(String signalIP, WebSocketClientStart wsClient) {
		Vector<sbQueryAFaultEntry> FaultList = new Vector<sbQueryAFaultEntry>();
		System.out.println("****QueryAllFault - enter ****" + TroubleNo);
		int maxitems = 999;
		if(TroubleNo<=0)TroubleNo=1;
		do {
			try {
				sbQueryAFaultEntry rtn = (sbQueryAFaultEntry) wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
				if (rtn == null)
					break;
				TroubleNo++;
				maxitems --;
				System.out.println("****trouble item found****" + TroubleNo);
				if(maxitems==0) break;				
				if(rtn.getFaultType()==null)continue;
				System.out.println("****trouble item save****");
				FaultList.add(rtn);		
			}catch(Exception e) {
				System.out.println("****QueryAllFault - "+e.toString());
				break;
			}
		} while (true);

		return FaultList;
	}

	public CMD_4U_A1_GetTrouble() {
		super("GetTrouble");
	}
	public JSONObject entry2JsonObj(Vector<sbQueryAFaultEntry> rtnlist) throws Exception {
		JSONObject rtnmap = new JSONObject();
		if (rtnlist != null) {
			ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
			for (Iterator iter = rtnlist.iterator(); iter.hasNext();) {
				sbQueryAFaultEntry jsonObject = (sbQueryAFaultEntry) iter.next();
				Map<String, Object> m = new HashMap<>();
				m.put("eventid", jsonObject.getFaultNo());
				m.put("eventtype", jsonObject.getFaultType().getName());
				m.put("eventtime", TimeHelper.format(jsonObject.getFaultDateTime()).equals("1999-11-30 00:00:00") ? ""
						: TimeHelper.format(jsonObject.getFaultDateTime()));
				// m.put("eventcontent", jsonObject.getFaultInfo().getName());
				m.put("eventcontent", jsonObject._FaultInfo2.GetFaultInfo());
				m.put("solvetime",
						jsonObject.getFaultSolveDateTime() == null ? ""
								: TimeHelper.format(jsonObject.getFaultSolveDateTime()).equals("1999-11-30 00:00:00")
										? ""
										: TimeHelper.format(jsonObject.getFaultSolveDateTime()));

				al.add(m);
			}
			rtnmap.put("success", "ok");
			rtnmap.put("total", al.size());
			rtnmap.put("rows", al);
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}

	public JSONObject getLatestTrouble(String signalIP, WebSocketClientStart wsClient) throws Exception{
		if (wsClient == null)
			wsClient = getWebSocket4AnnuniatorServer();
		JSONObject rtnmap =  wsClient.getCmdAnswer_4U1(this, signalIP, 0, 5000);
		return rtnmap;
	}
	static protected WebSocketClientStart getWebSocket4AnnuniatorServer() {
		ApplicationContext context = MyApplicationContextUtil.getContext();
		WebSocketClientStart wsClient = (WebSocketClientStart) context.getBean("websocketclient");
		return wsClient;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
		TroubleNo = param.getIntValue("faultno");
		Vector<sbQueryAFaultEntry> rtnlist = QueryAllFault(signalIP, wsClient);
		//sbPeriodListEntry rtn = (sbPeriodListEntry) wsClient.getCmdAnswer_4U(this, signalIP, 0, 5000);
		JSONObject rtnmap = this.entry2JsonObj(rtnlist);
		return rtnmap;
	}
}
