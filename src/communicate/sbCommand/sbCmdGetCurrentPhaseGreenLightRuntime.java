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
public class sbCmdGetCurrentPhaseGreenLightRuntime extends sbCommandBase {

    public sbCmdGetCurrentPhaseGreenLightRuntime() {
        super(sbOperationObject.GetCurrentPhaseGreenLightRuntime);
    }

    @Override
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        sbSchemeEntry _sbSchemeEntry = new sbSchemeEntry(sbOperationObject.GetCurrentPhaseGreenLightRuntime, receivePacket);

		System.out.println("sbCmdGetCurrentPhaseGreenLightRuntime BuildResult:");
		//System.out.print( "4G command convert: { " );
		for ( int i = 0 ; i < receivePacket.length; i++ )
		{
			String dhs = "00" + Integer.toHexString(((int)receivePacket[i] & 0xFF));
			System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
		}
		System.out.println(" } ");
               
        if (_sbSchemeEntry.getSucceed()) {
            _sbSchemeEntry.setPhaseNumber(_sbSchemeEntry.getDevBuffer()[4] & 0xFF);
            _sbSchemeEntry.setGreenTime(_sbSchemeEntry.getDevBuffer()[5] & 0xFF);
            _sbSchemeEntry.setGreenFlash(getFourByte(_sbSchemeEntry.getDevBuffer()[6], 1));
            _sbSchemeEntry.setYellowFlash(getFourByte(_sbSchemeEntry.getDevBuffer()[6], 0));
            _sbSchemeEntry.setYellowTime(getFourByte(_sbSchemeEntry.getDevBuffer()[7], 1));
            _sbSchemeEntry.setGreenTimeLeft(_sbSchemeEntry.getDevBuffer()[8] & 0xFF);
            //信号机状态
            int[] tmpEast = _sbSchemeEntry.convertHexToSix(_sbSchemeEntry.getDevBuffer()[9], _sbSchemeEntry.getDevBuffer()[10]);
            int[] tmpWest = _sbSchemeEntry.convertHexToSix(_sbSchemeEntry.getDevBuffer()[11], _sbSchemeEntry.getDevBuffer()[12]);
            int[] tmpSouth = _sbSchemeEntry.convertHexToSix(_sbSchemeEntry.getDevBuffer()[13], _sbSchemeEntry.getDevBuffer()[14]);
            int[] tmpNorth = _sbSchemeEntry.convertHexToSix(_sbSchemeEntry.getDevBuffer()[15], _sbSchemeEntry.getDevBuffer()[16]);
            int EastLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[16], 0);
            int WestLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[16], 1);
            int SouthLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[15], 0);
            int NorthLeft = getFourByte(_sbSchemeEntry.getDevBuffer()[15], 1);

//            _sbSchemeEntry.setEastStatus(_sbSchemeEntry.GetDirectionStatus(tmpEast, EastLeft));
//            _sbSchemeEntry.setWestStatus(_sbSchemeEntry.GetDirectionStatus(tmpWest, WestLeft));
//            _sbSchemeEntry.setSouthStatus(_sbSchemeEntry.GetDirectionStatus(tmpSouth, SouthLeft));
//            _sbSchemeEntry.setNorthStatus(_sbSchemeEntry.GetDirectionStatus(tmpNorth, NorthLeft));
            //改成 返回bool值的方法 
            //真实顺序   ：高位    直行  右转  非     备      人1   人2  低位
            //真实顺序   ：高位    直行  右转  非     备      人1   人2  低位
//          //改成 返回bool值的方法 
          _sbSchemeEntry.setEastStraight(_sbSchemeEntry.IsPass(tmpEast[5]));
          _sbSchemeEntry.setEastRight(_sbSchemeEntry.IsPass(tmpEast[4]));
          _sbSchemeEntry.setEastNonMotor(_sbSchemeEntry.IsPass(tmpEast[3]));
          _sbSchemeEntry.setEastAlternate(_sbSchemeEntry.IsPass(tmpEast[2]));
          _sbSchemeEntry.setEastSideWalk1(_sbSchemeEntry.IsPass(tmpEast[1]));
          _sbSchemeEntry.setEastSideWalk2(_sbSchemeEntry.IsPass(tmpEast[0]));
          _sbSchemeEntry.setEastLeft(_sbSchemeEntry.IsPass(EastLeft));
          _sbSchemeEntry.setEastStraight2(tmpEast[5]);
          _sbSchemeEntry.setEastRight2(tmpEast[4]);
          _sbSchemeEntry.setEastNonMotor2(tmpEast[3]);
          _sbSchemeEntry.setEastAlternate2(tmpEast[2]);
          _sbSchemeEntry.setEastSideWalk1_2(tmpEast[1]);
          _sbSchemeEntry.setEastSideWalk2_2(tmpEast[0]);
          _sbSchemeEntry.setEastLeft2(EastLeft);
           
          _sbSchemeEntry.setWestStraight(_sbSchemeEntry.IsPass(tmpWest[5]));
          _sbSchemeEntry.setWestRight(_sbSchemeEntry.IsPass(tmpWest[4]));
          _sbSchemeEntry.setWestNonMotor(_sbSchemeEntry.IsPass(tmpWest[3]));
          _sbSchemeEntry.setWestAlternate(_sbSchemeEntry.IsPass(tmpWest[2]));
          _sbSchemeEntry.setWestSideWalk1(_sbSchemeEntry.IsPass(tmpWest[1]));
          _sbSchemeEntry.setWestSideWalk2(_sbSchemeEntry.IsPass(tmpWest[0]));
          _sbSchemeEntry.setWestLeft(_sbSchemeEntry.IsPass(WestLeft));
          _sbSchemeEntry.setWestStraight2(tmpWest[5]);
          _sbSchemeEntry.setWestRight2(tmpWest[4]);
          _sbSchemeEntry.setWestNonMotor2(tmpWest[3]);
          _sbSchemeEntry.setWestAlternate2(tmpWest[2]);
          _sbSchemeEntry.setWestSideWalk1_2(tmpWest[1]);
          _sbSchemeEntry.setWestSideWalk2_2(tmpWest[0]);
          _sbSchemeEntry.setWestLeft2(WestLeft);          
           
          _sbSchemeEntry.setSouthStraight(_sbSchemeEntry.IsPass(tmpSouth[5]));
          _sbSchemeEntry.setSouthRight(_sbSchemeEntry.IsPass(tmpSouth[4]));
          _sbSchemeEntry.setSouthNonMotor(_sbSchemeEntry.IsPass(tmpSouth[3]));
          _sbSchemeEntry.setSouthAlternate(_sbSchemeEntry.IsPass(tmpSouth[2]));
          _sbSchemeEntry.setSouthSideWalk1(_sbSchemeEntry.IsPass(tmpSouth[1]));
          _sbSchemeEntry.setSouthSideWalk2(_sbSchemeEntry.IsPass(tmpSouth[0]));
          _sbSchemeEntry.setSouthLeft(_sbSchemeEntry.IsPass(SouthLeft));
          _sbSchemeEntry.setSouthStraight2(tmpSouth[5]);
          _sbSchemeEntry.setSouthRight2(tmpSouth[4]);
          _sbSchemeEntry.setSouthNonMotor2(tmpSouth[3]);
          _sbSchemeEntry.setSouthAlternate2(tmpSouth[2]);
          _sbSchemeEntry.setSouthSideWalk1_2(tmpSouth[1]);
          _sbSchemeEntry.setSouthSideWalk2_2(tmpSouth[0]);
          _sbSchemeEntry.setSouthLeft2(SouthLeft);  
          
          _sbSchemeEntry.setNorthStraight(_sbSchemeEntry.IsPass(tmpNorth[5]));
          _sbSchemeEntry.setNorthRight(_sbSchemeEntry.IsPass(tmpNorth[4]));
          _sbSchemeEntry.setNorthNonMotor(_sbSchemeEntry.IsPass(tmpNorth[3]));
          _sbSchemeEntry.setNorthAlternate(_sbSchemeEntry.IsPass(tmpNorth[2]));
          _sbSchemeEntry.setNorthSideWalk1(_sbSchemeEntry.IsPass(tmpNorth[1]));
          _sbSchemeEntry.setNorthSideWalk2(_sbSchemeEntry.IsPass(tmpNorth[0]));
          _sbSchemeEntry.setNorthLeft(_sbSchemeEntry.IsPass(NorthLeft));
          _sbSchemeEntry.setNorthStraight2(tmpNorth[5]);
          _sbSchemeEntry.setNorthRight2(tmpNorth[4]);
          _sbSchemeEntry.setNorthNonMotor2(tmpNorth[3]);
          _sbSchemeEntry.setNorthAlternate2(tmpNorth[2]);
          _sbSchemeEntry.setNorthSideWalk1_2(tmpNorth[1]);
          _sbSchemeEntry.setNorthSideWalk2_2(tmpNorth[0]);
          _sbSchemeEntry.setNorthLeft2(NorthLeft);            

        }
        return _sbSchemeEntry;
    }

    @Override
    public sbSchemeEntry getValue(sbSignal signal) throws Exception {
        return (sbSchemeEntry) super.getValue(signal);
    }
}