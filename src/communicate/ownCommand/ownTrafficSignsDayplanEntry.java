package communicate.ownCommand;

import java.util.Vector;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;


public class ownTrafficSignsDayplanEntry extends ownCommandEntry{

	public ownTrafficSignsDayplanEntry(byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.TrafficSignsDayplan, deviceResultBuffer);
	}
	public ownTrafficSignsDayplanEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}

	
	public int DayplanNo;
	public int DayplanCount(){ return TrafficSignsDayplans.size(); }
	public final Vector<ownTrafficSignsDayplan> TrafficSignsDayplans = new Vector<ownTrafficSignsDayplan>();
	
	public ownTrafficSignsDayplan NewTrafficSignsDayplan()
	{
		return new ownTrafficSignsDayplan();
	}
	
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "交通标志日计划不存在。";
				default : return "未知错误。";
			}
		}
		else { return ""; }
	}
	
	public class ownTrafficSignsDayplan
	{
		public int StartHour = 0;
		public int StartMinute= 0;
		public int StartSecond = 0;
		public int EndHour= 0;
		public int EndMinute = 0;
		public int EndSecond = 0;
		
	}

	
}
