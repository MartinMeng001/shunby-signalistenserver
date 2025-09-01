/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal;
import java.text.SimpleDateFormat;

/**
 *
 * @author Liyan
 */
public class sbCmdSetSignalTime extends sbCommandBase {

		public sbCmdSetSignalTime() {
				super( sbOperationObject.SetSignalTime );
		}

		@Override
		protected byte[] BuildCommandPackage() throws Exception {

				sbSignalTimeEntry st = ( sbSignalTimeEntry ) this.downloadEntry;
				SimpleDateFormat sdf = new SimpleDateFormat( "yyMMddHHmmss" );

				// Get date
				String tmp = sdf.format( st.getSignalDateTime() );

				// Convert date from string to byte

				// Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
				byte[] ret = new byte[ 9 ];
				ret[0] = 0x00;
				ret[1] = ( byte ) this.getOperationObject().getIndex();
				ret[2] = ConvertToHex( tmp.substring( 0, 2 ) );
				ret[3] = ConvertToHex( tmp.substring( 2, 4 ) );
				ret[4] = ConvertToHex( tmp.substring( 4, 6 ) );
				ret[5] = ConvertToHex( tmp.substring( 6, 8 ) );
				ret[6] = ConvertToHex( tmp.substring( 8, 10 ) );
				ret[7] = ConvertToHex( tmp.substring( 10, 12 ) );
				ret[8] = getVerifyCode( ret );

				return ret;
		}

		@Override
		protected sbStandardAnswer BuildResult( byte[] receivePacket ) throws Exception {
				return new sbStandardAnswer( sbOperationObject.SetSignalTime, receivePacket );
		}

		@Override
		public sbStandardAnswer setValue( sbSignal signal, sbCommandEntry Entry ) throws Exception {
				return ( sbStandardAnswer ) super.setValue( signal, Entry );
		}
}
