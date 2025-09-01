/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.sbCommand.sbCommandBase.sbOperationObject;

/**
 *
 * @author Wanghb
 */
public class sbUnforcingInstructionAnswer extends sbStandardAnswer {

    public sbUnforcingInstructionAnswer(byte[] deviceResultBuffer) {
        super(sbOperationObject.UnforcingInstruction, deviceResultBuffer);
    }

    public boolean IsNoneUnforcingCommand() {
        return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0xFF) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
    }

    @Override
    public boolean getSucceed() {
        return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0x05) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
    }
}
