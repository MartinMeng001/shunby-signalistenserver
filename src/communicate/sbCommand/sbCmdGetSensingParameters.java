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
public class sbCmdGetSensingParameters extends sbCommandBase {

    public sbCmdGetSensingParameters() {
        super(sbOperationObject.QuerySensingParameters);
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbSensingParametersEntry ret = new sbSensingParametersEntry(sbOperationObject.QuerySensingParameters, receivePacket);
        if (ret.getSucceed()) {
            ret.setStepNumber((ret.getDevBuffer()[4] & 0xFF));
            ret.setMainPhaseStep((ret.getDevBuffer()[5] & 0xFF));
            ret.setSubPhaseStep((ret.getDevBuffer()[6] & 0xFF));
            ret.setPhaseMinGreenTime1((ret.getDevBuffer()[7] & 0xFF));
            ret.setPhaseMaxGreenTime1((ret.getDevBuffer()[8] & 0xFF));
            ret.setPhaseMinGreenTime2((ret.getDevBuffer()[9] & 0xFF));
            ret.setPhaseMaxGreenTime2((ret.getDevBuffer()[10] & 0xFF));
            ret.setPhaseMinGreenTime3((ret.getDevBuffer()[11] & 0xFF));
            ret.setPhaseMaxGreenTime3((ret.getDevBuffer()[12] & 0xFF));
            ret.setPhaseMinGreenTime4((ret.getDevBuffer()[13] & 0xFF));
            ret.setPhaseMaxGreenTime4((ret.getDevBuffer()[14] & 0xFF));
            ret.setPhaseMinGreenTime5((ret.getDevBuffer()[15] & 0xFF));
            ret.setPhaseMaxGreenTime5((ret.getDevBuffer()[16] & 0xFF));
            ret.setPhaseMinGreenTime6((ret.getDevBuffer()[17] & 0xFF));
            ret.setPhaseMaxGreenTime6((ret.getDevBuffer()[18] & 0xFF));
            ret.setPhaseMinGreenTime7((ret.getDevBuffer()[19] & 0xFF));
            ret.setPhaseMaxGreenTime7((ret.getDevBuffer()[20] & 0xFF));
            ret.setPhaseMinGreenTime8((ret.getDevBuffer()[21] & 0xFF));
            ret.setPhaseMaxGreenTime8((ret.getDevBuffer()[22] & 0xFF));
            ret.setPhaseMinGreenTime9((ret.getDevBuffer()[23] & 0xFF));
            ret.setPhaseMaxGreenTime9((ret.getDevBuffer()[24] & 0xFF));
            ret.setPhaseMinGreenTime10((ret.getDevBuffer()[25] & 0xFF));
            ret.setPhaseMaxGreenTime10((ret.getDevBuffer()[26] & 0xFF));
            ret.setPhaseMinGreenTime11((ret.getDevBuffer()[27] & 0xFF));
            ret.setPhaseMaxGreenTime11((ret.getDevBuffer()[28] & 0xFF));
            ret.setPhaseMinGreenTime12((ret.getDevBuffer()[29] & 0xFF));
            ret.setPhaseMaxGreenTime12((ret.getDevBuffer()[30] & 0xFF));
            ret.setPhaseMinGreenTime13((ret.getDevBuffer()[31] & 0xFF));
            ret.setPhaseMaxGreenTime13((ret.getDevBuffer()[32] & 0xFF));
            ret.setPhaseMinGreenTime14((ret.getDevBuffer()[33] & 0xFF));
            ret.setPhaseMaxGreenTime14((ret.getDevBuffer()[34] & 0xFF));
            ret.setPhaseMinGreenTime15((ret.getDevBuffer()[35] & 0xFF));
            ret.setPhaseMaxGreenTime15((ret.getDevBuffer()[37] & 0xFF));
            ret.setPhaseMinGreenTime16((ret.getDevBuffer()[38] & 0xFF));
            ret.setPhaseMaxGreenTime16((ret.getDevBuffer()[39] & 0xFF));
            ret.setPhaseMinGreenTime17((ret.getDevBuffer()[40] & 0xFF));
            ret.setPhaseMaxGreenTime17((ret.getDevBuffer()[41] & 0xFF));
            ret.setPhaseMinGreenTime18((ret.getDevBuffer()[42] & 0xFF));
            ret.setPhaseMaxGreenTime18((ret.getDevBuffer()[43] & 0xFF));
            ret.setPhaseMinGreenTime19((ret.getDevBuffer()[44] & 0xFF));
            ret.setPhaseMaxGreenTime19((ret.getDevBuffer()[45] & 0xFF));
            ret.setPhaseMinGreenTime20((ret.getDevBuffer()[46] & 0xFF));
            ret.setPhaseMaxGreenTime20((ret.getDevBuffer()[47] & 0xFF));
            ret.setPhaseMinGreenTime21((ret.getDevBuffer()[48] & 0xFF));
            ret.setPhaseMaxGreenTime21((ret.getDevBuffer()[49] & 0xFF));
            ret.setPhaseMinGreenTime22((ret.getDevBuffer()[50] & 0xFF));
            ret.setPhaseMaxGreenTime22((ret.getDevBuffer()[51] & 0xFF));
            ret.setPhaseMinGreenTime23((ret.getDevBuffer()[52] & 0xFF));
            ret.setPhaseMaxGreenTime23((ret.getDevBuffer()[53] & 0xFF));
            ret.setPhaseMinGreenTime24((ret.getDevBuffer()[54] & 0xFF));
            ret.setPhaseMaxGreenTime24((ret.getDevBuffer()[55] & 0xFF));

        }
        return ret;
    }

    @Override
    public sbSensingParametersEntry getValue(sbSignal signal) throws Exception {
        return (sbSensingParametersEntry) super.getValue(signal);
    }
}
