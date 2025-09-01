package communicate.ownCommand;


import java.net.DatagramPacket;
import java.util.Vector;

import communicate.ownCommand.ownCenterSecretControlEntry.ownSecretRoute;
import communicate.smpCommunicate.ownSignal;

public class ownCmdCenterSecretControl extends ownCommandBase {
	
	public int queryCount;
	public int[] queryRouteNo;
	public int deleteNo;

	private ownCmdCenterSecretControl(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.CenterSecretControl );
	}
	public ownCmdCenterSecretControl( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.CenterSecretControl );
	}

	// 方法
	public ownCenterSecretControlEntry getValue( ownCommunicateCore core, ownSignal signal, int QueryCount, int[] RouteNo ) throws Exception
	{
		queryCount = QueryCount;
		queryRouteNo = RouteNo;
		return ( ownCenterSecretControlEntry )super.getValue(core, signal);
	}

	public ownCenterSecretControlSetAnswer setValue( ownCommunicateCore core, ownSignal signal, ownCenterSecretControlEntry Entry ) throws Exception 
	{
		return (ownCenterSecretControlSetAnswer)super.setValue(core, signal, Entry);
	}

	public ownCenterSecretControlSetAnswer deleteValue( ownCommunicateCore core, ownSignal signal, int DeleteNo ) throws Exception
	{
		this.deleteNo = DeleteNo;
		return (ownCenterSecretControlSetAnswer)super.deleteValue(core, signal);
	}

	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			if ( queryCount == 0 )
			{
				return new byte[] {
					(byte)ownCommandType.InquireRequest.getIndex(),
					(byte)this.getOperationObject().getIndex(),
					(byte)queryCount
				};
			}
			else
			{
				Vector<Integer> buffer = new Vector<Integer>();
				buffer.add(ownCommandType.InquireRequest.getIndex());
				buffer.add(this.getOperationObject().getIndex());
				buffer.add( queryCount );
				for ( int i = 0; i < queryRouteNo.length; i++ )
				{
					buffer.add( queryRouteNo[i] );
				}
				return ConvertToByteArray( buffer );
			}
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownCenterSecretControlEntry entry = (ownCenterSecretControlEntry) this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			buffer.add( ownCommandType.SetUpRequest.getIndex() );
			buffer.add( this.getOperationObject().getIndex() );
			buffer.add( entry.RouteCount );
			for ( int p = 0; p < entry.RouteCount; p++ )
			{
				ownSecretRoute item = entry.Routes.elementAt(p);
				buffer.add( item.routeNo );
				buffer.add( item.routePhaseNo );
				byte[] tmp = ownCommandBase.intToByteArray( item.routeBeginTime, 4 );
				for ( int i = 0 ; i < tmp.length ; i++ )
				{
					buffer.add( (int)tmp[i] );
				}
				tmp = ownCommandBase.intToByteArray( item.routeEndTime, 4 );
				for ( int i = 0 ; i < tmp.length ; i++ )
				{
					buffer.add( (int)tmp[i] );
				}
			}

			return ConvertToByteArray( buffer );
		}
		else if ( this.cmdType == ownCommandType.DeleteOperation )
		{
			return new byte[] {
					(byte)ownCommandType.DeleteOperation.getIndex(),
					(byte)this.getOperationObject().getIndex(),
					(byte)deleteNo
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
			ownCenterSecretControlEntry ret = new ownCenterSecretControlEntry( tmp );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				ret.RouteCount = ( (int)tmp[2] & 0xFF );
				int i = 3;
				while ( i < tmp.length )
				{
					ownSecretRoute p = ret.NewRoute();
					
					p.routeNo = ( (int) tmp[i] & 0xFF );
					p.routePhaseNo = ( (int) tmp[i + 1] & 0xFF );
					p.routeBeginTime = ownCommandBase.byteArrayToInt( 
						new byte[]{ tmp[i + 2], tmp[i + 3], tmp[i + 4], tmp[i + 5] } ); 
					p.routeEndTime = ownCommandBase.byteArrayToInt( 
							new byte[]{ tmp[i + 6], tmp[i + 7], tmp[i + 8], tmp[i + 9] } );
					
					ret.Routes.add( p );
					i = i + 10;
				}
				
				return ret;
			}
			
			return ret;
		}
		else if ( ( this.cmdType == ownCommandType.SetUpRequest ) || ( this.cmdType == ownCommandType.DeleteOperation ) )
		{
			return new ownCenterSecretControlSetAnswer( this.GetResultData(receivePacket));
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}
}
