package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.smpCommunicate.ownSignal;

public class ownCmdExpirationPeriodSet extends ownCommandBase {

	private ownCmdExpirationPeriodSet( ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.ExpirationPeriodSet );
	}
	public ownCmdExpirationPeriodSet( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.ExpirationPeriodSet );
	}
	
	
	
	
	// 方法
	public ownExpirationPeriodSetEntry getValue( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		return (ownExpirationPeriodSetEntry)super.getValue(core, signal);
	}
	
	public ownExpirationPeriodSetAnswer setValue( ownCommunicateCore core, ownSignal signal, ownExpirationPeriodSetEntry Entry ) throws Exception 
	{
	
		return (ownExpirationPeriodSetAnswer)super.setValue(core, signal, Entry);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return new byte[] {
					(byte)this.getCommandType().getIndex(),
					(byte)this.getOperationObject().getIndex()
					};
			
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownExpirationPeriodSetEntry entry = (ownExpirationPeriodSetEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add(ownCommandType.SetUpRequest.getIndex());
			buffer.add(this.getOperationObject().getIndex());
			
			buffer.add((Integer)(int)ownCommandBase.intToByteArray(entry.DaysCount, 2)[0]);
			buffer.add((Integer)(int)ownCommandBase.intToByteArray(entry.DaysCount, 2)[1]);
			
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
			ownExpirationPeriodSetEntry ret = new ownExpirationPeriodSetEntry( tmp );
			if(ret.objType==ownCommandType.InquireSucceedAnswer)
			{
				ret.DaysCount=ownCommandBase.byteArrayToInt(new byte[]{tmp[2],tmp[3]} );
			}
			return ret;
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			return new ownExpirationPeriodSetAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
	
	
}
