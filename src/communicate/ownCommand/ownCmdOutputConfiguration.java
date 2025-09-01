package communicate.ownCommand;


import java.net.DatagramPacket;
import java.util.Vector;

import communicate.ownCommand.ownOutputConfigurationEntry.ownDirectionMode;
import communicate.smpCommunicate.ownSignal;

public class ownCmdOutputConfiguration extends ownCommandBase {

	private ownCmdOutputConfiguration( ownCommandType CommandType, ownOperationObject OperationObject) 
	{
		super( CommandType, ownOperationObject.OutputConfiguration );
	}
	public ownCmdOutputConfiguration( ownCommandType CommandType ) 
	{
		super( CommandType, ownOperationObject.OutputConfiguration );
	}
	
	// 方法
	public ownOutputConfigurationEntry getValue( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		return (ownOutputConfigurationEntry)super.getValue(core, signal);
	}
	
	public ownOutputConfigurationSetAnswer setValue( ownCommunicateCore core, ownSignal signal, ownOutputConfigurationEntry Entry ) throws Exception 
	{
		return (ownOutputConfigurationSetAnswer)super.setValue(core, signal, Entry);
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
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			ownOutputConfigurationEntry entry = (ownOutputConfigurationEntry)this.downloadEntry;
			Vector<Integer> buffer = new Vector<Integer>();
			
			buffer.add(ownCommandType.SetUpRequest.getIndex());
			buffer.add(this.getOperationObject().getIndex());
			
			buffer.add(entry.NorthPassage1.getIndex());
			buffer.add(entry.NorthPassage2.getIndex());
			buffer.add(entry.NorthPassage3.getIndex());
			buffer.add(entry.NorthPassage4.getIndex());
			buffer.add(entry.NorthPassage5.getIndex());
			buffer.add(entry.NorthPassage6.getIndex());
			buffer.add(entry.NorthPassage7.getIndex());
			buffer.add(entry.NorthPassage8.getIndex());
			
			buffer.add(entry.EastPassage1.getIndex());
			buffer.add(entry.EastPassage2.getIndex());
			buffer.add(entry.EastPassage3.getIndex());
			buffer.add(entry.EastPassage4.getIndex());
			buffer.add(entry.EastPassage5.getIndex());
			buffer.add(entry.EastPassage6.getIndex());
			buffer.add(entry.EastPassage7.getIndex());
			buffer.add(entry.EastPassage8.getIndex());
			
			buffer.add(entry.SouthPassage1.getIndex());
			buffer.add(entry.SouthPassage2.getIndex());
			buffer.add(entry.SouthPassage3.getIndex());
			buffer.add(entry.SouthPassage4.getIndex());
			buffer.add(entry.SouthPassage5.getIndex());
			buffer.add(entry.SouthPassage6.getIndex());
			buffer.add(entry.SouthPassage7.getIndex());
			buffer.add(entry.SouthPassage8.getIndex());
			
			buffer.add(entry.WestPassage1.getIndex());
			buffer.add(entry.WestPassage2.getIndex());
			buffer.add(entry.WestPassage3.getIndex());
			buffer.add(entry.WestPassage4.getIndex());
			buffer.add(entry.WestPassage5.getIndex());
			buffer.add(entry.WestPassage6.getIndex());
			buffer.add(entry.WestPassage7.getIndex());
			buffer.add(entry.WestPassage8.getIndex());
			

//			int lightGroup = 0;
//			ownLightGroup _current;
//			while ( lightGroup < 4 )
//			{
//				switch ( lightGroup )
//				{
//					case 0 : _current = entry.northLightGroup; break;
//					case 1 : _current = entry.eastLightGroup; break;
//					case 2 : _current = entry.southLightGroup; break;
//					default : _current = entry.westLightGroup; break;
//				}
//				
//				int tmp = 0;
//				
//				if ( _current.isHaveStraight() ){ tmp = (int) (tmp | Math.round( Math.pow(2, 0) )); };
//				if ( _current.isHaveTurnLeft() ){ tmp = (int) (tmp | Math.round( Math.pow(2, 1) )); };
//				if ( _current.isHaveTurnRight() ){ tmp = (int) (tmp | Math.round( Math.pow(2, 2) )); };
//				if ( _current.isHaveSidewalk() ){ tmp = (int) (tmp | Math.round( Math.pow(2, 3) )); };
//				if ( _current.isHaveNonMotorized() ){ tmp = (int) (tmp | Math.round( Math.pow(2, 4) )); };
//				if ( _current.isHaveTurnRound() ){ tmp = (int) (tmp | Math.round( Math.pow(2, 5) )); };
//				if ( _current.isHaveExtend1() ){ tmp = (int) (tmp | Math.round( Math.pow(2, 6) )); };
//				if ( _current.isHaveExtend2() ){ tmp = (int) (tmp | Math.round( Math.pow(2, 7) )); };
//
//				buffer.add(tmp);
//				
//				lightGroup++;
//			}
			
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
			ownOutputConfigurationEntry ret = new ownOutputConfigurationEntry( tmp );

			if ( ret.objType == ownCommandType.InquireSucceedAnswer )
			{
				
				ret.NorthPassage1 = ownDirectionMode.IndexOf(((int)tmp[2] & 0xFF));	
				ret.NorthPassage2= ownDirectionMode.IndexOf(((int)tmp[3] & 0xFF));	
				ret.NorthPassage3= ownDirectionMode.IndexOf(((int)tmp[4] & 0xFF));		
				ret.NorthPassage4= ownDirectionMode.IndexOf(((int)tmp[5] & 0xFF));		
				ret.NorthPassage5= ownDirectionMode.IndexOf(((int)tmp[6] & 0xFF));		
				ret.NorthPassage6= ownDirectionMode.IndexOf(((int)tmp[7] & 0xFF));		
				ret.NorthPassage7= ownDirectionMode.IndexOf(((int)tmp[8] & 0xFF));		
				ret.NorthPassage8= ownDirectionMode.IndexOf(((int)tmp[9] & 0xFF));		
				
				ret.EastPassage1= ownDirectionMode.IndexOf(((int)tmp[10] & 0xFF));		
				ret.EastPassage2= ownDirectionMode.IndexOf(((int)tmp[11] & 0xFF));	
				ret.EastPassage3= ownDirectionMode.IndexOf(((int)tmp[12] & 0xFF));	
				ret.EastPassage4= ownDirectionMode.IndexOf(((int)tmp[13] & 0xFF));		
				ret.EastPassage5= ownDirectionMode.IndexOf(((int)tmp[14] & 0xFF));		
				ret.EastPassage6= ownDirectionMode.IndexOf(((int)tmp[15] & 0xFF));		
				ret.EastPassage7= ownDirectionMode.IndexOf(((int)tmp[16] & 0xFF));		
				ret.EastPassage8= ownDirectionMode.IndexOf(((int)tmp[17] & 0xFF));		
				
				ret.SouthPassage1= ownDirectionMode.IndexOf(((int)tmp[18] & 0xFF));	
				ret.SouthPassage2= ownDirectionMode.IndexOf(((int)tmp[19] & 0xFF));		
				ret.SouthPassage3= ownDirectionMode.IndexOf(((int)tmp[20] & 0xFF));		
				ret.SouthPassage4= ownDirectionMode.IndexOf(((int)tmp[21] & 0xFF));		
				ret.SouthPassage5= ownDirectionMode.IndexOf(((int)tmp[22] & 0xFF));	
				ret.SouthPassage6= ownDirectionMode.IndexOf(((int)tmp[23] & 0xFF));		
				ret.SouthPassage7= ownDirectionMode.IndexOf(((int)tmp[24] & 0xFF));		
				ret.SouthPassage8= ownDirectionMode.IndexOf(((int)tmp[25] & 0xFF));	
				
				ret.WestPassage1= ownDirectionMode.IndexOf(((int)tmp[26] & 0xFF));		
				ret.WestPassage2= ownDirectionMode.IndexOf(((int)tmp[27] & 0xFF));	
				ret.WestPassage3= ownDirectionMode.IndexOf(((int)tmp[28] & 0xFF));	
				ret.WestPassage4= ownDirectionMode.IndexOf(((int)tmp[29] & 0xFF));		
				ret.WestPassage5= ownDirectionMode.IndexOf(((int)tmp[30] & 0xFF));	
				ret.WestPassage6= ownDirectionMode.IndexOf(((int)tmp[31] & 0xFF));		
				ret.WestPassage7= ownDirectionMode.IndexOf(((int)tmp[32] & 0xFF));		
				ret.WestPassage8= ownDirectionMode.IndexOf(((int)tmp[33] & 0xFF));		
			}
			return ret;
		}
		else if ( this.cmdType == ownCommandType.SetUpRequest )
		{
			return new ownOutputConfigurationSetAnswer( this.GetResultData( receivePacket ) );
		}
		else
		{
			return super.BuildResult( receivePacket );
		}
	}

}
