package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.smpCommunicate.ownSignal;

public class ownCmdTGuidanceRule extends ownCommandBase {

	public int tgruleNo;
	public String type;
	private ownCmdTGuidanceRule( ownCommandType CommandType, ownOperationObject OperationObject ) {
			super( CommandType, ownOperationObject.TGuidanceRule );
	}

	public ownCmdTGuidanceRule( ownCommandType CommandType ) {
			super( CommandType, ownOperationObject.TGuidanceRule );
	}

	
	public ownTGuidanceRuleEntry getValue( ownCommunicateCore core, ownSignal signal, int tgruleNo ) throws Exception {
		    this.tgruleNo = tgruleNo;
			return ( ownTGuidanceRuleEntry ) super.getValue( core, signal );
	}

	public ownTGuidanceRuleAnswer setValue( ownCommunicateCore core, ownSignal signal, ownTGuidanceRuleEntry Entry,String type ) throws Exception {
		 this.type = type;	
		 return ( ownTGuidanceRuleAnswer ) super.setValue( core, signal, Entry );
	}

	public ownTGuidanceRuleAnswer deleteValue( ownCommunicateCore core, ownSignal signal, int tgruleNo ) throws Exception {
			this.tgruleNo = tgruleNo;
			return ( ownTGuidanceRuleAnswer ) super.deleteValue( core, signal );
	}

	protected byte[] BuildCommandPackage() throws Exception {
			if ( this.cmdType == ownCommandType.InquireRequest ) {
				
				Vector<Integer> buffer = new Vector<Integer>();
				buffer.add( ownCommandType.InquireRequest.getIndex() );
				buffer.add( this.getOperationObject().getIndex() );
				buffer.add( tgruleNo );
				
				return ConvertToByteArray( buffer );
			} else if ( this.cmdType == ownCommandType.SetUpRequest ) {
				ownTGuidanceRuleEntry entry = ( ownTGuidanceRuleEntry ) this.downloadEntry;
					Vector<Integer> buffer = new Vector<Integer>();
					buffer.add( ownCommandType.SetUpRequest.getIndex() );
					buffer.add( this.getOperationObject().getIndex() );
					
					
					buffer.add( entry.tgRuleNo);
					buffer.add( entry.tgInfoNo);
					buffer.add( entry.tgTemplateNo);
					buffer.add( (int)intToByteArray( entry.flowGreater, 2)[0] );
					buffer.add( (int)intToByteArray( entry.flowGreater, 2)[1] );
				   
					if(type.equals("phase"))
					{
						buffer.add( (entry.nchancel&0xFF) );
						buffer.add( entry.echancel );
						
						buffer.add( entry.schancel);
						buffer.add( entry.wchancel);
					}else
					{
					
						buffer.add( (int)intToByteArray( entry.flowLessthan, 2)[0] );
						buffer.add( (int)intToByteArray( entry.flowLessthan, 2)[1] );
						
						buffer.add( entry.occupancyGreater);
						buffer.add( entry.occupancyLessthan);
						
					}
					buffer.add( entry.direction);
					buffer.add( entry.tgScreenNo);
					
					byte[] ret = new byte[ buffer.size() ];
					for ( int i = 0; i < buffer.size(); i++ ) {
							ret[i] = ( byte ) ( ( int ) buffer.elementAt( i ) & 0xFF );
					}
					return ret;
			} else if ( this.cmdType == ownCommandType.DeleteOperation ) {
					return new byte[]{
									( byte ) ownCommandType.DeleteOperation.getIndex(),
									( byte ) this.getOperationObject().getIndex(),
									( byte ) tgruleNo
							};
			} else {
					return super.BuildCommandPackage();
			}
	}

	protected ownCommandEntry BuildResult( DatagramPacket receivePacket ) throws Exception {
			if ( this.cmdType == ownCommandType.InquireRequest ) {
					byte[] tmp = this.GetResultData( receivePacket );
					ownTGuidanceRuleEntry ret = new ownTGuidanceRuleEntry( tmp );

					if ( ret.objType == ownCommandType.InquireSucceedAnswer ) {

                            ret.tgRuleNo = ( ( int ) tmp[2] & 0xFF );
                            ret.tgInfoNo = ( ( int ) tmp[3] & 0xFF );
                            ret.tgTemplateNo = ( ( int ) tmp[4] & 0xFF );
                            ret.flowGreater= byteArrayToInt( new byte[] { (byte)( tmp[5] & 0xFF ), (byte)( tmp[6] & 0xFF ) } );
                            
                            if(ret.flowGreater==65535)
                            {
                            	 ret.nchancel= ( ( int ) tmp[7] & 0xFF );
                                 ret.echancel = ( ( int ) tmp[8] & 0xFF );
                                 ret.schancel = ( ( int ) tmp[9] & 0xFF );
                                 ret.wchancel = ( ( int ) tmp[10] & 0xFF );
                                 ret.direction = ( ( int ) tmp[11] & 0xFF );
                                 ret.tgScreenNo = ( ( int ) tmp[12] & 0xFF );
                            }else
                            {
                            	 ret.flowLessthan= byteArrayToInt( new byte[] { (byte)( tmp[7] & 0xFF ), (byte)( tmp[8] & 0xFF ) } );
                                 ret.occupancyGreater = ( ( int ) tmp[9] & 0xFF );
                                 ret.occupancyLessthan = ( ( int ) tmp[10] & 0xFF );
                                 ret.direction = ( ( int ) tmp[11] & 0xFF );
                                 ret.tgScreenNo = ( ( int ) tmp[12] & 0xFF );
                            }
                          
							return ret;
					}

					return ret;
			} else if ( ( this.cmdType == ownCommandType.SetUpRequest ) || ( this.cmdType == ownCommandType.DeleteOperation ) ) {
					return new ownTGuidanceRuleAnswer( this.GetResultData( receivePacket ) );
			} else {
					return super.BuildResult( receivePacket );
			}
	}
}