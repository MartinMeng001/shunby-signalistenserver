/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbSetSignalStatusAnswer extends sbStandardAnswer {

    public sbSetSignalStatusAnswer(byte[] deviceResultBuffer) {
        super(sbCommandBase.sbOperationObject.SetSignalStatus, deviceResultBuffer);
    }

    @Override
    public boolean getSucceed() {
        return ((devBuffer != null) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
    }
}
