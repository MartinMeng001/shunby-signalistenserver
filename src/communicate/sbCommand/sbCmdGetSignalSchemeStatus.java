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
public class sbCmdGetSignalSchemeStatus extends sbCommandBase {

    public sbCmdGetSignalSchemeStatus() {
        super(sbOperationObject.GetSignalSchemeStatus);
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbSchemeStatusEntry ret = new sbSchemeStatusEntry(sbCommandBase.sbOperationObject.GetSignalSchemeStatus, receivePacket);
        if (ret.getSucceed()) { 
            ret.setSchemeStatusMode(sbSchemeStatusEntry.SchemeStatusMode.IndexOf(ret.getDevBuffer()[4] & 0xff));
        }
        return ret;
    }

    @Override
    public sbSchemeStatusEntry getValue(sbSignal signal) throws Exception {
        return (sbSchemeStatusEntry) super.getValue(signal);
    }
}