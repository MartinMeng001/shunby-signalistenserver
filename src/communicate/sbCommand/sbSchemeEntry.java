/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbSchemeEntry extends sbCommandEntry {

    public sbSchemeEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbSchemeEntry() {
        super(sbCommandBase.sbOperationObject.SetSpecifiedSchemeList, null);
    }
    private int SchemeNo;
    private int PhaseCount;
    private int PhaseNumber;
    private int GreenTime;
    private int GreenFlash;
    private int YellowFlash;
    private int YellowTime;
    private int RedToYellowTime;
    private int PedestrianGreenFlashTime;
    private int BeforeEndTime;
    private int SignalStatus;
    private int GreenTimeLeft;
    private String EastStatus;
    private String SouthStatus;
    private String WestStatus;
    private String NorthStatus;
    //private int vEastStraight;
    private boolean EastStraight; //东直行
    //private int vEastRight;
    private boolean EastRight;     //东右转
    //private int vEastNonMotor;
    private boolean EastNonMotor; //东 非机动车
    //private int vEastAlternate;
    private boolean EastAlternate;//东备用
    //private int vEastSideWalk1;
    private boolean EastSideWalk1;//东人行1
    //private int vEastSideWalk2;
    private boolean EastSideWalk2;//东人行2
    //private int vEastLeft;
    /*
     *  0 = 红灯，1=绿灯，2=黄闪，3=灭灯、红闪，4-绿闪，5-黄灯
     */
    private int vEastStraight;
    private int vEastRight;
    private int vEastNonMotor;
    private int vEastAlternate;
    private int vEastSideWalk1;
    private int vEastSideWalk2;
    private int vEastLeft;
    private boolean EastLeft;   //东左转
    private boolean WestStraight; //西直行
    private boolean WestRight;     //西右转
    private boolean WestNonMotor; //西 非机动车
    private boolean WestAlternate;//西备用
    private boolean WestSideWalk1;//西人行1
    private boolean WestSideWalk2;//西人行2
    private boolean WestLeft;   //西左转
    private int vWestStraight;
    private int vWestRight;
    private int vWestNonMotor;
    private int vWestAlternate;
    private int vWestSideWalk1;
    private int vWestSideWalk2;
    private int vWestLeft;
    private boolean SouthStraight; //南直行
    private boolean SouthRight;     //南右转
    private boolean SouthNonMotor; //南 非机动车
    private boolean SouthAlternate;//南备用
    private boolean SouthSideWalk1;//南人行1
    private boolean SouthSideWalk2;//南人行2
    private boolean SouthLeft;   //南左转
    private int vSouthStraight;
    private int vSouthRight;
    private int vSouthNonMotor;
    private int vSouthAlternate;
    private int vSouthSideWalk1;
    private int vSouthSideWalk2;
    private int vSouthLeft;
    private boolean NorthStraight; //北直行
    private boolean NorthRight;     //北右转
    private boolean NorthNonMotor; //北 非机动车
    private boolean NorthAlternate;//北备用
    private boolean NorthSideWalk1;//北人行1
    private boolean NorthSideWalk2;//北人行2
    private boolean NorthLeft;   //北左转
    private int vNorthStraight;
    private int vNorthRight;
    private int vNorthNonMotor;
    private int vNorthAlternate;
    private int vNorthSideWalk1;
    private int vNorthSideWalk2;
    private int vNorthLeft;
    public boolean getEastStraight() {return EastStraight;}
    public int getEastStraight2() {if(vEastStraight==4)return 1; else if(vEastStraight==5) return 2; else return vEastStraight;}

    public void setEastStraight(boolean EastStraight) {this.EastStraight = EastStraight;}
    public void setEastStraight2(int iEastStraight) {this.vEastStraight = iEastStraight;}

    public boolean getEastRight() {return EastRight;}
    public int getEastRight2() { if(vEastRight==4)return 1; else if(vEastRight==5) return 2; else return vEastRight;}

    public void setEastRight(boolean EastRight) {this.EastRight = EastRight;}
    public void setEastRight2(int iEastRight) {this.vEastRight = iEastRight;}

    public boolean getEastNonMotor() {return EastNonMotor;}
    public int getEastNonMotor2() {if(vEastNonMotor==4)return 1; else if(vEastNonMotor==5) return 2; else return vEastNonMotor;}

    public void setEastNonMotor(boolean EastNonMotor) {this.EastNonMotor = EastNonMotor;}
    public void setEastNonMotor2(int iEastNonMotor) {this.vEastNonMotor = iEastNonMotor;}

    public boolean getEastAlternate() {return EastAlternate;}
    public int getEastAlternate2() {if(vEastAlternate==4)return 1; else if(vEastAlternate==5) return 2; else return vEastAlternate;}

    public void setEastAlternate(boolean EastAlternate) {this.EastAlternate = EastAlternate;}
    public void setEastAlternate2(int iEastAlternate) {this.vEastAlternate = iEastAlternate;}

    public boolean getEastSideWalk1() {return EastSideWalk1;}
    public int getEastSideWalk1_2() {if(vEastSideWalk1==4)return 1; else if(vEastSideWalk1==5) return 2; else return vEastSideWalk1;}

    public void setEastSideWalk1(boolean EastSideWalk1) {this.EastSideWalk1 = EastSideWalk1;}
    public void setEastSideWalk1_2(int iEastSideWalk1) {this.vEastSideWalk1 = iEastSideWalk1;}

    public boolean getEastSideWalk2() {return EastSideWalk2;}
    public int getEastSideWalk2_2() {if(vEastSideWalk2==4)return 1; else if(vEastSideWalk2==5) return 2; else return vEastSideWalk2;}

    public void setEastSideWalk2(boolean EastSideWalk2) {this.EastSideWalk2 = EastSideWalk2;}
    public void setEastSideWalk2_2(int iEastSideWalk2) {this.vEastSideWalk2 = iEastSideWalk2;}

    public boolean getEastLeft() {return EastLeft;}
    public int getEastLeft2() {if(vEastLeft==4)return 1; else if(vEastLeft==5) return 2; else return vEastLeft;}

    public void setEastLeft(boolean EastLeft) {this.EastLeft = EastLeft;}
    public void setEastLeft2(int iEastLeft) {this.vEastLeft = iEastLeft;}

    public boolean getWestStraight() {return WestStraight;}
    public int getWestStraight2() {if(vWestStraight==4)return 1; else if(vWestStraight==5) return 2; else return vWestStraight;}

    public void setWestStraight(boolean WestStraight) {this.WestStraight = WestStraight;}
    public void setWestStraight2(int iWestStraight) {this.vWestStraight = iWestStraight;}

    public boolean getWestRight() {return WestRight;}
    public int getWestRight2() {if(vWestRight==4)return 1; else if(vWestRight==5) return 2; else return vWestRight;}

    public void setWestRight(boolean WestRight) {this.WestRight = WestRight;}
    public void setWestRight2(int iWestRight) {this.vWestRight = iWestRight;}

    public boolean getWestNonMotor() {return WestNonMotor;}
    public int getWestNonMotor2() {if(vWestNonMotor==4)return 1; else if(vWestNonMotor==5) return 2; else return vWestNonMotor;}

    public void setWestNonMotor(boolean WestNonMotor) {this.WestNonMotor = WestNonMotor;}
    public void setWestNonMotor2(int iWestNonMotor) {this.vWestNonMotor = iWestNonMotor;}

    public boolean getWestAlternate() {return WestAlternate;}
    public int getWestAlternate2() {if(vWestAlternate==4)return 1; else if(vWestAlternate==5) return 2; else return vWestAlternate;}

    public void setWestAlternate(boolean WestAlternate) {this.WestAlternate = WestAlternate;}
    public void setWestAlternate2(int iWestAlternate) {this.vWestAlternate = iWestAlternate;}

    public boolean getWestSideWalk1() {return WestSideWalk1;}
    public int getWestSideWalk1_2() {if(vWestSideWalk1==4)return 1; else if(vWestSideWalk1==5) return 2; else return vWestSideWalk1;}

    public void setWestSideWalk1(boolean WestSideWalk1) {this.WestSideWalk1 = WestSideWalk1;}
    public void setWestSideWalk1_2(int iWestSideWalk1) {this.vWestSideWalk1 = iWestSideWalk1;}

    public boolean getWestSideWalk2() {return WestSideWalk2;}
    public int getWestSideWalk2_2() {if(vWestSideWalk2==4)return 1; else if(vWestSideWalk2==5) return 2; else return vWestSideWalk2;}

    public void setWestSideWalk2(boolean WestSideWalk2) {this.WestSideWalk2 = WestSideWalk2;}
    public void setWestSideWalk2_2(int iWestSideWalk2) {this.vWestSideWalk2 = iWestSideWalk2;}

    public boolean getWestLeft() {return WestLeft;}
    public int getWestLeft2() {if(vWestLeft==4)return 1; else if(vWestLeft==5) return 2; else return vWestLeft;}

    public void setWestLeft(boolean WestLeft) {this.WestLeft = WestLeft;}
    public void setWestLeft2(int iWestLeft) {this.vWestLeft = iWestLeft;}

    public boolean getSouthStraight() {return SouthStraight;}
    public int getSouthStraight2() {if(vSouthStraight==4)return 1; else if(vSouthStraight==5) return 2; else return vSouthStraight;}

    public void setSouthStraight(boolean SouthStraight) {this.SouthStraight = SouthStraight;}
    public void setSouthStraight2(int iSouthStraight) {this.vSouthStraight = iSouthStraight;}

    public boolean getSouthRight() {return SouthRight;}
    public int getSouthRight2() {if(vSouthRight==4)return 1; else if(vSouthRight==5) return 2; else return vSouthRight;}

    public void setSouthRight(boolean SouthRight) {this.SouthRight = SouthRight;}
    public void setSouthRight2(int iSouthRight) {this.vSouthRight = iSouthRight;}

    public boolean getSouthNonMotor() {return SouthNonMotor;}
    public int getSouthNonMotor2() {if(vSouthNonMotor==4)return 1; else if(vSouthNonMotor==5) return 2; else return vSouthNonMotor;}

    public void setSouthNonMotor(boolean SouthNonMotor) {this.SouthNonMotor = SouthNonMotor;}
    public void setSouthNonMotor2(int iSouthNonMotor) {this.vSouthNonMotor = iSouthNonMotor;}

    public boolean getSouthAlternate() {return SouthAlternate;}
    public int getSouthAlternate2() {if(vSouthAlternate==4)return 1; else if(vSouthAlternate==5) return 2; else return vSouthAlternate;}

    public void setSouthAlternate(boolean SouthAlternate) {this.SouthAlternate = SouthAlternate;}
    public void setSouthAlternate2(int iSouthAlternate) {this.vSouthAlternate = iSouthAlternate;}

    public boolean getSouthSideWalk1() {return SouthSideWalk1;}
    public int getSouthSideWalk1_2() {if(vSouthSideWalk1==4)return 1; else if(vSouthSideWalk1==5) return 2; else return vSouthSideWalk1;}

    public void setSouthSideWalk1(boolean SouthSideWalk1) {this.SouthSideWalk1 = SouthSideWalk1;}
    public void setSouthSideWalk1_2(int iSouthSideWalk1) {this.vSouthSideWalk1 = iSouthSideWalk1;}

    public boolean getSouthSideWalk2() {return SouthSideWalk2;}
    public int getSouthSideWalk2_2() {if(vSouthSideWalk2==4)return 1; else if(vSouthSideWalk2==5) return 2; else return vSouthSideWalk2;}

    public void setSouthSideWalk2(boolean SouthSideWalk2) {this.SouthSideWalk2 = SouthSideWalk2;}
    public void setSouthSideWalk2_2(int iSouthSideWalk2) {this.vSouthSideWalk2 = iSouthSideWalk2;}

    public boolean getSouthLeft() {return SouthLeft;}
    public int getSouthLeft2() {if(vSouthLeft==4)return 1; else if(vSouthLeft==5) return 2; else return vSouthLeft;}

    public void setSouthLeft(boolean SouthLeft) {this.SouthLeft = SouthLeft;}
    public void setSouthLeft2(int iSouthLeft) {this.vSouthLeft = iSouthLeft;}

    public boolean getNorthStraight() {return NorthStraight;}
    public int getNorthStraight2() {if(vNorthStraight==4)return 1; else if(vNorthStraight==5) return 2; else return vNorthStraight;}

    public void setNorthStraight(boolean NorthStraight) {this.NorthStraight = NorthStraight;}
    public void setNorthStraight2(int iNorthStraight) {this.vNorthStraight = iNorthStraight;}

    public boolean getNorthRight() {return NorthRight;}
    public int getNorthRight2() {if(vNorthRight==4)return 1; else if(vNorthRight==5) return 2; else return vNorthRight;}

    public void setNorthRight(boolean NorthRight) {this.NorthRight = NorthRight;}
    public void setNorthRight2(int iNorthRight) {this.vNorthRight = iNorthRight;}

    public boolean getNorthNonMotor() {return NorthNonMotor;}
    public int getNorthNonMotor2() {if(vNorthNonMotor==4)return 1; else if(vNorthNonMotor==5) return 2; else return vNorthNonMotor;}

    public void setNorthNonMotor(boolean NorthNonMotor) {this.NorthNonMotor = NorthNonMotor;}
    public void setNorthNonMotor2(int iNorthNonMotor) {this.vNorthNonMotor = iNorthNonMotor;}

    public boolean getNorthAlternate() {return NorthAlternate;}
    public int getNorthAlternate2() {if(vNorthAlternate==4)return 1; else if(vNorthAlternate==5) return 2; else return vNorthAlternate;}

    public void setNorthAlternate(boolean NorthAlternate) {this.NorthAlternate = NorthAlternate;}
    public void setNorthAlternate2(int iNorthAlternate) {this.vNorthAlternate = iNorthAlternate;}

    public boolean getNorthSideWalk1() {return NorthSideWalk1;}
    public int getNorthSideWalk1_2() {if(vNorthSideWalk1==4)return 1; else if(vNorthSideWalk1==5) return 2; else return vNorthSideWalk1;}

    public void setNorthSideWalk1(boolean NorthSideWalk1) {this.NorthSideWalk1 = NorthSideWalk1;}
    public void setNorthSideWalk1_2(int iNorthSideWalk1) {this.vNorthSideWalk1 = iNorthSideWalk1;}

    public boolean getNorthSideWalk2() {return NorthSideWalk2;}
    public int getNorthSideWalk2_2() {if(vNorthSideWalk2==4)return 1; else if(vNorthSideWalk2==5) return 2; else return vNorthSideWalk2;}

    public void setNorthSideWalk2(boolean NorthSideWalk2) {this.NorthSideWalk2 = NorthSideWalk2;}
    public void setNorthSideWalk2_2(int iNorthSideWalk2) {this.vNorthSideWalk2 = iNorthSideWalk2;}

    public boolean getNorthLeft() {return NorthLeft;}
    public int getNorthLeft2() {if(vNorthLeft==4)return 1; else if(vNorthLeft==5) return 2; else return vNorthLeft;}

    public void setNorthLeft(boolean NorthLeft) {this.NorthLeft = NorthLeft;}
    public void setNorthLeft2(int iNorthLeft) {this.vNorthLeft = iNorthLeft;}

    public String getLightSetting()
    {
    	// N(SLR)E(SLR)S(SLR)W(SLR)
    	String data="N";
    	if(NorthStraight==true)data+="1";else data+="0";if(NorthLeft==true)data+="1";else data+="0";if(NorthRight==true)data+="1";else data+="0";
    	data+="E";
    	if(EastStraight==true)data+="1";else data+="0";if(EastLeft==true)data+="1";else data+="0";if(EastRight==true)data+="1";else data+="0";
    	data+="S";
    	if(SouthStraight==true)data+="1";else data+="0";if(SouthLeft==true)data+="1";else data+="0";if(SouthRight==true)data+="1";else data+="0";
    	data+="W";
    	if(WestStraight==true)data+="1";else data+="0";if(WestLeft==true)data+="1";else data+="0";if(WestRight==true)data+="1";else data+="0";
    	return data;
    }
    
    public int getSchemeNo() {
        return SchemeNo;
    }

    public void setSchemeNo(int SchemeNo) {
        this.SchemeNo = SchemeNo;
    }

    public int getPhaseCount() {
        return PhaseCount;
    }

    public void setPhaseCount(int PhaseCount) {
        this.PhaseCount = PhaseCount;
    }

    public int getPhaseNumber() {
        return PhaseNumber;
    }

    public void setPhaseNumber(int PhaseNumber) {
        this.PhaseNumber = PhaseNumber;
    }

    public int getGreenTime() {
        return GreenTime;
    }

    public void setGreenTime(int GreenTime) {
        this.GreenTime = GreenTime;
    }

    public int getGreenFlash() {
        return GreenFlash;
    }

    public void setGreenFlash(int GreenFlash) {
        this.GreenFlash = GreenFlash;
    }

    public int getYellowFlash() {
        return YellowFlash;
    }

    public void setYellowFlash(int YellowFlash) {
        this.YellowFlash = YellowFlash;
    }

    public int getYellowTime() {
        return YellowTime;
    }

    public void setYellowTime(int YellowTime) {
        this.YellowTime = YellowTime;
    }

    public int getRedToYellowTime() {
        return RedToYellowTime;
    }

    public void setRedToYellowTime(int RedToYellowTime) {
        this.RedToYellowTime = RedToYellowTime;
    }

    public int getPedestrianGreenFlashTime() {
        return PedestrianGreenFlashTime;
    }

    public void setPedestrianGreenFlashTime(int PedestrianGreenFlashTime) {
        this.PedestrianGreenFlashTime = PedestrianGreenFlashTime;
    }

    public int getBeforeEndTime() {
        return BeforeEndTime;
    }

    public void setBeforeEndTime(int BeforeEndTime) {
        this.BeforeEndTime = BeforeEndTime;
    }

    public int getSignalStatus() {
        return SignalStatus;
    }

    public void setSignalStatus(int SignalStatus) {
        this.SignalStatus = SignalStatus;
    }

    protected String getEastStatus() {
        return EastStatus;
    }

    protected void setEastStatus(String EastStatus) {
        this.EastStatus = EastStatus;
    }

    protected String getSouthStatus() {
        return SouthStatus;
    }

    protected void setSouthStatus(String SouthStatus) {
        this.SouthStatus = SouthStatus;
    }

    protected String getWestStatus() {
        return WestStatus;
    }

    protected void setWestStatus(String WestStatus) {
        this.WestStatus = WestStatus;
    }

    protected String getNorthStatus() {
        return NorthStatus;
    }

    protected void setNorthStatus(String NorthStatus) {
        this.NorthStatus = NorthStatus;
    }

    public int getGreenTimeLeft() {
        return GreenTimeLeft;
    }

    public void setGreenTimeLeft(int GreenTimeLeft) {
        this.GreenTimeLeft = GreenTimeLeft;
    }

    @Override
    public boolean getSucceed() {
        if (objOperationObject == sbCommandBase.sbOperationObject.SetSpecifiedSchemeList) {
            return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0xC2) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
        } else {
            return (devBuffer != null);
        }
    }
    //涉及到的几个方法
    public int getGreentimeAll() {
   	   //return this.PhaseGreenTime+this.GreenFlashTime+this.YellowTime+this.YellowFlashTime;
   	   return this.GreenTime+this.GreenFlash+this.YellowTime+this.YellowFlash;
    }
      
    public String GetDirectionStatus(int[] DecimalData, int Left) {
        //数组默认顺序：直行，右转，非机动，备用，人行1，人行2 
        //字符串顺序 ： 掉头（0）、左转、直行、人行1、非机动车、右转、0、0 
        return "0" + String.valueOf(Left == 1 ? 1 : 0) + String.valueOf(DecimalData[0] == 1 ? 1 : 0) + String.valueOf(DecimalData[4] == 1 ? 1 : 0) + String.valueOf(DecimalData[2] == 1 ? 1 : 0) + String.valueOf(DecimalData[1] == 1 ? 1 : 0) + "00";
    }
    //两个字节转换成 六进制

    protected int[] convertHexToSix(byte A, byte B) {

        int[] ret = new int[6];
        //第一步 将 A,B拼成字符串
        String tmpData = sbCommunicateCore.GetHexString(A).trim() + sbCommunicateCore.GetHexString(B).trim();
        //第二步 将十六进制转换为十进制
        int DecimalData = Integer.parseInt(tmpData, 16);
        //第三步 将十进制转换成六进制
        ret[0] = DecimalData % 6;
        ret[1] = DecimalData % 36 / 6;
        ret[2] = DecimalData % 216 / 36;
        ret[3] = DecimalData % 1296 / 216;
        ret[4] = DecimalData % 7776 / 1296;
        ret[5] = DecimalData % 46656 / 7776;
//        String bit0 = String.valueOf(DecimalData % 6);   
//        String bit1 = String.valueOf(DecimalData % 36 / 6);
//        String bit2 = String.valueOf(DecimalData % 216 / 36);
//        String bit3 = String.valueOf(DecimalData % 1296 / 216);
//        String bit4 = String.valueOf(DecimalData % 7776 / 1296);
//        String bit5 = String.valueOf(DecimalData % 46656 / 7776);

        return ret;
    }

    protected int convertSixToDecimal(String SixStr) {
        //数组默认顺序：直行，右转，非机动，备用，人行1，人行2 
        //字符串顺序 ： 掉头（0）、左转、直行、人行1、非机动车、右转、0、0 
        int bit0 = Integer.parseInt(SixStr.substring(2, 3));
        int bit1 = Integer.parseInt(SixStr.substring(5, 6));
        int bit2 = Integer.parseInt(SixStr.substring(4, 5));
        int bit3 = 0;
        int bit4 = Integer.parseInt(SixStr.substring(3, 4));
        int bit5 = 0;
        int tmp = bit5 * 7776 + bit4 * 1296 + bit3 * 216 + bit2 * 36 + bit1 * 6 + bit0;
        return tmp;
    }

    protected int convertSixToDecimal(boolean straight, boolean right, boolean nonMotor, boolean alternate, boolean sidewalk1, boolean sidewalk2) {
        //数组默认顺序：直行，右转，非机动，备用，人行1，人行2  
        int bit0 = (straight == true) ? 1 : 0;
        int bit1 = (right == true) ? 1 : 0;
        int bit2 = (nonMotor == true) ? 1 : 0;
        int bit3 = (alternate == true) ? 1 : 0;
        int bit4 =(sidewalk1 == true) ? 1 : 0;
        int bit5 = (sidewalk2 == true) ? 1 : 0;
        int tmp = bit5 * 7776 + bit4 * 1296 + bit3 * 216 + bit2 * 36 + bit1 * 6 + bit0;
        return tmp;
    }
    protected int convertSixToDecimal2(int straight, int right, int nonMotor, int alternate, int sidewalk1, int sidewalk2) {
        //数组默认顺序：直行，右转，非机动，备用，人行1，人行2  
        int bit0 = straight;
        int bit1 = right;
        int bit2 = nonMotor;
        int bit3 = alternate;
        int bit4 = sidewalk1;
        int bit5 = sidewalk2;
        int tmp = bit5 * 7776 + bit4 * 1296 + bit3 * 216 + bit2 * 36 + bit1 * 6 + bit0;
        return tmp;
    }

    protected byte GetLeftValue(String SixStr) {
        //数组默认顺序：直行，右转，非机动，备用，人行1，人行2 
        //字符串顺序 ： 掉头（0）、左转、直行、人行1、非机动车、右转、0、0 
        int left = Integer.parseInt(SixStr.substring(1, 2));
        return (byte) left;
    }
   protected byte GetLeftValue(boolean left) { 
        int ret = (left == true) ? 1 : 0;
        return (byte) ret;
    }
   protected byte GetLeftValue(int left) { 
       int ret = left;
       return (byte) ret;
   }
    protected boolean IsPass(int value) {
        return value == 1 ? true : false;
    }
}
