package com.smp2.annuniatorService.toolsZX;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;

public class RequestCmd {
	public RequestMessage Message;
	
	public RequestCmd(String token, String from, String to, String seq)
    {
        Message = new RequestMessage();
        Message.Token = token;
        Message.From = from;
        Message.To = to;
        Message.Seq = seq;
        msg = new wsMessage(seq);
    }
    public RequestCmd(String token, String from, String to)
    {
        Message = new RequestMessage();
        Message.Token = token;
        Message.From = from;
        Message.To = to;
        Message.Seq = RequestCmd.GenerateSeq();
        msg = new wsMessage(Message.Seq);
    }
    
    public void SetOperation(RequestCmdOperationObject param, String signalip, int signaltype)
    {
        RequestCmdOperation op = new RequestCmdOperation();
        op.Operation = param.operationName;
        op.Param = param;
        op.SignalIp = signalip;
        op.SignalType = signaltype;
        Message.Body = op;
    }
    public void SetOperation(RequestCmdOperationObject param)
    {
        RequestCmdOperationBase op = new RequestCmdOperationBase();
        op.Operation = param.operationName;
        op.Param = param;
        Message.Body = op;
    }
    public static String GenerateSeq()
    {
        Random rd = new Random();
        Date date = new Date();
        String strDateFormat = "yyyyMMddHHmmss";
        long millisecond = System.currentTimeMillis() % 1000;
        SimpleDateFormat sdf = new SimpleDateFormat(strDateFormat);
        String seq = String.format("%s%03d%03d", sdf.format(date), millisecond, rd.nextInt(1000));
        return seq;
    }
    public String toJsonString()
    {
    	//return JSONObject.fromObject(this).toString();
    	return JSON.toJSONString(this);
    }
    
    public boolean waitForResult(int millisec)
    {
    	if (msg == null) {
			return false;
		}
    	return msg.waitForResult(millisec);
    }
    
    public String GetRspOperation() {
		if (msg!=null && msg.jsonObject != null) {
			try {
				return msg.jsonObject.getJSONObject("Message").getJSONObject("Body").get("Operation").toString();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		return "";
	}
	public String GetRspSeq() {
		if (msg!=null && msg.jsonObject != null) {
			try {
				return msg.jsonObject.getJSONObject("Message").get("Seq").toString();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		return "";
	}
	public String GetRspType() {
		if (msg!=null && msg.jsonObject != null) {
			try {
				return msg.jsonObject.getJSONObject("Message").get("Type").toString();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		return "";
	}
	public String GetRspVersion() {
		if (msg!=null && msg.jsonObject != null) {
			try {
				return msg.jsonObject.getJSONObject("Message").get("Version").toString();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		return "";
	}
	public String GetRspFromIp() {
		if (msg!=null && msg.jsonObject != null) {
			try {
				return msg.jsonObject.getJSONObject("Message").get("From").toString();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		return "";
	}
	public String GetRspToIp() {
		if (msg!=null && msg.jsonObject != null) {
			try {
				return msg.jsonObject.getJSONObject("Message").get("To").toString();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		return "";
	}
	public String GetRspToken() {
		if (msg!=null && msg.jsonObject != null) {
			try {
				return msg.jsonObject.getJSONObject("Message").get("Token").toString();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		return "";
	}
	public String GetRspSignalIp() {
		if (msg!=null && msg.jsonObject != null) {
			try {
				return msg.jsonObject.getJSONObject("Message").getJSONObject("Body").get("SignalIp").toString();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		return "";
	}
	public int GetRspSignalType() {
		if (msg!=null && msg.jsonObject != null) {
			try {
				return msg.jsonObject.getJSONObject("Message").getJSONObject("Body").getIntValue("SignalType");
			} catch (Exception e) {
				e.printStackTrace();
				// TODO: handle exception
			}
		}
		return -1;
	}
	public JSONObject GetRspParam() {
		if (msg!=null && msg.jsonObject != null) {
			try {
				return msg.jsonObject.getJSONObject("Message").getJSONObject("Body").getJSONObject("Param");
			} catch (Exception e) {
				e.printStackTrace();
				// TODO: handle exception
			}
		}
		return null;
	}
    
    @JSONField(serialize = false)
	public wsMessage msg = null;
    
    public static enum SignalType
	{
		_3U4U(0, "3U4U"), _5U(1, "5U"), _3U4U_4G(2, "3U4U_4G"), _5U_4G(3, "5U_4G");
		 
	     private int idx;
	     private String name;
	 
	     public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		private SignalType(int Index, String Name) { 
	    	 this.idx = Index;
	    	 this.name = Name; 
	     }
	 
	     public void setIndex(int Index) {
	    	 this.idx = Index;
	     }
	 
	     public int getIndex() {
	    	 return this.idx;
	     }
	}
}
