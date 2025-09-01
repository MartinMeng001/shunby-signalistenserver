package communicate.ownCommand;

import java.util.Vector;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownDailyScheduleForWeeklyEntry extends ownCommandEntry {

	public ownDailyScheduleForWeeklyEntry( byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.DailyScheduleForWeekly, deviceResultBuffer);
	}
	
	public int ScheduleCount;
	public Vector<ownDailySchedule> Schedules = new Vector<ownDailySchedule>();
	
	public ownDailySchedule NewDailySchedule()
	{
		return new ownDailySchedule();
	}
	
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "查询的周日调度不存。";
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}

	
			
	

}
