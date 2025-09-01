package com.smp2.annuniatorService.toolsZX._4U;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbOutputDetectionEntry;

public class CMD_4U_E4_GetOutDetect extends RequestCmdOperationObject {
	public CMD_4U_E4_GetOutDetect() {
		super("GetOutDetect");
	}
	
	public sbOutputDetectionEntry Parse_4U(JSONObject param) throws Exception {
		sbOutputDetectionEntry ret = new sbOutputDetectionEntry(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbOutputDetectionEntry(sbOperationObject.GetOutputDetection, tmp);

			if (ret.getSucceed()) {
	            ret.East.RedLight.setCurrentStatus(ret.getDevBuffer()[4] & 0xFF);
	            ret.East.YellowLight.setCurrentStatus(ret.getDevBuffer()[5] & 0xFF);
	            ret.East.GreenLight.setCurrentStatus(ret.getDevBuffer()[6] & 0xFF); 
	            
	            ret.West.RedLight.setCurrentStatus(ret.getDevBuffer()[7] & 0xFF);
	            ret.West.YellowLight.setCurrentStatus(ret.getDevBuffer()[8] & 0xFF);
	            ret.West.GreenLight.setCurrentStatus(ret.getDevBuffer()[9] & 0xFF); 
	            
	            ret.South.RedLight.setCurrentStatus(ret.getDevBuffer()[10] & 0xFF);
	            ret.South.YellowLight.setCurrentStatus(ret.getDevBuffer()[11] & 0xFF);
	            ret.South.GreenLight.setCurrentStatus(ret.getDevBuffer()[12] & 0xFF); 
	            
	            ret.North.RedLight.setCurrentStatus(ret.getDevBuffer()[13] & 0xFF);
	            ret.North.YellowLight.setCurrentStatus(ret.getDevBuffer()[14] & 0xFF);
	            ret.North.GreenLight.setCurrentStatus(ret.getDevBuffer()[15] & 0xFF);
	        }

			return ret;
		}
		return ret;
	}
	
	public JSONObject entry2JsonObj(sbOutputDetectionEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
	    if(rtn.getSucceed()){
	    	rtnmap.put("success", "ok");		    	
	    	rtnmap.put("erd11", rtn.East.RedLight.isLeft()==true?"1":"0");
	    	rtnmap.put("erd21", rtn.East.RedLight.isStraight()==true?"1":"0");
	    	rtnmap.put("erd31", rtn.East.RedLight.isRight()==true?"1":"0");
	    	rtnmap.put("erd41", rtn.East.RedLight.isNonMotorized()==true?"1":"0");
	    	rtnmap.put("erd51", rtn.East.RedLight.isAlternate()==true?"1":"0");
	    	rtnmap.put("erd61", rtn.East.RedLight.isSideWalk1()==true?"1":"0");
	    	rtnmap.put("erd71", rtn.East.RedLight.isSideWalk2()==true?"1":"0");
	    	
	    	rtnmap.put("erd12", rtn.East.YellowLight.isLeft()==true?"1":"0");
	    	rtnmap.put("erd22", rtn.East.YellowLight.isStraight()==true?"1":"0");
	    	rtnmap.put("erd32", rtn.East.YellowLight.isRight()==true?"1":"0");
	    	rtnmap.put("erd42", rtn.East.YellowLight.isNonMotorized()==true?"1":"0");
	    	rtnmap.put("erd52", rtn.East.YellowLight.isAlternate()==true?"1":"0");
	    	rtnmap.put("erd62", rtn.East.YellowLight.isSideWalk1()==true?"1":"0");
	    	rtnmap.put("erd72", rtn.East.YellowLight.isSideWalk2()==true?"1":"0");
	    	
	    	rtnmap.put("erd13", rtn.East.GreenLight.isLeft()==true?"1":"0");
	    	rtnmap.put("erd23", rtn.East.GreenLight.isStraight()==true?"1":"0");
	    	rtnmap.put("erd33", rtn.East.GreenLight.isRight()==true?"1":"0");
	    	rtnmap.put("erd43", rtn.East.GreenLight.isNonMotorized()==true?"1":"0");
	    	rtnmap.put("erd53", rtn.East.GreenLight.isAlternate()==true?"1":"0");
	    	rtnmap.put("erd63", rtn.East.GreenLight.isSideWalk1()==true?"1":"0");
	    	rtnmap.put("erd73", rtn.East.GreenLight.isSideWalk2()==true?"1":"0");
	    	
	    	rtnmap.put("wrd11", rtn.West.RedLight.isLeft()==true?"1":"0");
	    	rtnmap.put("wrd21", rtn.West.RedLight.isStraight()==true?"1":"0");
	    	rtnmap.put("wrd31", rtn.West.RedLight.isRight()==true?"1":"0");
	    	rtnmap.put("wrd41", rtn.West.RedLight.isNonMotorized()==true?"1":"0");
	    	rtnmap.put("wrd51", rtn.West.RedLight.isAlternate()==true?"1":"0");
	    	rtnmap.put("wrd61", rtn.West.RedLight.isSideWalk1()==true?"1":"0");
	    	rtnmap.put("wrd71", rtn.West.RedLight.isSideWalk2()==true?"1":"0");
	    	
	    	rtnmap.put("wrd12", rtn.West.YellowLight.isLeft()==true?"1":"0");
	    	rtnmap.put("wrd22", rtn.West.YellowLight.isStraight()==true?"1":"0");
	    	rtnmap.put("wrd32", rtn.West.YellowLight.isRight()==true?"1":"0");
	    	rtnmap.put("wrd42", rtn.West.YellowLight.isNonMotorized()==true?"1":"0");
	    	rtnmap.put("wrd52", rtn.West.YellowLight.isAlternate()==true?"1":"0");
	    	rtnmap.put("wrd62", rtn.West.YellowLight.isSideWalk1()==true?"1":"0");
	    	rtnmap.put("wrd72", rtn.West.YellowLight.isSideWalk2()==true?"1":"0");
	    	
	    	rtnmap.put("wrd13", rtn.West.GreenLight.isLeft()==true?"1":"0");
	    	rtnmap.put("wrd23", rtn.West.GreenLight.isStraight()==true?"1":"0");
	    	rtnmap.put("wrd33", rtn.West.GreenLight.isRight()==true?"1":"0");
	    	rtnmap.put("wrd43", rtn.West.GreenLight.isNonMotorized()==true?"1":"0");
	    	rtnmap.put("wrd53", rtn.West.GreenLight.isAlternate()==true?"1":"0");
	    	rtnmap.put("wrd63", rtn.West.GreenLight.isSideWalk1()==true?"1":"0");
	    	rtnmap.put("wrd73", rtn.West.GreenLight.isSideWalk2()==true?"1":"0");
	    	
		   
	    	rtnmap.put("srd11", rtn.South.RedLight.isLeft()==true?"1":"0");
	    	rtnmap.put("srd21", rtn.South.RedLight.isStraight()==true?"1":"0");
	    	rtnmap.put("srd31", rtn.South.RedLight.isRight()==true?"1":"0");
	    	rtnmap.put("srd41", rtn.South.RedLight.isNonMotorized()==true?"1":"0");
	    	rtnmap.put("srd51", rtn.South.RedLight.isAlternate()==true?"1":"0");
	    	rtnmap.put("srd61", rtn.South.RedLight.isSideWalk1()==true?"1":"0");
	    	rtnmap.put("srd71", rtn.South.RedLight.isSideWalk2()==true?"1":"0");
	    	
	    	rtnmap.put("srd12", rtn.South.YellowLight.isLeft()==true?"1":"0");
	    	rtnmap.put("srd22", rtn.South.YellowLight.isStraight()==true?"1":"0");
	    	rtnmap.put("srd32", rtn.South.YellowLight.isRight()==true?"1":"0");
	    	rtnmap.put("srd42", rtn.South.YellowLight.isNonMotorized()==true?"1":"0");
	    	rtnmap.put("srd52", rtn.South.YellowLight.isAlternate()==true?"1":"0");
	    	rtnmap.put("srd62", rtn.South.YellowLight.isSideWalk1()==true?"1":"0");
	    	rtnmap.put("srd72", rtn.South.YellowLight.isSideWalk2()==true?"1":"0");
	    	
	    	rtnmap.put("srd13", rtn.South.GreenLight.isLeft()==true?"1":"0");
	    	rtnmap.put("srd23", rtn.South.GreenLight.isStraight()==true?"1":"0");
	    	rtnmap.put("srd33", rtn.South.GreenLight.isRight()==true?"1":"0");
	    	rtnmap.put("srd43", rtn.South.GreenLight.isNonMotorized()==true?"1":"0");
	    	rtnmap.put("srd53", rtn.South.GreenLight.isAlternate()==true?"1":"0");
	    	rtnmap.put("srd63", rtn.South.GreenLight.isSideWalk1()==true?"1":"0");
	    	rtnmap.put("srd73", rtn.South.GreenLight.isSideWalk2()==true?"1":"0");
	    	
	    	rtnmap.put("nrd11", rtn.North.RedLight.isLeft()==true?"1":"0");
	    	rtnmap.put("nrd21", rtn.North.RedLight.isStraight()==true?"1":"0");
	    	rtnmap.put("nrd31", rtn.North.RedLight.isRight()==true?"1":"0");
	    	rtnmap.put("nrd41", rtn.North.RedLight.isNonMotorized()==true?"1":"0");
	    	rtnmap.put("nrd51", rtn.North.RedLight.isAlternate()==true?"1":"0");
	    	rtnmap.put("nrd61", rtn.North.RedLight.isSideWalk1()==true?"1":"0");
	    	rtnmap.put("nrd71", rtn.North.RedLight.isSideWalk2()==true?"1":"0");
	    	
	    	rtnmap.put("nrd12", rtn.North.YellowLight.isLeft()==true?"1":"0");
	    	rtnmap.put("nrd22", rtn.North.YellowLight.isStraight()==true?"1":"0");
	    	rtnmap.put("nrd32", rtn.North.YellowLight.isRight()==true?"1":"0");
	    	rtnmap.put("nrd42", rtn.North.YellowLight.isNonMotorized()==true?"1":"0");
	    	rtnmap.put("nrd52", rtn.North.YellowLight.isAlternate()==true?"1":"0");
	    	rtnmap.put("nrd62", rtn.North.YellowLight.isSideWalk1()==true?"1":"0");
	    	rtnmap.put("nrd72", rtn.North.YellowLight.isSideWalk2()==true?"1":"0");
	    	
	    	rtnmap.put("nrd13", rtn.North.GreenLight.isLeft()==true?"1":"0");
	    	rtnmap.put("nrd23", rtn.North.GreenLight.isStraight()==true?"1":"0");
	    	rtnmap.put("nrd33", rtn.North.GreenLight.isRight()==true?"1":"0");
	    	rtnmap.put("nrd43", rtn.North.GreenLight.isNonMotorized()==true?"1":"0");
	    	rtnmap.put("nrd53", rtn.North.GreenLight.isAlternate()==true?"1":"0");
	    	rtnmap.put("nrd63", rtn.North.GreenLight.isSideWalk1()==true?"1":"0");
	    	rtnmap.put("nrd73", rtn.North.GreenLight.isSideWalk2()==true?"1":"0");

	    }else{
	    	rtnmap.put("success", "");
	    }
		return rtnmap;
	}

	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		//if(param==null) return null;
		//ProjectID = param.getIntValue("SchemeNo");
		sbOutputDetectionEntry rtn = (sbOutputDetectionEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
