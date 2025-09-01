package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownAutomaticSwitchEntry extends ownCommandEntry {
	
	public ownAutomaticSwitchEntry( byte[] deviceResultBuffer ) {
		super( ownCommandType.IndexOf( deviceResultBuffer[0] ), ownOperationObject.AutomaticSwitch, deviceResultBuffer );
	}

	public ownAutomaticSwitchEntry() {
			this( new byte[]{ ( byte ) ownCommandType.SetUpRequest.getIndex() } );
	}

	public Integer closeYear;
	public Integer closeMonth;
	public Integer closeDay;
	public Integer closeHour;
	public Integer closeMintute;
	public Integer closeSeconds;
	
	public Integer openYear;
	public Integer openMonth;
	public Integer openDay;
	public Integer openHour;
	public Integer openMintute;
	public Integer openSeconds;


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
