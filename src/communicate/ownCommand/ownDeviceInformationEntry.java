package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownDeviceInformationEntry extends ownCommandEntry{

	public ownDeviceInformationEntry(  byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.DeviceInformation, deviceResultBuffer);
	} 
	public ownDeviceInformationEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}

	public String signalDeviceNumber;
	public String signalMACAddress; 
	 
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return ""; 
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	} 
}
