/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.sbCommand.sbSignalControlModeEntry.ControlMode;
import communicate.smpCommunicate.sbSignal;

/**
 *
 * @author Wanghb
 */
public class sbCmdGetSignalControlMode extends sbCommandBase {

    public sbCmdGetSignalControlMode() {
        super(sbOperationObject.GetSignalControlMode);
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbSignalControlModeEntry ret = new sbSignalControlModeEntry(sbCommandBase.sbOperationObject.GetSignalControlMode, receivePacket);
        if (ret.getSucceed()) {
            ret.setControlMode(ControlMode.IndexOf(ret.getDevBuffer()[4] & 0xff));
        }
        return ret;
    }

    @Override
    public sbSignalControlModeEntry getValue(sbSignal signal) throws Exception {
        return (sbSignalControlModeEntry) super.getValue(signal);
    }
}