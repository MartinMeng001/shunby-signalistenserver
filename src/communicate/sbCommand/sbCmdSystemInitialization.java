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
public class sbCmdSystemInitialization extends sbCommandBase{

		public sbCmdSystemInitialization() {
				super( sbOperationObject.SystemInitialization );
		}


		@Override
		protected sbStandardAnswer BuildResult( byte[] receivePacket ) throws Exception {
				return new sbStandardAnswer( sbOperationObject.SystemInitialization, receivePacket );
		}

		@Override
		public sbStandardAnswer getValue( sbSignal signal ) throws Exception {
				return ( sbStandardAnswer ) super.getValue( signal );
		}
}
