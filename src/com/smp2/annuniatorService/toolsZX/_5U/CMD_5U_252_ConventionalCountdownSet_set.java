package com.smp2.annuniatorService.toolsZX._5U;


import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;

import communicate.ownCommand.OwnConventionalCountdownSetAnswer;
import communicate.ownCommand.OwnConventionalCountdownSetEntry;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_252_ConventionalCountdownSet_set extends RequestCmdOperationObject {
	public CMD_5U_252_ConventionalCountdownSet_set(OwnConventionalCountdownSetEntry entry)
    {
    	super("SetConventionalCountdownSet",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ConventionalCountdownSet.getIndex());
    	Code = new CountdownCode_5U();
        CountdownSecond = new Vector<CountDownLedColorItem_5U>();
        PulseWidth = new Vector<CountDownLedColorItem_5U>();
        for (int i = 0; i < 32; i++)
        {
            CountDownLedColorItem_5U C1 = new CountDownLedColorItem_5U();
            CountdownSecond.add(C1);
            CountDownLedColorItem_5U C2 = new CountDownLedColorItem_5U();
            PulseWidth.add(C2);
        }
        
        BaudRate = (entry.baudRate>=0 && entry.baudRate<3)? _baudRate[entry.baudRate]:0;//buffer.add(entry.baudRate);
        CountdownMode = entry._CountdownMode.toString();//buffer.add(entry._CountdownMode.getIndex());
        if("Enable".equals(entry._CountdownMode.toString())) CountdownMode = "Disable";
		
        Code.North.StraightCode = entry.NorthStraightCode;//buffer.add(entry.NorthStraightCode);
        Code.North.LeftCode = entry.NorthLeftCode;//buffer.add(entry.NorthLeftCode);
        Code.North.PedestrianCode = entry.NorthPedestrianCode;//buffer.add(entry.NorthPedestrianCode);
        Code.North.PedestrianCodeEx = entry.NorthPedestrianCodeEx;//buffer.add(entry.NorthPedestrianCodeEx);
		
        Code.East.StraightCode = entry.EastStraightCode;//buffer.add(entry.EastStraightCode);
        Code.East.LeftCode = entry.EastLeftCode;//buffer.add(entry.EastLeftCode);
        Code.East.PedestrianCode = entry.EastPedestrianCode;//buffer.add(entry.EastPedestrianCode);
        Code.East.PedestrianCodeEx = entry.EastPedestrianCodeEx;//buffer.add(entry.EastPedestrianCodeEx);
		
        Code.South.StraightCode = entry.SouthStraightCode;//buffer.add(entry.SouthStraightCode);
        Code.South.LeftCode = entry.SouthLeftCode;//buffer.add(entry.SouthLeftCode);
        Code.South.PedestrianCode = entry.SouthPedestrianCode;//buffer.add(entry.SouthPedestrianCode);
        Code.South.PedestrianCodeEx = entry.SouthPedestrianCodeEx;//buffer.add(entry.SouthPedestrianCodeEx);
		
        Code.West.StraightCode = entry.WestStraightCode;//buffer.add(entry.WestStraightCode);
        Code.West.LeftCode = entry.WestLeftCode;//buffer.add(entry.WestLeftCode);
        Code.West.PedestrianCode = entry.WestPedestrianCode;//buffer.add(entry.WestPedestrianCode);
        Code.West.PedestrianCodeEx = entry.WestPedestrianCodeEx;//buffer.add(entry.WestPedestrianCodeEx);
		
		
		for(int i=0; i<entry.mycutdown.size();i++)
		{
			CountdownSecond.get(i).Red = entry.mycutdown.elementAt(i).countdownSecondRed;//buffer.add(entry.mycutdown.elementAt(i).countdownSecondRed);
			CountdownSecond.get(i).Green = entry.mycutdown.elementAt(i).countdownSecondGreen;//buffer.add(entry.mycutdown.elementAt(i).countdownSecondGreen);
			CountdownSecond.get(i).Yellow = entry.mycutdown.elementAt(i).countdownSecondYellow;//buffer.add(entry.mycutdown.elementAt(i).countdownSecondYellow);

			PulseWidth.get(i).Red = entry.myplusWidth.elementAt(i).pulseWidthRed;
            PulseWidth.get(i).Green = entry.myplusWidth.elementAt(i).pulseWidthGreen;
            PulseWidth.get(i).Yellow = entry.myplusWidth.elementAt(i).pulseWidthYellow;
		}
    }

    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new OwnConventionalCountdownSetAnswer(deviceResultBuffer);
	}
    
    public int BaudRate;// 只能取这三个值：2400   4800   9600
    public String CountdownMode;//"Disable","SwitchPhase","Second" ,"Pulse"
    public CountdownCode_5U Code;
    public Vector<CountDownLedColorItem_5U> CountdownSecond;
    public Vector<CountDownLedColorItem_5U> PulseWidth;
    @JSONField(serialize = false)
    private int [] _baudRate = new int [] {2400,4800,9600};// 只能取这三个值：2400   4800   9600 
    private String[] _countdownmode = new String[] {"Disable","SwitchPhase","Second","Pulse"};
    
    public class CountdownCodeItem_5U
    {
        public CountdownCodeItem_5U()
        {
            StraightCode = 0;
            LeftCode = 0;
            PedestrianCode = 0;
            PedestrianCodeEx = 0;
        }
        public int StraightCode;
        public int LeftCode;
        public int PedestrianCode;
        public int PedestrianCodeEx;
    }

    public class CountdownCode_5U
    {
        public CountdownCode_5U()
        {
            North = new CountdownCodeItem_5U();
            East = new CountdownCodeItem_5U();
            South = new CountdownCodeItem_5U();
            West = new CountdownCodeItem_5U();
        }
        public CountdownCodeItem_5U North;
        public CountdownCodeItem_5U East;
        public CountdownCodeItem_5U South;
        public CountdownCodeItem_5U West;
    }

    public class CountDownLedColorItem_5U
    {
        public CountDownLedColorItem_5U()
        {
            Green = 0;
            Red = 0;
            Yellow = 0;
        }
        public int Green;
        public int Red;
        public int Yellow;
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
	public CMD_5U_252_ConventionalCountdownSet_set() {
    	super("SetConventionalCountdownSet",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ConventionalCountdownSet.getIndex());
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
		//JSONArray array = param.getJSONArray("Countdown");//JSONArray.fromObject(map.get("Countdown").toString()); 
		JSONObject obj = param.getJSONArray("Countdown").getJSONObject(0);
    	Code = new CountdownCode_5U();
        CountdownSecond = new Vector<CountDownLedColorItem_5U>();
        PulseWidth = new Vector<CountDownLedColorItem_5U>();
        for (int i = 0; i < 32; i++)
        {
            CountDownLedColorItem_5U C1 = new CountDownLedColorItem_5U();
            CountdownSecond.add(C1);
            CountDownLedColorItem_5U C2 = new CountDownLedColorItem_5U();
            PulseWidth.add(C2);
        }
        int baudRate = obj.getIntValue("baudRate");
        int mode = obj.getIntValue("CountdownMode");
        BaudRate = (baudRate>=0 && baudRate<3)? _baudRate[baudRate]:0;//buffer.add(entry.baudRate);
        CountdownMode = (mode>=0 && mode<4)?_countdownmode[mode]:_countdownmode[0];//entry._CountdownMode.toString();//buffer.add(entry._CountdownMode.getIndex());
		
        Code.North.StraightCode = obj.getIntValue("NorthStraightCode");//entry.NorthStraightCode;//buffer.add(entry.NorthStraightCode);
        Code.North.LeftCode = obj.getIntValue("NorthLeftCode");//entry.NorthLeftCode;//buffer.add(entry.NorthLeftCode);
        Code.North.PedestrianCode = obj.getIntValue("NorthPedestrianCode");//entry.NorthPedestrianCode;//buffer.add(entry.NorthPedestrianCode);
        Code.North.PedestrianCodeEx = obj.getIntValue("NorthPedestrianCodeEx");//entry.NorthPedestrianCodeEx;//buffer.add(entry.NorthPedestrianCodeEx);
		
        Code.East.StraightCode = obj.getIntValue("EastStraightCode");//entry.EastStraightCode;//buffer.add(entry.EastStraightCode);
        Code.East.LeftCode = obj.getIntValue("EastLeftCode");//entry.EastLeftCode;//buffer.add(entry.EastLeftCode);
        Code.East.PedestrianCode = obj.getIntValue("EastPedestrianCode");//EastPedestrianCode;//buffer.add(entry.EastPedestrianCode);
        Code.East.PedestrianCodeEx = obj.getIntValue("EastPedestrianCodeEx");//entry.EastPedestrianCodeEx;//buffer.add(entry.EastPedestrianCodeEx);
		
        Code.South.StraightCode = obj.getIntValue("SouthStraightCode");//entry.SouthStraightCode;//buffer.add(entry.SouthStraightCode);
        Code.South.LeftCode = obj.getIntValue("SouthLeftCode");//entry.SouthLeftCode;//buffer.add(entry.SouthLeftCode);
        Code.South.PedestrianCode = obj.getIntValue("SouthPedestrianCode");//entry.SouthPedestrianCode;//buffer.add(entry.SouthPedestrianCode);
        Code.South.PedestrianCodeEx = obj.getIntValue("SouthPedestrianCodeEx");//entry.SouthPedestrianCodeEx;//buffer.add(entry.SouthPedestrianCodeEx);
		
        Code.West.StraightCode = obj.getIntValue("WestStraightCode");//entry.WestStraightCode;//buffer.add(entry.WestStraightCode);
        Code.West.LeftCode = obj.getIntValue("WestLeftCode");//entry.WestLeftCode;//buffer.add(entry.WestLeftCode);
        Code.West.PedestrianCode = obj.getIntValue("WestPedestrianCode");//entry.WestPedestrianCode;//buffer.add(entry.WestPedestrianCode);
        Code.West.PedestrianCodeEx = obj.getIntValue("WestPedestrianCodeEx");//entry.WestPedestrianCodeEx;//buffer.add(entry.WestPedestrianCodeEx);
		JSONArray RedSeconds = obj.getJSONArray("RedSeconds"); JSONArray YellowSeconds = obj.getJSONArray("YellowSeconds"); JSONArray GreenSeconds = obj.getJSONArray("GreenSeconds");
		JSONArray RedPulseWidth = obj.getJSONArray("RedPulseWidth"); JSONArray YellowPulseWidth = obj.getJSONArray("YellowPulseWidth"); JSONArray GreenPulseWidth = obj.getJSONArray("GreenPulseWidth");
		for(int i=0; i<32;i++)
		{
			CountdownSecond.get(i).Red = RedSeconds.getIntValue(i);//entry.mycutdown.elementAt(i).countdownSecondRed;//buffer.add(entry.mycutdown.elementAt(i).countdownSecondRed);
			CountdownSecond.get(i).Yellow = YellowSeconds.getIntValue(i);//entry.mycutdown.elementAt(i).countdownSecondGreen;//buffer.add(entry.mycutdown.elementAt(i).countdownSecondGreen);
			CountdownSecond.get(i).Green = GreenSeconds.getIntValue(i);//entry.mycutdown.elementAt(i).countdownSecondYellow;//buffer.add(entry.mycutdown.elementAt(i).countdownSecondYellow);

			PulseWidth.get(i).Red = RedPulseWidth.getIntValue(i);//entry.myplusWidth.elementAt(i).pulseWidthRed;
            PulseWidth.get(i).Yellow = YellowPulseWidth.getIntValue(i);//entry.myplusWidth.elementAt(i).pulseWidthGreen;
            PulseWidth.get(i).Green = GreenPulseWidth.getIntValue(i);//entry.myplusWidth.elementAt(i).pulseWidthYellow;
		}
	}
}
