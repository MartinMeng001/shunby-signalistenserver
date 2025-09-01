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
public class sbCmdStepInstruction  extends sbCommandBase {
        public sbCmdStepInstruction() {
        super(sbCommandBase.sbOperationObject.StepInstruction);
    }

    @Override
    protected sbStandardAnswer BuildResult(byte[] receivePacket) throws Exception {
        return new sbStandardAnswer(sbCommandBase.sbOperationObject.StepInstruction, receivePacket);
    }

    @Override
    public sbStandardAnswer getValue(sbSignal signal) throws Exception {
        return (sbStandardAnswer) super.getValue(signal);
    } 
}