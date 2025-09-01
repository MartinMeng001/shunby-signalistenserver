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
public class sbCmdSetSensingParameters extends sbCommandBase {

    public sbCmdSetSensingParameters() {
        super(sbCommandBase.sbOperationObject.SetSensingParameters);
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        sbSensingParametersEntry _Entry = (sbSensingParametersEntry) this.downloadEntry;

        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[54];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = (byte) _Entry.getStepNumber();
        ret[3] = (byte) _Entry.getMainPhaseStep();
        ret[4] = (byte) _Entry.getSubPhaseStep();
        ret[5] = (byte) _Entry.getPhaseMinGreenTime1();
        ret[6] = (byte) _Entry.getPhaseMaxGreenTime1();
        ret[7] = (byte) _Entry.getPhaseMinGreenTime2();
        ret[8] = (byte) _Entry.getPhaseMaxGreenTime2();
        ret[9] = (byte) _Entry.getPhaseMinGreenTime3();
        ret[10] = (byte) _Entry.getPhaseMaxGreenTime3();
        ret[11] = (byte) _Entry.getPhaseMinGreenTime4();
        ret[12] = (byte) _Entry.getPhaseMaxGreenTime4();
        ret[13] = (byte) _Entry.getPhaseMinGreenTime5();
        ret[14] = (byte) _Entry.getPhaseMaxGreenTime5();
        ret[15] = (byte) _Entry.getPhaseMinGreenTime6();
        ret[16] = (byte) _Entry.getPhaseMaxGreenTime6();
        ret[17] = (byte) _Entry.getPhaseMinGreenTime7();
        ret[18] = (byte) _Entry.getPhaseMaxGreenTime7();
        ret[19] = (byte) _Entry.getPhaseMinGreenTime8();
        ret[20] = (byte) _Entry.getPhaseMaxGreenTime8();
        ret[21] = (byte) _Entry.getPhaseMinGreenTime9();
        ret[22] = (byte) _Entry.getPhaseMaxGreenTime9();
        ret[23] = (byte) _Entry.getPhaseMinGreenTime10();
        ret[24] = (byte) _Entry.getPhaseMaxGreenTime10();
        ret[25] = (byte) _Entry.getPhaseMinGreenTime11();
        ret[26] = (byte) _Entry.getPhaseMaxGreenTime11();
        ret[27] = (byte) _Entry.getPhaseMinGreenTime12();
        ret[28] = (byte) _Entry.getPhaseMaxGreenTime12();
        ret[29] = (byte) _Entry.getPhaseMinGreenTime13();
        ret[30] = (byte) _Entry.getPhaseMaxGreenTime13();
        ret[31] = (byte) _Entry.getPhaseMinGreenTime14();
//        ret[32] = 11;
//        ret[33] = (byte) _Entry.getPhaseMaxGreenTime14();
//        ret[34] = (byte) _Entry.getPhaseMinGreenTime15();
//        ret[35] = (byte) _Entry.getPhaseMaxGreenTime15();
//        ret[36] = (byte) _Entry.getPhaseMinGreenTime16();
//        ret[37] = (byte) _Entry.getPhaseMaxGreenTime16();
//        ret[38] = (byte) _Entry.getPhaseMinGreenTime17();
//        ret[39] = (byte) _Entry.getPhaseMaxGreenTime17();
//        ret[40] = (byte) _Entry.getPhaseMinGreenTime18();
//        ret[41] = (byte) _Entry.getPhaseMaxGreenTime18();
//        ret[42] = (byte) _Entry.getPhaseMinGreenTime19();
//        ret[43] = (byte) _Entry.getPhaseMaxGreenTime19();
//        ret[44] = (byte) _Entry.getPhaseMinGreenTime20();
//        ret[45] = (byte) _Entry.getPhaseMaxGreenTime20();
//        ret[46] = (byte) _Entry.getPhaseMinGreenTime21();
//        ret[47] = (byte) _Entry.getPhaseMaxGreenTime21();
//        ret[48] = (byte) _Entry.getPhaseMinGreenTime22();
//        ret[49] = (byte) _Entry.getPhaseMaxGreenTime22();
//        ret[50] = (byte) _Entry.getPhaseMinGreenTime23();
//        ret[51] = (byte) _Entry.getPhaseMaxGreenTime23();
//        ret[52] = (byte) _Entry.getPhaseMinGreenTime24();
//        ret[53] = (byte) _Entry.getPhaseMaxGreenTime24();
//        ret[54] = getVerifyCode(ret);
        ret[32] = (byte)_Entry.getPhaseMaxGreenTime14();
        ret[33] = (byte)_Entry.getPhaseMinGreenTime15();
        ret[34] = (byte)_Entry.getPhaseMaxGreenTime15();
        ret[35] = (byte)_Entry.getPhaseMinGreenTime16();
        ret[36] = (byte)_Entry.getPhaseMaxGreenTime16();
        ret[37] = (byte)_Entry.getPhaseMinGreenTime17();
        ret[38] = (byte)_Entry.getPhaseMaxGreenTime17();
        ret[39] = (byte)_Entry.getPhaseMinGreenTime18();
        ret[40] = (byte)_Entry.getPhaseMaxGreenTime18();
        ret[41] = (byte)_Entry.getPhaseMinGreenTime19();
        ret[42] = (byte)_Entry.getPhaseMaxGreenTime19();
        ret[43] = (byte)_Entry.getPhaseMinGreenTime20();
        ret[44] = (byte)_Entry.getPhaseMaxGreenTime20();
        ret[45] = (byte)_Entry.getPhaseMinGreenTime21();
        ret[46] = (byte)_Entry.getPhaseMaxGreenTime21();
        ret[47] = (byte)_Entry.getPhaseMinGreenTime22();
        ret[48] = (byte)_Entry.getPhaseMaxGreenTime22();
        ret[49] = (byte)_Entry.getPhaseMinGreenTime23();
        ret[50] = (byte)_Entry.getPhaseMaxGreenTime23();
        ret[51] = (byte)_Entry.getPhaseMinGreenTime24();
        ret[52] = (byte)_Entry.getPhaseMaxGreenTime24();  
        ret[53] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbStandardAnswer BuildResult(byte[] receivePacket) throws Exception {
        return new sbStandardAnswer(sbCommandBase.sbOperationObject.SetSensingParameters, receivePacket);
    }

    @Override
    public sbStandardAnswer setValue(sbSignal signal, sbCommandEntry Entry) throws Exception {
        return (sbStandardAnswer) super.setValue(signal, Entry);
    }
}
