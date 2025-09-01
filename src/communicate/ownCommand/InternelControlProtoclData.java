package communicate.ownCommand;

import communicate.CommunicateListenAction;

public class InternelControlProtoclData {
	public int headerlen=26;
	public InternelControlProtoclData( byte[] deviceResultBuffer ) 
	{
		String data=new String(deviceResultBuffer);
		//String data=deviceResultBuffer.toString();
		if(data.startsWith("###SHAMSG###", 0))
		{
			String body=data.substring(headerlen);
			String[] items=body.split(";");
			if(items.length>2)
			{
				ip=items[0].toString();
				id=items[1].toString();
				if(getControlType(items[2].toString()))
				{
					//System.out.println("body--01--"+items.length);
					if(controlType==ControlTypeInternal.PASS)
					{
						eastcolor="";westcolor="";southcolor="";northcolor="";
						for(int i=3;i<items.length;i++)
						{
							if(items[i].toCharArray()[0]=='E')eastcolor=items[i].toString().substring(1);
							if(items[i].toCharArray()[0]=='W')westcolor=items[i].toString().substring(1);
							if(items[i].toCharArray()[0]=='S')southcolor=items[i].toString().substring(1);
							if(items[i].toCharArray()[0]=='N')northcolor=items[i].toString().substring(1);
						}
					}
					//System.out.println("PARSE1:"+eastcolor+"E;"+westcolor+"W;"+southcolor+"S;"+northcolor+"N;");
					Status=1;
				}
			}
		}
		else
		{
			Status=0;
		}
	}
	public int getStatus(){return Status;}
	public String getSignalIp(){return ip;}
	
	public String getDataAsFmtSelf(byte[] status)
	{
		String header="###SHAMSG###\r\n004\r\n";
		System.out.println("IP="+ip+" id="+id);
		String body=ip+";"+id+";NO;";
		if(status.length>=3)if(status[2]==0)body=ip+";"+id+";OK;";
		return String.format("%s%05d\r\n%s", header, body.length(), body);
	}
	public String getOkDataAsFmtSelf()
	{
		String header="###SHAMSG###\r\n004\r\n";
		//System.out.println("IP="+ip+" id="+id);
		String body=ip+";"+id+";OK;";
		//if(status.length>=3)if(status[2]==0)body=ip+";"+id+";OK;";
		return String.format("%s%05d\r\n%s", header, body.length(), body);
	}
	public String getNoDataAsFmtSelf()
	{
		String header="###SHAMSG###\r\n004\r\n";
		//System.out.println("IP="+ip+" id="+id);
		String body=ip+";"+id+";NO;";
		//if(status.length>=3)if(status[2]==0)body=ip+";"+id+";OK;";
		return String.format("%s%05d\r\n%s", header, body.length(), body);
	}
	// bytesflow: 0 	1		2		3		4		5		6		7
	// Internel: left	go		right	bicycle	person1	person2	turnU	unused(person2=ext1)
	// Own:      go		left	right	person	bicycle	turn U	ext1	ext2
	// color
	public String convInternel2Own(String value)
	{
		System.out.println("convInternel2Own inter:"+value);
		byte[] chArray=new byte[8];
		for(int i=0;i<chArray.length;i++) chArray[i]='0';
		if(value.length()>=6)
		{
			chArray[0]=value.getBytes()[1];
			chArray[1]=value.getBytes()[0];
			chArray[2]=value.getBytes()[2];
			chArray[3]=value.getBytes()[4];
			chArray[4]=value.getBytes()[3];
			chArray[5]=value.getBytes()[6];
			chArray[6]=value.getBytes()[5];
		}
		//String retVal=chArray.toString();
		String retVal=new String(chArray);
		System.out.println("convInternel2Own own:"+retVal);
		return retVal;
	}
	public byte setBit4Byte(byte val, int bitval, int pos)
	{
		byte ch;
		byte mid=0;
		switch(pos)
		{
		case 0:
			if(bitval==1) mid=0x01;
			else mid=(byte)0xFE;
			break;
		case 1:
			if(bitval==1) mid=0x02;
			else mid=(byte)0xFD;
			break;
		case 2:
			if(bitval==1) mid=0x04;
			else mid=(byte)0xFB;
			break;
		case 3:
			if(bitval==1) mid=0x08;
			else mid=(byte)0xF7;
			break;
		case 4:
			if(bitval==1) mid=0x10;
			else mid=(byte)0xEF;
			break;
		case 5:
			if(bitval==1) mid=0x20;
			else mid=(byte)0xDF;
			break;
		case 6:
			if(bitval==1) mid=0x40;
			else mid=(byte)0xBF;
			break;
		case 7:
			if(bitval==1) mid=(byte)0x80;
			else mid=(byte)0x7F;
			break;
		default:
			break;
		}
		if(bitval==1) ch = (byte)(val|mid);
		else ch = (byte)(val&mid);
		return ch;
	}
	public byte[] PrlconvString2Byte(String value)
	{
		System.out.println("PrlconvString2Byte: orgvalue"+value);
		byte[] temp=value.getBytes();
		byte[] ret=new byte[2];
		for(int i=0;i<temp.length;i++)
		{
			switch(temp[i])
			{
			case '0':	// off
				ret[0]=setBit4Byte(ret[0], 0, i);
				ret[1]=setBit4Byte(ret[1], 1, i);
				break;
			case '1':	// red
				ret[0]=setBit4Byte(ret[0], 0, i);
				ret[1]=setBit4Byte(ret[1], 0, i);
				break;
			case '2':	// green
				ret[0]=setBit4Byte(ret[0], 1, i);
				ret[1]=setBit4Byte(ret[1], 0, i);
				break;
			case '3':	// don't support-yellow
				break;
			case '4':	// don't support-red flash
				break;
			case '5':	// don't support-green flash
				break;
			case '6':	// yellow flash
				ret[0]=setBit4Byte(ret[0], 1, i);
				ret[1]=setBit4Byte(ret[1], 1, i);
				break;
			default:
				break;
			}
		}
		System.out.printf("PrlconvString2Byte: convVal:%02X-%02X\r\n", ret[0], ret[1]);
		return ret;
	}
	// 0  1   2    3
	// 1  10  0/1  (AllRed-bit 0, YellowFlash-bit 1, Manual-bit2, Step-bit3, Off-bit4)
	public byte[] center_control()
	{
		byte[] chArray=new byte[4];
		chArray[0]=1; chArray[1]=10; 
		//if(beStop)chArray[2]=1; else chArray[2]=0;
		switch(controlType)
		{
		case YellowFlash:
			chArray[2]=0;
			chArray[3]=0x02;
			break;
		case RedFlash:
		case AllRed:
			chArray[2]=0;
			chArray[3]=0x01;
			break;
		case NOCTRL:
		case NOSTEP:
			chArray[2]=1;
			chArray[3]=0;
			break;
		case STEP:
			chArray[2]=0;
			chArray[3]=0x0C;
			break;
		default:
			break;
		}
		return chArray;
	}
	// 0 1  2   3 4     5    6     7    8    9     10   11    12
	// 1 34 0/1 0 north east south west time north east south west
	public byte[] pass_control(String north, String east, String south, String west)
	{
		byte[] chArray=new byte[13];
		byte[] chTemp=new byte[2];
		for(int i=0;i<chArray.length;i++) chArray[i]=0;
		chArray[0]=1; chArray[1]=34; chArray[2]=0; chArray[3]=0; chArray[8]=0;
		chTemp=PrlconvString2Byte(north); chArray[4]=chTemp[0]; chArray[9]=chTemp[1];
		chTemp=PrlconvString2Byte(east); chArray[5]=chTemp[0]; chArray[10]=chTemp[1];
		chTemp=PrlconvString2Byte(south); chArray[6]=chTemp[0]; chArray[11]=chTemp[1];
		chTemp=PrlconvString2Byte(west); chArray[7]=chTemp[0]; chArray[12]=chTemp[1];
		return chArray;
	}
	public byte[] nopass_control()
	{
		byte[] chArray=new byte[13];
		for(int i=0;i<chArray.length;i++) chArray[i]=0;
		chArray[0]=1; chArray[1]=34; chArray[2]=1; chArray[8]=0;
		return chArray;
	}
	public byte[] reqinfo_time()
	{
		byte[] chArray=new byte[2];
		chArray[0]=0; chArray[1]=17; 
		return chArray;
	}
	public byte[] reqinfo_online()
	{
		boolean online=false;
		try {
			online = CommunicateListenAction.GetAnnuniatorStatus(ip);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String ret;
		if(online)ret=getOkDataAsFmtSelf();
		else ret=getNoDataAsFmtSelf();
		return ret.getBytes();
	}
	public byte[] getSignalPackage()
	{
		switch(controlType)
		{
		case PASS:
			String east=convInternel2Own(eastcolor);
			String west=convInternel2Own(westcolor);
			String south=convInternel2Own(southcolor);
			String north=convInternel2Own(northcolor);
			return pass_control(north, east, south, west);
		case NOPASS:
			return nopass_control();
		case INFO_TIME:
			return reqinfo_time();
		case INFO_ONLINE:
			return reqinfo_online();
		default:
			return center_control();
		}
		//return null;
	}
	public boolean beServerInfo()
	{
		switch(controlType)
		{
		case INFO_ONLINE:
			return true;
		}
		return false;
	}
	protected boolean getControlType(String type)
	{
		controlType=ControlTypeInternal.Invalid;
		if(type.equals("CTRL-YF"))controlType=ControlTypeInternal.YellowFlash;
		else if(type.equals("CTRL-RF"))controlType=ControlTypeInternal.RedFlash;
		else if(type.equals("CTRL-RA"))controlType=ControlTypeInternal.AllRed;
		else if(type.equals("CTRL-NO"))controlType=ControlTypeInternal.NOCTRL;
		else if(type.equals("PASS-NO"))controlType=ControlTypeInternal.NOPASS;
		else if(type.equals("PASS-OK"))controlType=ControlTypeInternal.PASS;
		else if(type.equals("STEP-OK"))controlType=ControlTypeInternal.STEP;
		else if(type.equals("STEP-NO"))controlType=ControlTypeInternal.NOSTEP;
		else if(type.equals("STEP-OK"))controlType=ControlTypeInternal.STEP;
		else if(type.equals("INFO-TM"))controlType=ControlTypeInternal.INFO_TIME;
		else if(type.equals("INFO-OL"))controlType=ControlTypeInternal.INFO_ONLINE;
		if(controlType==ControlTypeInternal.Invalid)return false;
		return true;
	}
	private int Status=0;
	private String ip="";
	private String id="";
	private String eastcolor="", westcolor="", southcolor="", northcolor="";
	private ControlTypeInternal controlType=ControlTypeInternal.Invalid;
	public enum ControlTypeInternal
	{
		Invalid,
		YellowFlash,
		RedFlash,
		AllRed,
		PASS,
		NOCTRL,
		NOPASS,
		STEP,
		INFO_TIME,
		INFO_ONLINE,
		NOSTEP
	}
}

