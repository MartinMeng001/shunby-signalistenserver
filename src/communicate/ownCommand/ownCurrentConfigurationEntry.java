package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownCurrentConfigurationEntry  extends ownCommandEntry {

	public ownCurrentConfigurationEntry( byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.CurrentConfiguration, deviceResultBuffer);
	}
	
	public int TimingSchemeCount;
	public int SensingSchemeCount; 
	public int LineCoordinationSchemeCount;
	public int RegionalCoordinationSchemeCount; 
	public int PresetGreenLigthPhaseSchemeCount;

	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "不支持对应的对象。";
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}
	

}
