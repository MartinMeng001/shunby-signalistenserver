package com.smp2.annuniatorService.toolsZX._5U;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import com.alibaba.fastjson.JSONObject;
import com.smp.common.TimeHelper;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownFaultInfoEntry;
import communicate.ownCommand.ownFaultInfoEntry.ownFaultMessage;

import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_018_FaultInfo_get extends RequestCmdOperationObject {
	public CMD_5U_018_FaultInfo_get(int startIndex, int queryCount) {
		super("GetFaultInfo", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.FaultInfo.getIndex());
		StartIndex = startIndex;
		QueryCount = queryCount;
	}
	public CMD_5U_018_FaultInfo_get() {
		super("GetFaultInfo", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.FaultInfo.getIndex());
	}
	public int StartIndex;// 从哪一条故障信息开始（包含这一条故障信息，取值范围：1-3000）
	public int QueryCount;// 故障数（1-3000）
    protected void jsonobj2param(JSONObject param) {
   	 StartIndex = param.getIntValue("StartIndex");
   	QueryCount = param.getIntValue("QueryCount");
    }
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception{
		if(wsClient==null) return null;
		if(param==null) return null;
		int sigid = param.getIntValue("SIGID");
		jsonobj2param(param);
		ownFaultInfoEntry rtn = (ownFaultInfoEntry)wsClient.getCmdAnswer_5U(this, signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn, sigid, signalIP, wsClient);
		return rtnmap;
	}
	public JSONObject entry2JsonObj(ownFaultInfoEntry rtn, int sigid, String signalIP, WebSocketClientStart wsClient) throws Exception{
		JSONObject rtnmap = new JSONObject();
		   String seterror = "";
		   CMD_5U_001_SignalBaseInformation_get faultCountrtn = new CMD_5U_001_SignalBaseInformation_get();
		   JSONObject faultjson = faultCountrtn.setData(null, signalIP, wsClient);
		   if ("ok".equals(faultjson.getString("success")) && (StartIndex + QueryCount - 1 > faultjson.getIntValue("faultCount"))) 
		   {
			   QueryCount = 0;
			   seterror = "信号机最大故障数为" + String.valueOf(faultjson.getIntValue("faultCount"));
		   }
		   ArrayList<Object> al = new ArrayList<>();
		if (rtn.getSucceed()) {
			   rtn.FaultInfoCount();
			   Vector<FaultInfo> list = ConvertingFaultInfo(rtn);
			   for(FaultInfo item :list)
			   {
				   Map<String, Object> m = new HashMap<>();
				   m.put("sigid", Integer.valueOf(sigid));
				   m.put("FaultNo", item.FaultNo);
				   m.put("Type", GetEventType(item.Type));
				   m.put("ChildType", item.ChildType);
				   if("".equals(item.Remark)) continue;
				   if("保留".equals(item.Remark)) continue;
				   m.put("Remark", item.Remark);
				   m.put("EventTime", TimeHelper.format(item.EventTime).equals("1999-11-30 00:00:00") ? "" : TimeHelper.format(item.EventTime));
				   m.put("SolveTime", TimeHelper.format(item.SolveTime).equals("1999-11-30 00:00:00") ? "" : TimeHelper.format(item.SolveTime));
				   al.add(m);
			   }        
			   rtnmap.put("success", "ok");
			   rtnmap.put("seterror", seterror);
			   rtnmap.put("total", Integer.valueOf(al.size()));
			   rtnmap.put("rows", al);
		}else {
			rtnmap.put("success", ""); 
		}
		return rtnmap;
	}
	public ownFaultInfoEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownFaultInfoEntry ret = new ownFaultInfoEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownFaultInfoEntry(tmp);
			if (ret.getSucceed()) {
				int i = 4;
				while (i < tmp.length) {
					ownFaultInfoEntry.ownFaultMessage m = ret.NewFaultMessage();

					m.MessageNo = byteArrayToInt(new byte[] { (byte) (tmp[i] & 0xFF), (byte) (tmp[(i + 1)] & 0xFF) });

					m.MessageCode1 = (tmp[(i + 2)] & 0xFF);
					m.MessageCode2 = (tmp[(i + 3)] & 0xFF);
					m.MessageCode3 = (tmp[(i + 4)] & 0xFF);
					m.MessageCode4 = (tmp[(i + 5)] & 0xFF);
					m.MessageCode5 = (tmp[(i + 6)] & 0xFF);
					m.MessageCode6 = (tmp[(i + 7)] & 0xFF);
					m.MessageCode7 = (tmp[(i + 8)] & 0xFF);
					m.MessageCode8 = (tmp[(i + 9)] & 0xFF);
					m.MessageCode9 = (tmp[(i + 10)] & 0xFF);
					m.MessageCode10 = (tmp[(i + 11)] & 0xFF);
					m.MessageCode11 = (tmp[(i + 12)] & 0xFF);
					m.MessageCode12 = (tmp[(i + 13)] & 0xFF);
					m.MessageCode13 = (tmp[(i + 14)] & 0xFF);
					m.MessageCode14 = (tmp[(i + 15)] & 0xFF);
					m.MessageCode15 = (tmp[(i + 16)] & 0xFF);
					m.MessageCode16 = (tmp[(i + 17)] & 0xFF);

					ret.FaultMessages.add(m);
					i += 18;
				}
			}

			return ret;
		}
		return ret;
	}
	   public static enum EventType {
		   eventType1("通信故障"),
	       eventType2("重启故障"),	//
	       eventType3("灯具故障"),
	       eventType4("黄闪故障"),
	       eventType5("检测器故障"),
	       eventType6("配置方案错误"),
	       eventType7("手动控制"),
	       eventType8("时钟错误"),
	       eventType9("电源异常"),
	       eventType10("配时方案转换"),
	       eventType11("在线、离线"),
	       eventType12("机柜门开启"),
	       eventType13("信号电源错误"),
	       eventType14("配时方案过渡"),
	       eventType15("信号机待命"),
	       eventType16("编码格式错误"),
	     
	       eventType19("输出板硬黄闪"),
	       eventType255("异常信息");
	 
	     private final String value;
	 
	     private EventType(String value) { this.value = value; }
	 
	     public String value() {
	       return this.value;
	     }
	   }
	   public String GetEventType(int eventcode) {
		   String value = null;
		   try {
			   value = EventType.valueOf("eventType" + eventcode).value;
		   } catch (RuntimeException e) {
			   value = "";
		   }
		   return value;
	   }
	   private String GetFormat(String str) throws ParseException
	   {
	     return str.equals("0") ? "00" : str;
	   }
	   public class FaultInfo
	   {
	     public int Type;
	     public int ChildType;
	     public String Remark = "";
	     public Date EventTime;
	     public Date SolveTime;
	     public int FaultNo; 
	     public FaultInfo()
	     {
	     }
	   }
	   public Vector<FaultInfo> ConvertingFaultInfo(ownFaultInfoEntry rtn) throws ParseException {
		   Vector<FaultInfo> arrays=new Vector<>();
			SimpleDateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			for(int i=0;i<rtn.FaultInfoCount();i++){
				FaultInfo fi=new FaultInfo();
				ownFaultMessage ofm=rtn.FaultMessages.elementAt(i);
				fi.FaultNo = ofm.MessageNo;
				fi.Type=ofm.MessageCode1;
				fi.ChildType=ofm.MessageCode2;
				//java.util.Date EventTime=null;
				try {
					fi.EventTime=formatDate.parse("20"+GetFormat(String.valueOf(ofm.MessageCode7))+"-"+GetFormat(String.valueOf(ofm.MessageCode8))+"-"
						+GetFormat(String.valueOf(ofm.MessageCode9))+" "+GetFormat(String.valueOf(ofm.MessageCode10))+":"
						+GetFormat(String.valueOf(ofm.MessageCode11))+":00");
				} catch(Exception ex) {
					fi.EventTime=formatDate.parse("1999-11-30 00:00:00");
				}
				try {
					fi.SolveTime=formatDate.parse("20"+GetFormat(String.valueOf(ofm.MessageCode12))+"-"+GetFormat(String.valueOf(ofm.MessageCode13))+"-"
	                   +GetFormat(String.valueOf(ofm.MessageCode14))+" "+GetFormat(String.valueOf(ofm.MessageCode15))+":"
	                   +GetFormat(String.valueOf(ofm.MessageCode16))+":00");
				}catch(Exception ex) {
					fi.SolveTime=formatDate.parse("1999-11-30 00:00:00");
				}
				
				if(fi.Type==1){
					if(fi.ChildType==1 || fi.ChildType==2){
						if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 1 - 1)) ) == Math.round( Math.pow(2, 1 - 1)) )){
							fi.Remark+="输出板1(北向)有通信故障；";
						}
						if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 2 - 1)) ) == Math.round( Math.pow(2, 2 - 1)) )){
							fi.Remark+="输出板2(东向)有通信故障；";
						}
						if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 3 - 1)) ) == Math.round( Math.pow(2, 3 - 1)) )){
							fi.Remark+="输出板3(南向)有通信故障；";
						}
						if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 4 - 1)) ) == Math.round( Math.pow(2, 4 - 1)) )){
							fi.Remark+="输出板4(西向)有通信故障；";
						}
					}
					if(fi.ChildType==3 || fi.ChildType==4){
						if(ofm.MessageCode3==1){
							fi.Remark+="主控主动判断；";
						}else
						{
							fi.Remark+="被动告知";
						}
						
					}
				}else if (fi.Type==2){
					if(fi.ChildType==1){
						fi.Remark="远程进入重启";
					}
					else if(fi.ChildType==2){
						fi.Remark="从触摸屏进入重启";
					}
				}
				else if (fi.Type==3){
					if(fi.ChildType==1){
						fi.Remark="输出板"+String.valueOf(ofm.MessageCode3)+",通道"+String.valueOf(ofm.MessageCode4)+":"
						+"设置的灯色为"+(ofm.MessageCode5==0?"熄灭":ofm.MessageCode5==1?"红":ofm.MessageCode5==2?"黄":"绿")+";"
						+"检测回来的灯色为"+(ofm.MessageCode6==0?"熄灭":ofm.MessageCode6==1?"红":ofm.MessageCode6==2?"黄":"绿");
					}
					else if(fi.ChildType==2){
						fi.Remark="输出板"+String.valueOf(ofm.MessageCode3)+",灯号"+String.valueOf(ofm.MessageCode4)+"的"
						+"电压检测值为:"+String.valueOf(ofm.MessageCode5)+",电流检测值："+(ofm.MessageCode6==0?"无电流":"有电流");
					}
				}
				else if(fi.Type==4){
					if(fi.ChildType==1){
						fi.Remark="输出板"+String.valueOf(ofm.MessageCode3)+",方向"
						+(ofm.MessageCode4==1?"直行":ofm.MessageCode4==2?"左转":ofm.MessageCode4==3?"右转":
						  ofm.MessageCode4==4?"行人":ofm.MessageCode4==5?"非机动车":ofm.MessageCode4==6?"掉头":
					      ofm.MessageCode4==7?"扩展1":"扩展2")+";"
						+"冲突的输出板"+String.valueOf(ofm.MessageCode5)+",冲突的方向"
						+(ofm.MessageCode6==1?"直行":ofm.MessageCode6==2?"左转":ofm.MessageCode6==3?"右转":
							  ofm.MessageCode6==4?"行人":ofm.MessageCode6==5?"非机动车":ofm.MessageCode6==6?"掉头":
						      ofm.MessageCode6==7?"扩展1":"扩展2");
					}
					else if(fi.ChildType==2){
						fi.Remark="输出板"+String.valueOf(ofm.MessageCode3)+",通道"+String.valueOf(ofm.MessageCode4)+"红灯熄灭";
					}
					else if(fi.ChildType==3){
						fi.Remark="输出板"+String.valueOf(ofm.MessageCode3)+",通道"+String.valueOf(ofm.MessageCode4)+"红绿同亮";
					}
				}
				else if(fi.Type==5){
					fi.Remark="检测器"+String.valueOf(ofm.MessageCode3)+"发生故障";
				}
				else if(fi.Type==6){
					if(ofm.MessageCode3==6){
						fi.Remark="阶段数太多;阶段数："+String.valueOf(ofm.MessageCode4)+";"
						+"保留"+String.valueOf(ofm.MessageCode5)+"保留"+String.valueOf(ofm.MessageCode6);
					}
					else if(ofm.MessageCode3==7){
						fi.Remark="相位同步有误;环1相位:"+String.valueOf(ofm.MessageCode4)+"环2相位"+String.valueOf(ofm.MessageCode5)+
						"保留"+String.valueOf(ofm.MessageCode6);					
					}
					else if(ofm.MessageCode3==11){
						fi.Remark="行人绿闪为0;信号机控制类型："+(ofm.MessageCode4==1?"定时":ofm.MessageCode4==2?"感应"
								:ofm.MessageCode4==3?"线协调":ofm.MessageCode4==4?"区域协调":"自适应")+"方案号:"+String.valueOf(ofm.MessageCode5)
								+",相位号："+String.valueOf(ofm.MessageCode6);
					}
					else if(ofm.MessageCode3==12){
						fi.Remark="行人迟起+行人绿灯+行人绿闪+行人早断>机动车绿灯+机动车绿闪+机动车黄灯+机动车红灯;信号机控制类型："+
						(ofm.MessageCode4==1?"定时":ofm.MessageCode4==2?"感应":ofm.MessageCode4==3?"线协调":ofm.MessageCode4==4?"区域协调":"自适应")+"方案号:"
						+String.valueOf(ofm.MessageCode5)+",相位号："+String.valueOf(ofm.MessageCode6);
					}
				}else if(fi.Type==7){
					if(fi.ChildType==1){
						fi.Remark="手动控制板进入手动控制";
					}
					else if(fi.ChildType==2){
						fi.Remark= "触摸屏进入手动控制";
					}
					else if(fi.ChildType==2){
						fi.Remark= "中心进入手动控制";
					}
				}else if(fi.Type==8){
					
					fi.Remark="时钟错误";
				
				}else if(fi.Type==9){
					
					if(fi.ChildType==0){
						fi.Remark="灯具电源故障";
					}
					else if(fi.ChildType==1){
						fi.Remark="低压故障   "+"电压:"+ofm.MessageCode3 +"V";
					}
					else if(fi.ChildType==2){
						fi.Remark="漏电故障   "+"电流:"+ofm.MessageCode3 +"mA";
					}
				
					
				}else if(fi.Type==10){
					
					fi.Remark="配时方案转换";
				}else if(fi.Type==11){
					
					fi.Remark="在线、离线";
				}else if(fi.Type==12){
	                                                                    fi.Remark="机柜门";
	                                                                    if((ofm.MessageCode3&0x01)==0)fi.Remark+="前门关闭;";else fi.Remark+="前门开启;";
	                                                                    if((ofm.MessageCode3&0x02)==0)fi.Remark+="后门关闭;";else fi.Remark+="后门开启;";                                            
	                                                //FaultNo4StatusMgr=1;		
					//fi.Remark="机柜门开启";
				}else if(fi.Type==13){
					
					fi.Remark="信号电源错误";
				}else if(fi.Type==14){
					
					fi.Remark="配时方案过渡";
				}else if(fi.Type==15){
					
					fi.Remark="信号机待命";
				}else if(fi.Type==16){
					
					fi.Remark="编码格式错误";
				}
				else if(fi.Type==19){
					if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 1 - 1)) ) == Math.round( Math.pow(2, 1 - 1)) )){
						fi.Remark+="输出板1(北向)有硬黄闪故障；";
					}
					if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 2 - 1)) ) == Math.round( Math.pow(2, 2 - 1)) )){
						fi.Remark+="输出板2(东向)有硬黄闪故障；";
					}
					if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 3 - 1)) ) == Math.round( Math.pow(2, 3 - 1)) )){
						fi.Remark+="输出板3(南向)有硬黄闪故障；";
					}
					if(( ( ofm.MessageCode3 & Math.round( Math.pow(2, 4 - 1)) ) == Math.round( Math.pow(2, 4 - 1)) )){
						fi.Remark+="输出板4(西向)有硬黄闪故障；";
					}
				}
				else if(fi.Type==255){
					if(fi.ChildType==1){
						fi.Remark="网络输出灯色，未收到回复";
					}
					else if(fi.ChildType==2){
						fi.Remark="网络检查灯色，未收到回复 ";
					}
					else if(fi.ChildType==3){
						fi.Remark="有效期截止";
					}
					else if(fi.ChildType==4){
						fi.Remark="网络通信切换为485";
					}
					else if(fi.ChildType==5){
						fi.Remark="信号机主控启动";
					}
					else if(fi.ChildType==6){
						fi.Remark="ouputnet发送不出去 ";
					}
					else if(fi.ChildType==7){
						fi.Remark="输出板硬黄闪 ";
					}
					else if(fi.ChildType==8){
						fi.Remark="485切换为网络通信";
					}
					else if(fi.ChildType==9){
						fi.Remark="故障文件写入非法字符 ";
					}
					else if(fi.ChildType==10){
						fi.Remark="尝试恢复网络通信";
					}
					else if(fi.ChildType==11){
						fi.Remark="保留";
					}
					else if(fi.ChildType==12){
						fi.Remark="485输出灯色未收到回复";
					}
					else if(fi.ChildType==13){
						fi.Remark="485查询灯色未收到回复";
					}
					else if(fi.ChildType==14){
						fi.Remark="485校验和错误";
					}
					else if(fi.ChildType==15){
						fi.Remark="485地址错误";
					}
					else if(fi.ChildType==16){
						fi.Remark="485长度错误";
					}
					else if(fi.ChildType==17){
						fi.Remark="485版本错误";
					}
					else if(fi.ChildType==18){
						fi.Remark="485设备号错误";
					}
					else if(fi.ChildType==19){
						fi.Remark="Linux系统启动";
					}	
					else if(fi.ChildType==21)fi.Remark="电源板重启-信号不切换";
					else if(fi.ChildType==22)fi.Remark="电源板重启-无正确数据";
					else if(fi.ChildType==23)fi.Remark="电源板重启-定时重启";
					else if(fi.ChildType==24)fi.Remark="电源板重启-绿冲突";
					else if(fi.ChildType==25)fi.Remark="电源板重启-非正常黄闪";
					else if(fi.ChildType==26)fi.Remark="电源板重启-东南直绿冲突";
					else if(fi.ChildType==27)fi.Remark="电源板重启-东北直绿冲突";
					else if(fi.ChildType==28)fi.Remark="电源板重启-西南直绿冲突";
					else if(fi.ChildType==29)fi.Remark="电源板重启-西北直绿冲突";
					else if(fi.ChildType==30)fi.Remark="电源板重启-东左南直绿冲突";
					else if(fi.ChildType==31)fi.Remark="电源板重启-东左北直绿冲突";
					else if(fi.ChildType==32)fi.Remark="电源板重启-西左南直绿冲突";
					else if(fi.ChildType==33)fi.Remark="电源板重启-西左北直绿冲突";
					else if(fi.ChildType==34)fi.Remark="电源板重启-南左东直绿冲突";
					else if(fi.ChildType==35)fi.Remark="电源板重启-南左西直绿冲突";
					else if(fi.ChildType==36)fi.Remark="电源板重启-北左东直绿冲突";
					else if(fi.ChildType==37)fi.Remark="电源板重启-北左西直绿冲突";
					else if(fi.ChildType==38)fi.Remark="电源板重启-东左南左绿冲突";
					else if(fi.ChildType==39)fi.Remark="电源板重启-东左北左绿冲突";
					else if(fi.ChildType==40)fi.Remark="电源板重启-西左南左绿冲突";
					else if(fi.ChildType==41)fi.Remark="电源板重启-西左北左绿冲突";
				}
				
				arrays.add(fi);
					
			}
			return arrays;
	   }
}
