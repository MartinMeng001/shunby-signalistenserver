package com.smp2.collections.AppInter.RealSchemeApp;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import com.alibaba.fastjson.JSONObject;
import com.smp.test.LogTestServer;
import com.smp.test.dbsaveSets.GreenLosingChannelInfo;
import com.smp.test.dbsaveSets.GreenLosingChannelInfo.GreenLosingChannelItem;
import com.smp.test.dbsaveSets.GreenLosingChannelInfo.GreenLosingChannelItemBasicV2;

public class SchemeDsnV1 {
    public SchemeDsnV1(int crossid){
        this.crossid = crossid;
    }

    public void setCurrentInfoGB2017(JSONObject jsondata) {
    	if("normal".equals(jsondata.getString("currentRunning"))==false) return;  	
    	String curSchedule = String.valueOf(jsondata.getJSONObject("normalMode").getInteger("gb2017ScheduleNo"));
    	int curDayplan = jsondata.getJSONObject("normalMode").getIntValue("dayplanCur");
    	int curScheme = jsondata.getJSONObject("normalMode").getIntValue("schemeCur");
    	String ctrlmode = jsondata.getJSONObject("normalMode").getString("gb2017mode");
    	int curStage = jsondata.getJSONObject("normalMode").getIntValue("phaseCur");
    	
    	List<ChannelItem> channels= new ArrayList<>();
    	JSONObject northobj = jsondata.getJSONObject("normalMode").getJSONObject("realtime").getJSONObject("north");
    	setChannelItem(ChannelDef.Ch_NorthGo, northobj.getString("go"), 0, channels);
    	setChannelItem(ChannelDef.Ch_NorthLeft, northobj.getString("left"), 0, channels);
    	setChannelItem(ChannelDef.Ch_NorthRight, northobj.getString("right"), 0, channels);
    	JSONObject eastobj = jsondata.getJSONObject("normalMode").getJSONObject("realtime").getJSONObject("east");
    	setChannelItem(ChannelDef.Ch_EastGo, eastobj.getString("go"), 0, channels);
    	setChannelItem(ChannelDef.Ch_EastLeft, eastobj.getString("left"), 0, channels);
    	setChannelItem(ChannelDef.Ch_EastRight, eastobj.getString("right"), 0, channels);
    	JSONObject southobj = jsondata.getJSONObject("normalMode").getJSONObject("realtime").getJSONObject("south");
    	setChannelItem(ChannelDef.Ch_SouthGo, southobj.getString("go"), 0, channels);
    	setChannelItem(ChannelDef.Ch_SouthLeft, southobj.getString("left"), 0, channels);
    	setChannelItem(ChannelDef.Ch_SouthRight, southobj.getString("right"), 0, channels);
    	JSONObject westobj = jsondata.getJSONObject("normalMode").getJSONObject("realtime").getJSONObject("west");
    	setChannelItem(ChannelDef.Ch_WestGo, westobj.getString("go"), 0, channels);
    	setChannelItem(ChannelDef.Ch_WestLeft, westobj.getString("left"), 0, channels);
    	setChannelItem(ChannelDef.Ch_WestRight, westobj.getString("right"), 0, channels);
    	setCurrentInfo(curSchedule, curDayplan, curScheme, ctrlmode, curStage, channels);
    }
    public void setCurrentInfo(JSONObject jsondata) {
    	if("normal".equals(jsondata.getString("currentRunning"))==false) return;
    	String curSchedule = jsondata.getJSONObject("normalMode").getString("ctrlType");
    	int curDayplan = jsondata.getJSONObject("normalMode").getIntValue("dayplanCur");
    	int curScheme = jsondata.getJSONObject("normalMode").getIntValue("schemeCur");
    	String ctrlmode = jsondata.getJSONObject("normalMode").getString("mode");
    	int curStage = jsondata.getJSONObject("normalMode").getIntValue("phaseCur");
    	int greentime = jsondata.getJSONObject("normalMode").getIntValue("countup");
    	List<ChannelItem> channels= new ArrayList<>();
    	JSONObject northobj = jsondata.getJSONObject("normalMode").getJSONObject("realtime").getJSONObject("north");
    	setChannelItem(ChannelDef.Ch_NorthGo, northobj.getString("go"), greentime, channels);
    	setChannelItem(ChannelDef.Ch_NorthLeft, northobj.getString("left"), greentime, channels);
    	setChannelItem(ChannelDef.Ch_NorthRight, northobj.getString("right"), greentime, channels);
    	JSONObject eastobj = jsondata.getJSONObject("normalMode").getJSONObject("realtime").getJSONObject("east");
    	setChannelItem(ChannelDef.Ch_EastGo, eastobj.getString("go"), greentime, channels);
    	setChannelItem(ChannelDef.Ch_EastLeft, eastobj.getString("left"), greentime, channels);
    	setChannelItem(ChannelDef.Ch_EastRight, eastobj.getString("right"), greentime, channels);
    	JSONObject southobj = jsondata.getJSONObject("normalMode").getJSONObject("realtime").getJSONObject("south");
    	setChannelItem(ChannelDef.Ch_SouthGo, southobj.getString("go"), greentime, channels);
    	setChannelItem(ChannelDef.Ch_SouthLeft, southobj.getString("left"), greentime, channels);
    	setChannelItem(ChannelDef.Ch_SouthRight, southobj.getString("right"), greentime, channels);
    	JSONObject westobj = jsondata.getJSONObject("normalMode").getJSONObject("realtime").getJSONObject("west");
    	setChannelItem(ChannelDef.Ch_WestGo, westobj.getString("go"), greentime, channels);
    	setChannelItem(ChannelDef.Ch_WestLeft, westobj.getString("left"), greentime, channels);
    	setChannelItem(ChannelDef.Ch_WestRight, westobj.getString("right"), greentime, channels);
    	setCurrentInfo(curSchedule, curDayplan, curScheme, ctrlmode, curStage, channels);
    }
    protected void setChannelItem(ChannelDef channel, String color, int greentime, List<ChannelItem> channels) {
    	if("G".equals(color)) {
    		ChannelItem item = new ChannelItem();
    		item.channelid = channel.getIndex();
    		item.greentime = greentime;
    		channels.add(item);
    	}
    }
    public void setCurrentInfo(String curSchedule, int curDayplan, int curScheme, String ctrlmode, int curStage, List<ChannelItem> greenchannels){
        if(curScheme!=currentSchemeNo){
            allstages.clear();
            currentSchemeNo = curScheme;
        }
        controlMode = ctrlmode;
        currentSchedule = curSchedule;
        currentDayplan = curDayplan;
        currentSchemeNo = curScheme;
        currentStage = curStage;

        int existed = 0;
        for(int i=0;i<allstages.size();i++){
            StageItem item = allstages.get(i);  
            if(item.stageid == curStage){
                for(ChannelItem chitem : greenchannels){
                    item.setGreenTime(chitem.channelid, chitem.greentime);
                }
                allstages.set(i, item);
                existed = 1;
                return;
            }
        }
        if(existed==0){
            StageItem item = new StageItem();
            item.schemeid = curScheme;
            item.stageid = curStage;
            for(ChannelItem chitem : greenchannels){
                item.setGreenTime(chitem.channelid, chitem.greentime);
            }
            allstages.add(item);
        }
    }
    public void setCurrentLosingInfo(String north, String east, String south, String west) {
    	List<ChannelItem> channels = new ArrayList<>();
    	int[] iarr = getChannelByString(north);
    	if(iarr!=null) {
    		setChannelLosingItem(ChannelDef.Ch_NorthLeft, iarr[0], channels);
    		setChannelLosingItem(ChannelDef.Ch_NorthGo, iarr[1], channels);
    		setChannelLosingItem(ChannelDef.Ch_NorthRight, iarr[2], channels);
    	}
    	iarr = getChannelByString(east);
    	if(iarr!=null) {
    		setChannelLosingItem(ChannelDef.Ch_EastLeft, iarr[0], channels);
    		setChannelLosingItem(ChannelDef.Ch_EastGo, iarr[1], channels);
    		setChannelLosingItem(ChannelDef.Ch_EastRight, iarr[2], channels);
    	}
    	iarr = getChannelByString(south);
    	if(iarr!=null) {
    		setChannelLosingItem(ChannelDef.Ch_SouthLeft, iarr[0], channels);
    		setChannelLosingItem(ChannelDef.Ch_SouthGo, iarr[1], channels);
    		setChannelLosingItem(ChannelDef.Ch_SouthRight, iarr[2], channels);
    	}
    	iarr = getChannelByString(west);
    	if(iarr!=null) {
    		setChannelLosingItem(ChannelDef.Ch_WestLeft, iarr[0], channels);
    		setChannelLosingItem(ChannelDef.Ch_WestGo, iarr[1], channels);
    		setChannelLosingItem(ChannelDef.Ch_WestRight, iarr[2], channels);
    	}
    	setCurrentLosingInfo(channels);
    }
    public void setCurrentLosingInfoGB2017(String north, String east, String south, String west, int greentime, int channelid, int greenratio, int period) {
    	List<ChannelItem> channels = new ArrayList<>();
    	int[] iarr = getChannelByString(north);
    	if(iarr!=null) {
    		setChannelLosingItemGB2017(ChannelDef.Ch_EastLeft, iarr[0], greentime, greenratio, period, channels);
    		setChannelLosingItemGB2017(ChannelDef.Ch_NorthGo, iarr[1], greentime, greenratio, period, channels);
    		setChannelLosingItemGB2017(ChannelDef.Ch_NorthRight, iarr[2], greentime, greenratio, period, channels);
    	}
    	iarr = getChannelByString(east);
    	if(iarr!=null) {
    		setChannelLosingItemGB2017(ChannelDef.Ch_EastLeft, iarr[0], greentime, greenratio, period, channels);
    		setChannelLosingItemGB2017(ChannelDef.Ch_EastGo, iarr[1], greentime, greenratio, period, channels);
    		setChannelLosingItemGB2017(ChannelDef.Ch_EastRight, iarr[2], greentime, greenratio, period, channels);
    	}
    	iarr = getChannelByString(south);
    	if(iarr!=null) {
    		setChannelLosingItemGB2017(ChannelDef.Ch_SouthLeft, iarr[0], greentime, greenratio, period, channels);
    		setChannelLosingItemGB2017(ChannelDef.Ch_SouthGo, iarr[1], greentime, greenratio, period, channels);
    		setChannelLosingItemGB2017(ChannelDef.Ch_SouthRight, iarr[2], greentime, greenratio, period, channels);
    	}
    	iarr = getChannelByString(west);
    	if(iarr!=null) {
    		setChannelLosingItemGB2017(ChannelDef.Ch_WestLeft, iarr[0], greentime, greenratio, period, channels);
    		setChannelLosingItemGB2017(ChannelDef.Ch_WestGo, iarr[1], greentime, greenratio, period, channels);
    		setChannelLosingItemGB2017(ChannelDef.Ch_WestRight, iarr[2], greentime, greenratio, period, channels);
    	}
    	setCurrentLosingInfoGB2017(channels);
    }
    protected void setChannelLosingItem(ChannelDef channel, int greenlosing, List<ChannelItem> channels) {
    	if(greenlosing>0) {
    		ChannelItem item = new ChannelItem();
    		item.channelid = channel.getIndex();
    		item.greenLosingtime = greenlosing;
    		item.greenLosingOntime = new Date();
    		channels.add(item);
    	}
    }
    protected void setChannelLosingItemGB2017(ChannelDef channel, int greenlosing, int greentime, int greenratio, int period, List<ChannelItem> channels) {
    	if(greenlosing>0) {
    		ChannelItem item = new ChannelItem();
    		item.channelid = channel.getIndex();
    		item.greenLosingtime = greenlosing;
    		item.greentime=greentime;
    		item.greenratio = greenratio;
    		item.period = period;
    		item.greenLosingOntime = new Date();
    		channels.add(item);
    	}
    }
    protected int[] getChannelByString(String direction) {
    	String[] channels = direction.split("-");
    	if(channels.length<3) return null;
    	int[] ichans = new int[3];
    	ichans[0] = Integer.parseInt(channels[0]);
    	ichans[1] = Integer.parseInt(channels[1]);
    	ichans[2] = Integer.parseInt(channels[2]);
    	return ichans;
    }
    public void setCurrentLosingInfo(List<ChannelItem> greenLosingChannels){
        for(int i=0;i<allstages.size();i++){
            StageItem stage = allstages.get(i);
            for(ChannelItem item : greenLosingChannels){
                ChannelItem result = stage.setGreenLosing(item.channelid, item.greenLosingtime);
                if(result!=null){
                	if(result.greentime < result.greenLosingtime) {
                		//System.out.println("[GREENLOSING]Invalid - greentime "+result.greentime +" < greenLosingtime "+result.greenLosingtime);
                		continue;
                	}
                	if(result.greentime > 120) {
                		//System.out.println("[GREENLOSING]Invalid - greentime "+result.greentime +" result.greentime > 120 ");
                		continue;
                	}
                    setGreenLosingBasic(result);
                    setGreenLosingExt();
                    saveGreenLosingChannel(crossid, currentSchedule, currentDayplan, controlMode, currentSchemeNo, currentStage, result);
                    //System.out.println("[GREENLOSING]SAVE - result="+result.greenLosingtime);
                }
            }
        }
    }
    public void setCurrentLosingInfoGB2017(List<ChannelItem> greenLosingChannels){
        for(int i=0;i<allstages.size();i++){
            StageItem stage = allstages.get(i);
            for(ChannelItem item : greenLosingChannels){
                ChannelItem result = stage.setGreenLosing(item.channelid, item.greenLosingtime);           
                if(result!=null){
                	result.greentime = item.greentime;
                	result.greenratio = item.greenratio;
                	result.period = item.period;
//                	if(result.greentime < result.greenLosingtime) {
//                		//System.out.println("[GREENLOSING]Invalid - greentime "+result.greentime +" < greenLosingtime "+result.greenLosingtime);
//                		LogTestServer.WriteDebugLog("[GREENLOSING]Invalid - greentime "+result.greentime +" < greenLosingtime "+result.greenLosingtime);
//                		continue;
//                	}
                	if(result.greentime > 120) {
                		//System.out.println("[GREENLOSING]Invalid - greentime "+result.greentime +" result.greentime > 120 ");
                		//LogTestServer.WriteDebugLog("[GREENLOSING]Invalid - greentime "+result.greentime +" result.greentime > 120 ");
                		continue;
                	}
                    setGreenLosingBasic(result);
                    setGreenLosingExt();
                    saveGreenLosingChannel(crossid, currentSchedule, currentDayplan, controlMode, currentSchemeNo, currentStage, result);
                    //System.out.println("[GREENLOSING]SAVE - result="+result.greenLosingtime);
                    //LogTestServer.WriteDebugLog("[GREENLOSING]SAVE - result="+result.greenLosingtime);
                }
            }
        }
    }

    protected void setGreenLosingBasic(ChannelItem item){
        //String formattedString = String.format("GreenLosing basic, GreenTime:%d, GreenLosing:%d, CrossId:%d, Channel:%d, RecordTime:%s", item.greentime, item.greenLosingtime, this.crossid, item.channelid, item.greenLosingOntime.toString());
        //System.out.println(formattedString);
    }
    protected void setGreenLosingExt(){
        //String formattedString = String.format("GreenLosing extend, Schedule:%s, dayplan:%d, controlmode:%s, scheme:%d, stage:%s", currentSchedule, currentDayplan, controlMode, currentSchemeNo, currentStage);
        //System.out.println(formattedString);
    }
    private CopyOnWriteArrayList<StageItem> allstages = new java.util.concurrent.CopyOnWriteArrayList<>();
    private int currentStage;
    private int currentSchemeNo;
    private String controlMode;
    private int currentDayplan;
    private String currentSchedule;
    private int crossid;
    
    // Extend function
	protected static void saveGreenLosingChannel(int crossid, String schedule, int dayplan, String ctrlmode, int schemeid, int phaseid, ChannelItem chanitem) {
		//synchronized(_sync) {
			try {
				try {
					//System.out.println("******saveGreenLosingChannel enter");
					
					GreenLosingChannelItemBasicV2 item = GreenLosingChannelInfo.createNewItemV2();
					item.crossid = crossid;
					item.greentime = chanitem.greentime;
					item.greenlosingtime = chanitem.greenLosingtime;
					item.greenlosingOntime = chanitem.greenLosingOntime;
					item.greenratio = chanitem.greenratio;
					item.period = chanitem.period;
					item.channel = ChannelDef.getNameByIndex(chanitem.channelid);
					if(item.channel==null) return;
					item.extendV2.controlmode = ctrlmode;
					item.extendV2.dayplan = dayplan;
					item.extendV2.schedule = schedule;
					item.extendV2.scheme = schemeid;
					item.extendV2.stage = phaseid;
			
					GreenLosingChannelInfo.addGreenLosingInfoDBItemV2(item);
				}catch(Exception e2) {
					System.out.println("saveRemoteControlInfo e2 exception="+e2.toString());
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
		//}
	}
}
