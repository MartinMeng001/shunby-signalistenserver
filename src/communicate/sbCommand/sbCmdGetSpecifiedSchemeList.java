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
public class sbCmdGetSpecifiedSchemeList extends sbCommandBase {

    private int SchemeNo;

    public sbCmdGetSpecifiedSchemeList(int _SchemeNo) {
        super(sbOperationObject.GetSpecifiedSchemeList);
        SchemeNo = _SchemeNo;
    }

    @Override
    protected byte[] BuildCommandPackage() throws Exception {

        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[4];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = (byte) SchemeNo;
        ret[3] = getVerifyCode(ret);

        return ret;
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbSchemeListEntry ret = new sbSchemeListEntry(sbOperationObject.GetSpecifiedSchemeList, receivePacket);

        if (ret.getSucceed()) {
            int count = (ret.getDevBuffer().length - 3 - 2) / 19;
            int startbyte = 4;
            for (int i = 0; i < count; i++) {
                sbSchemeEntry _sbSchemeEntry = new sbSchemeEntry(sbOperationObject.GetCurrentSchemeList, receivePacket);
                _sbSchemeEntry.setSchemeNo(ret.getDevBuffer()[startbyte] & 0xFF);
                _sbSchemeEntry.setPhaseCount(ret.getDevBuffer()[startbyte + 1] & 0xFF);
                _sbSchemeEntry.setPhaseNumber(ret.getDevBuffer()[startbyte + 2] & 0xFF);
                _sbSchemeEntry.setGreenTime(ret.getDevBuffer()[startbyte + 3] & 0xFF);
                _sbSchemeEntry.setGreenFlash(getFourByte(ret.getDevBuffer()[startbyte + 4], 1));
                _sbSchemeEntry.setYellowFlash(getFourByte(ret.getDevBuffer()[startbyte + 4], 0));
                _sbSchemeEntry.setYellowTime(getFourByte(ret.getDevBuffer()[startbyte + 5], 1));
                _sbSchemeEntry.setRedToYellowTime(getFourByte(ret.getDevBuffer()[startbyte + 5], 0));
                _sbSchemeEntry.setPedestrianGreenFlashTime(getFourByte(ret.getDevBuffer()[startbyte + 6], 1));
                _sbSchemeEntry.setBeforeEndTime(getFourByte(ret.getDevBuffer()[startbyte + 6], 0));

                //信号机状态
                int[] tmpEast = _sbSchemeEntry.convertHexToSix(ret.getDevBuffer()[startbyte + 7], ret.getDevBuffer()[startbyte + 8]);
                int[] tmpWest = _sbSchemeEntry.convertHexToSix(ret.getDevBuffer()[startbyte + 9], ret.getDevBuffer()[startbyte + 10]);
                int[] tmpSouth = _sbSchemeEntry.convertHexToSix(ret.getDevBuffer()[startbyte + 11], ret.getDevBuffer()[startbyte + 12]);
                int[] tmpNorth = _sbSchemeEntry.convertHexToSix(ret.getDevBuffer()[startbyte + 13], ret.getDevBuffer()[startbyte + 14]);
                int EastLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[startbyte+16], 0);
                int WestLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[startbyte+16], 1);
                int SouthLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[startbyte+15], 0);
                int NorthLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[startbyte+15], 1);
//
//                _sbSchemeEntry.setEastStatus(_sbSchemeEntry.GetDirectionStatus(tmpEast, EastLeft));
//                _sbSchemeEntry.setWestStatus(_sbSchemeEntry.GetDirectionStatus(tmpWest, WestLeft));
//                _sbSchemeEntry.setSouthStatus(_sbSchemeEntry.GetDirectionStatus(tmpSouth, SouthLeft));
//                _sbSchemeEntry.setNorthStatus(_sbSchemeEntry.GetDirectionStatus(tmpNorth, NorthLeft));
                

                //真实顺序   ：高位    直行  右转  非     备      人1   人2  低位
//              //改成 返回bool值的方法 
              _sbSchemeEntry.setEastStraight(_sbSchemeEntry.IsPass(tmpEast[5]));
              _sbSchemeEntry.setEastRight(_sbSchemeEntry.IsPass(tmpEast[4]));
              _sbSchemeEntry.setEastNonMotor(_sbSchemeEntry.IsPass(tmpEast[3]));
              _sbSchemeEntry.setEastAlternate(_sbSchemeEntry.IsPass(tmpEast[2]));
              _sbSchemeEntry.setEastSideWalk1(_sbSchemeEntry.IsPass(tmpEast[1]));
              _sbSchemeEntry.setEastSideWalk2(_sbSchemeEntry.IsPass(tmpEast[0]));
              _sbSchemeEntry.setEastLeft(_sbSchemeEntry.IsPass(EastLeft));
               
              _sbSchemeEntry.setWestStraight(_sbSchemeEntry.IsPass(tmpWest[5]));
              _sbSchemeEntry.setWestRight(_sbSchemeEntry.IsPass(tmpWest[4]));
              _sbSchemeEntry.setWestNonMotor(_sbSchemeEntry.IsPass(tmpWest[3]));
              _sbSchemeEntry.setWestAlternate(_sbSchemeEntry.IsPass(tmpWest[2]));
              _sbSchemeEntry.setWestSideWalk1(_sbSchemeEntry.IsPass(tmpWest[1]));
              _sbSchemeEntry.setWestSideWalk2(_sbSchemeEntry.IsPass(tmpWest[0]));
              _sbSchemeEntry.setWestLeft(_sbSchemeEntry.IsPass(WestLeft));
               
              _sbSchemeEntry.setSouthStraight(_sbSchemeEntry.IsPass(tmpSouth[5]));
              _sbSchemeEntry.setSouthRight(_sbSchemeEntry.IsPass(tmpSouth[4]));
              _sbSchemeEntry.setSouthNonMotor(_sbSchemeEntry.IsPass(tmpSouth[3]));
              _sbSchemeEntry.setSouthAlternate(_sbSchemeEntry.IsPass(tmpSouth[2]));
              _sbSchemeEntry.setSouthSideWalk1(_sbSchemeEntry.IsPass(tmpSouth[1]));
              _sbSchemeEntry.setSouthSideWalk2(_sbSchemeEntry.IsPass(tmpSouth[0]));
              _sbSchemeEntry.setSouthLeft(_sbSchemeEntry.IsPass(SouthLeft));
              
              _sbSchemeEntry.setNorthStraight(_sbSchemeEntry.IsPass(tmpNorth[5]));
              _sbSchemeEntry.setNorthRight(_sbSchemeEntry.IsPass(tmpNorth[4]));
              _sbSchemeEntry.setNorthNonMotor(_sbSchemeEntry.IsPass(tmpNorth[3]));
              _sbSchemeEntry.setNorthAlternate(_sbSchemeEntry.IsPass(tmpNorth[2]));
              _sbSchemeEntry.setNorthSideWalk1(_sbSchemeEntry.IsPass(tmpNorth[1]));
              _sbSchemeEntry.setNorthSideWalk2(_sbSchemeEntry.IsPass(tmpNorth[0]));
              _sbSchemeEntry.setNorthLeft(_sbSchemeEntry.IsPass(NorthLeft));
              
              _sbSchemeEntry.setEastStraight2(tmpEast[5]&0xFF);
              _sbSchemeEntry.setEastRight2(tmpEast[4]&0xFF);
              _sbSchemeEntry.setEastNonMotor2(tmpEast[3]&0xFF);
              _sbSchemeEntry.setEastAlternate2(tmpEast[2]&0xFF);
              _sbSchemeEntry.setEastSideWalk1_2(tmpEast[1]&0xFF);
              _sbSchemeEntry.setEastSideWalk2_2(tmpEast[0]&0xFF);
              _sbSchemeEntry.setEastLeft2(EastLeft&0xFF);
               
              _sbSchemeEntry.setWestStraight2(tmpWest[5]&0xFF);
              _sbSchemeEntry.setWestRight2(tmpWest[4]&0xFF);
              _sbSchemeEntry.setWestNonMotor2(tmpWest[3]&0xFF);
              _sbSchemeEntry.setWestAlternate2(tmpWest[2]&0xFF);
              _sbSchemeEntry.setWestSideWalk1_2(tmpWest[1]&0xFF);
              _sbSchemeEntry.setWestSideWalk2_2(tmpWest[0]&0xFF);
              _sbSchemeEntry.setWestLeft2(WestLeft&0xFF);
               
              _sbSchemeEntry.setSouthStraight2(tmpSouth[5]&0xFF);
              _sbSchemeEntry.setSouthRight2(tmpSouth[4]&0xFF);
              _sbSchemeEntry.setSouthNonMotor2(tmpSouth[3]&0xFF);
              _sbSchemeEntry.setSouthAlternate2(tmpSouth[2]&0xFF);
              _sbSchemeEntry.setSouthSideWalk1_2(tmpSouth[1]&0xFF);
              _sbSchemeEntry.setSouthSideWalk2_2(tmpSouth[0]&0xFF);
              _sbSchemeEntry.setSouthLeft2(SouthLeft&0xFF);
              
              _sbSchemeEntry.setNorthStraight2(tmpNorth[5]&0xFF);
              _sbSchemeEntry.setNorthRight2(tmpNorth[4]&0xFF);
              _sbSchemeEntry.setNorthNonMotor2(tmpNorth[3]&0xFF);
              _sbSchemeEntry.setNorthAlternate2(tmpNorth[2]&0xFF);
              _sbSchemeEntry.setNorthSideWalk1_2(tmpNorth[1]&0xFF);
              _sbSchemeEntry.setNorthSideWalk2_2(tmpNorth[0]&0xFF);
              _sbSchemeEntry.setNorthLeft2(NorthLeft&0xFF);
              
              
                ret.SchemeListEntry.add(_sbSchemeEntry);
                startbyte = startbyte + 19;
            }
        }
        return ret;
    }

    @Override
    public sbSchemeListEntry getValue(sbSignal signal) throws Exception {
        return (sbSchemeListEntry) super.getValue(signal);
    }
}