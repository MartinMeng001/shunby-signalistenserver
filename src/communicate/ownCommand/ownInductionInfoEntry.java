package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;



public class ownInductionInfoEntry extends ownCommandEntry{

	public ownInductionInfoEntry(byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.InductionInfo, deviceResultBuffer);
	}
	public ownInductionInfoEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}

	
	public int InductionInfoNo;
	public int InductionInfoLength;
	public String strInfo;	
		
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "编号不存在。";
				default : return "未知错误。";
			}
		}
		else { return ""; }
	}
	
}
