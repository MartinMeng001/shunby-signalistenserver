/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.ownCommand;

import communicate.smpCommunicate.ownSignal;
import java.net.DatagramPacket;
import java.util.Vector;

/**
 *
 * @author Liyan
 */
public class ownCmdSystemComponents extends ownCommandBase {

		private ownCmdSystemComponents( ownCommandType CommandType, ownOperationObject OperationObject ) {
				super( CommandType, ownOperationObject.SystemComponents );
		}

		public ownCmdSystemComponents( ownCommandType CommandType ) {
				super( CommandType, ownOperationObject.SystemComponents );
		}

		//方法
		public ownSystemComponentsEntry getValue( ownCommunicateCore core, ownSignal signal ) throws Exception {
				return ( ownSystemComponentsEntry ) super.getValue( core, signal );
		}

		public ownSystemComponentsSetAnswer setValue( ownCommunicateCore core, ownSignal signal, ownSystemComponentsEntry Entry ) throws Exception {
				return ( ownSystemComponentsSetAnswer ) super.setValue( core, signal, Entry );
		}

		protected byte[] BuildCommandPackage() throws Exception {

				if ( this.cmdType == ownCommandType.InquireRequest ) {
						return super.BuildCommandPackage();
				} else if ( this.cmdType == ownCommandType.SetUpRequest ) {
						ownSystemComponentsEntry entry = ( ownSystemComponentsEntry ) this.downloadEntry;
						Vector<Integer> buffer = new Vector<Integer>();

						buffer.add( ownCommandType.SetUpRequest.getIndex() );
						buffer.add( this.getOperationObject().getIndex() );

						int tmp = 0;
						for ( int i = 0; i < entry.DriverBoards.length; i++ ) {
								if ( entry.DriverBoards[i] ) {
										tmp = ( int ) ( tmp | Math.round( Math.pow( 2, i ) ) );
								}
						}
						buffer.add( tmp );

						tmp = 0;
						for ( int i = 0; i < entry.GeomagnetismDetectionBoards.length; i++ ) {
								if ( entry.GeomagnetismDetectionBoards[i] ) {
										tmp = ( int ) ( tmp | Math.round( Math.pow( 2, i ) ) );
								}
						}
						buffer.add( tmp );

						tmp = 0;
						for ( int i = 0; i < entry.CoilDetectionBoards.length; i++ ) {
								if ( entry.CoilDetectionBoards[i] ) {
										tmp = ( int ) ( tmp | Math.round( Math.pow( 2, i ) ) );
								}
						}
						buffer.add( tmp );

						tmp = 0;
						for ( int i = 0; i < entry.VideoDetectionBoards.length; i++ ) {
								if ( entry.VideoDetectionBoards[i] ) {
										tmp = ( int ) ( tmp | Math.round( Math.pow( 2, i ) ) );
								}
						}
						buffer.add( tmp );

						tmp = 0;
						for ( int i = 0; i < entry.ExpandedOutputBoards.length; i++ ) {
								if ( entry.ExpandedOutputBoards[i] ) {
										tmp = ( int ) ( tmp | Math.round( Math.pow( 2, i ) ) );
								}
						}
						buffer.add( tmp );

						buffer.add( entry.FaultDetectionBoardCount );
						buffer.add( entry.AcquisitionInterfaceBoardCount );

						return ConvertToByteArray( buffer );
				} else {
						return super.BuildCommandPackage();
				}
		}

		protected ownCommandEntry BuildResult( DatagramPacket receivePacket ) throws Exception {

				if ( this.cmdType == ownCommandType.InquireRequest ) {
						byte[] tmp = this.GetResultData( receivePacket );
						ownSystemComponentsEntry ret = new ownSystemComponentsEntry( tmp );

						if ( ret.objType == ownCommandType.InquireSucceedAnswer ) {

								for ( int i = 0; i < ret.DriverBoards.length; i++ ) {
										ret.DriverBoards[i] = ret.BitValue( ( ( int ) tmp[2] & 0xFF ), i );
								}

								for ( int i = 0; i < ret.GeomagnetismDetectionBoards.length; i++ ) {
										ret.GeomagnetismDetectionBoards[i] = ret.BitValue( ( ( int ) tmp[3] & 0xFF ), i );
								}

								for ( int i = 0; i < ret.CoilDetectionBoards.length; i++ ) {
										ret.CoilDetectionBoards[i] = ret.BitValue( ( ( int ) tmp[4] & 0xFF ), i );
								}

								for ( int i = 0; i < ret.VideoDetectionBoards.length; i++ ) {
										ret.VideoDetectionBoards[i] = ret.BitValue( ( ( int ) tmp[5] & 0xFF ), i );
								}

								for ( int i = 0; i < ret.ExpandedOutputBoards.length; i++ ) {
										ret.ExpandedOutputBoards[i] = ret.BitValue( ( ( int ) tmp[6] & 0xFF ), i );
								}

								ret.FaultDetectionBoardCount = ( ( int ) tmp[7] & 0xFF );
								ret.AcquisitionInterfaceBoardCount = ( ( int ) tmp[8] & 0xFF );
						}

						return ret;
				} else if ( this.cmdType == ownCommandType.SetUpRequest ) {
						return new ownDetectorSetAnswer( this.GetResultData( receivePacket ) );
				} else {
						return super.BuildResult( receivePacket );
				}
		}
}
