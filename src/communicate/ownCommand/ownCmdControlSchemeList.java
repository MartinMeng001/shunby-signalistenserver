package communicate.ownCommand;

import java.net.DatagramPacket;

import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
import communicate.ownCommand.ownControlSchemeListEntry.ownScheme;
import communicate.smpCommunicate.ownSignal;

public class ownCmdControlSchemeList extends ownCommandBase {

	public ownControlSchemeControlMode schemeControlMode; 

	private ownCmdControlSchemeList(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.ControlSchemeList );
	}
	public ownCmdControlSchemeList( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.ControlSchemeList );
	}

	// 方法
	public ownControlSchemeListEntry getValue( ownCommunicateCore core, ownSignal signal, ownControlSchemeControlMode SchemeControlMode ) throws Exception
	{
		schemeControlMode = SchemeControlMode; 
		return ( ownControlSchemeListEntry )super.getValue(core, signal);
	}
 
	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{ 
			return new byte[] {
				(byte)ownCommandType.InquireRequest.getIndex(),
				(byte)this.getOperationObject().getIndex(),
				(byte)schemeControlMode.getIndex()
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
			ownControlSchemeListEntry ret = new ownControlSchemeListEntry( tmp );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.SchemeCount = ownCommandBase.byteArrayToInt(new byte[]{  ((byte) (tmp[2] & 0xFF)), ((byte) (tmp[3] & 0xFF)) } ); 
				int i = 4;
				while ( i < tmp.length )
				{
					ownScheme p = ret.NewScheme();
					
					p.SchemeNo = ( (int) tmp[i] & 0xFF );
					p.SchemeControlMode = ownControlSchemeControlMode.IndexOf(( (int) tmp[i + 1] & 0xFF ));					 
					ret.Schemes.add( p );
					i = i + 2;
				}
				
				return ret;
			}
			
			return ret;
		} 
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
}
