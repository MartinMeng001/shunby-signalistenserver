/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal;

/**
 *
 * @author Liyan
 */
public class sbCmdCommunicateStart extends sbCommandBase{
		
		public sbCmdCommunicateStart() {
			super( sbOperationObject.CommunicateStart );
		}
		
		@Override
		protected byte[] BuildCommandPackage() throws Exception {
			// Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
			byte[] ret = new byte[ 4 ];
			ret[0] = 0x00;
			ret[1] = ( byte ) this.getOperationObject().getIndex();
			ret[2] = 0x01;
			ret[3] = getVerifyCode( ret );

			return ret;
		}
		
		@Override
		protected sbStandardAnswer BuildResult( byte[] receivePacket ) throws Exception {
			return new sbStandardAnswer( sbOperationObject.CommunicateStart, receivePacket );
		}
		
		@Override
		public sbStandardAnswer getValue( sbSignal signal ) throws Exception {
			return ( sbStandardAnswer ) super.getValue( signal );
		}
		
}
