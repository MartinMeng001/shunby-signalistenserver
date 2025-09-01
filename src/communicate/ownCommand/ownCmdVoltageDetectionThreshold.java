package communicate.ownCommand;

import java.net.DatagramPacket;

import communicate.smpCommunicate.ownSignal;

public class ownCmdVoltageDetectionThreshold extends ownCommandBase {

	private ownCmdVoltageDetectionThreshold( ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.VoltageDetectionThreshold );
	}
	public ownCmdVoltageDetectionThreshold( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.VoltageDetectionThreshold );
	}
  
	public ownVoltageDetectionThresholdEntry getValue( ownCommunicateCore core, ownSignal signal) throws Exception
	{
		return (ownVoltageDetectionThresholdEntry)super.getValue(core, signal);
	}
	
	public ownVoltageDetectionThresholdAnswer setValue( ownCommunicateCore core, ownSignal signal, ownVoltageDetectionThresholdEntry Entry ) throws Exception 
	{ 
		return (ownVoltageDetectionThresholdAnswer)super.setValue(core, signal, Entry);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return new byte[] {
				(byte)ownCommandType.InquireRequest.getIndex(),
				(byte)this.getOperationObject().getIndex() 
			};
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{ 
			ownVoltageDetectionThresholdEntry entry = (ownVoltageDetectionThresholdEntry) this.downloadEntry; 
			return new byte[] {
					(byte)ownCommandType.SetUpRequest.getIndex(),
					(byte)(this.getOperationObject().getIndex()),
					(byte)(entry.VoltageValue)
				}; 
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
			ownVoltageDetectionThresholdEntry ret = new ownVoltageDetectionThresholdEntry( tmp );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.VoltageValue = ( (int)tmp[2] & 0xFF );
				 
				return ret;
			}
		
			return ret;
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			return new ownVoltageDetectionThresholdAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
	
	
}
