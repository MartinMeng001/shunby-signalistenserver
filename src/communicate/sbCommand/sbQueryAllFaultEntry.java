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
public class sbQueryAllFaultEntry extends sbCommandEntry {
     public sbQueryAllFaultEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }
       public Vector<sbQueryAFaultEntry>  QueryAllFaultEntry  = new Vector<sbQueryAFaultEntry>();
	
     public boolean IsNoFaultCommand() {
        return (devBuffer.length==0 );
    }  
}
