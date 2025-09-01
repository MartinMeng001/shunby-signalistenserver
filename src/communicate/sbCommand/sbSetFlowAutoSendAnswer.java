/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbSetFlowAutoSendAnswer extends sbStandardAnswer {

    public sbSetFlowAutoSendAnswer(byte[] deviceResultBuffer) {
        super(sbCommandBase.sbOperationObject.SetFlowAutoSend, deviceResultBuffer);
    }

    @Override
	public boolean getSucceed() {
        return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0xFF) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
    }
}
