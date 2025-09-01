package com.smp2.annuniatorService.toolsZX._5U;

import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownTGuidanceTemplateAnswer;
import communicate.ownCommand.ownTGuidanceTemplateEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_065_TGuidanceTemplate_set extends RequestCmdOperationObject {
	public CMD_5U_065_TGuidanceTemplate_set(ownTGuidanceTemplateEntry entry)
    {
    	super("SetTGuidanceTemplate",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TGuidanceTemplate.getIndex());
    	if (entry.tguidanceNo == 0) 
    		operationName = "AddTGuidanceTemplate";
    	TGuidanceNo = entry.tguidanceNo;
    	OutputHeight = entry.outputHeight;
    	OutputWidth = entry.outputWidth;
    	UpLeftCornerLeft =  entry.upLeftCornerLeft;
    	UpLeftCornerUp = entry.upLeftCornerUp;
    	FontColor = entry.fontColor;
    	ChineseCharacter = entry.chineseCharacter;
    	WesternCharacter = entry.westernCharacter;
    	BackgroundColor = entry.backgroundColor;
    	WordsOutputDirection = entry.wordsOutputDirection;
    	WordsOutputModel = entry.wordsOutputModel;
    	LeftCornerX = entry.leftCornerX;
    	LeftCornerY = entry.leftCornerY;
    	RightCornerX = entry.rightCornerX;
    	RightCornerY = entry.rightCornerY;
    	OutputWordsStartX = entry.outputWordsStartX;
    	OutputWordsStartY = entry.outputWordsStartY;
    }

    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownTGuidanceTemplateAnswer(deviceResultBuffer);
	}
    
    public int TGuidanceNo;//0代表新增
    public int OutputHeight;
    public int OutputWidth;
    public int UpLeftCornerLeft;
    public int UpLeftCornerUp;
    public int FontColor;//0：黑  255：红  65280：绿  16711680：蓝
    public int ChineseCharacter;
    public int WesternCharacter;
    public int BackgroundColor;//0：黑  255：红  65280：绿  16711680：蓝
    public int WordsOutputDirection;
    public int WordsOutputModel;
    public int LeftCornerX;
    public int LeftCornerY;
    public int RightCornerX;
    public int RightCornerY;
    public int OutputWordsStartX;
    public int OutputWordsStartY;
    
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
	public CMD_5U_065_TGuidanceTemplate_set() {
    	super("SetTGuidanceTemplate",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.TGuidanceTemplate.getIndex());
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
    	TGuidanceNo = param.getIntValue("tgNo");//entry.tguidanceNo;
    	OutputHeight = param.getIntValue("outputHeight");//entry.outputHeight;
    	OutputWidth = param.getIntValue("outputWidth");//entry.outputWidth;
    	UpLeftCornerLeft =  param.getIntValue("upLeftCornerLeft");//entry.upLeftCornerLeft;
    	UpLeftCornerUp = param.getIntValue("upLeftCornerUp");//entry.upLeftCornerUp;
    	FontColor = param.getIntValue("fontColor");//entry.fontColor;
    	ChineseCharacter = param.getIntValue("chineseCharacter");//entry.chineseCharacter;
    	WesternCharacter = param.getIntValue("westernCharacter");//entry.westernCharacter;
    	BackgroundColor = param.getIntValue("backgroundColor");//entry.backgroundColor;
    	WordsOutputDirection = param.getIntValue("wordsOutputDirection");//entry.wordsOutputDirection;
    	WordsOutputModel = param.getIntValue("wordsOutputModel");//entry.wordsOutputModel;
    	LeftCornerX = param.getIntValue("leftCornerX");//entry.leftCornerX;
    	LeftCornerY = param.getIntValue("leftCornerY");//entry.leftCornerY;
    	RightCornerX = param.getIntValue("rightCornerX");//entry.rightCornerX;
    	RightCornerY = param.getIntValue("rightCornerY");//entry.rightCornerY;
    	OutputWordsStartX = param.getIntValue("outputWordsStartX");//outputWordsStartX;
    	OutputWordsStartY = param.getIntValue("outputWordsStartY");//entry.outputWordsStartY;
    	if (TGuidanceNo == 0) 
    		operationName = "AddTGuidanceTemplate";
	}
}
