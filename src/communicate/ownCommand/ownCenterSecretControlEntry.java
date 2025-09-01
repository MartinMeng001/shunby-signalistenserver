package communicate.ownCommand;

import java.util.Vector;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownCenterSecretControlEntry extends ownCommandEntry {

	public ownCenterSecretControlEntry( byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.CenterSecretControl, deviceResultBuffer);
	}
	public ownCenterSecretControlEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}

	
	public int RouteCount;
	public Vector<ownSecretRoute> Routes = new Vector<ownSecretRoute>();
	
	public ownSecretRoute NewRoute()
	{
		return new ownSecretRoute();
	}
	
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "特勤线路不存在。";
				case 3 : return "超出范围。";
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}
	
	
	public class ownSecretRoute
	{
		public int routeNo;
		public int routePhaseNo;
		public int routeBeginTime;
		public int routeEndTime;
	}

	
}
