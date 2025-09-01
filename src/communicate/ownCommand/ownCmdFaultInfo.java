package communicate.ownCommand;

import java.net.DatagramPacket;
import communicate.ownCommand.ownFaultInfoEntry.ownFaultMessage;
import communicate.smpCommunicate.ownSignal;

public class ownCmdFaultInfo extends ownCommandBase {

	private int queryCount;
	private int startIndex;
	
	private ownCmdFaultInfo(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.FaultInfo );
	}
	public ownCmdFaultInfo( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.FaultInfo );
	}

	// 方法
	public ownFaultInfoEntry getValue( ownCommunicateCore core, ownSignal signal, int StartIndex, int QueryCount ) throws Exception
	{
		queryCount = QueryCount;
		startIndex = StartIndex;
		return ( ownFaultInfoEntry )super.getValue(core, signal);
	}

	public ownFaultInfoSetAnswer deleteValue( ownCommunicateCore core, ownSignal signal, int StartIndex, int QueryCount ) throws Exception
	{
		queryCount = QueryCount;
		startIndex = StartIndex;
		return (ownFaultInfoSetAnswer)super.deleteValue(core, signal);
	}
	
	public void response( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		super.response(core, signal);
	}

	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			byte[] idx = ownCommandBase.intToByteArray( this.startIndex, 2 );
			byte[] cnt = ownCommandBase.intToByteArray( this.queryCount, 2 );
			return new byte[] {
				(byte)this.getCommandType().getIndex(),
				(byte)this.getOperationObject().getIndex(),
				(byte)idx[0],
				(byte)idx[1],
				(byte)cnt[0],
				(byte)cnt[1]
			};
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			byte[] idx = ownCommandBase.intToByteArray( this.startIndex, 2 );
			byte[] cnt = ownCommandBase.intToByteArray( this.queryCount, 2 );
			return new byte[] {
					(byte)this.getCommandType().getIndex(),
					(byte)this.getOperationObject().getIndex(),
					(byte)idx[0],
					(byte)idx[1],
					(byte)cnt[0],
					(byte)cnt[1]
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
			ownFaultInfoEntry ret = new ownFaultInfoEntry( tmp );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				int i = 4;
				while ( i < tmp.length )
				{
					ownFaultMessage m = ret.NewFaultMessage();
					
					m.MessageNo = ownCommandBase.byteArrayToInt( new byte[] {
							(byte)( (int) tmp[i] & 0xFF ),
							(byte)( (int) tmp[i + 1] & 0xFF )
					} );
					
					m.MessageCode1 = ( (int) tmp[i + 2] & 0xFF );
					m.MessageCode2 = ( (int) tmp[i + 3] & 0xFF );
					m.MessageCode3 = ( (int) tmp[i + 4] & 0xFF );
					m.MessageCode4 = ( (int) tmp[i + 5] & 0xFF );
					m.MessageCode5 = ( (int) tmp[i + 6] & 0xFF );
					m.MessageCode6 = ( (int) tmp[i + 7] & 0xFF );
					m.MessageCode7 = ( (int) tmp[i + 8] & 0xFF );
					m.MessageCode8 = ( (int) tmp[i + 9] & 0xFF );
					m.MessageCode9 = ( (int) tmp[i + 10] & 0xFF );
					m.MessageCode10 = ( (int) tmp[i + 11] & 0xFF );
					m.MessageCode11 = ( (int) tmp[i + 12] & 0xFF );
					m.MessageCode12 = ( (int) tmp[i + 13] & 0xFF );
					m.MessageCode13 = ( (int) tmp[i + 14] & 0xFF );
					m.MessageCode14 = ( (int) tmp[i + 15] & 0xFF );
					m.MessageCode15 = ( (int) tmp[i + 16] & 0xFF );
					m.MessageCode16 = ( (int) tmp[i + 17] & 0xFF );
					
					ret.FaultMessages.add( m );
					i = i + 18;
				}
				
				return ret;
			}
			
			return ret;
		}
		// 此处注意，由于下位机错误且不好修改，故而使用 SetupRequest发送命令，
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			return new ownFaultInfoSetAnswer( this.GetResultData(receivePacket));
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}

}
