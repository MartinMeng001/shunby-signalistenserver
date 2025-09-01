package communicate.ownCommand;

import java.text.DecimalFormat;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class OwnVoltageCurrentMonitorEntry extends ownCommandEntry
{
	public int[] voltageArray=new int[96];
	public int[] currentArray=new int[96];
	public byte[] LightEnableStatus=new byte[96];
	public float voltageAc=0;
	public float currentAc=0;
	private boolean isSuccessful = false;
	
	public boolean isSuccessful() {
		return isSuccessful;
	}
	public void setSuccessful(boolean isSuccessful) {
		this.isSuccessful = isSuccessful;
	}
	public OwnVoltageCurrentMonitorEntry(byte[] deviceResultBuffer)
	{
		super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.VoltageCurrentValue, deviceResultBuffer);
	}
	public String getVoltageAc()
	{
		if(voltageAc==0) return "0";
		DecimalFormat df=new DecimalFormat("###.00");
		return df.format(voltageAc);
	}
	public String getCurrentAc()
	{
		if(currentAc==0) return "0";
		DecimalFormat df=new DecimalFormat("###.00");
		return df.format(currentAc);
	}
	public String getParamsStr(int bordernum, int index, int chan)
	{
		if(index==0)return getRedVoltage(bordernum, chan)+"V";  // red vol
		if(index==1)return getRedCurrent(bordernum, chan)+"mA"; // red cur
		if(index==2)return getRedPower(bordernum, chan)/1000.0+"W";     // red power
		if(index==3)return getYellowVoltage(bordernum, chan)+"V";       // yellow vol
		if(index==4)return getYellowCurrent(bordernum, chan)+"mA";      // yellow cur
		if(index==5)return getYellowPower(bordernum, chan)/1000.0+"W";  // yellow power
		if(index==6)return getGreenVoltage(bordernum, chan)+"V";        // green vol
		if(index==7)return getGreenCurrent(bordernum, chan)+"mA";       // green cur
		if(index==8)return getGreenPower(bordernum, chan)/1000.0+"W";   // green power
		return "";
	}
	public int getParams(int bordernum, int index, int chan)
	{
		if(index==0)return getRedVoltage(bordernum, chan);
		if(index==1)return getRedCurrent(bordernum, chan);
		if(index==2)return getRedPower(bordernum, chan);
		if(index==3)return getYellowVoltage(bordernum, chan);
		if(index==4)return getYellowCurrent(bordernum, chan);
		if(index==5)return getYellowPower(bordernum, chan);
		if(index==6)return getGreenVoltage(bordernum, chan);
		if(index==7)return getGreenCurrent(bordernum, chan);
		if(index==8)return getGreenPower(bordernum, chan);
		return 0;
	}
	public int getRedVoltage(int bordernum, int channelnum)
	{
		//if(LightEnableStatus[bordernum*24+channelnum*3]==0) return 0;
		return voltageArray[bordernum*24+channelnum*3+0];
	}
	public int getRedCurrent(int bordernum, int channelnum)
	{
		//if(LightEnableStatus[bordernum*24+channelnum*3]==0) return 0;
		return currentArray[bordernum*24+channelnum*3+0];//*10
	}
	public int getRedPower(int bordernum, int channelnum)
	{
		//if(LightEnableStatus[bordernum*24+channelnum*3]==0) return 0;
		return voltageArray[bordernum*24+channelnum*3+0]*currentArray[bordernum*24+channelnum*3+0];//*10
	}
	public int getYellowVoltage(int bordernum, int channelnum)
	{
		//if(LightEnableStatus[bordernum*24+channelnum*3+1]==0) return 0;
		return voltageArray[bordernum*24+channelnum*3+1];
	}
	public int getYellowCurrent(int bordernum, int channelnum)
	{
		//if(LightEnableStatus[bordernum*24+channelnum*3+1]==0) return 0;
		return currentArray[bordernum*24+channelnum*3+1];//*10
	}
	public int getYellowPower(int bordernum, int channelnum)
	{
		//if(LightEnableStatus[bordernum*24+channelnum*3+1]==0) return 0;
		return voltageArray[bordernum*24+channelnum*3+1]*currentArray[bordernum*24+channelnum*3+1];//*10
	}
	public int getGreenVoltage(int bordernum, int channelnum)
	{
		//if(LightEnableStatus[bordernum*24+channelnum*3+2]==0) return 0;
		return voltageArray[bordernum*24+channelnum*3+2];
	}
	public int getGreenCurrent(int bordernum, int channelnum)
	{
		//if(LightEnableStatus[bordernum*24+channelnum*3+2]==0) return 0;
		return currentArray[bordernum*24+channelnum*3+2];//*10
	}
	public int getGreenPower(int bordernum, int channelnum)
	{
		//if(LightEnableStatus[bordernum*24+channelnum*3+2]==0) return 0;
		return voltageArray[bordernum*24+channelnum*3+2]*currentArray[bordernum*24+channelnum*3+2];//*10
	}
	public String getErrorMessage()
	{
		if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer) 
		{
			switch (this.devBuffer[2]) 
			{
				case 0:
					return "";
				case 1:
					return "消息长度错误。";
			}
			return "未知错误。";
		}
		return "";
   }
}
