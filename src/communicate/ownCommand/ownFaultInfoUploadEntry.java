package communicate.ownCommand;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Vector;

import communicate.CommunicateAction.FaultInfo;
import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import communicate.ownCommand.ownFaultInfoEntry.ownFaultMessage;

public class ownFaultInfoUploadEntry extends ownCommandEntry {
	
	public ownFaultInfoUploadEntry( byte[] deviceResultBuffer) throws Exception
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.FaultInfo, deviceResultBuffer);
		
		if(deviceResultBuffer.length>8)
		{
			flag_type=1;
			//MessageNo=ownCommandBase.byteArrayToInt( new byte[] {(byte)( (int) devBuffer[2] & 0xFF ),(byte)( (int) devBuffer[3] & 0xFF )} );
			MessageCode1= ( (int) devBuffer[2] & 0xFF );
			MessageCode2= ( (int) devBuffer[3] & 0xFF );
			MessageCode3= ( (int) devBuffer[4] & 0xFF );
			MessageCode4= ( (int) devBuffer[5] & 0xFF );
			MessageCode5= ( (int) devBuffer[6] & 0xFF );
			MessageCode6= ( (int) devBuffer[7] & 0xFF );
			MessageCode7= ( (int) devBuffer[8] & 0xFF );
			MessageCode8= ( (int) devBuffer[9] & 0xFF );
			MessageCode9= ( (int) devBuffer[10] & 0xFF );
			MessageCode10= ( (int) devBuffer[11] & 0xFF );
			MessageCode11= ( (int) devBuffer[12] & 0xFF );
			MessageCode12= ( (int) devBuffer[13] & 0xFF );
			MessageCode13= ( (int) devBuffer[14] & 0xFF );
			MessageCode14= ( (int) devBuffer[15] & 0xFF );
			MessageCode15= ( (int) devBuffer[16] & 0xFF );
			MessageCode16= ( (int) devBuffer[17] & 0xFF );
			//System.out.println("4444444444444");
			ConvFaultInfoA(this);
			//System.out.println("88888888888888");
		}
		else {
			flag_type=0;
			this.TimeIntervalInSeconds = ownCommandBase.byteArrayToInt( new byte[] {
					(byte)( this.devBuffer[2] & 0xFF ),
					(byte)( this.devBuffer[3] & 0xFF ),
					(byte)( this.devBuffer[4] & 0xFF ),
					(byte)( this.devBuffer[5] & 0xFF )
			});
		}
	}

	private boolean isSMSInfo=false;
	private boolean isValidInfo=false;
	private boolean isResotred=false;
	private boolean isBootInfo = false;
	public boolean isResotred() {
		return isResotred;
	}
	public void setResotred(boolean isResotred) {
		this.isResotred = isResotred;
	}
	public boolean isValidInfo() {
		return isValidInfo;
	}
	public void setValidInfo(boolean isValidInfo) {
		this.isValidInfo = isValidInfo;
	}
	public boolean isSMSInfo() {
		return isSMSInfo;
	}
	public void setSMSInfo(boolean isSMSInfo) {
		this.isSMSInfo = isSMSInfo;
	}
	public boolean isBootInfo() {
		return isBootInfo;
	}
	public void setBootInfo(boolean bootinfo) {
		this.isBootInfo = bootinfo;
	}

	public int TimeIntervalInSeconds;
	public int flag_type=0;
	public boolean DetectFault() { return this.BitValue( (int)devBuffer[6], 1 ); }
	public boolean ConfigurationError() { return this.BitValue( (int)devBuffer[6], 2 ); }
	public boolean ClockError() { return this.BitValue( (int)devBuffer[6], 3 ); }
	public boolean HardYellowFlash(){return this.BitValue( (int)devBuffer[6], 4 );}
	// N/A { return this.BitValue( (int)devBuffer[6], 4 ); }
	public boolean PowerAnomaly() { return this.BitValue( (int)devBuffer[6], 5 ); }
	public boolean TimingPlanChange() { return this.BitValue( (int)devBuffer[6], 6 ); }
	public boolean SignalDrivingModuleFault() { return this.BitValue( (int)devBuffer[6], 7 ); }
	public boolean RedLightOut() { return this.BitValue( (int)devBuffer[6], 8 ); }

	public boolean CabinetDoorOpened() { return this.BitValue( (int)devBuffer[7], 2 ); }
	public boolean Connected() { return this.BitValue( (int)devBuffer[7], 1 ); }
	public boolean TimingPlanFault() { return this.BitValue( (int)devBuffer[7], 3 ); }
	public boolean SignalCollision() { return this.BitValue( (int)devBuffer[7], 4 ); }
	public boolean SignalPowerError() { return this.BitValue( (int)devBuffer[7], 5 ); }
	/*public boolean TimingPlanTransition() { return this.BitValue( (int)devBuffer[7], 6 ); }
	public boolean SignalStandby() { return this.BitValue( (int)devBuffer[7], 7 ); }*/
	public boolean CoilINVoltageLow() { return this.BitValue( (int)devBuffer[7], 6 ); }
	public boolean ElectricLeakage() { return this.BitValue( (int)devBuffer[7], 7 ); }
	public boolean CodeFormatError() { return this.BitValue( (int)devBuffer[7], 8 ); }
	public String GetEventContent(){ return this.FaultInfoMsg.Remark; }
	public int GetFaultType(){return this.FaultInfoMsg.Type;}
	public int GetFaultTypeDB(int type) {
		int chktype = type;
		if(chktype==0) chktype = this.FaultInfoMsg.Type;
		switch(chktype) {
		case 5: return 901;	// 检测器故障
		case 8: return 903;	// 时钟错误
		case 19: return 904;	// 输出板硬黄闪
		case 9: return 905;	// 电源故障
		case 14:
		case 10: return 906;	// 配时方案转换
		case 1: return 907;		// 输出板通信故障
		case 3: return 5;		// 红灯熄灭故障
		case 11: return 909;	// 在线离线
		case 12: return 910;	// 机柜门开启
		case 6: return 911;		// 配时方案异常
		case 4: return 912;		// 信号冲突
		case 13: return 913;	// 信号电源错误
		case 2:
		case 21: return 914;	// 重启
		case 16: return 916;	// 编码格式错误
		case 255: return 255;	//
		}
		return 0;
	}
	public long GetEventResolveTime()
	{ 
		if(this.FaultInfoMsg.SolveTime.getTime()==0) return 0;
		return (8*60*60+this.FaultInfoMsg.SolveTime.getTime()/1000);
	}
	public long GetEventTime()
	{ 
		if(this.FaultInfoMsg.EventTime.getTime()==0) return 0;
		return (8*60*60+this.FaultInfoMsg.EventTime.getTime()/1000);
	}
	public int GetFlagType(){return this.flag_type;}
	public int GetChildNum() {return this.FaultInfoMsg.ChildType;}

	//public int MessageNo;
	public int MessageCode1;
	public int MessageCode2;
	public int MessageCode3;
	public int MessageCode4;
	public int MessageCode5;
	public int MessageCode6;
	public int MessageCode7;
	public int MessageCode8;
	public int MessageCode9;
	public int MessageCode10;
	public int MessageCode11;
	public int MessageCode12;
	public int MessageCode13;
	public int MessageCode14;
	public int MessageCode15;
	public int MessageCode16;
	
	public int FaultNo4StatusMgr=0;
	public String FaultNoStatusTm="";
	public boolean beFixed=false;
	private FaultInfo_A FaultInfoMsg;
	public class FaultInfo_A{
		public int FaultNo; 
		public int Type;
		public int ChildType;
		public String smsAlarmType="";
		public String Remark="";
		public java.util.Date EventTime;
		public java.util.Date SolveTime; 
	     public FaultInfo_A()
	     {
	     }
	}
	public String getSmsAlarmType() {
		if(FaultInfoMsg == null) return "";
		return FaultInfoMsg.smsAlarmType;
	}
	public String getDataAsFmtSelf(String ip, String id)
	{
		if(this.FaultNo4StatusMgr==0) return "";
		String header="###SHAMSG###\r\n002\r\n";
		//System.out.println("IP="+ip+" id="+id);
		String data="";
		data=String.format("%d%s %s", this.FaultNo4StatusMgr, beFixed==true?"OK":"XX", this.FaultNoStatusTm);
		String body=ip+";"+id+";INFO-OK;FT1;"+data;
		return String.format("%s%05d\r\n%s;", header, body.length(), body);
	}
	public void ConvFaultInfoA(ownFaultInfoUploadEntry ety) throws Exception
	{
		try
		{
			ety.FaultInfoMsg=ety.ConvertingFaultInfo(ety);
		}
		catch (ParseException e)
		{
			e.printStackTrace();
		}
	}
	private String GetFormat(String str) throws ParseException
	{
		return str.equals("0") ? "00" : str;
	}	
	private String GetOutputBoardInfo(int num) throws Exception
	{
		try
		{
			String ret="";
			if(num==1)ret="1-北向";
			if(num==2)ret="2-东向";
			if(num==3)ret="3-南向";
			if(num==4)ret="4-西向";
			return ret;
		}
		catch(Exception e)
		{
			System.out.println(e.toString());
		}
		return "";
	}
	public FaultInfo_A ConvertingFaultInfo(ownFaultInfoUploadEntry ety) throws Exception
	{
		setSMSInfo(false);
		setValidInfo(true);
		setResotred(false);
		setBootInfo(false);
		SimpleDateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		FaultInfo_A fi=new FaultInfo_A();
		//fi.FaultNo = MessageNo;
		fi.Type=ety.MessageCode1;
		fi.ChildType=ety.MessageCode2;
		java.util.Date EventTime=null;

		if(ety.MessageCode7==0)fi.EventTime=new java.util.Date(0);
		else {
			FaultNoStatusTm="20"+GetFormat(String.valueOf(ety.MessageCode7))+"-"+GetFormat(String.valueOf(ety.MessageCode8))+"-"+GetFormat(String.valueOf(ety.MessageCode9))+" "+GetFormat(String.valueOf(ety.MessageCode10))+":"+GetFormat(String.valueOf(ety.MessageCode11))+":00";
			fi.EventTime=formatDate.parse(FaultNoStatusTm);   
			beFixed=false;
		}
						
		if(ety.MessageCode12==0)fi.SolveTime=new java.util.Date(0);
		else 
		{
			FaultNoStatusTm="20"+GetFormat(String.valueOf(ety.MessageCode12))+"-"+GetFormat(String.valueOf(ety.MessageCode13))+"-"+GetFormat(String.valueOf(ety.MessageCode14))+" "+GetFormat(String.valueOf(ety.MessageCode15))+":"+GetFormat(String.valueOf(ety.MessageCode16))+":00";
			fi.SolveTime=formatDate.parse(FaultNoStatusTm);	
			beFixed=true;
			setResotred(true);
		}
	                	
		if(fi.Type==1)
		{
			FaultNo4StatusMgr=4;
			if(fi.ChildType==1 || fi.ChildType==2)
			{
				if(( ( ety.MessageCode3 & Math.round( Math.pow(2, 1 - 1)) ) == Math.round( Math.pow(2, 1 - 1)) )){fi.Remark+="输出板1(北向)有通信故障;";}
				if(( ( ety.MessageCode3 & Math.round( Math.pow(2, 2 - 1)) ) == Math.round( Math.pow(2, 2 - 1)) )){fi.Remark+="输出板2(东向)有通信故障;";}
				if(( ( ety.MessageCode3 & Math.round( Math.pow(2, 3 - 1)) ) == Math.round( Math.pow(2, 3 - 1)) )){fi.Remark+="输出板3(南向)有通信故障;";}
				if(( ( ety.MessageCode3 & Math.round( Math.pow(2, 4 - 1)) ) == Math.round( Math.pow(2, 4 - 1)) )){fi.Remark+="输出板4(西向)有通信故障;";}
			}else if(fi.ChildType==3 || fi.ChildType==4)
			{
				if(ety.MessageCode3==1){fi.Remark+="主控主动判断;";}
				else{fi.Remark+="被动告知";}					
			}

			if(ety.MessageCode7==0){fi.Remark+="输出板通信故障已恢复";setResotred(true);}
			setSMSInfo(false);
		}
		else if (fi.Type==2)
		{
			FaultNo4StatusMgr=5;
			if(fi.ChildType==1){fi.Remark="远程进入重启";}
			else if(fi.ChildType==2){fi.Remark="从触摸屏进入重启";}
			setSMSInfo(true);
			setBootInfo(true);
			fi.smsAlarmType = "4001";
		}
		else if (fi.Type==3)
		{
			FaultNo4StatusMgr=6;
			if(fi.ChildType==1)
			{
				fi.Remark="输出板"+GetOutputBoardInfo(ety.MessageCode3)+" 通道"+String.valueOf(ety.MessageCode4)+":"
						+"设置的灯色为"+(ety.MessageCode5==0?"熄灭":ety.MessageCode5==1?"红":ety.MessageCode5==2?"黄":"绿")+";"+"检测回来的灯色为"+(ety.MessageCode6==0?"熄灭":ety.MessageCode6==1?"红":ety.MessageCode6==2?"黄":"绿");
				if(ety.MessageCode5==ety.MessageCode6)setValidInfo(false);
			}
			else if(fi.ChildType==2)
			{
				fi.Remark="输出板"+GetOutputBoardInfo(ety.MessageCode3)+" 灯号"+String.valueOf(ety.MessageCode4)+"的"+"电压检测值为:"+String.valueOf(ety.MessageCode5)+" 电流检测值:"+(ety.MessageCode6==0?"无电流":"有电流");
				if(ety.MessageCode6!=0)setValidInfo(false);
				//fi.smsAlarmType = "1006";
			}
			setSMSInfo(true);
		}
		else if(fi.Type==4)
		{
			FaultNo4StatusMgr=3;
			if(fi.ChildType==1)
			{
				fi.Remark="输出板"+GetOutputBoardInfo(ety.MessageCode3)+" 方向"+(ety.MessageCode4==1?"直行":ety.MessageCode4==2?"左转":ety.MessageCode4==3?"右转":
					ety.MessageCode4==4?"行人":ety.MessageCode4==5?"非机动车":ety.MessageCode4==6?"掉头":ety.MessageCode4==7?"扩展1":"扩展2")+";"+"冲突的输出板"+GetOutputBoardInfo(ety.MessageCode5)+" 冲突的方向"
					+(ety.MessageCode6==1?"直行":ety.MessageCode6==2?"左转":ety.MessageCode6==3?"右转":ety.MessageCode6==4?"行人":ety.MessageCode6==5?"非机动车":ety.MessageCode6==6?"掉头":ety.MessageCode6==7?"扩展1":"扩展2");
				fi.smsAlarmType = "1007";
			}
			else if(fi.ChildType==2)
			{
				fi.Remark="输出板"+GetOutputBoardInfo(ety.MessageCode3)+"通道"+String.valueOf(ety.MessageCode4)+"红灯熄灭";
				setSMSInfo(true);
				fi.smsAlarmType = "1004";
			}
			else if(fi.ChildType==3)
			{
				fi.Remark="输出板"+GetOutputBoardInfo(ety.MessageCode3)+"通道"+String.valueOf(ety.MessageCode4)+"红绿同亮";
				setSMSInfo(true);
				fi.smsAlarmType = "1008";
			}
            else if(fi.ChildType==10){   // output trouble 4U
            	fi.Remark+=GetOutputBoardInfo(ety.MessageCode3);
            	switch(ety.MessageCode4){
            	case 1: fi.Remark+=" 直行";break;
            	case 2: fi.Remark+=" 左转";break;
            	case 3: fi.Remark+=" 右转";break;
            	case 4: fi.Remark+=" 行人";break;
            	case 5: fi.Remark+=" 非机动";break;
            	case 6: fi.Remark+=" 掉头";break;
            	case 7: fi.Remark+=" 扩展1";break;
            	case 8: fi.Remark+=" 扩展2";break;
            	default: fi.Remark+=" 未知通道";break;
            	}
            	switch(ety.MessageCode5){
            	case 1: fi.Remark+=" 红灯";break;
            	case 2: fi.Remark+=" 黄灯";break;
            	case 3: fi.Remark+=" 绿灯";break;
            	default: fi.Remark+=" 未知灯色";break;
            	}
            	fi.Remark+=" 外部灯断开";
            	fi.smsAlarmType = "1005";
            	if(ety.MessageCode6==0) {fi.Remark+=" 故障恢复";setResotred(true);}
            	else fi.Remark+=" 故障发生";
            	setSMSInfo(true);
            }else if(fi.ChildType==11){   // output trouble 4U
            	fi.Remark+=GetOutputBoardInfo(ety.MessageCode3);
            	switch(ety.MessageCode4){
            	case 1: fi.Remark+=" 直行";break;
            	case 2: fi.Remark+=" 左转";break;
            	case 3: fi.Remark+=" 右转";break;
            	case 4: fi.Remark+=" 行人";break;
            	case 5: fi.Remark+=" 非机动";break;
            	case 6: fi.Remark+=" 掉头";break;
            	case 7: fi.Remark+=" 扩展1";break;
            	case 8: fi.Remark+=" 扩展2";break;
            	default: fi.Remark+=" 未知通道";break;
            	}
            	fi.Remark+=" 红绿同亮";
            	if(ety.MessageCode6==0) {fi.Remark+=" 故障恢复";setResotred(true);}
            	else fi.Remark+=" 故障发生";
            	setSMSInfo(true);
            	fi.smsAlarmType = "1008";
            }else if(fi.ChildType==12){   // output trouble 4U
            	fi.Remark+=GetOutputBoardInfo(ety.MessageCode3);
            	switch(ety.MessageCode4){
            	case 1: fi.Remark+=" 直行";break;
            	case 2: fi.Remark+=" 左转";break;
            	case 3: fi.Remark+=" 右转";break;
            	case 4: fi.Remark+=" 行人";break;
            	case 5: fi.Remark+=" 非机动";break;
            	case 6: fi.Remark+=" 掉头";break;
            	case 7: fi.Remark+=" 扩展1";break;
            	case 8: fi.Remark+=" 扩展2";break;
            	default: fi.Remark+=" 未知通道";break;
            	}
            	fi.Remark+=" 外部绿冲突";
            	if(ety.MessageCode6==0) {fi.Remark+=" 故障恢复";setResotred(true);}
            	else fi.Remark+=" 故障发生";
            	setSMSInfo(true);
            	fi.smsAlarmType = "1007";
            }
			setSMSInfo(true);
		}
		else if(fi.Type==5){fi.Remark="检测器"+String.valueOf(ety.MessageCode3)+"发生故障";FaultNo4StatusMgr=7;}
		else if(fi.Type==6){
			FaultNo4StatusMgr=8;
			if(ety.MessageCode3==6)
			{
				fi.Remark="阶段数太多;阶段数："+String.valueOf(ety.MessageCode4)+";"+"保留"+String.valueOf(ety.MessageCode5)+"保留"+String.valueOf(ety.MessageCode6);
			}
			else if(ety.MessageCode3==7)
			{
				fi.Remark="相位同步有误;环1相位:"+String.valueOf(ety.MessageCode4)+"环2相位"+String.valueOf(ety.MessageCode5)+"保留"+String.valueOf(ety.MessageCode6);					
			}
			else if(ety.MessageCode3==11)
			{
				fi.Remark="行人绿闪为0;信号机控制类型:"+(ety.MessageCode4==1?"定时":ety.MessageCode4==2?"感应":ety.MessageCode4==3?"线协调":ety.MessageCode4==4?"区域协调":"自适应")+"方案号:"+String.valueOf(ety.MessageCode5)
								+" 相位号："+String.valueOf(ety.MessageCode6);
			}
			else if(ety.MessageCode3==12)
			{
				fi.Remark="行人迟起+行人绿灯+行人绿闪+行人早断>机动车绿灯+机动车绿闪+机动车黄灯+机动车红灯;信号机控制类型:"+
					(ety.MessageCode4==1?"定时":ety.MessageCode4==2?"感应":ety.MessageCode4==3?"线协调":ety.MessageCode4==4?"区域协调":"自适应")+"方案号:"
					+String.valueOf(ety.MessageCode5)+" 相位号:"+String.valueOf(ety.MessageCode6);
			}
			setValidInfo(false);
		}
		else if(fi.Type==7)
		{
			FaultNo4StatusMgr=9;
			if(fi.ChildType==1){fi.Remark="手动控制板进入手动控制";setSMSInfo(true); fi.smsAlarmType = "3003";}
			else if(fi.ChildType==2){fi.Remark= "触摸屏进入手动控制";setSMSInfo(true); fi.smsAlarmType = "3003";}
			else if(fi.ChildType==3){fi.Remark= "中心进入手动控制"; fi.smsAlarmType = "3002";}	// 跟手持遥控控制冲突，手持
			//else if(fi.ChildType==3){fi.Remark= "进入手持遥控管控";}
			setValidInfo(false);
			
		}
		else if(fi.Type==8){fi.Remark="时钟错误";FaultNo4StatusMgr=10;	setValidInfo(false);}
		else if(fi.Type==9){	
			FaultNo4StatusMgr=11;
			if(fi.ChildType==0){fi.Remark="电源故障";fi.smsAlarmType = "1002";}
			else if(fi.ChildType==1){fi.Remark="低压故障   "+"电压:"+ety.MessageCode3 +"V";}
			else if(fi.ChildType==2){fi.Remark="漏电故障   "+"电流:"+ety.MessageCode3 +"mA";}
			else if(fi.ChildType==3){fi.Remark="电源故障   断电报警";}
			else if(fi.ChildType==10){fi.Remark="信号机启动"; setSMSInfo(true);setBootInfo(true);fi.smsAlarmType = "4001";}
			//setSMSInfo(true);
		}
		else if(fi.Type==10){fi.Remark="配时方案转换"; setValidInfo(false);}
		else if(fi.Type==11){
			fi.Remark="";
			if(fi.ChildType==1){//通讯状态监控
				fi.Remark+="通讯状态 ";
				if(ety.MessageCode3==1){
					fi.Remark+="串口 ";
					if(ety.MessageCode4==1)fi.Remark+="通讯中断 ";
					else if(ety.MessageCode4==2)fi.Remark+="数据故障 ";
					else fi.Remark+="不明故障 ";
					if(ety.MessageCode5==1)fi.Remark+="故障发生 ";
					else {fi.Remark+="故障恢复 ";setResotred(true);}
				}
				else if(ety.MessageCode3==2){
					fi.Remark+="网口 ";
					if(ety.MessageCode4==1)fi.Remark+="通讯中断 ";
					else if(ety.MessageCode4==2)fi.Remark+="数据故障 ";
					else fi.Remark+="不明故障 ";
					if(ety.MessageCode5==1)fi.Remark+="故障发生 ";
					else {fi.Remark+="故障恢复 ";setResotred(true);}
				}else if(ety.MessageCode3==3){
					fi.Remark+="4G ";
					if(ety.MessageCode4==1)fi.Remark+="通讯中断 ";
					else if(ety.MessageCode4==2)fi.Remark+="数据故障 ";
					else fi.Remark+="不明故障 ";
					if(ety.MessageCode5==1)fi.Remark+="故障发生 ";
					else {fi.Remark+="故障恢复 ";setResotred(true);}
				}else if(ety.MessageCode3==4){
					fi.Remark+="U盘 ";
					if(ety.MessageCode4==1)fi.Remark+="未找到U盘 ";
					else if(ety.MessageCode4==2)fi.Remark+="U盘未正确配置 ";
					else fi.Remark+="不明故障 ";
					if(ety.MessageCode5==1)fi.Remark+="故障发生 ";
					else {fi.Remark+="故障恢复 ";setResotred(true);}
				}
			}
			setValidInfo(false);
			//setSMSInfo(true);
		}
		else if(fi.Type==12){
			fi.Remark="机柜门";
			int doortype=ety.MessageCode3&0x0C;
			if(doortype==0x04){// front door
				fi.smsAlarmType = "2001";
				if((ety.MessageCode3&0x01)==0)fi.Remark+="前门关闭;";else fi.Remark+="前门开启;";
			}else if(doortype==0x08){
				fi.smsAlarmType = "2001";
				if((ety.MessageCode3&0x02)==0)fi.Remark+="后门关闭;";else fi.Remark+="后门开启;"; 
			}else {
				fi.smsAlarmType = "2001";
				if((ety.MessageCode3&0x01)==0)fi.Remark+="前门关闭;";else fi.Remark+="前门开启;";
				if((ety.MessageCode3&0x02)==0)fi.Remark+="后门关闭;";else fi.Remark+="后门开启;";  
			}
			FaultNo4StatusMgr=1;
			setSMSInfo(true);
			setValidInfo(false);
		}
		else if(fi.Type==13){fi.Remark="信号电源错误";setValidInfo(false);}
		else if(fi.Type==14){fi.Remark="配时方案过渡";setValidInfo(false);}
		else if(fi.Type==15){fi.Remark="信号机待命";setValidInfo(false);}
		else if(fi.Type==16){fi.Remark="编码格式错误";setValidInfo(false);}
		else if(fi.Type==19)
		{
			FaultNo4StatusMgr=12;
			if(( ( ety.MessageCode3 & Math.round( Math.pow(2, 1 - 1)) ) == Math.round( Math.pow(2, 1 - 1)) )){fi.Remark+="输出板1有硬黄闪故障;";}
			if(( ( ety.MessageCode3 & Math.round( Math.pow(2, 2 - 1)) ) == Math.round( Math.pow(2, 2 - 1)) )){fi.Remark+="输出板2有硬黄闪故障;";}
			if(( ( ety.MessageCode3 & Math.round( Math.pow(2, 3 - 1)) ) == Math.round( Math.pow(2, 3 - 1)) )){fi.Remark+="输出板3有硬黄闪故障;";}
			if(( ( ety.MessageCode3 & Math.round( Math.pow(2, 4 - 1)) ) == Math.round( Math.pow(2, 4 - 1)) )){fi.Remark+="输出板4有硬黄闪故障;";}
			//setSMSInfo(true);
			fi.smsAlarmType = "1003";
		}
		else if(fi.Type==255){
			if(fi.ChildType==1){fi.Remark+="网络输出灯色未收到回复";}
			else if(fi.ChildType==2){fi.Remark+="网络检查灯色未收到回复 ";}
			else if(fi.ChildType==3){fi.Remark+="有效期截止";}
			else if(fi.ChildType==4){fi.Remark+="网络通信切换为485";}
			else if(fi.ChildType==5){fi.Remark+="信号机主控启动";setSMSInfo(false);setBootInfo(true);fi.smsAlarmType = "4001";}// 昌乐不需要
			else if(fi.ChildType==6){fi.Remark+="ouputnet发送不出去 ";}
			else if(fi.ChildType==7){fi.Remark+="输出板硬黄闪 ";}
			else if(fi.ChildType==8){fi.Remark+="485切换为网络通信";}
			else if(fi.ChildType==9){fi.Remark+="故障文件写入非法字符 ";}
			else if(fi.ChildType==10){fi.Remark+="尝试恢复网络通信";}
			else if(fi.ChildType==11){fi.Remark+="485通讯断开[三次以内]";}
			else if(fi.ChildType==12){fi.Remark+="485输出灯色未收到回复";}
			else if(fi.ChildType==13){fi.Remark+="485查询灯色未收到回复";}
			else if(fi.ChildType==14){fi.Remark+="485校验和错误";}
			else if(fi.ChildType==15){fi.Remark+="485地址错误";}
			else if(fi.ChildType==16){fi.Remark+="485长度错误";}
			else if(fi.ChildType==17){fi.Remark+="485版本错误";}
			else if(fi.ChildType==18){fi.Remark+="485设备号错误";}
			else if(fi.ChildType==19){fi.Remark+="Linux系统启动";setSMSInfo(false);setBootInfo(true);fi.smsAlarmType = "4001";}// 昌乐不需要
			setValidInfo(false);
		}
		if(fi.Remark.length()==0) {
			setValidInfo(false);
			setSMSInfo(false);
			fi.smsAlarmType = "";
		}
		return fi;
	}
}
