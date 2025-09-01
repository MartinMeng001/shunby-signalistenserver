package communicate.ownCommand;

import java.net.DatagramPacket;
import java.text.DecimalFormat;


import communicate.smpCommunicate.ownSignal;

public class ownCmdTemperature extends ownCommandBase {

	private ownCmdTemperature(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super(CommandType, ownOperationObject.Temperature );
	}
	public ownCmdTemperature( ownCommandType CommandType ) 
	{
		super(CommandType, ownOperationObject.Temperature );
	}


	public ownTemperatureEntry getValue( ownCommunicateCore core, ownSignal signal) throws Exception
	{
		return (ownTemperatureEntry)super.getValue(core, signal);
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
			ownTemperatureEntry ret = new ownTemperatureEntry( tmp  );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				if(tmp.length <5) {
					DecimalFormat df=new DecimalFormat("######0.00");
					
					int value = byteArrayToInt(new byte[] { (byte)( tmp[2] & 0xFF ), (byte)( tmp[3] & 0xFF ) } );
	                System.out.println("---------tempter:"+value);
	                if(value>4096) {
	                	ret.TemperatureValue=-100.0;
	                }else {
						if(value>0x800)
						{
							value = 4096-value;
							value*=-1;
						}
						double temp = 2.5 * (((float) value / 10) + 109.3) - 273.15;
						ret.TemperatureValue=Double.parseDouble(df.format(temp));
	                }
	                ret.HumidityValue = 0;
	                ret.OutTemperatureValue = 0;
				}else if(tmp.length>=10){
					int tempVal = byteArrayToInt(new byte[] { (byte)( tmp[2] & 0xFF ), (byte)( tmp[3] & 0xFF ) } );
					int humidityVal = byteArrayToInt(new byte[] { (byte)( tmp[4] & 0xFF ), (byte)( tmp[5] & 0xFF ) } );
					int outtempVal = byteArrayToInt(new byte[] { (byte)( tmp[6] & 0xFF ), (byte)( tmp[7] & 0xFF ) } );
					ret.TemperatureValue = tempVal/100.0;
					ret.HumidityValue = humidityVal/10.0;
					ret.OutTemperatureValue = outtempVal/10.0;
				}
			}
			
			return ret;
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}


	
}
