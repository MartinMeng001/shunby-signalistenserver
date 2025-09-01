/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import java.util.Date;

import org.springframework.context.ApplicationContext;

import com.smp.common.MyApplicationContextUtil;
import com.smp.sysSet.action.SignalAction;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signalevent;
import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignalService;

/**
 *
 * @author Wanghb
 */
public class sbQueryAFaultEntry extends sbStandardAnswer {
	private static ApplicationContext context = MyApplicationContextUtil.getContext();
	private static CommonService _CommonService = (CommonService) context.getBean("CommonService");
	
    public sbQueryAFaultEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
        //System.out.println("trouble parse");
        if(IsHasFaultCommand()) {
        	faulttype=devBuffer[3];
        	faultdata1=devBuffer[11];
        	faultdata2=devBuffer[12];
        	if(devBuffer[13]==0xFF)isResolved=false;
        	else isResolved=true;
        	isValid=true;
        	//System.out.println("find trouble");
        }
    } 
    public sbQueryAFaultEntry(byte[] deviceResultBuffer) {
        super(sbCommandBase.sbOperationObject.QueryAFault, deviceResultBuffer);
        //System.out.println("trouble parse");
        if(deviceResultBuffer.length<13) return;
        if(IsHasFaultCommand()) {
        	faulttype=devBuffer[3];
        	faultdata1=devBuffer[11];
        	faultdata2=devBuffer[12];
        	if(devBuffer[13]==0xFF)isResolved=false;
        	else isResolved=true;
        	isValid=true;
        	//System.out.println("find trouble");
        }
    } 
    public boolean IsHasFaultCommand() {
  	  return ((devBuffer != null) && ((devBuffer[4] & 0xFF) != 0xC2));
    }
    public boolean IsValid() {
    	return isValid;
    }
    @Override
	public boolean getSucceed() {
        return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0xC2) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
    }
    private int FaultNo;
    private byte faultdata1, faultdata2;
    private byte faulttype=0;
    private boolean isResolved=false;
    private boolean isValid=false;

    public boolean IsResolved() {
		return isResolved;
	}
	public int getFaultNo() {
        return FaultNo;
    }

    public void setFaultNo(int FaultNo) {
        this.FaultNo = FaultNo;
    }
    private sbQueryAFaultEntry.FaultType _FaultType;
    private Date FaultDateTime;
    private sbQueryAFaultEntry.FaultInfo _FaultInfo;
    public sbQueryAFaultEntry.FaultInfo2 _FaultInfo2;
    private Date FaultSolveDateTime;  

    public FaultType getFaultType() {
        return _FaultType;
    }
    public FaultInfo2 getFaultInfo2(){ return new FaultInfo2(faultdata1, faultdata2, faulttype);}
    public FaultInfo2 getFaultInfo2(byte data1, byte data2, int type){ return new FaultInfo2(data1, data2, type);}
    public void setFaultInfo2(sbQueryAFaultEntry.FaultInfo2 info){this._FaultInfo2=info;}
    public void setFaultType(FaultType FaultType) {
        this._FaultType = FaultType;
    }

    public Date getFaultDateTime() {
        return FaultDateTime;
    }

    public void setFaultDateTime(Date FaultDateTime) {
        this.FaultDateTime = FaultDateTime;
    }

    public FaultInfo getFaultInfo() {
        return _FaultInfo;
    }

    public void setFaultInfo(FaultInfo FaultInfo) {
        this._FaultInfo = FaultInfo;
    }

    public Date getFaultSolveDateTime() {
        return FaultSolveDateTime;
    }

    public void setFaultSolveDateTime(Date FaultSolveDateTime) {
        this.FaultSolveDateTime = FaultSolveDateTime;
    }
     
    public void saveFaultData(String ip) throws Exception{
    	//Signal s=new Signal();
    	int signalid = new SignalAction().GetSignalIdByIP(ip);
    	if(signalid==-1) return;
    	//Signal signal = new SignalService().FindById(signalid);
    	//s.setIp(ip);
    	Signalevent signalevent = new Signalevent();
    	//signalevent.setSignal(signal);	///
    	signalevent.setEventchildno(getFaultInfo2().getTypeTo5U());	////
    	//signalevent.setEventcode(eventcode);
    	signalevent.setEventcontent(getFaultInfo2().GetFaultInfo());	////
    	//signalevent.setEventid(eventid);
    	signalevent.setEventno(4);	///
    	signalevent.setEventtime(getFaultDateTime());	///
    	//signalevent.setEventtype(eventtype);
    	//signalevent.setEventvalue(eventvalue);
    	signalevent.setSolvetime(getFaultSolveDateTime());	///
    	
    	try {
    		_CommonService.getCommonDAO().UpdateSignalEvent(signalid, String.valueOf(signalevent.getEventno()), String.valueOf(signalevent.getEventno()), Integer.valueOf((int)signalevent.getEventtime().getTime()),"",
    				Integer.valueOf((int)signalevent.getSolvetime().getTime()), String.valueOf(signalevent.getEventchildno()),signalevent.getEventcontent());
    	} catch (Exception e1) {}
    }
    
    public enum FaultType {
    	Unknown(0, "未知"),
        GreenConflict(1, "绿冲突"),
        OutputFault(2, "输出故障"),
        PedestrianDisconnectionFault(3, "行人断线故障"),
        CoilFailure(4, "线圈故障"),
    	FrontDoor(5, "前门"),
    	BackDoor(6, "后门"),
    	PowerOn(7, "信号机启动");
        // Private
        private int idx;
        private String name;

        private FaultType(int Index, String Name) {
            this.idx = Index;
            this.name = Name;
        }

        public void setIndex(int Index) {
            this.idx = Index;
        }

        public int getIndex() {
            return this.idx;
        }

        public void setName(String Name) {
            this.name = Name;
        }

        public String getName() {
            return this.name;
        }

        public static FaultType IndexOf(int Index) {
            switch (Index) {
                case 1:
                    return GreenConflict;
                case 2:
                    return OutputFault;
                case 3:
                	return PedestrianDisconnectionFault;
                case 4:
                    return CoilFailure;
                case 5:
                	return FrontDoor;
                case 6:
                	return BackDoor;
                case 7:
                	return PowerOn;
                case 8:
                    return CoilFailure;
                default:
                    return Unknown;
            }
        }
    }

    public class FaultInfo2
    {
    	private byte[] data=new byte[2];
    	private int type=0;
    	
    	FaultInfo2(byte data1, byte data2, int _type)
    	{
    		data[0]=data1; data[1]=data2; type=_type;
    	}
    	
    	private String GetDirectionA4GreenConfilict(byte info)
    	{
    		String direction="";
    		switch(info&0xC0)
    		{
    		case 0x00: direction="东"; break;
    		case 0x40: direction="南"; break;
    		case 0x80: direction="东西"; break;
    		}
    		return direction;
    	}
    	private String GetDirectionB4GreenConfilict(byte info)
    	{
    		String direction="";
    		switch(info&0xC0)
    		{
    		case 0x00: direction="西"; break;
    		case 0x40: direction="北"; break;
    		case 0x80: direction="南北"; break;
    		}
    		return direction;
    	}
    	private String GetChannel4GreenConfilict(byte info)
    	{
    		String channel="";
    		//System.out.printf("%02X\r\n", info);
    		switch(info&0x7)
    		{
    		case 0: channel="已修复"; break;
    		case 0x1: channel="左转"; break;
    		case 0x2: channel="直行"; break;
    		case 0x3: channel="右转"; break;
    		case 0x4: channel="非机动"; break;
    		case 0x5: channel="备用"; break;
    		case 0x6: channel="人行1"; break;
    		case 0x7: channel="人行2"; break;
    		}
    		return channel;
    	}
    	private String GetDirection4Output(byte info)
    	{
    		String direction="";
    		switch((byte)((info/7)/3))
    		{
    		case 0: direction="东"; break;
    		case 1: direction="西"; break;
    		case 2: direction="南"; break;
    		case 3: direction="北"; break;
    		}
    		return direction;
    	}
    	private String GetChannel4Output(byte info)
    	{
    		String channel="";
    		switch((byte)(info%7))
    		{
    		case 0: channel="左转"; break;
    		case 1: channel="直行"; break;
    		case 2: channel="右转"; break;
    		case 3: channel="非机动"; break;
    		case 4: channel="备用"; break;
    		case 5: channel="人行1"; break;
    		case 6: channel="人行2"; break;
    		}
    		return channel;
    	}
    	private String GetColor4Output(byte info)
    	{
    		String color="";
    		switch((byte)((info/7)%3))
    		{
    		case 0: color="红"; break;
    		case 1: color="黄"; break;
    		case 2: color="绿"; break;
    		}
    		return color;
    	}
    	private String GetTrouble4Output(byte info)
    	{
    		String trouble="";
    		switch((byte)info)
    		{
    		case 1: trouble="断路"; break;
    		case 2: trouble="红绿同亮"; break;
    		case 3: trouble="输出绿冲突为外部绿冲突"; break;
    		}
    		return trouble;
    	}
    	private int getTroubleTo5U(byte info) {
    		int trouble=0;
    		switch((byte)info)
    		{
    		case 1: trouble=10; break;
    		case 2: trouble=11; break;
    		case 3: trouble=12; break;
    		}
    		return trouble;
    	}
    	private String GetDirection4Person(byte info)
    	{
    		String direction="";
    		switch((byte)info)
    		{
    		case 1: direction="东"; break;
    		case 2: direction="西"; break;
    		case 3: direction="南"; break;
    		case 4: direction="北"; break;
    		}
    		return direction;
    	}
    	public String GetFaultInfo()
    	{
    		String info="";
    		switch(type)
    		{
    		case 1:
    			info+="绿冲突:";
    			info+=GetDirectionA4GreenConfilict(data[0]); info+=GetChannel4GreenConfilict(data[0]);info+="<-->";
    			info+=GetDirectionB4GreenConfilict(data[0]); info+=GetChannel4GreenConfilict((byte)(data[0]>>3));
    			break;
    		case 2:
    			info+="灯组故障:";
    			info+=GetDirection4Output(data[0]); info+=GetChannel4Output(data[0]); info+=GetColor4Output(data[0]);
    			info+=":";info+=GetTrouble4Output(data[1]);
    			break;
    		case 3://该故障无需上报
    			//info+="行人断线故障:";
    			//info+=GetDirection4Person(data[0]);
    			break;
    		case 4:
    			//info+="编号:"+data[0];
    			break;
    		case 5:
    			if(data[0]!=0)info+="开门（对应故障发生时间）"; else info+="关门（对应修复时间）";
    			break;
    		case 6:
    			if(data[0]!=0)info+="开门（对应故障发生时间）"; else info+="关门（对应修复时间）";
    			break;
    		case 7:
    			info+="信号机上电"; 
    			break;
    		}
    		return info;
    	}
    	public int getTypeTo5U() {
    		switch(type) {
    		case 1: return 10;
    		case 2: return getTroubleTo5U(data[1]);
    		//case 3:
    		}
    		return 0;
    	}
    	public String getSmsAlarmType() {
    		String info="";
    		switch(type)
    		{
    		case 1:
    			info="1007";
    			break;
    		case 2:
    			break;
    		case 3://该故障无需上报
    			//info+="行人断线故障:";
    			//info+=GetDirection4Person(data[0]);
    			break;
    		case 4:
    			//info+="编号:"+data[0];
    			break;
    		case 5:
    			info="2001";
    			break;
    		case 6:
    			info="2001";
    			break;
    		case 7:
    			info="4001";
    			break;
    		}
    		return info;
    	}
    }
    public enum FaultInfo {

        BreakAge(1, "断路"),
        RedAndGreenBright(2, "红绿同亮"),
        OutputGreenConflict(3, "输出绿冲突为外部绿冲突");
        // Private
        private int idx;
        private String name;

        private FaultInfo(int Index, String Name) {
            this.idx = Index;
            this.name = Name;
        }

        public void setIndex(int Index) {
            this.idx = Index;
        }

        public int getIndex() {
            return this.idx;
        }

        public void setName(String Name) {
            this.name = Name;
        }

        public String getName() {
            return this.name;
        }

        public static FaultInfo IndexOf(int Index) {
            switch (Index) {
                case 1:
                    return BreakAge;
                case 2:
                    return RedAndGreenBright;
                case 4:
                    return OutputGreenConflict;
                default:
                    return BreakAge;
            }
        }
    }
}
