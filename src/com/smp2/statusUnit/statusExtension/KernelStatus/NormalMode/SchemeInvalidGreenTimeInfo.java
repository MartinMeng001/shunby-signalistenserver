package com.smp2.statusUnit.statusExtension.KernelStatus.NormalMode;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.test.LogTestServer;

import MartinClassLibrary.GB2017.communication.TrafficDataComm;
import MartinClassLibrary.GB2017.dataObject.TrafficDataDO;

public class SchemeInvalidGreenTimeInfo {
	public SchemeInvalidGreenTimeInfo() {
		
	}
	public Vector<PhaseInvalidGreenTimeInfo> allphase =  null;
	private PhaseInvalidGreenTimeInfo defGreenTimeInfo = new PhaseInvalidGreenTimeInfo(0);
	public int schemeNo;
	public int lastphase=0;
	public Date time4GreenInvalid;
	public boolean flagChanged = false;
	private boolean beUpdated = false;
	
	// 设置绿灯时间，当前绿灯相位
	public void setDataChannelGreenLosingGB2017(JSONObject params) throws Exception{
		try {
			int ret = checkAllPhases(64);//System.out.println("Set Phase GreenInvalid: - setData5U 001");
			if(ret == 0) return;
			if(params==null) {
				return;
			}
			TrafficDataDO trafficdata = TrafficDataComm.getUploadDataAsFmt(params);
			if(trafficdata==null) {
				//LogTestServer.WriteDebugLog("[GB2017]Invalid GreenLost - TrafficDataDO is null");
				return;
			}
			//LogTestServer.WriteRunLog("[GB2017]ChannelGreenLosing - "+trafficdata.debugInfo()+" phases size="+allphase.size());
			// 遍历，取出有效相位
			for(int i=0;i<allphase.size();i++) {
				allphase.get(i).setDataGB2017(i+1, trafficdata);
			}
			flagChanged=true;
			beUpdated=true;
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void setDataPhaseGreenLosingGB2017(JSONObject params) throws Exception{
		if(params==null) return;
		// 遍历，取出有效相位
		int period = params.getIntValue("periodTime");
		JSONArray phaseSplit = params.getJSONArray("phaseSplit"); 
		//if(phaseSplit==null)LogTestServer.WriteDebugLog("[GB2017]DiectionGreenLosing - phaseSplit is null");
		if(phaseSplit.size()!=64) {
			LogTestServer.WriteRunLog("[GB2017]DiectionGreenLosing - phaseSplit.size() is not 64, phaseSplit.size()="+phaseSplit.size());
			return;
		}
		JSONArray phaseGreenLost = params.getJSONArray("phaseGreenLost"); 
		//if(phaseGreenLost==null)LogTestServer.WriteDebugLog("[GB2017]DiectionGreenLosing - phaseGreenLost is null");
		if(phaseGreenLost.size()!=64) {
			LogTestServer.WriteDebugLog("[GB2017]DiectionGreenLosing - phaseGreenLost.size() is not 64, phaseGreenLost.size()="+phaseGreenLost.size());
			return;
		}
		if(allphase==null) return;
		//JSONArray direction = params.getJSONArray("direction"); if(direction.size()!=64) return;
		//JSONArray traffic = params.getJSONArray("traffic"); if(traffic.size()!=64) return;
		setDatetime(params.getIntValue("curTime"));

		for(int i=0;i<64;i++) {
			if(allphase.get(i)!=null) {
				allphase.get(i).invalidGreenTime=phaseGreenLost.getIntValue(i);
				allphase.get(i).greentime = phaseSplit.getIntValue(i)*period/100;
				allphase.get(i).greenratio = phaseSplit.getIntValue(i);
				allphase.get(i).period = period;
			}
		}
		flagChanged=true;
		beUpdated=true;
	}
	public void setDataGB2017ByDirection(JSONObject params) throws Exception{
		if(params==null) return;
		LogTestServer.WriteRunLog("[RealtimeStatus]2017 - enter");
		// 遍历，取出有效相位
		JSONArray phaseSplit = params.getJSONArray("phaseSplit"); if(phaseSplit.size()!=64) return;
		JSONArray phaseGreenLost = params.getJSONArray("phaseGreenLost"); if(phaseGreenLost.size()!=64) return;
		JSONArray direction = params.getJSONArray("direction"); if(direction.size()!=64) return;
		JSONArray traffic = params.getJSONArray("traffic"); if(traffic.size()!=64) return;
		int ret = checkAllPhases(64);//System.out.println("Set Phase GreenInvalid: - setData5U 001");
		if(ret == 0) return;
		LogTestServer.WriteRunLog("[RealtimeStatus]2017 - time="+params.getIntValue("curTime"));
		setDatetime(params.getIntValue("curTime"));
		for(int i=0;i<64;i++) {
			if(direction.getInteger(i)==0) continue;
			if(traffic.getInteger(i)==0) continue;
			
		}
		flagChanged=true;
		beUpdated=true;
		// 获取相位绿损对象
		// 传入相位绿损对象
	}
	public void setData5U(JSONObject params, int phasenums) throws Exception {
		int ret = checkAllPhases(phasenums);//System.out.println("Set Phase GreenInvalid: - setData5U 001");
		if(ret == 0) return;
		if(allphase==null) return;
		if(allphase.size()==0) return;
		this.schemeNo = params.getIntValue("SchemeNo");//System.out.println("Set Phase GreenInvalid: - setData5U 002");
		setDatetime(params.getString("DateTime"));//System.out.println("Set Phase GreenInvalid: - setData5U 003");
		JSONArray array = params.getJSONArray("InvalidGreenTimePerPhase");//System.out.println("Set Phase GreenInvalid: - setData5U 004");
		//System.out.println("Set Phase GreenInvalid: - schemeNo="+this.schemeNo);
		for(int i=0;i<array.size();i++) {
			if(allphase.get(i)!=null) {
				allphase.get(i).invalidGreenTime=array.getIntValue(i);
			}
		}//System.out.println("Set Phase GreenInvalid: - setData5U 005");
		flagChanged = true;
		beUpdated = true;
	}
	public void setChannelData5U(JSONObject params, int phasenums) throws Exception {
		lastphase = 0;//System.out.println("Set Phase GreenInvalid: - setChannelData5U 001");
		int ret = checkAllPhases(phasenums);//System.out.println("Set Phase GreenInvalid: - setChannelData5U 002");
		if(ret == 0) return;
		if(allphase==null) return;
		lastphase=params.getIntValue("CurrentPhaseNo");//System.out.println("Set Phase GreenInvalid: - setChannelData5U 003");
		for(int i=0;i<allphase.size();i++) {
			allphase.get(i).setData5U(params);
		}//System.out.println("Set Phase GreenInvalid: - setChannelData5U 004");
		flagChanged = true;
	}
	public String getInfoStringMain() {
		JSONArray array = new JSONArray();
		for(int i=0;i<allphase.size();i++) {
			//allphase.get(i).setData5U(params);
			array.add(allphase.get(i).invalidGreenTime);
		}
		//array.add(allphase);
		return array.toJSONString();
	}
	public JSONObject info2JSONObject() throws Exception {
		JSONObject item = new JSONObject();
		//flagChanged=true;
		if(flagChanged) {
			flagChanged = false;
			if(beUpdated) {
				item.put("updated", "ok");
				beUpdated = false;
			}else {
				item.put("updated", "");
			}
			item.put("SchemeNo", this.schemeNo);
			item.put("time4GreenInvalid", this.time4GreenInvalid==null?"":getDatetime());
			if(allphase==null) {
				return item;
			}
			JSONArray array = new JSONArray();
			for(int i=0;i<allphase.size();i++) {
				array.add(allphase.get(i).info2JSONObject());
			}
			item.put("InvalidGreenTimePerPhase", array);
			//System.out.println("JSON Upload InvalidGreenTime With PerChannel");
		}
		return item;
	}
	public JSONObject info2JSONObject4platform(int curphase) throws Exception{
		JSONObject item = new JSONObject();
		item.put("SchemeNo", this.schemeNo);
		item.put("time4GreenInvalid", "".equals(getDatetime())?"":getDatetime());
		if(allphase==null) {
			JSONArray array = new JSONArray();
			array.add(defGreenTimeInfo.info2JSONObjectDef());
			item.put("InvalidGreenTimePerPhase", array);
			return item;
		}
		JSONArray array = new JSONArray();
		for(int i=0;i<allphase.size();i++) {
			if(curphase==(i+1))
				array.add(allphase.get(i).info2JSONObject4Platform());
		}
		item.put("InvalidGreenTimePerPhase", array);		
		return item;
	}
	protected int checkAllPhases(int phasenums) {
		int ret = 0;
		if(phasenums<=0) return ret;
		if(allphase==null) {
			allphase = new Vector<PhaseInvalidGreenTimeInfo>(phasenums);
			if(allphase.size()!=phasenums)allphase.setSize(phasenums);
			for(int i=0;i<allphase.size();i++) {
				PhaseInvalidGreenTimeInfo item = new PhaseInvalidGreenTimeInfo(i+1);
				allphase.set(i, item);
			}
			//LogTestServer.WriteRunLog("[AllPhase]New Size = "+allphase.size());
			ret=1;
		}else {
			if(phasenums!=allphase.size()) {
				allphase.clear();
				allphase.setSize(phasenums);
				for(int i=0;i<allphase.size();i++) {
					PhaseInvalidGreenTimeInfo item = new PhaseInvalidGreenTimeInfo(i+1);
					allphase.set(i, item);
				}
				//LogTestServer.WriteRunLog("[AllPhase]Re-SetSize Size = "+allphase.size());
				ret=1;
			}
			ret=2;
		}
		//if(ret==1)System.out.println("GreenInvalidArray reset -- items = "+phasenums);
		return ret;
	}
	protected void setDatetime(String datestr) throws Exception {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		time4GreenInvalid = formatter.parse(datestr);
	}
	protected void setDatetime(int curtime) throws Exception {
		if(time4GreenInvalid==null)time4GreenInvalid=new Date();
		time4GreenInvalid.setTime((long)curtime*1000);
	}
	protected String getDatetime() throws Exception{
		try {
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			return formatter.format(time4GreenInvalid);
		}catch(Exception e) {
			return "";
		}
	}
}
