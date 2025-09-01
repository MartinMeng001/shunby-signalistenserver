package com.smp2.statusUnit.statusExtension.KernelStatus;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.alibaba.fastjson.JSONObject;

public class GuardRunningMode {
	// 100 - HK 管控模式
	private int guardDirection;
	private String guardDirectionHK="";
	private int guardType;	// guardtype 0=platform, 1=handcontrol, 2=fromSignal
	private Date guardtime=null;
	private int holdonTime = 0;
	private int handControlId=0;
	private int guardInOut=0;	// 0=out, 1=in
	private int handControlOrganization=0;
	private int stepPhase = 0;

	protected String getGuardTypeString() {
		if(guardType==0)return "平台";
		if(guardType==1)return "遥控器";
		if(guardType==2)return "信号机";
		return "其它";
	}
	protected String getGuardDirectionString() {
		if(guardDirection==1) return "东西直";
		if(guardDirection==2) return "南北直";
		if(guardDirection==3) return "东西左";
		if(guardDirection==4) return "南北左";
		if(guardDirection==5) return "东全放";
		if(guardDirection==6) return "西全放";
		if(guardDirection==7) return "南全放";
		if(guardDirection==8) return "北全放";
		if(guardDirection==9) return "东西右";
		if(guardDirection==10) return "东西直右";
		if(guardDirection==11) return "南北右";
		if(guardDirection==12) return "南北直右";
		if(guardDirection==13) return "东西直左";
		if(guardDirection==14) return "南北直左";
		if(guardDirection==51) return "黄闪";
		if(guardDirection==52) return "全红";
		if(guardDirection==53) return "关灯";
		if(guardDirection==54) return "步进";
		if(guardDirection==55) return "步进-自动退出";
		if(guardDirection==57) return "指定相位:"+this.stepPhase;
		if(guardDirection==56||guardDirection==61) return "驻相";
		if(guardDirection==100) return guardDirectionHK;	// 海康管控模式
		if(guardDirection==101) return "自定义管控";
		//if(guardDirection==57) return "";
		return "管控";
	}
	protected String getGuardDateString() {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		if(guardtime==null) return "";
		return formatter.format(guardtime);
	}
	protected int getCountTime() {	// 只计算管控状态的持续时间，非管控状态不计算
		if(guardtime==null) return 0;
		if(guardInOut==0) return 0;
		Date now = new Date();
		long count = (long)(now.getTime()-guardtime.getTime())/1000;
		if(holdonTime>0) {
			if(holdonTime > count) return (int)(holdonTime-count);
			return 0;
		}else {
			return (int)count;
		}
	}
	public int getGuardInOut() {
		return this.guardInOut;
	}
	protected String getGuardStatus() {
		if(guardInOut==0) return "未管控";
		if(guardInOut==1) return "管控中";
		return "";
	}
	public boolean beStopPhase4U() {
		if(guardInOut==0) return false;
		if(guardDirection==61) return true;
		return false;
	}
	public String getGuardDrectionByStr() {
		String ret = "";
		if(guardInOut==0) return "";
		if(guardDirection==51) ret="YF";
		else if(guardDirection==52) ret="Red";
		else if(guardDirection==53) ret="Off";
		return ret;
	}
	public JSONObject info2JSONObject() {
		JSONObject jsondata = new JSONObject();
		jsondata.put("guardType", getGuardTypeString());
		jsondata.put("guardDirection", getGuardDirectionString());
		jsondata.put("guardDirectionOrg", guardDirection);
		jsondata.put("guardStatus", getGuardStatus());
		jsondata.put("guardtime", getCountTime());
		jsondata.put("guardMode", holdonTime);
		//jsondata.put(getGuardDateString(), getRealtimeJSONObject());
		return jsondata;
	}
	public JSONObject info2JSONObjectDef() {
		JSONObject jsondata = new JSONObject();
		jsondata.put("guardType", "");
		jsondata.put("guardDirection", "");
		jsondata.put("guardStatus", "");
		jsondata.put("guardtime", "");
		jsondata.put("holdontime", "");
		jsondata.put("guardDirectionOrg", 0);
		//jsondata.put(getGuardDateString(), getRealtimeJSONObject());
		return jsondata;
	}
	public String getPlatformGuardInfoSMS() {
		String info = "";
		if(guardType!=0) return info;
		if(guardInOut==0)info="退出";
		else info="管控";
		info += getGuardDirectionString();
		return info;
	}
	public void setPlatformGuardHK(String direction, boolean isquited) {
		guardDirectionHK = direction;
		setPlatformGuard(100, isquited);
	}
	public void setPlatformGuard(int direction, boolean isquited) {
		holdonTime = 0;
		guardDirection=direction;
		guardType = 0;
		if(isquited) {
			guardInOut=0;
			stepPhase = 0;
		}
		else {
			guardInOut=1;
		}
		guardtime=new Date();
	}
	public void setPlatformGuardStepPhase(int direction, int stepPhase, boolean isquited) {
		if(isquited) this.stepPhase = 0; else this.stepPhase = stepPhase;
		setPlatformGuard(direction, isquited);
	}
	public void setPlatformGuard(int direction, boolean isquited, int period) {
		setPlatformGuard(direction, isquited);
		holdonTime = period;
	}
	public void setPlatformGuardStepPhase(int direction, int stepPhase, boolean isquited, int period) {
		if(isquited) this.stepPhase = 0; else this.stepPhase = stepPhase;
		setPlatformGuard(direction, isquited, period);
	}
	public int getPlatformGuard() {
		return guardDirection;
	}

	public void updateGuardStatus(boolean beInGuard) {
		if(guardInOut==0) {
			if(beInGuard) {
				guardInOut = 1;
				guardtime=new Date();
			}
		}else {
			if(beInGuard==false) {
				guardInOut = 0;
				guardtime=null;
			}
		}
	}
	public void setHandControlGuard(int direction, boolean isquited, int handcontrolid, int orgid) {
		//saveHandControl2DB();
		guardDirection=direction;
		guardType=1;
		guardtime=new Date();
		if(isquited)guardInOut=0;
		else guardInOut=1;
		handControlId=handcontrolid;
		handControlOrganization=orgid;
		if(handControlOrganization==0) {
			if(handControlId>81) {
				handControlOrganization = (handControlId%81);
			}
		}
	}
	protected String getLightColor(int color) {
		String ret = "OFF";
		if(color==1) ret="R"; else if(color==7) ret="RF";
		else if(color==2) ret="Y"; else if(color==4) ret="YF";
		else if(color==3) ret="G"; else if(color==5) ret="GF";
		return ret;
	}
	protected JSONObject getColor4DirectionJSONObject(int go, int left, int right) {
		JSONObject jsondata = new JSONObject();

		jsondata.put("go", getLightColor(go));
		jsondata.put("left", getLightColor(left));
		jsondata.put("right", getLightColor(right));
		jsondata.put("person1", getLightColor(1));
		jsondata.put("bicycle", getLightColor(1));
		jsondata.put("turnback", getLightColor(1));
		jsondata.put("person2", getLightColor(1));
		jsondata.put("extend", getLightColor(1));
		return jsondata;
	}
	protected JSONObject getRealtimeJSONObject() {
		JSONObject jsondata = new JSONObject();

		if(guardInOut==0) {
			jsondata.put("north", "");
			jsondata.put("east", "");
			jsondata.put("south", "");
			jsondata.put("west", "");
		}else {
			if(guardDirection==1) {
				jsondata.put("north", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("east", getColor4DirectionJSONObject(3,1,3));
				jsondata.put("south", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("west", getColor4DirectionJSONObject(3,1,3));
			}
			if(guardDirection==2) {
				jsondata.put("north", getColor4DirectionJSONObject(3,1,3));
				jsondata.put("east", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("south", getColor4DirectionJSONObject(3,1,3));
				jsondata.put("west", getColor4DirectionJSONObject(1,1,1));
			}
			if(guardDirection==3) {
				jsondata.put("north", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("east", getColor4DirectionJSONObject(1,3,3));
				jsondata.put("south", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("west", getColor4DirectionJSONObject(1,3,3));
			}
			if(guardDirection==4) {
				jsondata.put("north", getColor4DirectionJSONObject(1,3,3));
				jsondata.put("east", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("south", getColor4DirectionJSONObject(1,3,3));
				jsondata.put("west", getColor4DirectionJSONObject(1,1,1));
			}
			if(guardDirection==5) {
				jsondata.put("north", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("east", getColor4DirectionJSONObject(3,3,3));
				jsondata.put("south", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("west", getColor4DirectionJSONObject(1,1,1));
			}
			if(guardDirection==6) {
				jsondata.put("north", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("east", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("south", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("west", getColor4DirectionJSONObject(3,3,3));
			}
			if(guardDirection==7) {
				jsondata.put("north", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("east", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("south", getColor4DirectionJSONObject(3,3,3));
				jsondata.put("west", getColor4DirectionJSONObject(1,1,1));
			}
			if(guardDirection==8) {
				jsondata.put("north", getColor4DirectionJSONObject(3,3,3));
				jsondata.put("east", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("south", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("west", getColor4DirectionJSONObject(1,1,1));
			}
			if(guardDirection==9) {
				jsondata.put("north", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("east", getColor4DirectionJSONObject(1,1,3));
				jsondata.put("south", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("west", getColor4DirectionJSONObject(1,1,3));
			}
			if(guardDirection==10) {
				jsondata.put("north", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("east", getColor4DirectionJSONObject(3,1,3));
				jsondata.put("south", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("west", getColor4DirectionJSONObject(3,1,3));
			}
			if(guardDirection==11) {
				jsondata.put("north", getColor4DirectionJSONObject(1,1,3));
				jsondata.put("east", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("south", getColor4DirectionJSONObject(1,1,3));
				jsondata.put("west", getColor4DirectionJSONObject(1,1,1));
			}
			if(guardDirection==12) {
				jsondata.put("north", getColor4DirectionJSONObject(3,1,3));
				jsondata.put("east", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("south", getColor4DirectionJSONObject(3,1,3));
				jsondata.put("west", getColor4DirectionJSONObject(1,1,1));
			}
			if(guardDirection==13) {
				jsondata.put("north", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("east", getColor4DirectionJSONObject(3,3,1));
				jsondata.put("south", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("west", getColor4DirectionJSONObject(3,3,1));
			}
			if(guardDirection==14) {
				jsondata.put("north", getColor4DirectionJSONObject(3,3,1));
				jsondata.put("east", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("south", getColor4DirectionJSONObject(3,3,1));
				jsondata.put("west", getColor4DirectionJSONObject(1,1,1));
			}
			if(guardDirection==51) {
				jsondata.put("north", getColor4DirectionJSONObject(4,4,4));
				jsondata.put("east", getColor4DirectionJSONObject(4,4,4));
				jsondata.put("south", getColor4DirectionJSONObject(4,4,4));
				jsondata.put("west", getColor4DirectionJSONObject(4,4,4));
			}
			if(guardDirection==52) {
				jsondata.put("north", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("east", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("south", getColor4DirectionJSONObject(1,1,1));
				jsondata.put("west", getColor4DirectionJSONObject(1,1,1));
			}
			if(guardDirection==53) {
				jsondata.put("north", getColor4DirectionJSONObject(0,0,0));
				jsondata.put("east", getColor4DirectionJSONObject(0,0,0));
				jsondata.put("south", getColor4DirectionJSONObject(0,0,0));
				jsondata.put("west", getColor4DirectionJSONObject(0,0,0));
			}
			if(guardDirection==54||guardDirection==55||guardDirection==56||guardDirection==100){
				jsondata.put("north", "");
				jsondata.put("east", "");
				jsondata.put("south", "");
				jsondata.put("west", "");
			}
		}

		return jsondata;
	}
	public int setGuardControlRealtime(int maintype, int subtype) {
		int ret = 0;
		if(maintype==1) {
			guardInOut = 0;
			guardType = -1;
		}else if(maintype==2) {	// 自动处理
			ret = 1;
			guardType = 0;
		}else if(maintype==3) {
			ret = 1;
            if(subtype==1)guardType = 10;//subFun="公交优先";
            else if(subtype==2)guardType = 11;//subFun="火车优先";
            else if(subtype<=16) {	// 手持遥控
            	guardInOut = 1;
            	guardType = 1;
            }
		}else if(maintype==4) {
			ret = 1;
			guardInOut = 0;
			if(guardType==0)guardType = 2;
		}

		return ret;
	}
	public int setGuardControlRealtimeHX(int maintype, int subtype) {
		int ret = 0;
//		if(maintype==1) {
//			guardInOut = 0;
//			guardType = -1;
//		}else if(maintype==2) {	// 自动处理
//			ret = 1;
//			guardType = 0;
//		}else if(maintype==3) {
//			ret = 1;
//            if(subtype==1)guardType = 10;//subFun="公交优先";
//            else if(subtype==2)guardType = 11;//subFun="火车优先";
//            else if(subtype<=16) {	// 手持遥控
//            	guardInOut = 1;
//            	guardType = 1;
//            }
//		}else if(maintype==4) {
//			ret = 1;
//			guardInOut = 0;
//			if(guardType==0)guardType = 2;
//		}
		if(maintype==54 || maintype==55 || subtype==1 || subtype==6 || subtype==7 || subtype==0x16 || subtype==0x27 || subtype==4) {
			ret = 1;
			guardInOut = 1;
			guardType = 2;
		}else {
			guardInOut = 0;
			guardType = -1;
		}

		return ret;
	}
	public int getGuardType() {
		return guardType;
	}
	public Date getGuardTime() {
		return guardtime;
	}
	// 将遥控值转换为实际id的算法，id与值的对应关系如下
	/*	id	   值	id     值   id     值
	 * 	FFFF - 0	FFF0 - 1	FFF1 - 2
		FF0F - 3	FF00 - 4	FF01 - 5
		FF1F - 6	FF10 - 7	FF11 - 8
		F0FF - 9	F0F0 - 10	F0F1 - 11
		F00F - 12	F000 - 13	F001 - 14
		F01F - 15	F010 - 16	F011 - 17
		F1FF - 18	F1F0 - 19	F1F1 - 20
		F10F - 21	F100 - 22	F101 - 23
		F11F - 24	F110 - 25	F111 - 26
		
		0FFF - 27	0FF0 - 28	0FF1 - 29
		0F0F - 30	0F00 - 31	0F01 - 32
		0F1F - 33	0F10 - 34	0F11 - 35
		00FF - 36	00F0 - 37	00F1 - 38
		000F - 39	0000 - 40	0001 - 41
		001F - 42	0010 - 43	0011 - 44
		01FF - 45	01F0 - 46	01F1 - 47
		010F - 48	0100 - 49	0101 - 50
		011F - 51	0110 - 52	0111 - 53
		
		1FFF - 54	1FF0 - 55	1FF1 - 56
		1F0F - 57	1F00 - 58	1F01 - 59
		1F1F - 60	1F10 - 61	1F11 - 62
		10FF - 63	10F0 - 64	10F1 - 65
		100F - 66	1000 - 67	1001 - 68
		101F - 69	1010 - 70	1011 - 71
		11FF - 72	11F0 - 73	11F1 - 74
		110F - 75	1100 - 76	1101 - 77
		111F - 78	1110 - 79	1111 - 80
	 */
	protected String value2String(int value) {
		if(value>80) return "----";
		char retdata[] = {'F', 'F', 'F', 'F'};
		int val = value;
		for(int i=0;i<4;i++){
			int a = val/3;
			int b = val%3;
			if(b==2) retdata[i]='1';
			else if(b==1) retdata[i]='0';
			if(a==0) break;
			val = a;
		}
		String ret=new String(retdata);
		return ret;
	}
	public String getHandControlId() {
		String valA = "";
		String valB = "";
		if(handControlId>80) {
			int a = handControlId%81;
			int b = handControlId/81;
			valA = value2String(a);
			valB = value2String(b);
		}else {
			valA = value2String(handControlId);
			valB = value2String(handControlOrganization);
		}
		return valA+valB;
	}
	public String getHandControlInfo() {
		String ret = String.format("%s手持遥控，Id:%d", this.guardInOut==1?"进入" : "退出", this.handControlId);
		return ret;
	}
	public String getHandControlInfoMore() {
		String directioninfo="";
		if(guardDirection==1)directioninfo="东西直";
		else if(guardDirection==2)directioninfo="南北直";
		else if(guardDirection==3)directioninfo="东西左";
		else if(guardDirection==4)directioninfo="南北左";
		else if(guardDirection==5)directioninfo="东全放";
		else if(guardDirection==6)directioninfo="西全放";
		else if(guardDirection==7)directioninfo="南全放";
		else if(guardDirection==8)directioninfo="北全放";
		String ret = String.format("%s手持遥控(%s)，Id:%d", this.guardInOut==1?"进入" : "退出", directioninfo, this.handControlId);
		return ret;
	}
}
