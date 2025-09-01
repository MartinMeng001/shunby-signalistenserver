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
public class sbCmdResetSignal extends sbCommandBase {

    public sbCmdResetSignal() {
        super(sbOperationObject.ResetSignal);
    }

    @Override
    protected sbStandardAnswer BuildResult(byte[] receivePacket) throws Exception {
        return new sbStandardAnswer(sbOperationObject.ResetSignal, receivePacket);
    }

    @Override
    public sbStandardAnswer getValue(sbSignal signal) throws Exception {
        return (sbStandardAnswer) super.getValue(signal);
    }
}
