package com.smp2.annuniatorService.toolsZX._5U;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import com.alibaba.fastjson.JSONObject;
import com.smp.common.TimeHelper;

import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownOperatorLogEntry;
import com.smp2.annuniatorService.toolsZX.RequestCmdOperationObject;
import com.smp2.annuniatorService.toolsZX.WebSocketClientStart;

public class CMD_5U_061_OperationalRecords_get extends RequestCmdOperationObject {
	public CMD_5U_061_OperationalRecords_get(int startIndex, int endIndex) {
		super("GetOperationalRecordsByRecordId", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.OperationalRecords.getIndex());
		StartRecordId = startIndex;
		EndRecordId = endIndex;
	}
	public CMD_5U_061_OperationalRecords_get() {
		super("GetOperationalRecordsByRecordId", (byte) ownCommandBase.ownCommandType.InquireSucceedAnswer.getIndex(),
				(byte) ownCommandBase.ownOperationObject.OperationalRecords.getIndex());	
	}

	public int StartRecordId;
	public int EndRecordId;

	public ownOperatorLogEntry Parse_get(JSONObject param) throws Exception {
		byte[] deviceResultBuffer = new byte[] { 4, OperationObject, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		ownOperatorLogEntry ret = new ownOperatorLogEntry(deviceResultBuffer);
		if (param != null && param.getJSONArray("Bytes") != null) {
			byte[] tmp = GetResultData(param.getJSONArray("Bytes"));
			ret = new ownOperatorLogEntry(tmp);
			if (ret.getSucceed()) {
				int i = 4;
				while (i < tmp.length) {
					ownOperatorLogEntry.ownOperationLogItem m = ret.NewOperatorMessage();
					m.MessageNo = byteArrayToInt(new byte[] { (byte) (tmp[i] & 0xFF), (byte) (tmp[(i + 1)] & 0xFF) });
					m.MessageTime = byteArrayToInt(new byte[] { (byte) (tmp[i + 2] & 0xFF), (byte) (tmp[i + 3] & 0xFF),
							(byte) (tmp[i + 4] & 0xFF), (byte) (tmp[i + 5] & 0xFF) });
					m.MessageType = (tmp[i + 6] & 0xFF);
					m.MessageCode1 = (tmp[(i + 7)] & 0xFF);
					m.MessageCode2 = (tmp[(i + 8)] & 0xFF);

					ret.OperatorMessages.add(m);
					i += 9;
				}
			}
			return ret;
		}
		return ret;
	}
	
	public JSONObject setData(JSONObject param, String signalIP, WebSocketClientStart wsClient) throws Exception {
		if (wsClient == null)
			return null;
		if (param == null)
			return null;
		int sigid = param.getIntValue("SIGID");
		StartRecordId = param.getIntValue("startIndex");
		EndRecordId = param.getIntValue("endIndex");
		ownOperatorLogEntry rtn = (ownOperatorLogEntry) wsClient.getCmdAnswer_5U(this,
				signalIP, 1, CMD5U_SingletonSetting.getTimeoutMs());
		if(rtn==null) return null;
		JSONObject rtnmap = this.entry2JsonObj(rtn, sigid);
		return rtnmap;
	}

	public JSONObject entry2JsonObj(ownOperatorLogEntry rtn, int id) throws Exception {
		JSONObject rtnmap = new JSONObject();
		ArrayList<Object> al = new ArrayList<>();
		if (rtn.getSucceed()) {
			try {
                Vector<OperatorLogInfo> list = ConvertingOperatorLogInfo(rtn);
                for (int i = list.size() - 1; i >= 0; i--)
                {
                     OperatorLogInfo item=list.elementAt(i);
                     Map<String, Object> m = new HashMap<>();
                     m.put("sigid", id);
                     m.put("logNo", item.logNo);
                     m.put("logtime", item.logTime);
                     m.put("logtype", item.logtype);
                     m.put("remark", item.Remark);
                     al.add(m);
                }  
                rtnmap.put("Start", StartRecordId);
                rtnmap.put("End", EndRecordId);
                rtnmap.put("rows", al);
				rtnmap.put("success", "ok");
			} catch (Exception e) {
				rtnmap.put("success", "");
			}
		} else {
			rtnmap.put("success", "");
		}
		return rtnmap;
	}
	
	   public Vector<OperatorLogInfo> ConvertingOperatorLogInfo(ownOperatorLogEntry rtn) throws ParseException{
	       Vector<OperatorLogInfo> arrays=new Vector<OperatorLogInfo>();
	       //SimpleDateFormat formatDate=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	       for(int i=0;i<rtn.OperatorLogCount();i++)
	       {
	           OperatorLogInfo li=new OperatorLogInfo();
	           ownOperatorLogEntry.ownOperationLogItem item=rtn.OperatorMessages.elementAt(i);
	           li.logNo=item.MessageNo;
	            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	            //if(item.MessageTime>28800) item.MessageTime += 28800;
	            li.logTime = format.format(TimeHelper.SignalDateEx(item.MessageTime));
	            String strtype="", strremark="";
	            if(item.MessageType==1) {
	                strtype="异常电压值";
	                strremark=String.valueOf(item.MessageCode2*256+item.MessageCode1);
	            }
	            if(item.MessageType==2){
	                strtype="开关门";
	                strremark="";
//	                int status = item.MessageCode1&0xFF;
//	                if(status==0)strremark="前门关闭;后门关闭";
//	                else if(status==1)strremark=
	                if((item.MessageCode1&0x01)==0)strremark+="前门关闭;";else strremark+="前门开启;";
	                if((item.MessageCode1&0x02)==0)strremark+="后门关闭;";else strremark+="后门开启;";  
	            }
	            if(item.MessageType==3){
	                strtype="方案下载";
	                if(item.MessageCode1==1)strremark="定时";
	                if(item.MessageCode1==2)strremark="感应";
	                if(item.MessageCode1==3)strremark="绿波带";
	                if(item.MessageCode1==4)strremark="区域协调";
	                if(item.MessageCode1==5)strremark="自适应控制";
	                if(item.MessageCode1==6)strremark="线协调感应";
	                if(item.MessageCode1==7)strremark="火车优先";
	                strremark+="方案号:"+String.valueOf(item.MessageCode2);
	            }
	            if(item.MessageType==4){
	                strtype="手动控制";
	                strremark="--";
	                if(item.MessageCode1==1)strremark="侧面板手动控制";
	                if(item.MessageCode1==2)strremark="触摸屏手动控制";
	                if(item.MessageCode1==3)strremark="中心手动控制";
	                if(item.MessageCode1==4)strremark="键盘手动控制";
	                if(item.MessageCode1==5)strremark="指定相位控制";
	                if(item.MessageCode1==6)strremark="指定方案控制";
	            }
	            if(item.MessageType==5){
	                strtype="停送电";
	                strremark="--";
	            }   
	            if(item.MessageType==6){
	                strtype="登陆记录";
	                strremark="";//"用户名编号:"+String.valueOf(item.MessageCode2);
	                if(item.MessageCode1==0)strremark="未登录";
	                if(item.MessageCode1==1)strremark="管理员登陆";
	                if(item.MessageCode1==2)strremark="厂商登陆";
	                if(item.MessageCode1==3)strremark="工程人员A登陆";
	                if(item.MessageCode1==4)strremark="工程人员B登陆";
	                if(item.MessageCode1==5)strremark="工程人员C登陆";
	            }            
	            if(item.MessageType==7){
	                strtype="倒计时设置";
	                strremark="--";
	                if(item.MessageCode1==1)strremark="学习型倒计时";
	                else if(item.MessageCode1==2)strremark="相位切换倒计时";
	                else if(item.MessageCode1==3)strremark="每秒通讯倒计时";
	                else if(item.MessageCode1==4)strremark="脉冲倒计时";
	            }  
	            if(item.MessageType==8){
	                strtype="通道设置";
	                strremark="--";
	            } 
	            if(item.MessageType==9){
	                strtype="信号优先设置";
	                if(item.MessageCode1==1)strremark="火车优先";
	                if(item.MessageCode1==2)strremark="公交优先";
	                if(item.MessageCode1==3) {
	                	strremark="手持设备 进入";
	                	strremark+=String.valueOf(item.MessageCode2);
	                }
	            } 
	            if(item.MessageType==10){
	                strtype="端口设置";
	                strremark="端口号:"+String.valueOf(item.MessageCode1);
	            } 
	            if(item.MessageType==11) {
	            	strtype="手持退出";
	            	strremark="退出手持优先";
	            }
	            li.logtype=strtype;
	            li.Remark=strremark;
	            arrays.add(li);
	       }
	       return arrays;
	   }
	   public class OperatorLogInfo
	   {
	       public int logNo;
	       public String logTime;
	       public String logtype="";
	       public String Remark="";
	   }
}
