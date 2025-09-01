package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;
import communicate.smpCommunicate.ownSignal;

public class ownCmdInductionInfo extends ownCommandBase{

	private ownCmdInductionInfo(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.InductionInfo );
	}
	public ownCmdInductionInfo(ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.InductionInfo );
	}
	
	
	private int _inductionInfoNo;
	
	// ����
	public ownInductionInfoEntry getValue( ownCommunicateCore core, ownSignal signal, 
			 int InductionInfoNo ) throws Exception
	{
		
		_inductionInfoNo = InductionInfoNo;
		return (ownInductionInfoEntry)super.getValue(core, signal);
	}
	
	public ownInductionInfoAnswer setValue( ownCommunicateCore core, ownSignal signal, ownInductionInfoEntry Entry ) throws Exception 
	{
		return (ownInductionInfoAnswer)super.setValue(core, signal, Entry);
	}
	
	public ownInductionInfoAnswer setValue( ownCommunicateCore core, ownSignal signal, int InductionInfoNo ) throws Exception 
	{
		ownInductionInfoEntry Entry=new ownInductionInfoEntry();
		Entry.InductionInfoNo=InductionInfoNo;
		return (ownInductionInfoAnswer)super.setValue(core, signal, Entry);
	}

	public ownInductionInfoAnswer deleteValue( ownCommunicateCore core, ownSignal signal, 
			 int InductionInfoNo ) throws Exception
	{
		
		_inductionInfoNo = InductionInfoNo;
		return (ownInductionInfoAnswer)super.deleteValue(core, signal);
	}
	
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			return new byte[] {
					(byte)this.getCommandType().getIndex(),
					(byte)this.getOperationObject().getIndex(),
					(byte)_inductionInfoNo,
					};
			
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownInductionInfoEntry entry = (ownInductionInfoEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add( this.getCommandType().getIndex() );
			buffer.add( this.getOperationObject().getIndex() );
			
			buffer.add( ((Integer)entry.InductionInfoNo) );

			
			byte[] binfo=entry.strInfo.getBytes("GBK");
			if(binfo.length>0)
			{
				buffer.add(binfo.length);		
				for(int i=0;i<binfo.length;i++)
				{
					buffer.add((int)binfo[i]);
				}
			}
						
			byte[] ret = new byte[buffer.size()];
			for ( int i = 0; i < buffer.size(); i++ )
			{
				ret[i] = (byte)((int)buffer.elementAt(i) & 0xFF);
			}
			return ret;
		}
		else if ( this.cmdType == ownCommandType.DeleteOperation )
		{
			return new byte[] {
				(byte)this.cmdType.getIndex(),
				(byte)this.cmdOperationObject.getIndex(),				
				(byte)this._inductionInfoNo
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
			ownInductionInfoEntry ret = new ownInductionInfoEntry( tmp  );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.InductionInfoNo = ((int)tmp[2] & 0xFF);
				ret.InductionInfoLength = ((int)tmp[3] & 0xFF);
				byte[] bInfo=new byte[tmp.length-4];
				for(int i=4;i<tmp.length;i++)
				{
					bInfo[i-4]=tmp[i];
					
				}
				ret.strInfo=new String(bInfo);
			}
			
			return ret;
		}
		else if ( ( this.cmdType == ownCommandType.SetUpRequest ) || ( this.cmdType == ownCommandType.DeleteOperation ) )
		{
			return new ownInductionInfoAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}


	
}

