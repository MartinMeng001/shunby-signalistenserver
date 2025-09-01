package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.smpCommunicate.ownSignal;

public class ownCmdAutomaticSwitchControl extends ownCommandBase {
	private ownCmdAutomaticSwitchControl(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super(CommandType, ownOperationObject.AutomaticSwitch );
	}
	public ownCmdAutomaticSwitchControl( ownCommandType CommandType ) 
	{
		super(CommandType, ownOperationObject.AutomaticSwitch );
	}

	//方法
	public ownAutomaticSwitchEntry getValue( ownCommunicateCore core, ownSignal signal) throws Exception
	{
		return (ownAutomaticSwitchEntry)super.getValue(core, signal);
	}
	
	public ownAutomaticSwitchAnswer setValue( ownCommunicateCore core, ownSignal signal, ownAutomaticSwitchEntry Entry ) throws Exception 
	{
		return (ownAutomaticSwitchAnswer)super.setValue(core, signal, Entry);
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
			ownAutomaticSwitchEntry entry = (ownAutomaticSwitchEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add( this.getCommandType().getIndex() );
			buffer.add( this.getOperationObject().getIndex() );
			
			byte[] interval=intToByteArray(entry.closeYear,2); 
			buffer.add((int)interval[0] );
			buffer.add((int)interval[1] );
			buffer.add(entry.closeMonth);
			buffer.add(entry.closeDay);
			buffer.add(entry.closeHour);
			buffer.add(entry.closeMintute);
			buffer.add(entry.closeSeconds);
			
			
			byte[] interval2=intToByteArray(entry.closeYear,2); 
			buffer.add((int)interval2[0] );
			buffer.add((int)interval2[1] );
			buffer.add(entry.openMonth);
			buffer.add(entry.openDay);
			buffer.add(entry.openHour);
			buffer.add(entry.openMintute);
			buffer.add(entry.openSeconds);
			
			
			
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
			ownAutomaticSwitchEntry ret = new ownAutomaticSwitchEntry( tmp  );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.closeYear = byteArrayToInt(new byte[] { (byte)( tmp[2] & 0xFF ), (byte)( tmp[3] & 0xFF ) } );
				ret.closeMonth = ((int)tmp[4] & 0xFF);
				ret.closeDay = ((int)tmp[5] & 0xFF);
				ret.closeHour = ((int)tmp[6] & 0xFF);
				ret.closeMintute = ((int)tmp[7] & 0xFF);
				ret.closeSeconds = ((int)tmp[8] & 0xFF);
				
				ret.openYear = byteArrayToInt(new byte[] { (byte)( tmp[9] & 0xFF ), (byte)( tmp[10] & 0xFF ) } );
				ret.openMonth = ((int)tmp[11] & 0xFF);
				ret.openDay = ((int)tmp[12] & 0xFF);
				ret.openHour = ((int)tmp[13] & 0xFF);
				ret.openMintute = ((int)tmp[14] & 0xFF);
				ret.openSeconds = ((int)tmp[15] & 0xFF);
				
			}
			
			return ret;
		}
		else if ( ( this.cmdType == ownCommandType.SetUpRequest )  )
		{
			return new ownAutomaticSwitchAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
}
