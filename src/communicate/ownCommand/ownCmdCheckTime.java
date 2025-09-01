package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;


import communicate.ownCommand.ownCheckTimeEntry.ownCheckTimeType;

import communicate.smpCommunicate.ownSignal;

public class ownCmdCheckTime extends ownCommandBase {

	private ownCmdCheckTime(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.CheckTime );
	}
	public ownCmdCheckTime(ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.CheckTime );
	}
	
	//方法
	public ownCheckTimeEntry getValue( ownCommunicateCore core, ownSignal signal) throws Exception
	{
		return (ownCheckTimeEntry)super.getValue(core, signal);
	}
	
	public ownCheckTimeAnswer setValue( ownCommunicateCore core, ownSignal signal, ownCheckTimeEntry Entry ) throws Exception 
	{
		return (ownCheckTimeAnswer)super.setValue(core, signal, Entry);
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
			ownCheckTimeEntry entry = (ownCheckTimeEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add( this.getCommandType().getIndex() );
			buffer.add( this.getOperationObject().getIndex() );
			buffer.add( entry.CheckTimeType.getIndex() );
			
			byte[] interval=intToByteArray(entry.Interval,4); 
			buffer.add((int)interval[0] );
			buffer.add((int)interval[1] );
			buffer.add((int)interval[2] );
			buffer.add((int)interval[3] );
			
			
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
			ownCheckTimeEntry ret = new ownCheckTimeEntry( tmp  );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.CheckTimeType = ownCheckTimeType.IndexOf(((int)tmp[2] & 0xFF));
				
				ret.Interval =byteArrayToInt( new byte[] { (byte)( tmp[3] & 0xFF ), (byte)( tmp[4] & 0xFF ), (byte)( tmp[5] & 0xFF ), (byte)( tmp[6] & 0xFF ) } );
				
			}
			
			return ret;
		}
		else if ( ( this.cmdType == ownCommandType.SetUpRequest )  )
		{
			return new ownCheckTimeAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}


}

