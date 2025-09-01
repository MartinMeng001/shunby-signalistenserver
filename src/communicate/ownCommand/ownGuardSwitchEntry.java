package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownGuardSwitchEntry extends ownCommandEntry {
	public ownGuardSwitchEntry( byte[] deviceResultBuffer ) {
		super( ownCommandType.IndexOf( deviceResultBuffer[0] ), ownOperationObject.GuardSwitch, deviceResultBuffer );
	}

	public ownGuardSwitchEntry() {
			this( new byte[]{ ( byte ) ownCommandType.SetUpRequest.getIndex() } );
	}

	public Integer guardSwitch;
	public Integer updateCoord;
	public char longtitudeFlag;	// EW
	public char LatitudeFlag;	// SN
	public int LongtitudeHigh;
	public int LongtitudeLow;
	public int LatitudeHigh;
	public int LatitudeLow;
	
	public String getErrorMessage() {
			if ( this.objType == ownCommandType.InquireErrorAnswer ) {
					switch ( this.devBuffer[2] ) {
							case 0:
									return "";	
							case 1:
									return "消息长度错误";
							default:
									return "未知错误。";
					}
			} else {
					return "";
			}
	}
}
