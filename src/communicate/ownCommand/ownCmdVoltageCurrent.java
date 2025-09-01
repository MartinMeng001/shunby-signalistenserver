package communicate.ownCommand;

import java.net.DatagramPacket;
import java.text.DecimalFormat;
import communicate.smpCommunicate.ownSignal;
public class ownCmdVoltageCurrent extends ownCommandBase 
{
	private ownCmdVoltageCurrent(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super(CommandType, ownOperationObject.VoltageCurrentValue );
	}
	public ownCmdVoltageCurrent( ownCommandType CommandType ) 
	{
		super(CommandType, ownOperationObject.VoltageCurrentValue );
	}
	
	public OwnVoltageCurrentMonitorEntry getValue( ownCommunicateCore core, ownSignal signal) throws Exception
	{
		return (OwnVoltageCurrentMonitorEntry)super.getValue(core, signal);
	}

	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return new byte[] {(byte)this.getCommandType().getIndex(),(byte)this.getOperationObject().getIndex()};
		}
		else
		{
			return super.BuildCommandPackage();
		}
	}
	
	protected ownCommandEntry BuildResult ( DatagramPacket receivePacket ) throws Exception
	{
		//System.out.println("BuildResult**********");
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			//System.out.println("BuildResult**********InquireRequest");
			byte[] tmp = this.GetResultData( receivePacket );
			OwnVoltageCurrentMonitorEntry ret = new OwnVoltageCurrentMonitorEntry( tmp  );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				//System.out.println("BuildResult**********InquireSucceedAnswer, length = " + tmp.length);
		    	   for(int i=0;i<96;i++)
		    	   {
		    		   ret.voltageArray[i]=(tmp[i+2]&0xFF);
		    		   ret.currentArray[i]=(tmp[i+2+96]&0xFF);
		    		   //ret.LightEnableStatus[i]=tmp[i+2+96*2];
		    	   }
		    	   //System.out.println("ownCommandEntry BuildResult**********InquireSucceedAnswer, length = " + tmp.length);
		    	   ret.voltageAc=(float)(ownCommandBase.byteArrayToInt(new byte[] { (byte)(tmp[206] & 0xFF), (byte)(tmp[207] & 0xFF) })*60*2.1*2.5/4096);
		    	   ret.currentAc=(float)(ownCommandBase.byteArrayToInt(new byte[] { (byte)(tmp[208] & 0xFF), (byte)(tmp[209] & 0xFF) })*20*2.5/4096);
		    	   ret.setSuccessful(true);
			}
			
			return ret;
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
}
