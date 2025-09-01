package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;


public class ownVoltageDetectionThresholdEntry extends ownCommandEntry {

	public ownVoltageDetectionThresholdEntry(byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.VoltageDetectionThreshold, deviceResultBuffer);
	}
	public ownVoltageDetectionThresholdEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}

	
	public int VoltageValue;
	
	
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
		else { return ""; }
	}
	
	
	
}

