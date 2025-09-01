package communicate.ownCommand;

import java.net.DatagramPacket;
import java.util.Vector;

import communicate.smpCommunicate.ownSignal;

public class ownCmdTGuidanceTemplate extends ownCommandBase {

	public int tguidanceNo;
	private ownCmdTGuidanceTemplate( ownCommandType CommandType, ownOperationObject OperationObject ) {
			super( CommandType, ownOperationObject.TGuidanceTemplate );
	}

	public ownCmdTGuidanceTemplate( ownCommandType CommandType ) {
			super( CommandType, ownOperationObject.TGuidanceTemplate );
	}

	
	public ownTGuidanceTemplateEntry getValue( ownCommunicateCore core, ownSignal signal, int t_guidanceNo ) throws Exception {
		    tguidanceNo = t_guidanceNo;
			return ( ownTGuidanceTemplateEntry ) super.getValue( core, signal );
	}

	public ownTGuidanceTemplateAnswer setValue( ownCommunicateCore core, ownSignal signal, ownTGuidanceTemplateEntry Entry ) throws Exception {
			return ( ownTGuidanceTemplateAnswer ) super.setValue( core, signal, Entry );
	}

	public ownTGuidanceTemplateAnswer deleteValue( ownCommunicateCore core, ownSignal signal, int tguidanceNo ) throws Exception {
			this.tguidanceNo = tguidanceNo;
			return ( ownTGuidanceTemplateAnswer ) super.deleteValue( core, signal );
	}

	protected byte[] BuildCommandPackage() throws Exception {
			if ( this.cmdType == ownCommandType.InquireRequest ) {
				
				Vector<Integer> buffer = new Vector<Integer>();
				buffer.add( ownCommandType.InquireRequest.getIndex() );
				buffer.add( this.getOperationObject().getIndex() );
				buffer.add( tguidanceNo );
				
				return ConvertToByteArray( buffer );
			} else if ( this.cmdType == ownCommandType.SetUpRequest ) {
				   ownTGuidanceTemplateEntry entry = ( ownTGuidanceTemplateEntry ) this.downloadEntry;
					Vector<Integer> buffer = new Vector<Integer>();
					buffer.add( ownCommandType.SetUpRequest.getIndex() );
					buffer.add( this.getOperationObject().getIndex() );
					
					buffer.add( entry.tguidanceNo);
					
					buffer.add( (int)intToByteArray( entry.outputHeight, 2)[0] );
					buffer.add( (int)intToByteArray( entry.outputHeight, 2)[1] );
					
					buffer.add( (int)intToByteArray( entry.outputWidth, 2)[0] );
					buffer.add( (int)intToByteArray( entry.outputWidth, 2)[1] );
					
					buffer.add( (int)intToByteArray( entry.upLeftCornerLeft, 2)[0] );
					buffer.add( (int)intToByteArray( entry.upLeftCornerLeft, 2)[1] );
					
					buffer.add( (int)intToByteArray( entry.upLeftCornerUp, 2)[0] );
					buffer.add( (int)intToByteArray( entry.upLeftCornerUp, 2)[1] );

					buffer.add( (int)intToByteArray( entry.fontColor, 4)[0] );
					buffer.add( (int)intToByteArray( entry.fontColor, 4)[1] );
					buffer.add( (int)intToByteArray( entry.fontColor, 4)[2] );
					buffer.add( (int)intToByteArray( entry.fontColor, 4)[3] );
					
					buffer.add( entry.chineseCharacter);
					buffer.add( entry.westernCharacter);
					
					buffer.add( (int)intToByteArray( entry.backgroundColor, 4)[0] );
					buffer.add( (int)intToByteArray( entry.backgroundColor, 4)[1] );
					buffer.add( (int)intToByteArray( entry.backgroundColor, 4)[2] );
					buffer.add( (int)intToByteArray( entry.backgroundColor, 4)[3] );
					
					buffer.add( entry.wordsOutputDirection);
					buffer.add( entry.wordsOutputModel);
					
					buffer.add( (int)intToByteArray( entry.leftCornerX, 2)[0] );
					buffer.add( (int)intToByteArray( entry.leftCornerX, 2)[1] );
					
					buffer.add( (int)intToByteArray( entry.leftCornerY, 2)[0] );
					buffer.add( (int)intToByteArray( entry.leftCornerY, 2)[1] );
					
					buffer.add( (int)intToByteArray( entry.rightCornerX, 2)[0] );
					buffer.add( (int)intToByteArray( entry.rightCornerX, 2)[1] );
					
					buffer.add( (int)intToByteArray( entry.rightCornerY, 2)[0] );
					buffer.add( (int)intToByteArray( entry.rightCornerY, 2)[1] );
					
					buffer.add( (int)intToByteArray( entry.outputWordsStartX, 2)[0] );
					buffer.add( (int)intToByteArray( entry.outputWordsStartX, 2)[1] );
					
					buffer.add( (int)intToByteArray( entry.outputWordsStartY, 2)[0] );
					buffer.add( (int)intToByteArray( entry.outputWordsStartY, 2)[1] );
					
					byte[] ret = new byte[ buffer.size() ];
					for ( int i = 0; i < buffer.size(); i++ ) {
							ret[i] = ( byte ) ( ( int ) buffer.elementAt( i ) & 0xFF );
					}
					return ret;
			} else if ( this.cmdType == ownCommandType.DeleteOperation ) {
					return new byte[]{
									( byte ) ownCommandType.DeleteOperation.getIndex(),
									( byte ) this.getOperationObject().getIndex(),
									( byte ) tguidanceNo
							};
			} else {
					return super.BuildCommandPackage();
			}
	}

	protected ownCommandEntry BuildResult( DatagramPacket receivePacket ) throws Exception {
			if ( this.cmdType == ownCommandType.InquireRequest ) {
					byte[] tmp = this.GetResultData( receivePacket );
					ownTGuidanceTemplateEntry ret = new ownTGuidanceTemplateEntry( tmp );

					if ( ret.objType == ownCommandType.InquireSucceedAnswer ) {
//							
                            ret.tguidanceNo = ( ( int ) tmp[2] & 0xFF );
                            ret.outputHeight= byteArrayToInt( new byte[] { (byte)( tmp[3] & 0xFF ), (byte)( tmp[4] & 0xFF ) } );
                            ret.outputWidth= byteArrayToInt( new byte[] { (byte)( tmp[5] & 0xFF ), (byte)( tmp[6] & 0xFF ) } );
                            ret.upLeftCornerLeft= byteArrayToInt( new byte[] { (byte)( tmp[7] & 0xFF ), (byte)( tmp[8] & 0xFF ) } );
                            ret.upLeftCornerUp= byteArrayToInt( new byte[] { (byte)( tmp[9] & 0xFF ), (byte)( tmp[10] & 0xFF ) } );
                            ret.fontColor= byteArrayToInt( new byte[] { (byte)( tmp[11] & 0xFF ), (byte)( tmp[12] & 0xFF ) ,(byte)( tmp[13] & 0xFF ), (byte)( tmp[14] & 0xFF ) } );
                            ret.chineseCharacter= ( ( int ) tmp[15] & 0xFF );
                            ret.westernCharacter = ( ( int ) tmp[16] & 0xFF );
                            ret.backgroundColor = byteArrayToInt( new byte[] { (byte)( tmp[17] & 0xFF ), (byte)( tmp[18] & 0xFF ) ,(byte)( tmp[19] & 0xFF ), (byte)( tmp[20] & 0xFF ) } );
                            ret.wordsOutputDirection = ( ( int ) tmp[21] & 0xFF );
                            ret.wordsOutputModel = ( ( int ) tmp[22] & 0xFF );;
                            ret.leftCornerX =  byteArrayToInt( new byte[] { (byte)( tmp[23] & 0xFF ), (byte)( tmp[24] & 0xFF ) } );
                            ret.leftCornerY =  byteArrayToInt( new byte[] { (byte)( tmp[25] & 0xFF ), (byte)( tmp[26] & 0xFF ) } );
                            ret.rightCornerX =  byteArrayToInt( new byte[] { (byte)( tmp[27] & 0xFF ), (byte)( tmp[28] & 0xFF ) } );
                            ret.rightCornerY =  byteArrayToInt( new byte[] { (byte)( tmp[29] & 0xFF ), (byte)( tmp[30] & 0xFF ) } );
                            ret.outputWordsStartX =  byteArrayToInt( new byte[] { (byte)( tmp[31] & 0xFF ), (byte)( tmp[32] & 0xFF ) } );
                            ret.outputWordsStartY =  byteArrayToInt( new byte[] { (byte)( tmp[33] & 0xFF ), (byte)( tmp[34] & 0xFF ) } );
							return ret;
					}

					return ret;
			} else if ( ( this.cmdType == ownCommandType.SetUpRequest ) || ( this.cmdType == ownCommandType.DeleteOperation ) ) {
					return new ownTGuidanceTemplateAnswer( this.GetResultData( receivePacket ) );
			} else {
					return super.BuildResult( receivePacket );
			}
	}
}
