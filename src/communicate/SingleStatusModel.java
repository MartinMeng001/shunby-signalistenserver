package communicate;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import net.sf.json.JSONObject;

public class SingleStatusModel {
	
	public SingleStatusModel(String ip, String[] status) {
		this.ip = ip;
		this.status = status;
	}
	private String ip;
	private String[] status;
	private int countdown;
	private int countdownColor;
	private Date CountDownDate;
        
                     private int signalTimeDiffWithServer;
                     private int dayplanCur;
                     private int modeCur;
                     private int modeItemCur;
                     private int schemeCur;
                     private int phaseCur;
                     private int totalPhasesCur;
                     private int totalDayplansCur;
                     private int controlType;
                     private int dayplanItemCur;

                                // guard car info
                     private int guardCarId;
                     private float guardCarLongtitude;
                     private float guardCarLantitude;
                     private float guardCarSpeed;
                     private float guardCarAngle;
	
	public String getIp() {return ip;}
	public void setIp(String ip) {this.ip = ip;}
	public String[] getStatus() {return status;}
	public void setStatus(String[] status) {this.status = status;}
                     public void setGuardCarInfo(int carId, float longtitude, float latitude, float speed, float angle){
                             this.guardCarId=carId;
                             this.guardCarLongtitude=longtitude;
                             this.guardCarLantitude=latitude;
                             this.guardCarSpeed=speed;
                             this.guardCarAngle=angle;
                             System.out.format("setGuardCarInfo - %d,%f,%f,%.2f,%.2f\r\n", this.guardCarId, this.guardCarLongtitude, this.guardCarLantitude, this.guardCarSpeed, this.guardCarAngle);
                     }
                     public int getGuardCardId(){return this.guardCarId;}
                     public float getGuardCarLongtitude(){return this.guardCarLongtitude;}
                     public float getGuardCarLatitude(){return this.guardCarLantitude;}
                     public float getGuardCarSpeed(){return this.guardCarSpeed;}
                     public float getGuardCarAngle(){return this.guardCarAngle;}
                     public void setSignalTimeDiffCur(int diff){ this.signalTimeDiffWithServer=diff;}
                     public int getSignalTimeDiffCur(){return this.signalTimeDiffWithServer;}
                     public void setDayplanCur(int dayplan){this.dayplanCur=dayplan;}
                     public int getDayplanCur(){return this.dayplanCur;}
                     public void setModeCur(int mode){this.modeCur=mode;}
                     public int getModeCur(){return this.modeCur;}
                     public void setModeItemCur(int modeItem){this.modeItemCur=modeItem;}
                     public int getModeItemCur(){return this.modeItemCur;}
                     public void setSchemeCur(int scheme){this.schemeCur=scheme;}
                     public int getSchemeCur(){return this.schemeCur;}
                     public void setPhaseCur(int phase){this.phaseCur=phase;}
                     public int getPhaseCur(){return this.phaseCur;}
                     public void setTotalPhasesCur(int phases){this.totalPhasesCur=phases;}
                     public int getTotalPhasesCur(){return this.totalPhasesCur;}
                     public void setTotalDayplansCur(int dayplans){this.totalDayplansCur=dayplans;}
                     public int getTotalDayplansCur(){return this.totalDayplansCur;}
                     public void setControlType(int controltype){this.controlType=controltype;}
                     public int getControlType(){return this.controlType;}
                     public void setDayplanItemCur(int dayplanitem){this.dayplanItemCur=dayplanitem;}
                     public int getDayplanItemCur(){return this.dayplanItemCur;}
                     public String getSignalTimeStd(){
                         return getSignalTime();
                     }
                     public Map getCountDownInfoStd(){
                         Map m = new HashMap();
                         m.put("value", this.getCountDown());
                         m.put("color", this.getCountDownColor5U2Std());
                         Map rtnmap = new HashMap();
                         rtnmap.put("countdowninfo", m);
                         return rtnmap;
                     }
                     public Map getGuardCarInfoStd(){
                         Map m = new HashMap();
                         m.put("carid", this.guardCarId);
                         m.put("lat", String.valueOf(this.guardCarLongtitude));
                         m.put("lng", String.valueOf(this.guardCarLantitude));
                         m.put("speed", String.format("%.2f", this.guardCarSpeed));
                         m.put("angle", String.format("%.2f", this.guardCarAngle));
                         return m;
                     }
                     public Map getRealTimeInfoStd(){
                         Map totalmap=new HashMap();
                         totalmap.put("timediff", String.valueOf(getSignalTimeDiffCur()));
                         // dayplan
                         Map dayplanmap=new HashMap();
                         dayplanmap.put("id", this.dayplanCur);
                         if(this.dayplanCur==0){
                             dayplanmap.put("totals", "");
                             dayplanmap.put("running", "");
                         }else{
                             dayplanmap.put("totals", this.totalDayplansCur);
                             dayplanmap.put("running", this.dayplanItemCur);
                         }
                         totalmap.put("dayplan", dayplanmap);
                         // mode
                         Map modemap=new HashMap();
                         modemap.put("type", this.getMode4Type5U2Std());
                         modemap.put("function", this.getMode4Function5U2Std());
                         //System.out.println(this.getMode4Function5U2Std().toString());
                         totalmap.put("mode", modemap);
                         //System.out.println(modemap.toString());
                         // scheme
                         Map schememap=new HashMap();
                         schememap.put("id", this.schemeCur);
                         if(this.schemeCur==0){
                             schememap.put("totals", "");
                             schememap.put("running", "");
                         }else{
                             schememap.put("totals", this.totalPhasesCur);
                             schememap.put("running", this.phaseCur);
                         }
                         totalmap.put("scheme", schememap);   
                         totalmap.put("realtime", getDirection5U2Std());
                         return totalmap;
                     }
                     public String getSignalTime(){
                             Date now=new Date();
                             long signaltime=now.getTime() + this.signalTimeDiffWithServer*1000;
                             now.setTime(signaltime);
                             SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                             return formatter.format(now);
                     }
                     public String getRealTimeColor(){
                             String ret="realtimecolor;";
                             for(int i=0;i<this.status.length;i++)ret+=String.format("%s;", this.status[i]);
                             return ret;
                     }
                     public String getCountDownInfo(){
                             String ret=String.format("countdown;%d;%d;", this.getCountDown(), this.countdownColor); // 倒计时;灯色;
                             return ret;                             
                     }
                     public String getDayplanInfo(){
                             String ret=String.format("dayplan;%d;%d;%d;", this.dayplanCur, this.totalDayplansCur, this.dayplanItemCur); // 日计划号;日计划总数;当前日计划;
                             return ret;
                     }
                     public String getRemoteInfo(){
                            //String ret=String.format("remoteinfo;%s;", this.);
                            return "";
                     }
                     public String getModeInfo(){
                             String ret=String.format("mode;%d;%d;%d;", this.controlType, this.modeCur, this.modeItemCur); // 控制类型;模式;模式细节;
                             return ret;                             
                     }
                     public String getSchemeInfo(){
                             String ret=String.format("scheme;%d;%d;%d;", this.schemeCur, this.totalPhasesCur, this.phaseCur); // 方案号;相位总数;运行相位号;
                             return ret;                                   
                     }
                     public String getRealTimeInfo(){
                             String ret=getDayplanInfo()+"-"+getModeInfo()+"-"+getSchemeInfo()+"-"+getRealTimeColor()+"^"+String.valueOf(getSignalTimeDiffCur());
                             return ret;
                     }
                     public String getGuardCarInfo(){
                             String ret=String.format("guardcar;%d;%f;%f;%.2f;%.2f;", this.guardCarId, this.guardCarLongtitude, this.guardCarLantitude,this.guardCarSpeed, this.guardCarAngle); // id;经度;纬度;速度;角度;
                             //System.out.format("getGuardCarInfo - %d,%f,%f,%.2f,%.2f\r\n", this.guardCarId, this.guardCarLongtitude, this.guardCarLantitude, this.guardCarSpeed, this.guardCarAngle);
                             return ret;                                   
                     }
	public void setCountDown(int count, int color)
	{
		this.countdownColor=color;
		this.countdown=count;
		this.CountDownDate=new Date();
	}
	public int getCountDown()
	{
		int ret=0;
                try{
		Date now=new Date();
                if(this.CountDownDate==null)return 0;
		int diff=(int)(now.getTime()-this.CountDownDate.getTime())/1000;
                        if(diff>3600)this.signalTimeDiffWithServer=0;   // 如果超过一个小时没有收到信号机的时间更新，清空时间差，避免被使用作为错误的时间基准
		if(diff>this.countdown)ret=0;
		else ret=this.countdown-diff;
                }catch(Exception e){
                        System.out.println(e.toString());
                }
		return ret;
	}
                     public int getCountDownColor(){
                             return this.countdownColor;
                     }
                     public String getCountDownColor5U2Std(){
                         String ret="off";
                         if(this.countdownColor==1)ret="red";
                         else if(this.countdownColor==2)ret="yellow";
                         else if(this.countdownColor==3)ret="green";
                         return ret;
                     }
                     public String getMode4Type5U2Std(){
                         String ret="未获取类型";
                         if(this.controlType==1)ret="临时调度";
                         else if(this.controlType==2)ret="特殊时段";
                         else if(this.controlType==3)ret="假日调度";
                         else if(this.controlType==4)ret="周调度";
                         return ret;
                     }
                     public Map getMode4Function5U2Std(){
                         Map m=new HashMap();
                         String mainFun="未知", subFun="未知";
                         switch(this.modeCur){
                         case 1:
                             mainFun="自动控制";
                             if(this.modeItemCur==1)subFun="定时";
                             else if(this.modeItemCur==2)subFun="感应";
                             else if(this.modeItemCur==3)subFun="绿波带";
                             else if(this.modeItemCur==4)subFun="区域协调";
                             else if(this.modeItemCur==5)subFun="自适应";
                             else if(this.modeItemCur==6)subFun="熄灯";
                             else if(this.modeItemCur==7)subFun="黄闪";
                             else if(this.modeItemCur==8)subFun="全红";
                             else if(this.modeItemCur==9)subFun="线协调感应";
                             break;
                         case 2:
                             mainFun="中心控制";
                             if(this.modeItemCur==1)subFun="相邻满溢控制";
                             else if(this.modeItemCur==2)subFun="自动特勤";
                             else if(this.modeItemCur==3)subFun="手动特勤";
                             else if(this.modeItemCur==4)subFun="中心手动";
                             else if(this.modeItemCur==5)subFun="中心驻相";
                             break;
                         case 3:
                             mainFun="优先控制";
                             if(this.modeItemCur==1)subFun="公交优先";
                             else if(this.modeItemCur==2)subFun="火车优先";
                             else if(this.modeItemCur<=16)subFun="手持遥控";
                             break;
                         case 4:
                             mainFun="本地手动";
                             if(this.modeItemCur==1)subFun="指定方案控制";
                             else if(this.modeItemCur==2)subFun="指定相位控制";
                             else if(this.modeItemCur==3)subFun="触摸屏手动控制";
                             else if(this.modeItemCur==4)subFun="手动控制";
                             else if(this.modeItemCur==5)subFun="驻相控制";
                             else if(this.modeItemCur==6)subFun="单灯调试控制";
                             break;
                         }
                         m.put("main", mainFun);
                         m.put("sub", subFun);
                         return m;
                     }
                     public String getLightColor5U2Std(char item){
                         String ret="off";
                         if(item=='1')ret="red";
                         else if(item=='2')ret="yellow";
                         else if(item=='3')ret="green";
                         else if(item=='4')ret="yellowflash";
                         else if(item=='5')ret="greenflash";
                         else if(item=='7')ret="redflash";
                         return ret;
                     }
                     public Map getLight5U2Std(int index){
                         Map m=new HashMap();
                         m.put("go", getLightColor5U2Std(this.status[index].charAt(0)));
                         m.put("left", getLightColor5U2Std(this.status[index+1].charAt(0)));
                         m.put("right", getLightColor5U2Std(this.status[index+2].charAt(0)));
                         m.put("person1", getLightColor5U2Std(this.status[index+3].charAt(0)));
                         m.put("bicycle", getLightColor5U2Std(this.status[index+4].charAt(0)));
                         m.put("turnback", getLightColor5U2Std(this.status[index+5].charAt(0)));
                         m.put("person2", getLightColor5U2Std(this.status[index+6].charAt(0)));
                         m.put("extend", getLightColor5U2Std(this.status[index+7].charAt(0)));
                         return m;
                     }
                     public Map getDirection5U2Std(){
                         Map m=new HashMap();
                         m.put("north", getLight5U2Std(0));
                         m.put("east", getLight5U2Std(8));
                         m.put("south", getLight5U2Std(16));
                         m.put("west", getLight5U2Std(24));
                         return m;
                     }
	public String getCountDownStr()
	{
		int ret=0;
		Date now=new Date();
		if(this.CountDownDate==null)return "0:0";
		int diff=(int)(now.getTime()-this.CountDownDate.getTime())/1000;
		if(diff>this.countdown)ret=0;
		else ret=this.countdown-diff;
		String retstr=String.valueOf(ret)+":"+String.valueOf(this.countdownColor);
		return retstr;
	}
}
