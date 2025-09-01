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
public class sbCmdGetOutputDetection extends sbCommandBase {

    public sbCmdGetOutputDetection() {
        super(sbOperationObject.GetOutputDetection);
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbOutputDetectionEntry ret = new sbOutputDetectionEntry(sbOperationObject.GetOutputDetection, receivePacket);
        if (ret.getSucceed()) {
            ret.East.RedLight.setCurrentStatus(ret.getDevBuffer()[4] & 0xFF);
            ret.East.YellowLight.setCurrentStatus(ret.getDevBuffer()[5] & 0xFF);
            ret.East.GreenLight.setCurrentStatus(ret.getDevBuffer()[6] & 0xFF); 
            
            ret.West.RedLight.setCurrentStatus(ret.getDevBuffer()[7] & 0xFF);
            ret.West.YellowLight.setCurrentStatus(ret.getDevBuffer()[8] & 0xFF);
            ret.West.GreenLight.setCurrentStatus(ret.getDevBuffer()[9] & 0xFF); 
            
            ret.South.RedLight.setCurrentStatus(ret.getDevBuffer()[10] & 0xFF);
            ret.South.YellowLight.setCurrentStatus(ret.getDevBuffer()[11] & 0xFF);
            ret.South.GreenLight.setCurrentStatus(ret.getDevBuffer()[12] & 0xFF); 
            
            ret.North.RedLight.setCurrentStatus(ret.getDevBuffer()[13] & 0xFF);
            ret.North.YellowLight.setCurrentStatus(ret.getDevBuffer()[14] & 0xFF);
            ret.North.GreenLight.setCurrentStatus(ret.getDevBuffer()[15] & 0xFF); 
         
        }
        return ret;
    }

    @Override
    public sbOutputDetectionEntry getValue(sbSignal signal) throws Exception {
        return (sbOutputDetectionEntry) super.getValue(signal);
    }
}
