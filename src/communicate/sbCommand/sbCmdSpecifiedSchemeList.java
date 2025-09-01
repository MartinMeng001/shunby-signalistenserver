/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal;

/**
 *
 * @author Wangh
 */
public class sbCmdSpecifiedSchemeList extends sbCommandBase {

    public sbCmdSpecifiedSchemeList() {
        super(sbOperationObject.SetSpecifiedSchemeList);
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        sbSchemeListEntry _EntryList = (sbSchemeListEntry) this.downloadEntry;

        int count = _EntryList.SchemeListEntry.size() * 14 + 6;
        byte[] ret = new byte[count];
        if (_EntryList.SchemeListEntry.size() > 0) {

            // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
            ret[0] = 0x00;
            ret[1] = (byte) this.getOperationObject().getIndex();
            ret[2] = (byte) _EntryList.SchemeListEntry.get(0).getSchemeNo();//方案号
            ret[3] = (byte) _EntryList.SchemeListEntry.get(0).getPhaseCount();//相位总数
            ret[4] = (byte) _EntryList.SchemeListEntry.get(0).getPhaseNumber(); //相位号

            int startbyte = 5;
            for (int i = 0; i < _EntryList.SchemeListEntry.size(); i++) {
                sbSchemeEntry _Entry = _EntryList.SchemeListEntry.get(i);
                ret[startbyte] = (byte) _Entry.getGreenTime();
                ret[startbyte + 1] = MergerDecimalToByte(_Entry.getGreenFlash(), _Entry.getYellowFlash());
                ret[startbyte + 2] = MergerDecimalToByte(_Entry.getYellowTime(), _Entry.getRedToYellowTime());
                ret[startbyte + 3] = MergerDecimalToByte(_Entry.getPedestrianGreenFlashTime(), _Entry.getBeforeEndTime());

                //字符串顺序 ： 掉头（0）、左转、直行、人行1、非机动车、右转、0、0 
                //数组默认顺序：直行，右转，非机动，  备用，      人行1， 人行2  
                //真实顺序   ：      人2   人1   备用         非机动车    右转          直行 
                //int tmpEast = _Entry.convertSixToDecimal(_Entry.getEastStraight(), _Entry.getEastRight(), _Entry.getEastNonMotor(), _Entry.getEastAlternate(), _Entry.getEastSideWalk1(), _Entry.getEastSideWalk2());
                //int tmpEast = _Entry.convertSixToDecimal(_Entry.getEastSideWalk2(), _Entry.getEastSideWalk1(), _Entry.getEastAlternate(), _Entry.getEastNonMotor(), _Entry.getEastRight(), _Entry.getEastStraight());
                int tmpEast= _Entry.convertSixToDecimal2(0, _Entry.getEastSideWalk1_2(), _Entry.getEastAlternate2(), _Entry.getEastNonMotor2(), _Entry.getEastRight2(), _Entry.getEastStraight2());
                //  int tmpEast = _Entry.convertSixToDecimal(_Entry.getEastStatus());
                ret[startbyte + 4] = intToByteArray(tmpEast, 2)[1];
                ret[startbyte + 5] = intToByteArray(tmpEast, 2)[0];

                //int tmpWest = _Entry.convertSixToDecimal(_Entry.getWestSideWalk2(), _Entry.getWestSideWalk1(), _Entry.getWestAlternate(), _Entry.getWestNonMotor(), _Entry.getWestRight(), _Entry.getWestStraight());
                int tmpWest = _Entry.convertSixToDecimal2(0, _Entry.getWestSideWalk1_2(), _Entry.getWestAlternate2(), _Entry.getWestNonMotor2(), _Entry.getWestRight2(), _Entry.getWestStraight2());
                ret[startbyte + 6] = intToByteArray(tmpWest, 2)[1];
                ret[startbyte + 7] = intToByteArray(tmpWest, 2)[0];
                //int tmpSouth = _Entry.convertSixToDecimal(_Entry.getSouthSideWalk2(), _Entry.getSouthSideWalk1(), _Entry.getSouthAlternate(), _Entry.getSouthNonMotor(), _Entry.getSouthRight(), _Entry.getSouthStraight());
                int tmpSouth = _Entry.convertSixToDecimal2(0, _Entry.getSouthSideWalk1_2(), _Entry.getSouthAlternate2(), _Entry.getSouthNonMotor2(), _Entry.getSouthRight2(), _Entry.getSouthStraight2());
                ret[startbyte + 8] = intToByteArray(tmpSouth, 2)[1];
                ret[startbyte + 9] = intToByteArray(tmpSouth, 2)[0];

                //int tmpNorth = _Entry.convertSixToDecimal(_Entry.getNorthSideWalk2(), _Entry.getNorthSideWalk1(), _Entry.getNorthAlternate(), _Entry.getNorthNonMotor(), _Entry.getNorthRight(), _Entry.getNorthStraight());
                int tmpNorth = _Entry.convertSixToDecimal2(0, _Entry.getNorthSideWalk1_2(), _Entry.getNorthAlternate2(), _Entry.getNorthNonMotor2(), _Entry.getNorthRight2(), _Entry.getNorthStraight2());
                ret[startbyte + 10] = intToByteArray(tmpNorth, 2)[1];
                ret[startbyte + 11] = intToByteArray(tmpNorth, 2)[0];

                ret[startbyte + 12] = MergerDecimalToByte(_Entry.GetLeftValue(_Entry.getNorthLeft2()), _Entry.GetLeftValue(_Entry.getSouthLeft2()));
                ret[startbyte + 13] = MergerDecimalToByte(_Entry.GetLeftValue(_Entry.getWestLeft2()), _Entry.GetLeftValue(_Entry.getEastLeft2()));
                startbyte = startbyte + 14;
            }

            ret[startbyte] = getVerifyCode(ret);
        }
        return ret;
    }

    @Override
    protected sbStandardAnswer BuildResult(byte[] receivePacket) throws Exception {
        return new sbStandardAnswer(sbOperationObject.SetSpecifiedSchemeList, receivePacket);
    }

    @Override
    public sbStandardAnswer setValue(sbSignal signal, sbCommandEntry Entry) throws Exception {
        return (sbStandardAnswer) super.setValue(signal, Entry);
    }
}
