package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.smpCommunicate.ownSignal;



public class ownCmdCurrentConfiguration extends ownCommandBase {

	private ownCurrentConfigurationCommand[] queryCommand;
	
	private ownCmdCurrentConfiguration(ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.CurrentConfiguration );
	}
	public ownCmdCurrentConfiguration( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.CurrentConfiguration );
	}

	// 方法
	public ownCurrentConfigurationEntry getValue( ownCommunicateCore core, ownSignal signal, ownCurrentConfigurationCommand[] QueryCommand ) throws Exception
	{
		this.queryCommand = QueryCommand;
		return ( ownCurrentConfigurationEntry )super.getValue(core, signal);
	}

	protected byte[] BuildCommandPackage() throws Exception
	{
		if ( this.cmdType == ownCommandType.InquireRequest )
		{
			Vector<Integer> buffer = new Vector<Integer>();
			buffer.add( this.getCommandType().getIndex());
			buffer.add( this.getOperationObject().getIndex());
			buffer.add( this.queryCommand.length );
			
			for ( int i = 0 ; i < this.queryCommand.length; i++ )
			{
				buffer.add( this.queryCommand[i].getIndex() );
			}

			return this.ConvertToByteArray(buffer);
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
			ownCurrentConfigurationEntry ret = new ownCurrentConfigurationEntry( tmp );
			
			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				int i = 3;
				while ( i < tmp.length )
				{
					if ( (int)tmp[i] == ownCurrentConfigurationCommand.TimingSchemeCount.getIndex() )
						ret.TimingSchemeCount = ( (int) tmp[i + 1] & 0xFF );
					else if ( (int)tmp[i] == ownCurrentConfigurationCommand.SensingSchemeCount.getIndex() )
						ret.SensingSchemeCount = ( (int) tmp[i + 1] & 0xFF );
					else if ( (int)tmp[i] == ownCurrentConfigurationCommand.LineCoordinationSchemeCount.getIndex() )
						ret.LineCoordinationSchemeCount = ( (int) tmp[i + 1] & 0xFF );
					else if ( (int)tmp[i] == ownCurrentConfigurationCommand.RegionalCoordinationSchemeCount.getIndex() )
						ret.RegionalCoordinationSchemeCount = ( (int) tmp[i + 1] & 0xFF );
					else if ( (int)tmp[i] == ownCurrentConfigurationCommand.PresetGreenLigthPhaseSchemeCount.getIndex() )
						ret.PresetGreenLigthPhaseSchemeCount = ( (int) tmp[i + 1] & 0xFF );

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

	public enum ownCurrentConfigurationCommand
	{
		TimingSchemeCount( 1 ),
		SensingSchemeCount( 2 ), 
		LineCoordinationSchemeCount( 3 ),
		RegionalCoordinationSchemeCount( 4 ),
		PresetGreenLigthPhaseSchemeCount( 5 );
		
		private int idx;
		
		private ownCurrentConfigurationCommand( int Index )
		{
			this.idx = Index;
		}
		
		public void setIndex( int Index ) { this.idx = Index; }
		public int getIndex( ) { return this.idx; }
		
		public static ownCurrentConfigurationCommand IndexOf( int Index ) throws Exception
		{
			switch ( Index )
			{
			case 1 : return ownCurrentConfigurationCommand.TimingSchemeCount;
			case 2 : return ownCurrentConfigurationCommand.SensingSchemeCount;
			case 3 : return ownCurrentConfigurationCommand.LineCoordinationSchemeCount;
			case 4 : return ownCurrentConfigurationCommand.RegionalCoordinationSchemeCount;
			case 5 : return ownCurrentConfigurationCommand.PresetGreenLigthPhaseSchemeCount;
			default: throw new Exception("Kunown command.");
			}
		}

	}
	
	
}
