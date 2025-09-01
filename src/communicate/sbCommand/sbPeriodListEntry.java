/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;
  
import java.util.Vector;

/**
 *
 * @author Wanghb
 */
public class sbPeriodListEntry extends sbCommandEntry{
 
        public sbPeriodListEntry( sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer ) {
                        super( Command, deviceResultBuffer );
        } 
        public Vector<sbPeriodEntry> PeriodEntryList = new Vector<sbPeriodEntry>();
	 
        @Override
        public boolean getSucceed() {
                        return ( devBuffer != null );
        }
       
}
