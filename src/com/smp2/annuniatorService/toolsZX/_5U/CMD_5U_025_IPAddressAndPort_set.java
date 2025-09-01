package com.smp2.annuniatorService.toolsZX._5U;


import com.alibaba.fastjson.JSONObject;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownIPAddressAndPortEntry;
import communicate.ownCommand.ownIPAddressAndPortSetAnswer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_025_IPAddressAndPort_set extends RequestCmdOperationObject {
	public CMD_5U_025_IPAddressAndPort_set(ownIPAddressAndPortEntry entry)
    {
    	super("SetIPAddressAndPort",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.IPAndAddressAndPort.getIndex());
    	
    	SignalIPAddress = entry.SignalIPAddress;
    	SignalMACAddress = entry.SignalMACAddress.replace('.', ':');
        SignalIPAddress2 = entry.SignalIPAddress2;
        SignalMACAddress2 = entry.SignalMACAddress2.replace('.', ':');
        FaultDetectionBoardIPAddress = entry.FaultDetectionBoardIPAddress;
        AcquisitionInterfaceBoardIPAddress = entry.AcquisitionInterfaceBoardIPAddress;
        SignalSubnetMask = entry.SignalSubnetMask;
        SignalGateway = entry.SignalGateway;
        SignalPort = entry.SignalPort;
        CenterIPAddress = entry.CenterIPAddress;
        CenterPort = entry.CenterPort;
        EastIPAddress = entry.EastIPAddress;
        SorthIPAddress = entry.SorthIPAddress;
        WestIPAddress = entry.WestIPAddress;
        NorthIPAddress = entry.NorthIPAddress;
    }
	public CMD_5U_025_IPAddressAndPort_set() {
    	super("SetIPAddressAndPort",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.IPAndAddressAndPort.getIndex());
	}

	public String SignalIPAddress;//可修改
    public String SignalMACAddress;//可修改
    public String SignalIPAddress2;//十六进制
    public String SignalMACAddress2;//十六进制
    public String SignalSubnetMask;//可修改
    public String SignalGateway;//可修改
    public int SignalPort;//可修改
    public String CenterIPAddress;//可修改
    public int CenterPort;//可修改
    public String EastIPAddress;
    public String SorthIPAddress;
    public String WestIPAddress;
    public String NorthIPAddress;
    public String FaultDetectionBoardIPAddress;
    public String AcquisitionInterfaceBoardIPAddress;
    
    protected void jsonobj2params(JSONObject param) {
    	SignalIPAddress = param.getString("ip1");
    	SignalMACAddress = param.getString("mac1");
        SignalIPAddress2 = param.getString("ip2");
        SignalMACAddress2 = param.getString("mac2");
        FaultDetectionBoardIPAddress = param.getString("detectionip");
        AcquisitionInterfaceBoardIPAddress = param.getString("acquisitionip");	// 改为上传端口2
        SignalSubnetMask = param.getString("mask");
        SignalGateway = param.getString("gateway");
        SignalPort = param.getIntValue("portno");
        CenterIPAddress = param.getString("serverip");
        CenterPort = param.getIntValue("serverportno");
        EastIPAddress = param.getString("eip");
        SorthIPAddress = param.getString("sip");
        WestIPAddress = param.getString("wip");
        NorthIPAddress = param.getString("nip");
    }
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}	 
    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownIPAddressAndPortSetAnswer(deviceResultBuffer);
	}
	public JSONObject Parse_set1(JSONObject params) throws Exception{
		ownCommandAnswerBase ret = Parse_set(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
}
