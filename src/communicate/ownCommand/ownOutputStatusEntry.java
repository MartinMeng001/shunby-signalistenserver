package communicate.ownCommand;

import java.util.*;
import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownOutputStatusEntry extends ownCommandEntry {

	public ownOutputStatusEntry(byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.OutputStatus, deviceResultBuffer);

		if ( this.objType == ownCommandType.InquireSucceedAnswer ||  this.objType == ownCommandType.InitiativeUpload )
		{
			this.NorthStraight = this.NewownLightGroupStatus( (int)devBuffer[2] & 0xFF );
			this.NorthTurnLeft = this.NewownLightGroupStatus( (int)devBuffer[3] & 0xFF );
			this.NorthTurnRight = this.NewownLightGroupStatus( (int)devBuffer[4] & 0xFF );
			this.NorthSidewalk = this.NewownLightGroupStatus( (int)devBuffer[5] & 0xFF );
			this.NorthNonMotorized = this.NewownLightGroupStatus( (int)devBuffer[6] & 0xFF );
			this.NorthTurnRound = this.NewownLightGroupStatus( (int)devBuffer[7] & 0xFF );
			this.NorthExtend1 = this.NewownLightGroupStatus( (int)devBuffer[8] & 0xFF );
			this.NorthExtend2 = this.NewownLightGroupStatus( (int)devBuffer[9] & 0xFF );

			this.EastStraight = this.NewownLightGroupStatus( (int)devBuffer[10] & 0xFF );
			this.EastTurnLeft = this.NewownLightGroupStatus( (int)devBuffer[11] & 0xFF );
			this.EastTurnRight = this.NewownLightGroupStatus( (int)devBuffer[12] & 0xFF );
			this.EastSidewalk = this.NewownLightGroupStatus( (int)devBuffer[13] & 0xFF );
			this.EastNonMotorized = this.NewownLightGroupStatus( (int)devBuffer[14] & 0xFF );
			this.EastTurnRound = this.NewownLightGroupStatus( (int)devBuffer[15] & 0xFF );
			this.EastExtend1 = this.NewownLightGroupStatus( (int)devBuffer[16] & 0xFF );
			this.EastExtend2 = this.NewownLightGroupStatus( (int)devBuffer[17] & 0xFF );

			this.SouthStraight = this.NewownLightGroupStatus( (int)devBuffer[18] & 0xFF );
			this.SouthTurnLeft = this.NewownLightGroupStatus( (int)devBuffer[19] & 0xFF );
			this.SouthTurnRight = this.NewownLightGroupStatus( (int)devBuffer[20] & 0xFF );
			this.SouthSidewalk = this.NewownLightGroupStatus( (int)devBuffer[21] & 0xFF );
			this.SouthNonMotorized = this.NewownLightGroupStatus( (int)devBuffer[22] & 0xFF );
			this.SouthTurnRound = this.NewownLightGroupStatus( (int)devBuffer[23] & 0xFF );
			this.SouthExtend1 = this.NewownLightGroupStatus( (int)devBuffer[24] & 0xFF );
			this.SouthExtend2 = this.NewownLightGroupStatus( (int)devBuffer[25] & 0xFF );

			this.WesternStraight = this.NewownLightGroupStatus( (int)devBuffer[26] & 0xFF );
			this.WesternTurnLeft = this.NewownLightGroupStatus( (int)devBuffer[27] & 0xFF );
			this.WesternTurnRight = this.NewownLightGroupStatus( (int)devBuffer[28] & 0xFF );
			this.WesternSidewalk = this.NewownLightGroupStatus( (int)devBuffer[29] & 0xFF );
			this.WesternNonMotorized = this.NewownLightGroupStatus( (int)devBuffer[30] & 0xFF );
			this.WesternTurnRound = this.NewownLightGroupStatus( (int)devBuffer[31] & 0xFF );
			this.WesternExtend1 = this.NewownLightGroupStatus( (int)devBuffer[32] & 0xFF );
			this.WesternExtend2 = this.NewownLightGroupStatus( (int)devBuffer[33] & 0xFF );
			if(devBuffer.length>34){
                                                                        this.InitExtendInfoBaseVersion((int)devBuffer[34] & 0xFF);
                                                                        if(this.versionInfo==1){
                                
                                                                                this.countdown=(int)(devBuffer[36] & 0xFF);   System.out.println("##########################countdown="+String.valueOf(this.countdown));
                                                                                this.countdowncolor=(int)(devBuffer[35] & 0xFF); //System.out.println("this.countdowncolor"+String.valueOf(this.countdowncolor));
                                                                                int chktime=byteArrayToInt(new byte[] {  (byte)(devBuffer[37] & 0xFF),  (byte)(devBuffer[38] & 0xFF), (byte)(devBuffer[39] & 0xFF), (byte)(devBuffer[40] & 0xFF) });
                                                                                this.difftimeWithServer=getdiffWithServerTime(chktime);  //System.out.println("this.difftimeWithServer"+String.valueOf(this.difftimeWithServer));// later setting
                                                                                this.dayplanCur=(int)(devBuffer[41] & 0xFF);  //System.out.println("this.dayplanCur"+String.valueOf(this.dayplanCur));
                                                                                this.modeCur=(int)(devBuffer[42] & 0xFF);   //System.out.println("this.modeCur"+String.valueOf(this.modeCur));
                                                                                this.modeItemCur=(int)(devBuffer[43] & 0xFF);  //System.out.println("this.modeItemCur"+String.valueOf(this.modeItemCur));
                                                                                this.schemeCur=(int)(devBuffer[44] & 0xFF);  //System.out.println("this.schemeCur"+String.valueOf(this.schemeCur));
                                                                                this.phaseCur=(int)(devBuffer[45] & 0xFF);  //System.out.println("this.phaseCur"+String.valueOf(this.phaseCur));
                                                                                this.totalPhasesCur=(int)(devBuffer[46] & 0xFF);  //System.out.println("this.totalPhasesCur"+String.valueOf(this.totalPhasesCur));
                                                                                this.totalDayplansCur=(int)(devBuffer[47] & 0xFF);  //System.out.println("this.totalDayplansCur"+String.valueOf(this.totalDayplansCur));
                                                                                this.controlType=(int)(devBuffer[48] & 0xFF);  //System.out.println("this.controlType"+String.valueOf(this.controlType));
                                                                                this.dayplanItemCur=(int)(devBuffer[49] & 0xFF);  //System.out.println("this.dayplanItemCur"+String.valueOf(this.dayplanItemCur));
                                                                                // guard car info
                                                                                this.guardCarId=byteArray2Int(new byte[]{
                                                                                        (byte)(devBuffer[50] & 0xFF),(byte)(devBuffer[51] & 0xFF),(byte)(devBuffer[52] & 0xFF),(byte)(devBuffer[53] & 0xFF),(byte)(devBuffer[54] & 0xFF),
                                                                                        (byte)(devBuffer[55] & 0xFF),(byte)(devBuffer[56] & 0xFF),(byte)(devBuffer[57] & 0xFF),(byte)(devBuffer[58] & 0xFF),(byte)(devBuffer[59] & 0xFF)});
                                                                               this.guardCarLongtitude=byteArray2Float(new byte[]{
                                                                                        (byte)(devBuffer[60] & 0xFF),(byte)(devBuffer[61] & 0xFF),(byte)(devBuffer[62] & 0xFF),(byte)(devBuffer[63] & 0xFF),(byte)(devBuffer[64] & 0xFF),
                                                                                        (byte)(devBuffer[65] & 0xFF),(byte)(devBuffer[66] & 0xFF),(byte)(devBuffer[67] & 0xFF),(byte)(devBuffer[68] & 0xFF),(byte)(devBuffer[69] & 0xFF)});
                                                                               this.guardCarLantitude=byteArray2Float(new byte[]{
                                                                                        (byte)(devBuffer[70] & 0xFF),(byte)(devBuffer[71] & 0xFF),(byte)(devBuffer[72] & 0xFF),(byte)(devBuffer[73] & 0xFF),(byte)(devBuffer[74] & 0xFF),
                                                                                        (byte)(devBuffer[75] & 0xFF),(byte)(devBuffer[76] & 0xFF),(byte)(devBuffer[77] & 0xFF),(byte)(devBuffer[78] & 0xFF),(byte)(devBuffer[79] & 0xFF)});
                                                                               this.guardCarSpeed=(float)(SpeedToFloat(new byte[]{
                                                                                        (byte)(devBuffer[80] & 0xFF),(byte)(devBuffer[81] & 0xFF),(byte)(devBuffer[82] & 0xFF),(byte)(devBuffer[83] & 0xFF),(byte)(devBuffer[84] & 0xFF)}));
                                                                               this.guardCarAngle=(float)(AngleToFloat(new byte[]{
                                                                                        (byte)(devBuffer[85] & 0xFF),(byte)(devBuffer[86] & 0xFF),(byte)(devBuffer[87] & 0xFF),(byte)(devBuffer[88] & 0xFF),(byte)(devBuffer[89] & 0xFF)}));         
                                                                                if(this.guardCarId!=0){
                                                                                		for ( int i = 34 ; i < devBuffer.length; i++ )
					{
						String dhs = "00" + Integer.toHexString(((int)devBuffer[i] & 0xFF));
						System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
					}
//                                                                                                System.out.println("this.guardCarId="+this.dayplanCur);
//                                                                                                System.out.println("this.guardCarLongtitude="+this.guardCarLongtitude);
//                                                                                                System.out.println("this.guardCarLantitude="+this.guardCarLantitude);
//                                                                                                System.out.println("this.guardCarSpeed="+this.guardCarSpeed);
//                                                                                                System.out.println("this.guardCarAngle="+this.guardCarAngle);
                                                                                }                                        
                                                                        }
                                                                }
		}
	}
                     protected static int getdiffWithServerTime(int chktime){
                             Date now=new Date();
                             int nowtime=(int)(now.getTime()/1000);
                             //return nowtime-chktime;
                             return chktime-nowtime;
                     }
                     protected static float byteArray2Float(byte[] src){
                             if(src[0]==0)return 0;
                             byte[] ret=new byte[src.length+1];
                             for(int i=0;i<src.length;i++) {
                            	 if(src[i]==','||src[i]=='E'||src[i]=='W'||src[i]=='S'||src[i]=='N')break;
                            	 ret[i]=src[i];
                             }
                             String value=new String(ret);
                             return (float)Float.valueOf(value);
                     }
                     protected static int byteArray2Int(byte[] src){
                             int num=0;
                             for(int i=0;i<src.length;i++){
                                     if(src[i]>=0x30)num=num*10+(int)(src[i]-0x30);
                             }
                             return num;
                     }     
                     
                     protected static float SpeedToFloat(byte[] src){
                             if(src[0]==0&&src[1]==0&&src[2]==0&&src[3]==0&&src[4]==0)return 0;
                             float hundred=0; if(src[0]!=0)hundred=(src[0]-0x30)*100;
                             float tenitem=0; if(src[1]!=0)tenitem=(src[1]-0x30)*10;
                             float oneitem=0; if(src[2]!=0)oneitem=(src[2]-0x30)*1;
                             float lessitem1=0; if(src[3]!=0)lessitem1=(float)((src[3]-0x30)*0.1);
                             float lessitem2=0; if(src[4]!=0)lessitem2=(float)((src[4]-0x30)*0.01);
                             return hundred+tenitem+oneitem+lessitem1+lessitem2;
                     }
                     protected static float AngleToFloat(byte[] src){
                             if(src[0]==0&&src[1]==0&&src[2]==0&&src[3]==0&&src[4]==0)return 0;
                             float hundred=0; if(src[0]!=0)hundred=(src[0]-0x30)*100;
                             float tenitem=0; if(src[1]!=0)tenitem=(src[1]-0x30)*10;
                             float oneitem=0; if(src[2]!=0)oneitem=(src[2]-0x30)*1;
                             float lessitem1=0; if(src[3]!=0)lessitem1=(float)((src[3]-0x30)*0.1);
                             float lessitem2=0; if(src[4]!=0)lessitem2=(float)((src[4]-0x30)*0.01);
                             return hundred+tenitem+oneitem+lessitem1+lessitem2;
                     }                     
                     protected static float byteArrayToFloat(byte[] src) {
                             if(src[0]==0) return 0;                 
                             String strtemp=new String(src);
                             if(strtemp.isEmpty())return 0;
                             if(strtemp.charAt(0)==0x20)return 0;
                             System.out.println(strtemp);
                             float ret=0;
                             try{
                                //if(strtemp.)
                                //Float.
                                ret=Float.valueOf(strtemp);
                             } catch (Exception e) {
                                     System.out.println(e.toString());
                             }
                             return ret;
                     }
                     protected static int byteArrayToInt(byte[] src)
                     {
                        int value = 0;
                        byte[] b = new byte[src.length];
                        for (int i = 0; i < src.length; i++) {
                                b[(src.length - i - 1)] = src[i];
                        }
 
                        for (int i = 0; i < b.length; i++) {
                                int shift = (b.length - 1 - i) * 8;
                                value += ((b[i] & 0xFF) << shift);
                        }
                        return value;
                     }
	public String getDataAsFmtSelf(String ip, String id)
	{
		String header="###SHAMSG###\r\n001\r\n";
		System.out.println("IP="+ip+" id="+id);
		String eastStatus="E"+this.EastTurnLeft.getStatusStr()+this.EastStraight.getStatusStr()+this.EastTurnRight.getStatusStr()+this.EastNonMotorized.getStatusStr()+this.EastSidewalk.getStatusStr()+this.EastExtend1.getStatusStr()+this.EastTurnRound.getStatusStr();
		String westStatus=";W"+this.WesternTurnLeft.getStatusStr()+this.WesternStraight.getStatusStr()+this.WesternTurnRight.getStatusStr()+this.WesternNonMotorized.getStatusStr()+this.WesternSidewalk.getStatusStr()+this.WesternExtend1.getStatusStr()+this.WesternTurnRound.getStatusStr();
		String southStatus=";S"+this.SouthTurnLeft.getStatusStr()+this.SouthStraight.getStatusStr()+this.SouthTurnRight.getStatusStr()+this.SouthNonMotorized.getStatusStr()+this.SouthSidewalk.getStatusStr()+this.SouthExtend1.getStatusStr()+this.SouthTurnRound.getStatusStr();
		String northStatus=";N"+this.NorthTurnLeft.getStatusStr()+this.NorthStraight.getStatusStr()+this.NorthTurnRight.getStatusStr()+this.NorthNonMotorized.getStatusStr()+this.NorthSidewalk.getStatusStr()+this.NorthExtend1.getStatusStr()+this.NorthTurnRound.getStatusStr();
		String body=ip+";"+id+";INFO-OK;CL4;"+eastStatus+westStatus+southStatus+northStatus+";";
		return String.format("%s%05d\r\n%s", header, body.length(), body);
	}
	public ownLightGroupStatus NewownLightGroupStatus( int DataBuffer )
	{
		return new ownLightGroupStatus( DataBuffer );
	}
	public void InitExtendInfoBaseVersion(int verparam){
                        this.versionInfo=verparam;    // now the version is 0 and 1,34
                        if(verparam==0||verparam==1){
                                this.countdown=0;  
                                this.countdowncolor=0;  
                                this.difftimeWithServer=0;     
                                this.dayplanCur=0;
                                this.modeCur=0; 
                                this.modeItemCur=0;
                                this.schemeCur=0;
                                this.phaseCur=0;
                                this.totalPhasesCur=0;
                                this.totalDayplansCur=0;
                                this.controlType=0;
                                this.dayplanItemCur=0;
                                // guard car info
                                this.guardCarId=0;
                                this.guardCarLongtitude=0;
                                this.guardCarLantitude=0;
                                this.guardCarSpeed=0;
                                this.guardCarAngle=0;
                        }
                     }
	public ownLightGroupStatus EastStraight;
	public ownLightGroupStatus EastTurnLeft;
	public ownLightGroupStatus EastTurnRight;
	public ownLightGroupStatus EastSidewalk;
	public ownLightGroupStatus EastNonMotorized;
	public ownLightGroupStatus EastTurnRound;
	public ownLightGroupStatus EastExtend1;
	public ownLightGroupStatus EastExtend2;
	public ownLightGroupStatus WesternStraight;
	public ownLightGroupStatus WesternTurnLeft;
	public ownLightGroupStatus WesternTurnRight;
	public ownLightGroupStatus WesternSidewalk;
	public ownLightGroupStatus WesternNonMotorized;
	public ownLightGroupStatus WesternTurnRound;
	public ownLightGroupStatus WesternExtend1;
	public ownLightGroupStatus WesternExtend2;
	public ownLightGroupStatus SouthStraight;
	public ownLightGroupStatus SouthTurnLeft;
	public ownLightGroupStatus SouthTurnRight;
	public ownLightGroupStatus SouthSidewalk;
	public ownLightGroupStatus SouthNonMotorized;
	public ownLightGroupStatus SouthTurnRound;
	public ownLightGroupStatus SouthExtend1;
	public ownLightGroupStatus SouthExtend2;
	public ownLightGroupStatus NorthStraight;
	public ownLightGroupStatus NorthTurnLeft;
	public ownLightGroupStatus NorthTurnRight;
	public ownLightGroupStatus NorthSidewalk;
	public ownLightGroupStatus NorthNonMotorized;
	public ownLightGroupStatus NorthTurnRound;
	public ownLightGroupStatus NorthExtend1;
	public ownLightGroupStatus NorthExtend2;
	public Date lastSignalTime;
                    // extend info 
                    public int versionInfo;    // now the version is 0 and 1,34
                    public int countdown;   // 36
                    public int countdowncolor;  //35 0=none, 1=red, 2=yellow, 3=green
                    public int difftimeWithServer;      // signal time 4 bytes
                    public int dayplanCur;
                    public int modeCur; //1=auto, 2=center, 3=priority, 4=local manual
                    public int modeItemCur;
                    public int schemeCur;
                    public int phaseCur;
                    public int totalPhasesCur;
                    public int totalDayplansCur;
                    public int controlType;
                    public int dayplanItemCur;
                    // guard car info
                    public int guardCarId;
                    public float guardCarLongtitude;
                    public float guardCarLantitude;
                    public float guardCarSpeed;
                    public float guardCarAngle;
                    
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}

	public class ownLightGroupStatus
	{
		private int _currStatus;
		public ownLightGroupStatus( int LightGroupStatus )
		{
			_currStatus = LightGroupStatus;
		}
		
		public boolean getRedStatus() { return BitValue( _currStatus, 1 ); };
		public boolean getYellowStatus() { return BitValue( _currStatus, 2 ); };
		public boolean getGreenStatus() { return BitValue( _currStatus, 3 ); };
		public boolean getRedFlashStatus() { return BitValue( _currStatus, 6 ); };
		public boolean getYellowFlashStatus() { return BitValue( _currStatus, 4 ); };
		public boolean getGreenFlashStatus() { return BitValue( _currStatus, 5 ); };
		public int getStatus()
		{
			int ret=0;
			if(getRedStatus()) ret = 1;
			else if(getGreenStatus()) ret=2;
			else if(getYellowStatus()) ret=3;
			else if(getRedFlashStatus()) ret=4;
			else if(getGreenFlashStatus()) ret=5;
			else if(getYellowFlashStatus()) ret=6;
			return ret;
		}
		public String getStatusStr()
		{
			return String.valueOf(getStatus());
		}
	}
	
}
