package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownIPAddressAndPortEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_025_IPAddressAndPort_get extends RequestCmdOperationObject {
	public CMD_5U_025_IPAddressAndPort_get() {
		super("GetIPAddressAndPort", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.IPAndAddressAndPort.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		ownIPAddressAndPortEntry rtn = (ownIPAddressAndPortEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownIPAddressAndPortEntry rtn) throws Exception{
		JSONObject rtnmap = new JSONObject();
		
		if (rtn.getSucceed()) {
	         rtnmap.put("ip1", rtn.SignalIPAddress);
	         rtnmap.put("mac1", rtn.SignalMACAddress);
	         rtnmap.put("ip2", rtn.SignalIPAddress2);
	         rtnmap.put("mac2", rtn.SignalMACAddress2);
	         rtnmap.put("mask", rtn.SignalSubnetMask);
	         rtnmap.put("gateway", rtn.SignalGateway);
	         rtnmap.put("portno", Integer.valueOf(rtn.SignalPort));
	         rtnmap.put("detectionip", rtn.FaultDetectionBoardIPAddress);
	         rtnmap.put("acquisitionip", rtn.AcquisitionInterfaceBoardIPAddress);
	 
	         rtnmap.put("serverip", rtn.CenterIPAddress);
	         rtnmap.put("serverportno", Integer.valueOf(rtn.CenterPort));
	 
	         rtnmap.put("nip", rtn.NorthIPAddress);
	         rtnmap.put("eip", rtn.EastIPAddress);
	         rtnmap.put("sip", rtn.SorthIPAddress);
	         rtnmap.put("wip", rtn.WestIPAddress);
	 
	         rtnmap.put("success", "ok");
		}else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
	public ownIPAddressAndPortEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownIPAddressAndPortEntry ret = new ownIPAddressAndPortEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownIPAddressAndPortEntry(tmp);
			if (ret.getSucceed()) {
				ret.SignalIPAddress = "";
				ret.SignalIPAddress = (Integer.valueOf(tmp[2] & 0xFF).toString() + ".");
				ret.SignalIPAddress = (ret.SignalIPAddress + Integer.valueOf(tmp[3] & 0xFF).toString() + ".");
				ret.SignalIPAddress = (ret.SignalIPAddress + Integer.valueOf(tmp[4] & 0xFF).toString() + ".");
				ret.SignalIPAddress += Integer.valueOf(tmp[5] & 0xFF).toString();

				ret.SignalMACAddress = "";
				for (int j = 6; j < 12; j++) {
					String dhs = "00" + Integer.toHexString(tmp[j] & 0xFF);
					dhs = dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase();
					if (!ret.SignalMACAddress.isEmpty()) {
						ret.SignalMACAddress += ":";
					}
					ret.SignalMACAddress += dhs;
				}
				ret.SignalIPAddress2 = (Integer.valueOf(tmp[12] & 0xFF).toString() + ".");
				ret.SignalIPAddress2 = (ret.SignalIPAddress2 + Integer.valueOf(tmp[13] & 0xFF).toString() + ".");
				ret.SignalIPAddress2 = (ret.SignalIPAddress2 + Integer.valueOf(tmp[14] & 0xFF).toString() + ".");
				ret.SignalIPAddress2 += Integer.valueOf(tmp[15] & 0xFF).toString();
				ret.SignalMACAddress2 = "";
				for (int j = 16; j < 22; j++) {
					String dhs = "00" + Integer.toHexString(tmp[j] & 0xFF);
					dhs = dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase();
					if (!ret.SignalMACAddress2.isEmpty()) {
						ret.SignalMACAddress2 += ":";
					}
					ret.SignalMACAddress2 += dhs;
				}

				ret.SignalSubnetMask = "";
				ret.SignalSubnetMask = (Integer.valueOf(tmp[22] & 0xFF).toString() + ".");
				ret.SignalSubnetMask = (ret.SignalSubnetMask + Integer.valueOf(tmp[23] & 0xFF).toString() + ".");
				ret.SignalSubnetMask = (ret.SignalSubnetMask + Integer.valueOf(tmp[24] & 0xFF).toString() + ".");
				ret.SignalSubnetMask += Integer.valueOf(tmp[25] & 0xFF).toString();

				ret.SignalGateway = "";
				ret.SignalGateway = (Integer.valueOf(tmp[26] & 0xFF).toString() + ".");
				ret.SignalGateway = (ret.SignalGateway + Integer.valueOf(tmp[27] & 0xFF).toString() + ".");
				ret.SignalGateway = (ret.SignalGateway + Integer.valueOf(tmp[28] & 0xFF).toString() + ".");
				ret.SignalGateway += Integer.valueOf(tmp[29] & 0xFF).toString();

				ret.SignalPort = byteArrayToInt(new byte[] { (byte) (tmp[30] & 0xFF), (byte) (tmp[31] & 0xFF) });

				ret.CenterIPAddress = "";
				ret.CenterIPAddress = (Integer.valueOf(tmp[32] & 0xFF).toString() + ".");
				ret.CenterIPAddress = (ret.CenterIPAddress + Integer.valueOf(tmp[33] & 0xFF).toString() + ".");
				ret.CenterIPAddress = (ret.CenterIPAddress + Integer.valueOf(tmp[34] & 0xFF).toString() + ".");
				ret.CenterIPAddress += Integer.valueOf(tmp[35] & 0xFF).toString();

				ret.CenterPort = byteArrayToInt(new byte[] { (byte) (tmp[36] & 0xFF), (byte) (tmp[37] & 0xFF) });

				ret.EastIPAddress = "";
				ret.EastIPAddress = (Integer.valueOf(tmp[38] & 0xFF).toString() + ".");
				ret.EastIPAddress = (ret.EastIPAddress + Integer.valueOf(tmp[39] & 0xFF).toString() + ".");
				ret.EastIPAddress = (ret.EastIPAddress + Integer.valueOf(tmp[40] & 0xFF).toString() + ".");
				ret.EastIPAddress += Integer.valueOf(tmp[41] & 0xFF).toString();

				ret.SorthIPAddress = "";
				ret.SorthIPAddress = (Integer.valueOf(tmp[42] & 0xFF).toString() + ".");
				ret.SorthIPAddress = (ret.SorthIPAddress + Integer.valueOf(tmp[43] & 0xFF).toString() + ".");
				ret.SorthIPAddress = (ret.SorthIPAddress + Integer.valueOf(tmp[44] & 0xFF).toString() + ".");
				ret.SorthIPAddress += Integer.valueOf(tmp[45] & 0xFF).toString();

				ret.WestIPAddress = "";
				ret.WestIPAddress = (Integer.valueOf(tmp[46] & 0xFF).toString() + ".");
				ret.WestIPAddress = (ret.WestIPAddress + Integer.valueOf(tmp[47] & 0xFF).toString() + ".");
				ret.WestIPAddress = (ret.WestIPAddress + Integer.valueOf(tmp[48] & 0xFF).toString() + ".");
				ret.WestIPAddress += Integer.valueOf(tmp[49] & 0xFF).toString();

				ret.NorthIPAddress = "";
				ret.NorthIPAddress = (Integer.valueOf(tmp[50] & 0xFF).toString() + ".");
				ret.NorthIPAddress = (ret.NorthIPAddress + Integer.valueOf(tmp[51] & 0xFF).toString() + ".");
				ret.NorthIPAddress = (ret.NorthIPAddress + Integer.valueOf(tmp[52] & 0xFF).toString() + ".");
				ret.NorthIPAddress += Integer.valueOf(tmp[53] & 0xFF).toString();

				ret.FaultDetectionBoardIPAddress = (Integer.valueOf(tmp[54] & 0xFF).toString() + ".");
				ret.FaultDetectionBoardIPAddress = (ret.FaultDetectionBoardIPAddress
						+ Integer.valueOf(tmp[55] & 0xFF).toString() + ".");
				ret.FaultDetectionBoardIPAddress = (ret.FaultDetectionBoardIPAddress
						+ Integer.valueOf(tmp[56] & 0xFF).toString() + ".");
				ret.FaultDetectionBoardIPAddress += Integer.valueOf(tmp[57] & 0xFF).toString();
				ret.AcquisitionInterfaceBoardIPAddress = (Integer.valueOf(tmp[58] & 0xFF).toString() + ".");
				ret.AcquisitionInterfaceBoardIPAddress = (ret.AcquisitionInterfaceBoardIPAddress
						+ Integer.valueOf(tmp[59] & 0xFF).toString() + ".");
				ret.AcquisitionInterfaceBoardIPAddress = (ret.AcquisitionInterfaceBoardIPAddress
						+ Integer.valueOf(tmp[60] & 0xFF).toString() + ".");
				ret.AcquisitionInterfaceBoardIPAddress += Integer.valueOf(tmp[61] & 0xFF).toString();
			}
			return ret;
		}
		return ret;
	}
}
