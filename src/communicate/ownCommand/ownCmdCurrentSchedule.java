package communicate.ownCommand;

import java.net.DatagramPacket;
import communicate.ownCommand.ownCurrentScheduleEntry.ownScheduleType;
import communicate.smpCommunicate.ownSignal;

public class ownCmdCurrentSchedule extends ownCommandBase {

	private ownCmdCurrentSchedule(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super(CommandType, ownOperationObject.CurrentSchedule );
	}
	public ownCmdCurrentSchedule( ownCommandType CommandType ) 
	{
		super(CommandType, ownOperationObject.CurrentSchedule );
	}

	// 方法	
	public ownCurrentScheduleEntry getValue( ownCommunicateCore core, ownSignal signal) throws Exception
	{
		return (ownCurrentScheduleEntry)super.getValue(core, signal);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return new byte[] {
					(byte)this.getCommandType().getIndex(),
					(byte)this.getOperationObject().getIndex()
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
			ownCurrentScheduleEntry ret = new ownCurrentScheduleEntry( tmp  );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.ScheduleType = ownScheduleType.IndexOf(((int)tmp[2] & 0xFF));
				ret.ScheduleNo = ((int)tmp[3] & 0xFF);
			}
			
			return ret;
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}


	
}
