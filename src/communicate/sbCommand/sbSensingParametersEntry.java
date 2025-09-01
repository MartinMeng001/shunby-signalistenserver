/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbSensingParametersEntry extends sbCommandEntry {

    public sbSensingParametersEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbSensingParametersEntry() {
        this(sbCommandBase.sbOperationObject.SetSensingParameters, null);
    }
    private int StepNumber;
    private int MainPhaseStep;
    private int SubPhaseStep;
    private int PhaseMinGreenTime1;
    private int PhaseMaxGreenTime1;
    private int PhaseMinGreenTime2;
    private int PhaseMaxGreenTime2;
    private int PhaseMinGreenTime3;
    private int PhaseMaxGreenTime3;
    private int PhaseMinGreenTime4;
    private int PhaseMaxGreenTime4;
    private int PhaseMinGreenTime5;
    private int PhaseMaxGreenTime5;
    private int PhaseMinGreenTime6;
    private int PhaseMaxGreenTime6;
    private int PhaseMinGreenTime7;
    private int PhaseMaxGreenTime7;
    private int PhaseMinGreenTime8;
    private int PhaseMaxGreenTime8;
    private int PhaseMinGreenTime9;
    private int PhaseMaxGreenTime9;
    private int PhaseMinGreenTime10;
    private int PhaseMaxGreenTime10;
    private int PhaseMinGreenTime11;
    private int PhaseMaxGreenTime11;
    private int PhaseMinGreenTime12;
    private int PhaseMaxGreenTime12;
    private int PhaseMinGreenTime13;
    private int PhaseMaxGreenTime13;
    private int PhaseMinGreenTime14;
    private int PhaseMaxGreenTime14;
    private int PhaseMinGreenTime15;
    private int PhaseMaxGreenTime15;
    private int PhaseMinGreenTime16;
    private int PhaseMaxGreenTime16;
    private int PhaseMinGreenTime17;
    private int PhaseMaxGreenTime17;
    private int PhaseMinGreenTime18;
    private int PhaseMaxGreenTime18;
    private int PhaseMinGreenTime19;
    private int PhaseMaxGreenTime19;
    private int PhaseMinGreenTime20;
    private int PhaseMaxGreenTime20;
    private int PhaseMinGreenTime21;
    private int PhaseMaxGreenTime21;
    private int PhaseMinGreenTime22;
    private int PhaseMaxGreenTime22;
    private int PhaseMinGreenTime23;
    private int PhaseMaxGreenTime23;
    private int PhaseMinGreenTime24;
    private int PhaseMaxGreenTime24;

    public int getStepNumber() {
        return StepNumber;
    }

    public void setStepNumber(int StepNumber) {
        this.StepNumber = StepNumber;
    }

    public int getMainPhaseStep() {
        return MainPhaseStep;
    }

    public void setMainPhaseStep(int MainPhaseStep) {
        this.MainPhaseStep = MainPhaseStep;
    }

    public int getSubPhaseStep() {
        return SubPhaseStep;
    }

    public void setSubPhaseStep(int SubPhaseStep) {
        this.SubPhaseStep = SubPhaseStep;
    }

    public int getPhaseMinGreenTime1() {
        return PhaseMinGreenTime1;
    }

    public void setPhaseMinGreenTime1(int PhaseMinGreenTime1) {
        this.PhaseMinGreenTime1 = PhaseMinGreenTime1;
    }

    public int getPhaseMaxGreenTime1() {
        return PhaseMaxGreenTime1;
    }

    public void setPhaseMaxGreenTime1(int PhaseMaxGreenTime1) {
        this.PhaseMaxGreenTime1 = PhaseMaxGreenTime1;
    }

    public int getPhaseMinGreenTime2() {
        return PhaseMinGreenTime2;
    }

    public void setPhaseMinGreenTime2(int PhaseMinGreenTime2) {
        this.PhaseMinGreenTime2 = PhaseMinGreenTime2;
    }

    public int getPhaseMaxGreenTime2() {
        return PhaseMaxGreenTime2;
    }

    public void setPhaseMaxGreenTime2(int PhaseMaxGreenTime2) {
        this.PhaseMaxGreenTime2 = PhaseMaxGreenTime2;
    }

    public int getPhaseMinGreenTime3() {
        return PhaseMinGreenTime3;
    }

    public void setPhaseMinGreenTime3(int PhaseMinGreenTime3) {
        this.PhaseMinGreenTime3 = PhaseMinGreenTime3;
    }

    public int getPhaseMaxGreenTime3() {
        return PhaseMaxGreenTime3;
    }

    public void setPhaseMaxGreenTime3(int PhaseMaxGreenTime3) {
        this.PhaseMaxGreenTime3 = PhaseMaxGreenTime3;
    }

    public int getPhaseMinGreenTime4() {
        return PhaseMinGreenTime4;
    }

    public void setPhaseMinGreenTime4(int PhaseMinGreenTime4) {
        this.PhaseMinGreenTime4 = PhaseMinGreenTime4;
    }

    public int getPhaseMaxGreenTime4() {
        return PhaseMaxGreenTime4;
    }

    public void setPhaseMaxGreenTime4(int PhaseMaxGreenTime4) {
        this.PhaseMaxGreenTime4 = PhaseMaxGreenTime4;
    }

    public int getPhaseMinGreenTime5() {
        return PhaseMinGreenTime5;
    }

    public void setPhaseMinGreenTime5(int PhaseMinGreenTime5) {
        this.PhaseMinGreenTime5 = PhaseMinGreenTime5;
    }

    public int getPhaseMaxGreenTime5() {
        return PhaseMaxGreenTime5;
    }

    public void setPhaseMaxGreenTime5(int PhaseMaxGreenTime5) {
        this.PhaseMaxGreenTime5 = PhaseMaxGreenTime5;
    }

    public int getPhaseMinGreenTime6() {
        return PhaseMinGreenTime6;
    }

    public void setPhaseMinGreenTime6(int PhaseMinGreenTime6) {
        this.PhaseMinGreenTime6 = PhaseMinGreenTime6;
    }

    public int getPhaseMaxGreenTime6() {
        return PhaseMaxGreenTime6;
    }

    public void setPhaseMaxGreenTime6(int PhaseMaxGreenTime6) {
        this.PhaseMaxGreenTime6 = PhaseMaxGreenTime6;
    }

    public int getPhaseMinGreenTime7() {
        return PhaseMinGreenTime7;
    }

    public void setPhaseMinGreenTime7(int PhaseMinGreenTime7) {
        this.PhaseMinGreenTime7 = PhaseMinGreenTime7;
    }

    public int getPhaseMaxGreenTime7() {
        return PhaseMaxGreenTime7;
    }

    public void setPhaseMaxGreenTime7(int PhaseMaxGreenTime7) {
        this.PhaseMaxGreenTime7 = PhaseMaxGreenTime7;
    }

    public int getPhaseMinGreenTime8() {
        return PhaseMinGreenTime8;
    }

    public void setPhaseMinGreenTime8(int PhaseMinGreenTime8) {
        this.PhaseMinGreenTime8 = PhaseMinGreenTime8;
    }

    public int getPhaseMaxGreenTime8() {
        return PhaseMaxGreenTime8;
    }

    public void setPhaseMaxGreenTime8(int PhaseMaxGreenTime8) {
        this.PhaseMaxGreenTime8 = PhaseMaxGreenTime8;
    }

    public int getPhaseMinGreenTime9() {
        return PhaseMinGreenTime9;
    }

    public void setPhaseMinGreenTime9(int PhaseMinGreenTime9) {
        this.PhaseMinGreenTime9 = PhaseMinGreenTime9;
    }

    public int getPhaseMaxGreenTime9() {
        return PhaseMaxGreenTime9;
    }

    public void setPhaseMaxGreenTime9(int PhaseMaxGreenTime9) {
        this.PhaseMaxGreenTime9 = PhaseMaxGreenTime9;
    }

    public int getPhaseMinGreenTime10() {
        return PhaseMinGreenTime10;
    }

    public void setPhaseMinGreenTime10(int PhaseMinGreenTime10) {
        this.PhaseMinGreenTime10 = PhaseMinGreenTime10;
    }

    public int getPhaseMaxGreenTime10() {
        return PhaseMaxGreenTime10;
    }

    public void setPhaseMaxGreenTime10(int PhaseMaxGreenTime10) {
        this.PhaseMaxGreenTime10 = PhaseMaxGreenTime10;
    }

    public int getPhaseMinGreenTime11() {
        return PhaseMinGreenTime11;
    }

    public void setPhaseMinGreenTime11(int PhaseMinGreenTime11) {
        this.PhaseMinGreenTime11 = PhaseMinGreenTime11;
    }

    public int getPhaseMaxGreenTime11() {
        return PhaseMaxGreenTime11;
    }

    public void setPhaseMaxGreenTime11(int PhaseMaxGreenTime11) {
        this.PhaseMaxGreenTime11 = PhaseMaxGreenTime11;
    }

    public int getPhaseMinGreenTime12() {
        return PhaseMinGreenTime12;
    }

    public void setPhaseMinGreenTime12(int PhaseMinGreenTime12) {
        this.PhaseMinGreenTime12 = PhaseMinGreenTime12;
    }

    public int getPhaseMaxGreenTime12() {
        return PhaseMaxGreenTime12;
    }

    public void setPhaseMaxGreenTime12(int PhaseMaxGreenTime12) {
        this.PhaseMaxGreenTime12 = PhaseMaxGreenTime12;
    }

    public int getPhaseMinGreenTime13() {
        return PhaseMinGreenTime13;
    }

    public void setPhaseMinGreenTime13(int PhaseMinGreenTime13) {
        this.PhaseMinGreenTime13 = PhaseMinGreenTime13;
    }

    public int getPhaseMaxGreenTime13() {
        return PhaseMaxGreenTime13;
    }

    public void setPhaseMaxGreenTime13(int PhaseMaxGreenTime13) {
        this.PhaseMaxGreenTime13 = PhaseMaxGreenTime13;
    }

    public int getPhaseMinGreenTime14() {
        return PhaseMinGreenTime14;
    }

    public void setPhaseMinGreenTime14(int PhaseMinGreenTime14) {
        this.PhaseMinGreenTime14 = PhaseMinGreenTime14;
    }

    public int getPhaseMaxGreenTime14() {
        return PhaseMaxGreenTime14;
    }

    public void setPhaseMaxGreenTime14(int PhaseMaxGreenTime14) {
        this.PhaseMaxGreenTime14 = PhaseMaxGreenTime14;
    }

    public int getPhaseMinGreenTime15() {
        return PhaseMinGreenTime15;
    }

    public void setPhaseMinGreenTime15(int PhaseMinGreenTime15) {
        this.PhaseMinGreenTime15 = PhaseMinGreenTime15;
    }

    public int getPhaseMaxGreenTime15() {
        return PhaseMaxGreenTime15;
    }

    public void setPhaseMaxGreenTime15(int PhaseMaxGreenTime15) {
        this.PhaseMaxGreenTime15 = PhaseMaxGreenTime15;
    }

    public int getPhaseMinGreenTime16() {
        return PhaseMinGreenTime16;
    }

    public void setPhaseMinGreenTime16(int PhaseMinGreenTime16) {
        this.PhaseMinGreenTime16 = PhaseMinGreenTime16;
    }

    public int getPhaseMaxGreenTime16() {
        return PhaseMaxGreenTime16;
    }

    public void setPhaseMaxGreenTime16(int PhaseMaxGreenTime16) {
        this.PhaseMaxGreenTime16 = PhaseMaxGreenTime16;
    }

    public int getPhaseMinGreenTime17() {
        return PhaseMinGreenTime17;
    }

    public void setPhaseMinGreenTime17(int PhaseMinGreenTime17) {
        this.PhaseMinGreenTime17 = PhaseMinGreenTime17;
    }

    public int getPhaseMaxGreenTime17() {
        return PhaseMaxGreenTime17;
    }

    public void setPhaseMaxGreenTime17(int PhaseMaxGreenTime17) {
        this.PhaseMaxGreenTime17 = PhaseMaxGreenTime17;
    }

    public int getPhaseMinGreenTime18() {
        return PhaseMinGreenTime18;
    }

    public void setPhaseMinGreenTime18(int PhaseMinGreenTime18) {
        this.PhaseMinGreenTime18 = PhaseMinGreenTime18;
    }

    public int getPhaseMaxGreenTime18() {
        return PhaseMaxGreenTime18;
    }

    public void setPhaseMaxGreenTime18(int PhaseMaxGreenTime18) {
        this.PhaseMaxGreenTime18 = PhaseMaxGreenTime18;
    }

    public int getPhaseMinGreenTime19() {
        return PhaseMinGreenTime19;
    }

    public void setPhaseMinGreenTime19(int PhaseMinGreenTime19) {
        this.PhaseMinGreenTime19 = PhaseMinGreenTime19;
    }

    public int getPhaseMaxGreenTime19() {
        return PhaseMaxGreenTime19;
    }

    public void setPhaseMaxGreenTime19(int PhaseMaxGreenTime19) {
        this.PhaseMaxGreenTime19 = PhaseMaxGreenTime19;
    }

    public int getPhaseMinGreenTime20() {
        return PhaseMinGreenTime20;
    }

    public void setPhaseMinGreenTime20(int PhaseMinGreenTime20) {
        this.PhaseMinGreenTime20 = PhaseMinGreenTime20;
    }

    public int getPhaseMaxGreenTime20() {
        return PhaseMaxGreenTime20;
    }

    public void setPhaseMaxGreenTime20(int PhaseMaxGreenTime20) {
        this.PhaseMaxGreenTime20 = PhaseMaxGreenTime20;
    }

    public int getPhaseMinGreenTime21() {
        return PhaseMinGreenTime21;
    }

    public void setPhaseMinGreenTime21(int PhaseMinGreenTime21) {
        this.PhaseMinGreenTime21 = PhaseMinGreenTime21;
    }

    public int getPhaseMaxGreenTime21() {
        return PhaseMaxGreenTime21;
    }

    public void setPhaseMaxGreenTime21(int PhaseMaxGreenTime21) {
        this.PhaseMaxGreenTime21 = PhaseMaxGreenTime21;
    }

    public int getPhaseMinGreenTime22() {
        return PhaseMinGreenTime22;
    }

    public void setPhaseMinGreenTime22(int PhaseMinGreenTime22) {
        this.PhaseMinGreenTime22 = PhaseMinGreenTime22;
    }

    public int getPhaseMaxGreenTime22() {
        return PhaseMaxGreenTime22;
    }

    public void setPhaseMaxGreenTime22(int PhaseMaxGreenTime22) {
        this.PhaseMaxGreenTime22 = PhaseMaxGreenTime22;
    }

    public int getPhaseMinGreenTime23() {
        return PhaseMinGreenTime23;
    }

    public void setPhaseMinGreenTime23(int PhaseMinGreenTime23) {
        this.PhaseMinGreenTime23 = PhaseMinGreenTime23;
    }

    public int getPhaseMaxGreenTime23() {
        return PhaseMaxGreenTime23;
    }

    public void setPhaseMaxGreenTime23(int PhaseMaxGreenTime23) {
        this.PhaseMaxGreenTime23 = PhaseMaxGreenTime23;
    }

    public int getPhaseMinGreenTime24() {
        return PhaseMinGreenTime24;
    }

    public void setPhaseMinGreenTime24(int PhaseMinGreenTime24) {
        this.PhaseMinGreenTime24 = PhaseMinGreenTime24;
    }

    public int getPhaseMaxGreenTime24() {
        return PhaseMaxGreenTime24;
    }

    public void setPhaseMaxGreenTime24(int PhaseMaxGreenTime24) {
        this.PhaseMaxGreenTime24 = PhaseMaxGreenTime24;
    }

    @Override
    public boolean getSucceed() {
        if (objOperationObject == sbCommandBase.sbOperationObject.SetSensingParameters) {
            return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0xC2) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
        } else {
            return (devBuffer != null);
        }
    }
}
