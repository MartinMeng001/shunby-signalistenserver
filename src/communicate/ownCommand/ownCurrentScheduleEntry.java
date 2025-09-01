package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;


public class ownCurrentScheduleEntry extends ownCommandEntry {

	public ownCurrentScheduleEntry(byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.CurrentSchedule, deviceResultBuffer);

	}

	public ownScheduleType ScheduleType;
	public int ScheduleNo;
	
	public enum ownScheduleType
	{
		Temporary( 1 ), 
		Special( 2 ), 
		DatePriod( 3 ), 
		Sunday( 4 ),
		Other(0);
		
		private int idx;
		
		private ownScheduleType( int Index )
		{
			this.idx = Index;
		}
		
		public void setIndex( int Index ) { this.idx = Index; }
		public int getIndex( ) { return this.idx; }

		public static ownScheduleType IndexOf( int Index )
		{
			switch ( Index )
			{
				case 1 : return ownScheduleType.Temporary;
				case 2 : return ownScheduleType.Special;
				case 3 : return ownScheduleType.DatePriod;
				case 4 : return ownScheduleType.Sunday;
				default : return ownScheduleType.Other;
			}
		}
	}
	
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
}

