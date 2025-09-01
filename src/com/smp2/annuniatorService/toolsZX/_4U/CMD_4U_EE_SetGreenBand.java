package com.smp2.annuniatorService.toolsZX._4U;

import java.util.Iterator;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbGreenWaveEntry;
import communicate.sbCommand.sbGreenWaveEntry.sbRunningConfigurationEntry;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_EE_SetGreenBand extends RequestCmdOperationObject {
	public CMD_4U_EE_SetGreenBand(sbGreenWaveEntry entry) {
		super("SetGreenBand");
		BuildCommandJson(entry);
	}
	
	public Vector<GreenBandConfig_4U> GreenBandList = new Vector<GreenBandConfig_4U>();

    public void AddGreenBandConfig(String startTime, int phaseDiff, int projectId, String direction_out, String direction_in)
    {
        GreenBandConfig_4U GreenBand = new GreenBandConfig_4U();
        GreenBand.StartTime = startTime;
        GreenBand.PhaseDiff = phaseDiff;
        GreenBand.ProjectId = projectId;
        GreenBand.DirectionOut = direction_out;
        GreenBand.DirectionIn = direction_in;
        GreenBandList.add(GreenBand);
    }
    
    public void BuildCommandJson(sbGreenWaveEntry _Entry)
    {
    	try
		{
    		int count = _Entry.RunningConfigurationList.size();
	        for (int i = 0; i < count; i++) {
	        	sbRunningConfigurationEntry sb = _Entry.RunningConfigurationList.get(i);
	            
	            String startTime = String.format("%02d:%02d:00", sb.getStartHour(),sb.getStartMinute());
	            int diff = sb.getEndHour() *100 + sb.getEndMinute();
	            String out = DirectionConvert(sb.getDirectionA());
	            String in = DirectionConvert(sb.getDirectionB());
	            int pid = sb.getSchemeNo();
	            
				AddGreenBandConfig(startTime, diff, pid, out, in);
	        }
		}
		catch(Exception e)
		{
			System.out.println(e.toString());
		}
    }
	
	public sbStandardAnswer Parse_4U(JSONObject param) throws Exception
	{
		sbStandardAnswer ret = new sbStandardAnswer(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			ret = new sbStandardAnswer(sbOperationObject.SetGreenWave, tmp);

			

			return ret;
		}

		return ret;
	}
	
	public class GreenBandConfig_4U//绿波带
    {
        public GreenBandConfig_4U()
        {
            StartTime = "00:00:00";
            PhaseDiff = 0;
            ProjectId = 0;
        }
        public String StartTime;
        public int PhaseDiff;
        public int ProjectId;
        public String DirectionOut;//0"Null" 1"East" 2"West" 3"South" 4"North"
        public String DirectionIn;//0"Null" 1"East" 2"West" 3"South" 4"North"
    }
	
	public String DirectionConvert(int d)
	{
		String direction = "Null";
		switch(d)
		{
		case 1:
			direction = "East";
			break;
		case 2:
			direction = "West";
			break;
		case 3:
			direction = "South";
			break;
		case 4:
			direction = "North";
			break;
		}
		
		return direction;
	}
	
	public CMD_4U_EE_SetGreenBand() {
		super("SetGreenBand");
	}
	public JSONObject Parse_4U1(JSONObject params) throws Exception{
		sbStandardAnswer ret = Parse_4U(params);
		JSONObject retobj=new JSONObject();
		if(ret==null) return retobj;
		if(ret.getSucceed()) {
			retobj.put("success", "ok");
		}else {
			retobj.put("success", "");
		}
		return retobj;
	}
	protected void jsonobj2params(JSONObject param) {
	    sbGreenWaveEntry e= new sbGreenWaveEntry();
	    e.setSpeed(0);
	    e.setStartDistance(param.getIntValue("positive"));
	    e.setEndDistance(param.getIntValue("negative"));
	    JSONArray array = param.getJSONArray("rows"); 
	    for(Iterator<Object> iter=array.iterator();iter.hasNext();)
	    {
	    	JSONObject jsonObject=(JSONObject)iter.next();
	    	sbRunningConfigurationEntry item=e.NewRunningConfigurationEntry();
	    	item.setSchemeNo(Integer.parseInt(jsonObject.getString("schemeno")));
	    	item.setStartTime(Integer.parseInt(jsonObject.getString("starthour")), Integer.parseInt(jsonObject.getString("startminute")));
	    	if(jsonObject.containsKey("phasediff")) {
                            int data=jsonObject.getIntValue("phasediff");
                            int hbyte=data/100;     // 取百位
                            int lbyte=data%100;
                            //int mbyte=(data%100)/10;        // 去掉百位，取10位
                            //int lbyte=(data%100)%10;        // 去掉百位，取个位
                            item.setPhaseDiff2(hbyte, lbyte);
            }else{
            	item.setEndTime(jsonObject.getIntValue("endhour"), jsonObject.getIntValue("endminute"));
            }
			item.setTravelDirection((byte) (jsonObject.getIntValue("directionA")&0xFF), (byte)(jsonObject.getIntValue("directionB")&0xFF));
	    	e.RunningConfigurationList.add(item);
	    }
		BuildCommandJson(e);
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		jsonobj2params(param);
		JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, CMD4U_SingletonSetting.getTimeoutMs());
		//JSONObject rtnmap = this.entry2JsonObj(rtn);
		return rtnmap;
	}
}
