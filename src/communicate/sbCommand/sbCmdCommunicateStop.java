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
public class sbCmdCommunicateStop extends sbCommandBase{
		
		public sbCmdCommunicateStop() {
				super( sbOperationObject.CommunicateStop );
		}
				
		@Override
		protected sbStandardAnswer BuildResult( byte[] receivePacket ) throws Exception {
				return new sbStandardAnswer( sbOperationObject.CommunicateStop, receivePacket );
		}
		
		@Override
		public sbStandardAnswer getValue( sbSignal signal ) throws Exception {
				return ( sbStandardAnswer ) super.getValue( signal );
		}
		
}
