package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.ownCommand.ownCurrentControlSchemeEntry.ownControlMode;
import communicate.ownCommand.ownCurrentControlSchemeEntry.ownControlPriority;

import communicate.smpCommunicate.ownSignal;



public class ownCmdCurrentControlScheme extends ownCommandBase {

	private ownCmdCurrentControlScheme(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.CurrentControlScheme );
	}
	public ownCmdCurrentControlScheme( ownCommandType CommandType )
	{
		super( CommandType, ownOperationObject.CurrentControlScheme );
	}
	
	// 方法
	public ownCurrentControlSchemeEntry getValue( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		return (ownCurrentControlSchemeEntry)super.getValue(core, signal);
	}
	
	public ownCurrentControlSchemeSetAnswer setValue( ownCommunicateCore core, ownSignal signal, ownCurrentControlSchemeSetEntry Entry ) throws Exception 
	{
		return (ownCurrentControlSchemeSetAnswer)super.setValue(core, signal, Entry);
	}

	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownCurrentControlSchemeSetEntry entry = (ownCurrentControlSchemeSetEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add(ownCommandType.SetUpRequest.getIndex());
			buffer.add(this.getOperationObject().getIndex());
			buffer.add(entry.ControlSetMode.getIndex());
			buffer.add(entry.ControlSchemeNo);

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
			ownCurrentControlSchemeEntry ret = new ownCurrentControlSchemeEntry( tmp );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.DailyPlanNo = ( (int)tmp[2] & 0xFF );
				ret.CurrentControlPrioity = ownControlPriority.IndexOf( ( (int)tmp[3] & 0xFF ) );
				ret.CurrentControlMode = ownControlMode.IndexOf(ret.CurrentControlPrioity.getIndex(), ( (int)tmp[4] & 0xFF ) );
				ret.CurrentSchemeNo = ( (int)tmp[5] & 0xFF );
				if ( tmp.length >= 7 )
				{
					ret.CurrentPhaseNo = ( (int)tmp[6] & 0xFF );
				}
			}
			
			return ret;
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			return new ownCurrentControlSchemeSetAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}

	}
	
}
