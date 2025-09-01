package com.smp2.annuniatorService.toolsZX._4U;

import java.util.ArrayList;
import java.util.Map;

import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbCommandEntry;
import communicate.sbCommand.sbSensingParametersEntry;

public class CMD_4U_9A_GetInduce extends RequestCmdOperationObject {
	public CMD_4U_9A_GetInduce() {
		super("GetInduce");
	}
	
	public sbCommandEntry Parse_4U(JSONObject param) throws Exception{
		sbSensingParametersEntry ret = new sbSensingParametersEntry(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbSensingParametersEntry(sbOperationObject.QuerySensingParameters, tmp);
			if (ret.getSucceed()) {
				ret.setStepNumber((ret.getDevBuffer()[4] & 0xFF));
	            ret.setMainPhaseStep((ret.getDevBuffer()[5] & 0xFF));
	            ret.setSubPhaseStep((ret.getDevBuffer()[6] & 0xFF));
	            ret.setPhaseMinGreenTime1((ret.getDevBuffer()[7] & 0xFF));
	            ret.setPhaseMaxGreenTime1((ret.getDevBuffer()[8] & 0xFF));
	            ret.setPhaseMinGreenTime2((ret.getDevBuffer()[9] & 0xFF));
	            ret.setPhaseMaxGreenTime2((ret.getDevBuffer()[10] & 0xFF));
	            ret.setPhaseMinGreenTime3((ret.getDevBuffer()[11] & 0xFF));
	            ret.setPhaseMaxGreenTime3((ret.getDevBuffer()[12] & 0xFF));
	            ret.setPhaseMinGreenTime4((ret.getDevBuffer()[13] & 0xFF));
	            ret.setPhaseMaxGreenTime4((ret.getDevBuffer()[14] & 0xFF));
	            ret.setPhaseMinGreenTime5((ret.getDevBuffer()[15] & 0xFF));
	            ret.setPhaseMaxGreenTime5((ret.getDevBuffer()[16] & 0xFF));
	            ret.setPhaseMinGreenTime6((ret.getDevBuffer()[17] & 0xFF));
	            ret.setPhaseMaxGreenTime6((ret.getDevBuffer()[18] & 0xFF));
	            ret.setPhaseMinGreenTime7((ret.getDevBuffer()[19] & 0xFF));
	            ret.setPhaseMaxGreenTime7((ret.getDevBuffer()[20] & 0xFF));
	            ret.setPhaseMinGreenTime8((ret.getDevBuffer()[21] & 0xFF));
	            ret.setPhaseMaxGreenTime8((ret.getDevBuffer()[22] & 0xFF));
	            ret.setPhaseMinGreenTime9((ret.getDevBuffer()[23] & 0xFF));
	            ret.setPhaseMaxGreenTime9((ret.getDevBuffer()[24] & 0xFF));
	            ret.setPhaseMinGreenTime10((ret.getDevBuffer()[25] & 0xFF));
	            ret.setPhaseMaxGreenTime10((ret.getDevBuffer()[26] & 0xFF));
	            ret.setPhaseMinGreenTime11((ret.getDevBuffer()[27] & 0xFF));
	            ret.setPhaseMaxGreenTime11((ret.getDevBuffer()[28] & 0xFF));
	            ret.setPhaseMinGreenTime12((ret.getDevBuffer()[29] & 0xFF));
	            ret.setPhaseMaxGreenTime12((ret.getDevBuffer()[30] & 0xFF));
	            ret.setPhaseMinGreenTime13((ret.getDevBuffer()[31] & 0xFF));
	            ret.setPhaseMaxGreenTime13((ret.getDevBuffer()[32] & 0xFF));
	            ret.setPhaseMinGreenTime14((ret.getDevBuffer()[33] & 0xFF));
	            ret.setPhaseMaxGreenTime14((ret.getDevBuffer()[34] & 0xFF));
	            ret.setPhaseMinGreenTime15((ret.getDevBuffer()[35] & 0xFF));
	            ret.setPhaseMaxGreenTime15((ret.getDevBuffer()[37] & 0xFF));
	            ret.setPhaseMinGreenTime16((ret.getDevBuffer()[38] & 0xFF));
	            ret.setPhaseMaxGreenTime16((ret.getDevBuffer()[39] & 0xFF));
	            ret.setPhaseMinGreenTime17((ret.getDevBuffer()[40] & 0xFF));
	            ret.setPhaseMaxGreenTime17((ret.getDevBuffer()[41] & 0xFF));
	            ret.setPhaseMinGreenTime18((ret.getDevBuffer()[42] & 0xFF));
	            ret.setPhaseMaxGreenTime18((ret.getDevBuffer()[43] & 0xFF));
	            ret.setPhaseMinGreenTime19((ret.getDevBuffer()[44] & 0xFF));
	            ret.setPhaseMaxGreenTime19((ret.getDevBuffer()[45] & 0xFF));
	            ret.setPhaseMinGreenTime20((ret.getDevBuffer()[46] & 0xFF));
	            ret.setPhaseMaxGreenTime20((ret.getDevBuffer()[47] & 0xFF));
	            ret.setPhaseMinGreenTime21((ret.getDevBuffer()[48] & 0xFF));
	            ret.setPhaseMaxGreenTime21((ret.getDevBuffer()[49] & 0xFF));
	            ret.setPhaseMinGreenTime22((ret.getDevBuffer()[50] & 0xFF));
	            ret.setPhaseMaxGreenTime22((ret.getDevBuffer()[51] & 0xFF));
	            ret.setPhaseMinGreenTime23((ret.getDevBuffer()[52] & 0xFF));
	            ret.setPhaseMaxGreenTime23((ret.getDevBuffer()[53] & 0xFF));
	            ret.setPhaseMinGreenTime24((ret.getDevBuffer()[54] & 0xFF));
	            ret.setPhaseMaxGreenTime24((ret.getDevBuffer()[55] & 0xFF));
			}
			return ret;
		}
		return ret;
	}
	
	public JSONObject entry2JsonObj(sbSensingParametersEntry rtn) throws Exception {
		JSONObject rtnmap = new JSONObject();
		ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
		if (rtn.getSucceed()){			
	    	rtnmap.put("success", "ok");		    	
	    	rtnmap.put("mphasestep", rtn.getMainPhaseStep());
	    	rtnmap.put("ophasestep", rtn.getSubPhaseStep());
	    	rtnmap.put("stepnum", rtn.getStepNumber());
	    	
	    	for(int i=0;i<24;i++){
		    	JSONObject m = new JSONObject();
		    	int mingreensecond = 0;
		    	int maxgreensecond = 0;
		    	switch (i) {
		    	    case 0: mingreensecond = rtn.getPhaseMinGreenTime1(); maxgreensecond = rtn.getPhaseMaxGreenTime1(); break;
		    	    case 1: mingreensecond = rtn.getPhaseMinGreenTime2(); maxgreensecond = rtn.getPhaseMaxGreenTime2(); break;
		    	    case 2: mingreensecond = rtn.getPhaseMinGreenTime3(); maxgreensecond = rtn.getPhaseMaxGreenTime3(); break;
		    	    case 3: mingreensecond = rtn.getPhaseMinGreenTime4(); maxgreensecond = rtn.getPhaseMaxGreenTime4(); break;
		    	    case 4: mingreensecond = rtn.getPhaseMinGreenTime5(); maxgreensecond = rtn.getPhaseMaxGreenTime5(); break;
		    	    case 5: mingreensecond = rtn.getPhaseMinGreenTime6(); maxgreensecond = rtn.getPhaseMaxGreenTime6(); break;
		    	    case 6: mingreensecond = rtn.getPhaseMinGreenTime7(); maxgreensecond = rtn.getPhaseMaxGreenTime7(); break;
		    	    case 7: mingreensecond = rtn.getPhaseMinGreenTime8(); maxgreensecond = rtn.getPhaseMaxGreenTime8(); break;
		    	    case 8: mingreensecond = rtn.getPhaseMinGreenTime9(); maxgreensecond = rtn.getPhaseMaxGreenTime9(); break;
		    	    case 9: mingreensecond = rtn.getPhaseMinGreenTime10(); maxgreensecond = rtn.getPhaseMaxGreenTime10(); break;
		    	    case 10: mingreensecond = rtn.getPhaseMinGreenTime11(); maxgreensecond = rtn.getPhaseMaxGreenTime11(); break;
		    	    case 11: mingreensecond = rtn.getPhaseMinGreenTime12(); maxgreensecond = rtn.getPhaseMaxGreenTime12(); break;
		    	    case 12: mingreensecond = rtn.getPhaseMinGreenTime13(); maxgreensecond = rtn.getPhaseMaxGreenTime13(); break;
		    	    case 13: mingreensecond = rtn.getPhaseMinGreenTime14(); maxgreensecond = rtn.getPhaseMaxGreenTime14(); break;
		    	    case 14: mingreensecond = rtn.getPhaseMinGreenTime15(); maxgreensecond = rtn.getPhaseMaxGreenTime15(); break;
		    	    case 15: mingreensecond = rtn.getPhaseMinGreenTime16(); maxgreensecond = rtn.getPhaseMaxGreenTime16(); break;
		    	    case 16: mingreensecond = rtn.getPhaseMinGreenTime17(); maxgreensecond = rtn.getPhaseMaxGreenTime17(); break;
		    	    case 17: mingreensecond = rtn.getPhaseMinGreenTime18(); maxgreensecond = rtn.getPhaseMaxGreenTime18(); break;
		    	    case 18: mingreensecond = rtn.getPhaseMinGreenTime19(); maxgreensecond = rtn.getPhaseMaxGreenTime19(); break;
		    	    case 19: mingreensecond = rtn.getPhaseMinGreenTime20(); maxgreensecond = rtn.getPhaseMaxGreenTime20(); break;
		    	    case 20: mingreensecond = rtn.getPhaseMinGreenTime21(); maxgreensecond = rtn.getPhaseMaxGreenTime21(); break;
		    	    case 21: mingreensecond = rtn.getPhaseMinGreenTime22(); maxgreensecond = rtn.getPhaseMaxGreenTime22(); break;
		    	    case 22: mingreensecond = rtn.getPhaseMinGreenTime23(); maxgreensecond = rtn.getPhaseMaxGreenTime23(); break;
		    	    case 23: mingreensecond = rtn.getPhaseMinGreenTime24(); maxgreensecond = rtn.getPhaseMaxGreenTime24(); break;
		    	}
		    	m.put("code", i+1);
				m.put("mingreen", mingreensecond);
				m.put("maxgreen", maxgreensecond);					
				al.add(m);
	    	}
			rtnmap.put("total", 24);
			rtnmap.put("rows", al);  
	    }else{
	    	rtnmap.put("success", "");	
	    	
	    }
		return rtnmap;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		sbSensingParametersEntry rtn = (sbSensingParametersEntry)wsClient.getCmdAnswer_4U(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
