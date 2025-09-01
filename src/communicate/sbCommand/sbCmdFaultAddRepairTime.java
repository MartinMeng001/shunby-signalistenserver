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
public class sbCmdFaultAddRepairTime extends sbCommandBase {

    public sbCmdFaultAddRepairTime() {
        super(sbCommandBase.sbOperationObject.FaultAddRepairTime);
    }

    @Override
    protected sbStandardAnswer BuildResult(byte[] receivePacket) throws Exception {
        return new sbStandardAnswer(sbCommandBase.sbOperationObject.FaultAddRepairTime, receivePacket);
    }

    @Override
    public sbStandardAnswer getValue(sbSignal signal) throws Exception {
        return (sbStandardAnswer) super.getValue(signal);
    }
}
