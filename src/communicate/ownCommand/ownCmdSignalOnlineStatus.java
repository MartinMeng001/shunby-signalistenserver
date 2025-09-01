package communicate.ownCommand;

import java.net.DatagramPacket;
import communicate.ownCommand.ownSignalOnlineStatusEntry.ownSignalOnlineStatus;
import communicate.smpCommunicate.ownSignal;

public class ownCmdSignalOnlineStatus extends ownCommandBase{

	private ownCmdSignalOnlineStatus(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.SignalOnlineStatus );
	}

	public ownCmdSignalOnlineStatus( ownCommandType CommandType )
	{
		super( CommandType, ownOperationObject.SignalOnlineStatus );
	}
	
	//方法
	public ownSignalOnlineStatusEntry getValue( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		return (ownSignalOnlineStatusEntry)super.getValue(core, signal);
	}
	
	protected ownCommandEntry BuildResult ( DatagramPacket receivePacket ) throws Exception
	{
		byte[] tmp = this.GetResultData( receivePacket );
		ownSignalOnlineStatusEntry ret = new ownSignalOnlineStatusEntry( tmp );
		if ( ret.objType == ownCommandType.InquireSucceedAnswer )
		{
//			ret.signalStatus = ownSignalOnlineStatus.IndexOf(tmp[2]);
			int v = ((int)tmp[2] & 0xFF);
			ret.Communicate = !( ( v & Math.round( Math.pow(2, 1 - 1)) ) == Math.round( Math.pow(2, 1 - 1)) );
			ret.Signal = !( ( v & Math.round( Math.pow(2, 2 - 1)) ) == Math.round( Math.pow(2, 2 - 1)) ); 
			ret.PowerSupply = !( ( v & Math.round( Math.pow(2, 3 - 1)) ) == Math.round( Math.pow(2, 3 - 1)) ); 
			ret.Detector = !( ( v & Math.round( Math.pow(2, 4 - 1)) ) == Math.round( Math.pow(2, 4 - 1)) );
			ret.ConfigurationFileErrors = !( ( v & Math.round( Math.pow(2, 5 - 1)) ) == Math.round( Math.pow(2, 5 - 1)) );
		}
		return ret;
	}
		
}
