package communicate.ownCommand;

import java.util.Vector;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;

public class ownControlSchemeListEntry  extends ownCommandEntry{
	public ownControlSchemeListEntry(  byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.ControlSchemeList, deviceResultBuffer);
	}
	public int SchemeCount;
	public Vector<ownScheme> Schemes= new Vector<ownScheme>();
	
	public ownScheme NewScheme()
	{
		return new ownScheme();
	}
	
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "查询错误。";
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}
	
	
	public class ownScheme
	{
		public int SchemeNo;
		public ownControlSchemeControlMode  SchemeControlMode; 
	} 
}

