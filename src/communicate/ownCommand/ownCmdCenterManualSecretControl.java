package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.smpCommunicate.ownSignal;

public class ownCmdCenterManualSecretControl extends ownCommandBase {

	private ownCmdCenterManualSecretControl( ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.CenterManualSecretControl );
	}
	public ownCmdCenterManualSecretControl( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.CenterManualSecretControl );
	}

	private ownCenterManualSecretControlEntry current;
	
	public ownCenterManualSecretControlAnswer setValue( ownCommunicateCore core, ownSignal signal, ownCenterManualSecretControlEntry Entry ) throws Exception 
	{
	
		return (ownCenterManualSecretControlAnswer)super.setValue(core, signal, null);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownCenterManualSecretControlEntry entry = (ownCenterManualSecretControlEntry)current;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add(ownCommandType.SetUpRequest.getIndex());
			buffer.add(this.getOperationObject().getIndex());
			
			buffer.add(entry.StopCenterManualSecretControl ? 1 : 0);
			buffer.add(entry.SecretLineNo);
			
			return ConvertToByteArray( buffer );
		}
		else
		{
			return super.BuildCommandPackage();
		}
	}
	
	protected ownCommandEntry BuildResult ( DatagramPacket receivePacket ) throws Exception
	{
		if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			return new ownCenterManualSecretControlAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
	
	
}

