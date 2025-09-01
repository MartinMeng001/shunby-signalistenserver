package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownSystemComponentsEntry;
import communicate.ownCommand.ownSystemComponentsSetAnswer;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_059_SystemComponents_set extends RequestCmdOperationObject {
	public CMD_5U_059_SystemComponents_set(ownSystemComponentsEntry entry) {
		super("SetSystemComponents", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.SystemComponents.getIndex());
		
		int i = 0;
		for (i = 0; i < 4; i++)
            DriverBoards.add(Integer.valueOf(0));
		for (i = 0; i < 6; i++)
            GeomagnetismDetectionBoards.add(Integer.valueOf(0));
		for (i = 0; i < 6; i++)
            CoilDetectionBoards.add(Integer.valueOf(0));
		for (i = 0; i < 6; i++)
            VideoDetectionBoards.add(Integer.valueOf(0));
		for (i = 0; i < 4; i++)
             ExpandedOutputBoards.add(Integer.valueOf(0));
		
		
		for ( i = 0; i < entry.DriverBoards.length; i++ )
			SetDriverBoards(i,entry.DriverBoards[i]);
		
		for ( i = 0; i < entry.GeomagnetismDetectionBoards.length; i++ ) 
			SetGeomagnetismDetectionBoards(i,entry.GeomagnetismDetectionBoards[i]);
		
		for ( i = 0; i < entry.CoilDetectionBoards.length; i++ )
			SetCoilDetectionBoards(i,entry.CoilDetectionBoards[i]);
		
		for ( i = 0; i < entry.VideoDetectionBoards.length; i++ )
			SetVideoDetectionBoards(i,entry.VideoDetectionBoards[i]);
		
		for ( i = 0; i < entry.ExpandedOutputBoards.length; i++ )
			SetExpandedOutputBoards(i,entry.ExpandedOutputBoards[i]);

		FaultDetectionBoardCount = entry.FaultDetectionBoardCount;
		AcquisitionInterfaceBoardCount = entry.AcquisitionInterfaceBoardCount;
	}
	
	public Vector<Integer> DriverBoards = new Vector<Integer>();//4
    public Vector<Integer> GeomagnetismDetectionBoards = new Vector<Integer>();//6
    public Vector<Integer> CoilDetectionBoards = new Vector<Integer>();//6
    public Vector<Integer> VideoDetectionBoards = new Vector<Integer>();//6
    public Vector<Integer> ExpandedOutputBoards = new Vector<Integer>();//4
    public int FaultDetectionBoardCount = 0;
    public int AcquisitionInterfaceBoardCount = 0;
	
	public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownSystemComponentsSetAnswer(deviceResultBuffer);
	}
	
	public void SetDriverBoards(int index, boolean IsConfiged)
    {
        if (index < 0 || index >= DriverBoards.size()) return;
        DriverBoards.set(index, Integer.valueOf(IsConfiged ? 1 : 0));
    }
    public void SetGeomagnetismDetectionBoards(int index, boolean IsConfiged)
    {
        if (index < 0 || index >= GeomagnetismDetectionBoards.size()) return;
        GeomagnetismDetectionBoards.set(index, Integer.valueOf(IsConfiged ? 1 : 0));
    }
    public void SetCoilDetectionBoards(int index, boolean IsConfiged)
    {
        if (index < 0 || index >= CoilDetectionBoards.size()) return;
        CoilDetectionBoards.set(index, Integer.valueOf(IsConfiged ? 1 : 0));
    }
    public void SetVideoDetectionBoards(int index, boolean IsConfiged)
    {
        if (index < 0 || index >= VideoDetectionBoards.size()) return;
        VideoDetectionBoards.set(index, Integer.valueOf(IsConfiged ? 1 : 0));
    }
    public void SetExpandedOutputBoards(int index, boolean IsConfiged)
    {
        if (index < 0 || index >= ExpandedOutputBoards.size()) return;
        ExpandedOutputBoards.set(index, Integer.valueOf(IsConfiged ? 1 : 0));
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
	public CMD_5U_059_SystemComponents_set() {
		super("SetSystemComponents", (byte) ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.SystemComponents.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}

	protected void jsonobj2params(JSONObject param) {
		int i = 0;
		for (i = 0; i < 4; i++)
            DriverBoards.add(Integer.valueOf(0));
		for (i = 0; i < 6; i++)
            GeomagnetismDetectionBoards.add(Integer.valueOf(0));
		for (i = 0; i < 6; i++)
            CoilDetectionBoards.add(Integer.valueOf(0));
		for (i = 0; i < 6; i++)
            VideoDetectionBoards.add(Integer.valueOf(0));
		for (i = 0; i < 4; i++)
             ExpandedOutputBoards.add(Integer.valueOf(0));
		
		JSONArray driverboards = param.getJSONArray("driverboards");
		JSONArray geomagneticboards = param.getJSONArray("geomagneticboards");
		JSONArray coilboards = param.getJSONArray("coilboards");
		JSONArray videoboards = param.getJSONArray("videoboards");
		JSONArray expandboards = param.getJSONArray("expandboards");
		for ( i = 0; i < driverboards.size(); i++ )
			SetDriverBoards(i,driverboards.getIntValue(i)==1?true:false);
		
		for ( i = 0; i < geomagneticboards.size(); i++ ) 
			SetGeomagnetismDetectionBoards(i,geomagneticboards.getIntValue(i)==1?true:false);
		
		for ( i = 0; i < coilboards.size(); i++ )
			SetCoilDetectionBoards(i,coilboards.getIntValue(i)==1?true:false);
		
		for ( i = 0; i < videoboards.size(); i++ )
			SetVideoDetectionBoards(i,videoboards.getIntValue(i)==1?true:false);
		
		for ( i = 0; i < expandboards.size(); i++ )
			SetExpandedOutputBoards(i,expandboards.getIntValue(i)==1?true:false);

		FaultDetectionBoardCount = param.getIntValue("faultDetBoardCnt");//entry.FaultDetectionBoardCount;
		AcquisitionInterfaceBoardCount = param.getIntValue("captureBoardCnt");//entry.AcquisitionInterfaceBoardCount;
	}
}
