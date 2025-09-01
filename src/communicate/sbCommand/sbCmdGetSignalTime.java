/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal;
import java.util.Calendar;

/**
 *
 * @author Liyan
 */
public class sbCmdGetSignalTime extends sbCommandBase {
		public sbCmdGetSignalTime() {
				super( sbOperationObject.GetSignalTime );
		}
				
		@Override
		protected sbCommandEntry BuildResult( byte[] receivePacket ) throws Exception {
				sbSignalTimeEntry ret = new sbSignalTimeEntry( sbOperationObject.GetSignalTime, receivePacket );
				if ( ret.getSucceed() ) {
						Calendar cal =  Calendar.getInstance();
						cal.set( 
								Integer.parseInt( "20" + sbCommunicateCore.GetHexString( ret.getDevBuffer()[4] ).trim() ),  
								Integer.parseInt( sbCommunicateCore.GetHexString( ret.getDevBuffer()[5] ).trim() )-1, 
								Integer.parseInt( sbCommunicateCore.GetHexString( ret.getDevBuffer()[6] ).trim() ), 
								Integer.parseInt( sbCommunicateCore.GetHexString( ret.getDevBuffer()[7] ).trim() ), 
								Integer.parseInt( sbCommunicateCore.GetHexString( ret.getDevBuffer()[8] ).trim() ), 
								Integer.parseInt( sbCommunicateCore.GetHexString( ret.getDevBuffer()[9] ).trim() ) 
						);
						ret.setSignalDateTime( cal.getTime() );
				}
				return ret;
		}
		
		@Override
		public sbSignalTimeEntry getValue( sbSignal signal ) throws Exception {
				return ( sbSignalTimeEntry ) super.getValue( signal );
		}
		
}
