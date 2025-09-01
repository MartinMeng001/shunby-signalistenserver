package communicate.ownCommand;

import java.net.DatagramPacket;
import communicate.ownCommand.ownDailySchedule.WeekDay;
import communicate.smpCommunicate.ownSignal;

public class ownCmdDailyScheduleForWeekly extends ownCommandBase {

	public int scheduleNo;
	
	private ownCmdDailyScheduleForWeekly(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.DailyScheduleForWeekly );
	}
	public ownCmdDailyScheduleForWeekly(ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.DailyScheduleForWeekly );
	}

	// 方法
	public ownDailyScheduleForWeeklyEntry getValue( ownCommunicateCore core, ownSignal signal, int ScheduleNo ) throws Exception
	{
		scheduleNo = ScheduleNo;
		return ( ownDailyScheduleForWeeklyEntry )super.getValue(core, signal);
	}

	public ownDailyScheduleForWeeklySetAnswer setValue( ownCommunicateCore core, ownSignal signal, ownDailySchedule Entry ) throws Exception 
	{
		return (ownDailyScheduleForWeeklySetAnswer)super.setValue(core, signal, Entry);
	}

	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return new byte[] {
				(byte)ownCommandType.InquireRequest.getIndex(),
				(byte)this.getOperationObject().getIndex(),
				(byte)scheduleNo
			};
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownDailySchedule entry = (ownDailySchedule) this.downloadEntry;
			return new byte[] {
				(byte)ownCommandType.SetUpRequest.getIndex(),
				(byte)this.getOperationObject().getIndex(),
				(byte)entry.ScheduleNo,
				(byte)entry.ScheduleWeekDay.getIndex(),
				(byte)entry.DailyPlanNo
			};
		}
		else
		{
			return super.BuildCommandPackage();
		}
	}
	
	protected ownCommandEntry BuildResult ( DatagramPacket receivePacket ) throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			byte[] tmp = this.GetResultData( receivePacket );
			ownDailyScheduleForWeeklyEntry ret = new ownDailyScheduleForWeeklyEntry( tmp );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.ScheduleCount = ( (int)tmp[2] & 0xFF );
				int i = 3;
				while ( i < tmp.length )
				{
					ownDailySchedule p = ret.NewDailySchedule();
					
					p.ScheduleNo = ( (int) tmp[i] & 0xFF );
					p.ScheduleWeekDay = WeekDay.IndexOf( ( (int) tmp[i + 1] & 0xFF ) );
					p.DailyPlanNo = ( (int) tmp[i + 2] & 0xFF );
					
					ret.Schedules.add( p );
					i = i + 3;
				}
				
				return ret;
			}
			
			return ret;
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			return new ownDailyScheduleForWeeklySetAnswer( this.GetResultData(receivePacket));
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}


}
