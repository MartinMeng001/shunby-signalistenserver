package com.smp2.annuniatorService.toolsZX._4U;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import com.alibaba.fastjson.JSONObject;
import com.smp.common.TimeHelper;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbSignalTimeEntry;

public class CMD_4U_88_GetSignalTime extends RequestCmdOperationObject {
	public CMD_4U_88_GetSignalTime() {
		super("GetSignalTime");
	}

	public sbSignalTimeEntry Parse_4U(JSONObject param) throws Exception {
		sbSignalTimeEntry ret = new sbSignalTimeEntry(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbSignalTimeEntry(sbOperationObject.GetSignalTime, tmp);
			if (ret.getSucceed()) {
				Calendar cal = Calendar.getInstance();
				cal.set(Integer.parseInt("20" + GetHexString(ret.getDevBuffer()[4]).trim()),
						Integer.parseInt(GetHexString(ret.getDevBuffer()[5]).trim()) - 1,
						Integer.parseInt(GetHexString(ret.getDevBuffer()[6]).trim()),
						Integer.parseInt(GetHexString(ret.getDevBuffer()[7]).trim()),
						Integer.parseInt(GetHexString(ret.getDevBuffer()[8]).trim()),
						Integer.parseInt(GetHexString(ret.getDevBuffer()[9]).trim()));
				ret.setSignalDateTime(cal.getTime());
			}
			return ret;
		}

		return ret;
	}
	
	public String GetHexString( byte Src ) {
		String dhs = "00" + Integer.toHexString( ( Src & 0xFF ) );
		return dhs.substring( dhs.length() - 2, dhs.length() ).toUpperCase() + " ";
	}

	public String GetHexString( byte[] buffer, int len ) {
		String ret = "";
		for ( int i = 0; i < len; i++ ) {
				ret = ret + GetHexString( buffer[i] );
		}
		return ret;
	}
	

	public JSONObject entry2JsonObj(sbSignalTimeEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
		if (rtn.getSucceed()) {
			SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			String str = format.format(rtn.getSignalDateTime());
			String strsys=TimeHelper.getCurrentTime();
			rtnmap.put("time", str);
			rtnmap.put("systime", strsys);
			//WriteCommunicationLog(signalIP + "获取时间");
			rtnmap.put("success", "ok");
		} else {
			rtnmap.put("success", "");
			//CloseSignal();
		}
		return rtnmap;
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		sbSignalTimeEntry rtn = (sbSignalTimeEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
