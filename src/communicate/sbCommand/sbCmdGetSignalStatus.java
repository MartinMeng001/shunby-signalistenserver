/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal; 

/**
 *
 * @author Wanghb
 */
public class sbCmdGetSignalStatus extends sbCommandBase {

    public sbCmdGetSignalStatus() {
        super(sbCommandBase.sbOperationObject.GetSignalStatus);
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbSignalStatusEntry ret = new sbSignalStatusEntry(sbOperationObject.GetSignalStatus, receivePacket);
        if (ret.getSucceed()) { 
            ret.East.RedLight.setCurrentStatus(ret.getDevBuffer()[4] & 0xff);
            ret.East.YellowLight.setCurrentStatus(ret.getDevBuffer()[5] & 0xff);
            ret.East.GreenLight.setCurrentStatus(ret.getDevBuffer()[6] & 0xff); 
            
            ret.West.RedLight.setCurrentStatus(ret.getDevBuffer()[7] & 0xff);
            ret.West.YellowLight.setCurrentStatus(ret.getDevBuffer()[8] & 0xff);
            ret.West.GreenLight.setCurrentStatus(ret.getDevBuffer()[9] & 0xff); 
            
            ret.South.RedLight.setCurrentStatus(ret.getDevBuffer()[10] & 0xff);
            ret.South.YellowLight.setCurrentStatus(ret.getDevBuffer()[11] & 0xff);
            ret.South.GreenLight.setCurrentStatus(ret.getDevBuffer()[12] & 0xff); 
            
            ret.North.RedLight.setCurrentStatus(ret.getDevBuffer()[13] & 0xff);
            ret.North.YellowLight.setCurrentStatus(ret.getDevBuffer()[14] & 0xff);
            ret.North.GreenLight.setCurrentStatus(ret.getDevBuffer()[15] & 0xff);   
        }
        return ret;
    }

    @Override
    public sbSignalStatusEntry getValue(sbSignal signal) throws Exception {
        return (sbSignalStatusEntry) super.getValue(signal);
    }
}
