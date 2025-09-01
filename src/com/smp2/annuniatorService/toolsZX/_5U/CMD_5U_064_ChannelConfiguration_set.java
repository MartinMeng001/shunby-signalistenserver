package com.smp2.annuniatorService.toolsZX._5U;

import java.util.Iterator;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import communicate.ownCommand.ownChannelConfigurationAnswer;
import communicate.ownCommand.ownChannelConfigurationEntry;
import communicate.ownCommand.ownCommandAnswerBase;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownLaneDirection;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.ownCommand.ownChannelConfigurationEntry.ChannelConfiguration;

public class CMD_5U_064_ChannelConfiguration_set extends RequestCmdOperationObject {
	public CMD_5U_064_ChannelConfiguration_set(ownChannelConfigurationEntry entry)
    {
    	super("SetChannelConfiguration",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ChannelConfiguration.getIndex());
    	for (ChannelConfiguration item : entry.channelConfigurationVector)
    	{
    		ChannelConfiguration_5U C = new ChannelConfiguration_5U();
    		
    		C.North[0] = item.northChanne.getLaneDirection().getStraight()?1:0;
    		C.North[1] = item.northChanne.getLaneDirection().getTurnLeft()?1:0;
    		C.North[2] = item.northChanne.getLaneDirection().getTurnRight()?1:0;
    		C.North[3] = item.northChanne.getLaneDirection().getSidewalk()?1:0;
    		C.North[4] = item.northChanne.getLaneDirection().getNonMotorized()?1:0;
    		C.North[5] = item.northChanne.getLaneDirection().getTurnRound()?1:0;
    		C.North[6] = item.northChanne.getLaneDirection().getExtend1()?1:0;
    		C.North[7] = item.northChanne.getLaneDirection().getExtend2()?1:0;
    		
    		C.East[0] = item.eastChanne.getLaneDirection().getStraight()?1:0;
    		C.East[1] = item.eastChanne.getLaneDirection().getTurnLeft()?1:0;
    		C.East[2] = item.eastChanne.getLaneDirection().getTurnRight()?1:0;
    		C.East[3] = item.eastChanne.getLaneDirection().getSidewalk()?1:0;
    		C.East[4] = item.eastChanne.getLaneDirection().getNonMotorized()?1:0;
    		C.East[5] = item.eastChanne.getLaneDirection().getTurnRound()?1:0;
    		C.East[6] = item.eastChanne.getLaneDirection().getExtend1()?1:0;
    		C.East[7] = item.eastChanne.getLaneDirection().getExtend2()?1:0;
    		
    		C.South[0] = item.southChanne.getLaneDirection().getStraight()?1:0;
    		C.South[1] = item.southChanne.getLaneDirection().getTurnLeft()?1:0;
    		C.South[2] = item.southChanne.getLaneDirection().getTurnRight()?1:0;
    		C.South[3] = item.southChanne.getLaneDirection().getSidewalk()?1:0;
    		C.South[4] = item.southChanne.getLaneDirection().getNonMotorized()?1:0;
    		C.South[5] = item.southChanne.getLaneDirection().getTurnRound()?1:0;
    		C.South[6] = item.southChanne.getLaneDirection().getExtend1()?1:0;
    		C.South[7] = item.southChanne.getLaneDirection().getExtend2()?1:0;
    		
    		C.West[0] = item.westChanne.getLaneDirection().getStraight()?1:0;
    		C.West[1] = item.westChanne.getLaneDirection().getTurnLeft()?1:0;
    		C.West[2] = item.westChanne.getLaneDirection().getTurnRight()?1:0;
    		C.West[3] = item.westChanne.getLaneDirection().getSidewalk()?1:0;
    		C.West[4] = item.westChanne.getLaneDirection().getNonMotorized()?1:0;
    		C.West[5] = item.westChanne.getLaneDirection().getTurnRound()?1:0;
    		C.West[6] = item.westChanne.getLaneDirection().getExtend1()?1:0;
    		C.West[7] = item.westChanne.getLaneDirection().getExtend2()?1:0;
    		
    		ChannelConfiguration.add(C);
		}
    }

    public Vector<ChannelConfiguration_5U> ChannelConfiguration = new Vector<ChannelConfiguration_5U>();
    
    public ownCommandAnswerBase Parse_set(JSONObject param)  throws Exception
	{
    	//byte [] deviceResultBuffer = new byte[]{CommandType, OperationObject, 0, 0, 0,0,0,0,0,0,0,0,0,0,0};
    	int len = param.getJSONArray("Bytes").size();
    	byte [] deviceResultBuffer = new byte[len];
		for (int i = 0; i < len; i++)
			deviceResultBuffer[i] = param.getJSONArray("Bytes").getByte(i);
    	return new ownChannelConfigurationAnswer(deviceResultBuffer);
	}
    public class ChannelConfiguration_5U
    {
        public ChannelConfiguration_5U()
        {
            North = new int[] { 0, 0, 0, 0, 0, 0, 0, 0 };
            East = new int[] { 0, 0, 0, 0, 0, 0, 0, 0 };
            South = new int[] { 0, 0, 0, 0, 0, 0, 0, 0 };
            West = new int[] { 0, 0, 0, 0, 0, 0, 0, 0 };
        }
        public int[] North;
        public int[] East;
        public int[] South;
        public int[] West;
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
	public CMD_5U_064_ChannelConfiguration_set() {
    	super("SetChannelConfiguration",(byte)ownCommandBase.ownCommandType.SetUpAnswer.getIndex(),
    			(byte)ownCommandBase.ownOperationObject.ChannelConfiguration.getIndex());
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		//jsonobj2params(param);
		ownChannelConfigurationEntry entry = jsonObj2Entry(param);
		entry2params(entry);
		JSONObject rtnmap = wsClient.setCmdAnswer1_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
	public ownChannelConfigurationEntry jsonObj2Entry(JSONObject param) throws Exception {
		JSONArray array = param.getJSONArray("signallithts");//JSONArray.fromObject(map.get("channelConfiguration").toString()); 
		ownChannelConfigurationEntry enty = new ownChannelConfigurationEntry();

	     for (Iterator<Object> iter = array.iterator(); iter.hasNext(); ) {
		       JSONObject jsonObject = (JSONObject)iter.next();
		       if((jsonObject.getString("available").equals("1")))
		       {
		    	   enty.channelConfigurationVector.add(getChannelItem(jsonObject.getString("direction"), jsonObject.getString("lights"), enty));
		       }
		       else
		       {
		    	   enty.channelConfigurationVector.add(getChannelItem("", "", enty));
		       }
	     }
//		 for(Iterator<Object> iter = array.iterator(); iter.hasNext();){ 
//			 JSONObject jsonObject = (JSONObject)iter.next();
//			 ChannelConfiguration item  = enty.getChannelConfiguration(); 
//			 item.northChanne.setLaneDirection(new ownLaneDirection(jsonObject.getIntValue("northChanne")));
//			 item.eastChanne.setLaneDirection(new ownLaneDirection(jsonObject.getIntValue("eastChanne")));
//			 item.southChanne.setLaneDirection(new ownLaneDirection(jsonObject.getIntValue("southChanne")));
//			 item.westChanne.setLaneDirection(new ownLaneDirection(jsonObject.getIntValue("westChanne")));
//			 enty.channelConfigurationVector.add(item);
//		 }
		 return enty;
	}
	protected void entry2params(ownChannelConfigurationEntry entry) {
    	for (ChannelConfiguration item : entry.channelConfigurationVector)
    	{
    		ChannelConfiguration_5U C = new ChannelConfiguration_5U();
    		
    		C.North[0] = item.northChanne.getLaneDirection().getStraight()?1:0;
    		C.North[1] = item.northChanne.getLaneDirection().getTurnLeft()?1:0;
    		C.North[2] = item.northChanne.getLaneDirection().getTurnRight()?1:0;
    		C.North[3] = item.northChanne.getLaneDirection().getSidewalk()?1:0;
    		C.North[4] = item.northChanne.getLaneDirection().getNonMotorized()?1:0;
    		C.North[5] = item.northChanne.getLaneDirection().getTurnRound()?1:0;
    		C.North[6] = item.northChanne.getLaneDirection().getExtend1()?1:0;
    		C.North[7] = item.northChanne.getLaneDirection().getExtend2()?1:0;
    		
    		C.East[0] = item.eastChanne.getLaneDirection().getStraight()?1:0;
    		C.East[1] = item.eastChanne.getLaneDirection().getTurnLeft()?1:0;
    		C.East[2] = item.eastChanne.getLaneDirection().getTurnRight()?1:0;
    		C.East[3] = item.eastChanne.getLaneDirection().getSidewalk()?1:0;
    		C.East[4] = item.eastChanne.getLaneDirection().getNonMotorized()?1:0;
    		C.East[5] = item.eastChanne.getLaneDirection().getTurnRound()?1:0;
    		C.East[6] = item.eastChanne.getLaneDirection().getExtend1()?1:0;
    		C.East[7] = item.eastChanne.getLaneDirection().getExtend2()?1:0;
    		
    		C.South[0] = item.southChanne.getLaneDirection().getStraight()?1:0;
    		C.South[1] = item.southChanne.getLaneDirection().getTurnLeft()?1:0;
    		C.South[2] = item.southChanne.getLaneDirection().getTurnRight()?1:0;
    		C.South[3] = item.southChanne.getLaneDirection().getSidewalk()?1:0;
    		C.South[4] = item.southChanne.getLaneDirection().getNonMotorized()?1:0;
    		C.South[5] = item.southChanne.getLaneDirection().getTurnRound()?1:0;
    		C.South[6] = item.southChanne.getLaneDirection().getExtend1()?1:0;
    		C.South[7] = item.southChanne.getLaneDirection().getExtend2()?1:0;
    		
    		C.West[0] = item.westChanne.getLaneDirection().getStraight()?1:0;
    		C.West[1] = item.westChanne.getLaneDirection().getTurnLeft()?1:0;
    		C.West[2] = item.westChanne.getLaneDirection().getTurnRight()?1:0;
    		C.West[3] = item.westChanne.getLaneDirection().getSidewalk()?1:0;
    		C.West[4] = item.westChanne.getLaneDirection().getNonMotorized()?1:0;
    		C.West[5] = item.westChanne.getLaneDirection().getTurnRound()?1:0;
    		C.West[6] = item.westChanne.getLaneDirection().getExtend1()?1:0;
    		C.West[7] = item.westChanne.getLaneDirection().getExtend2()?1:0;
    		
    		ChannelConfiguration.add(C);
		}
	}
	   public ChannelConfiguration getChannelItem(String direct, String lightstr, ownChannelConfigurationEntry enty)
	   {
		   ChannelConfiguration item  = enty.getChannelConfiguration();
		   int light=ChannelNumByStr(lightstr);
		   item.northChanne.setLaneDirection(new ownLaneDirection(0));item.eastChanne.setLaneDirection(new ownLaneDirection(0));
		   item.southChanne.setLaneDirection(new ownLaneDirection(0));item.westChanne.setLaneDirection(new ownLaneDirection(0));
		   if(direct.equals("1")){item.northChanne.setLaneDirection(new ownLaneDirection(light));}
		   if(direct.equals("4")){item.eastChanne.setLaneDirection(new ownLaneDirection(light));}
		   if(direct.equals("7")){item.southChanne.setLaneDirection(new ownLaneDirection(light));}
		   if(direct.equals("A")){item.westChanne.setLaneDirection(new ownLaneDirection(light));}
		   return item;
	   }
	   public int ChannelNumByStr(String numstr)
	   {
		   if(numstr.equals("1")) return 0x1;
		   if(numstr.equals("2")) return 0x2;
		   if(numstr.equals("3")) return 0x4;
		   if(numstr.equals("4")) return 0x8;
		   if(numstr.equals("5")) return 0x10;
		   if(numstr.equals("6")) return 0x20;
		   if(numstr.equals("7")) return 0x40;
		   if(numstr.equals("8")) return 0x80;
		   return 0;
	   }
}
