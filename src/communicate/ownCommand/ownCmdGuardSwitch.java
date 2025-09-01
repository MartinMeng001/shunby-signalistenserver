package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.smpCommunicate.ownSignal;

public class ownCmdGuardSwitch extends ownCommandBase {
	private ownCmdGuardSwitch(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super(CommandType, ownOperationObject.GuardSwitch );
	}
	public ownCmdGuardSwitch( ownCommandType CommandType ) 
	{
		super(CommandType, ownOperationObject.GuardSwitch );
	}

	//方法
	public ownGuardSwitchEntry getValue( ownCommunicateCore core, ownSignal signal) throws Exception
	{
		return (ownGuardSwitchEntry)super.getValue(core, signal);
	}
	
	public ownGuardSwitchAnswer setValue( ownCommunicateCore core, ownSignal signal, ownGuardSwitchEntry Entry ) throws Exception 
	{
		return (ownGuardSwitchAnswer)super.setValue(core, signal, Entry);
	}

	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return new byte[] {
					(byte)this.getCommandType().getIndex(),
					(byte)this.getOperationObject().getIndex()};
			
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownGuardSwitchEntry entry = (ownGuardSwitchEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add( this.getCommandType().getIndex() );
			buffer.add( this.getOperationObject().getIndex() );
			
			buffer.add(entry.guardSwitch);
			buffer.add(0);	
			
			return ConvertToByteArray( buffer );
		}
		else
		{
			return super.BuildCommandPackage();
		}
	}
	
	protected ownCommandEntry BuildResult ( DatagramPacket receivePacket ) throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			byte[] tmp = this.GetResultData( receivePacket );
			ownGuardSwitchEntry ret = new ownGuardSwitchEntry( tmp  );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.guardSwitch = ((int)tmp[2] & 0xFF);
				
			}
			
			return ret;
		}
		else if ( ( this.cmdType == ownCommandType.SetUpRequest )  )
		{
			return new ownGuardSwitchAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
}
