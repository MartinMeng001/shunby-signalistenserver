/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbSetTimePeriodAnswer extends sbStandardAnswer {

    public sbSetTimePeriodAnswer(byte[] deviceResultBuffer) {
        super(sbCommandBase.sbOperationObject.SetTimePeriod, deviceResultBuffer);
    }

    @Override
	public boolean getSucceed() {
        return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0x01) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
    }
}
