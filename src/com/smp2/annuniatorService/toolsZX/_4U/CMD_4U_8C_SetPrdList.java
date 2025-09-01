package com.smp2.annuniatorService.toolsZX._4U;

import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.common.TimeHelper;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

import communicate.sbCommand.sbCommandBase.sbOperationObject;
import communicate.sbCommand.sbPeriodEntry;
import communicate.sbCommand.sbStandardAnswer;

public class CMD_4U_8C_SetPrdList extends RequestCmdOperationObject {
	public CMD_4U_8C_SetPrdList(sbPeriodEntry _sbPeriodEntry) {
		super("SetPrdList");
		BuildCommandJson(_sbPeriodEntry);
	}
	
	public sbStandardAnswer Parse_4U(JSONObject param) throws Exception
    {
		sbStandardAnswer ret = new sbStandardAnswer(sbOperationObject.Known, null);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData_4U(param.getJSONArray("Bytes"));
			if(tmp[3]==(byte)0x8E)tmp[3]=(byte) 0x8C;
			ret = new sbStandardAnswer(sbOperationObject.SetSpecifiedPeriod, tmp);

			
			
			return ret;
	    }
		return ret;
    }
	
	public void BuildCommandJson(sbPeriodEntry _sbPeriodEntry)
	{
        SimpleDateFormat sdf = new SimpleDateFormat("MM-dd");
        BeginDate = sdf.format(_sbPeriodEntry.getStartDateTime());
        EndDate = sdf.format(_sbPeriodEntry.getEndDateTime());
        PeriodCount = _sbPeriodEntry.getRealPeriodCount();
        PrdDateCode = _sbPeriodEntry.getPeriodCode();
        PrdList_4U pl = new PrdList_4U();
        pl.PrjID = _sbPeriodEntry.getSchemeNo();
        pl.PeriodNo = _sbPeriodEntry.getPeriodNo();
        pl.Opened = _sbPeriodEntry.getIsEnable()? 1 : 0;
        pl.BeginTime = String.format("%02d:%02d", _sbPeriodEntry.getStartTimeHour(), _sbPeriodEntry.getStartTimeMinute());
        pl.EndTime = String.format("%02d:%02d", _sbPeriodEntry.getEndTimeHour(), _sbPeriodEntry.getEndTimeHourMinute());
        pl.CtrlMode=convModeToString(_sbPeriodEntry.getEndTimeHour());
        pl.PhaseDiff = _sbPeriodEntry.getEndTimeHourMinute();
        PrdList.add(pl);
	}
	
	protected String convModeToString(int mode) {
		String ret = "";
		switch(mode) {
		case 0: ret="MultiPeriod"; break;
		case 1: ret="Induction"; break;
		case 2: ret="Pedestrian"; break;
		case 3: ret="NoCableCoordination"; break;
		case 4: ret="LineCoordinatedControl"; break;
		case 5: ret="HalfInduction"; break;
		}
		return ret;
	}
	public int PrdDateCode;//0-29
	public int PeriodCount;
    public String BeginDate;//月-日   05-31
    public String EndDate;//月-日   05-31
    public int Version;
    public Vector<PrdList_4U> PrdList = new Vector<PrdList_4U>();
    
    public class PrdList_4U
    {
        public int PrjID;//1-179
        public int PeriodNo;
        public String BeginTime;//时:分  07:59
        public String EndTime;//时:分  07:59
        public String CtrlMode;
        public int PhaseDiff;
        public int Opened;
    }
    
	public CMD_4U_8C_SetPrdList() {
		super("SetPrdList");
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
	protected void jsonobj2params(JSONObject param) throws Exception {
	    JSONArray array = param.getJSONArray("periods");
	    for(Iterator<Object> iter = array.iterator(); iter.hasNext();){ 
			   JSONObject jsonObject = (JSONObject)iter.next(); 
			   sbPeriodEntry DailyPlanEntry = new sbPeriodEntry();
			   DailyPlanEntry.setPeriodCode(jsonObject.getIntValue("code"));
			   DailyPlanEntry.setIsEnable(jsonObject.getIntValue("isenable")==1?true:false); 
			   DailyPlanEntry.setRealPeriodCount(jsonObject.getIntValue("periodnum"));
			   DailyPlanEntry.setStartDateTime(TimeHelper.stringToDate(jsonObject.getString("ddfrom")+" 00:00:00"));
			   DailyPlanEntry.setEndDateTime(TimeHelper.stringToDate(jsonObject.getString("ddto")+" 00:00:00"));
			   DailyPlanEntry.setPeriodNo(jsonObject.getIntValue("periodno"));
			   DailyPlanEntry.setStartTimeHour(jsonObject.getIntValue("starthour")); 
			   DailyPlanEntry.setStartTimeMinute(jsonObject.getIntValue("startminute"));
			   DailyPlanEntry.setEndTimeHour(jsonObject.getIntValue("endhour"));
			   DailyPlanEntry.setEndTimeHourMinute(jsonObject.getIntValue("endminute"));
			   DailyPlanEntry.setSchemeNo(jsonObject.getIntValue("schemeno")); 
			   BuildCommandJson(DailyPlanEntry);
			   //sbStandardAnswer rtn = sbsignal.SetSpecifiedPeriod(DailyPlanEntry);
	    }	
	}
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient){ //throws Exception
		if(wsClient==null) return null;
		if(param==null) return null;
		try {
			System.out.println(param.toJSONString());
			jsonobj2params(param);
			Version=0;
			if(param.containsKey("Version")) {
				Version = param.getIntValue("Version");
			}
			JSONObject rtnmap = wsClient.getCmdAnswer_4U1(this, signalIP, 0, 15000);
			//JSONObject rtnmap = this.entry2JsonObj(rtn);
			return rtnmap;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
