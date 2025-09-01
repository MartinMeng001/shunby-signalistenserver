/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbFlowAutoUploadEntry extends sbCommandEntry {

    public sbFlowAutoUploadEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbFlowAutoUploadEntry() {
        this(sbCommandBase.sbOperationObject.FlowAutomaticallyUploaded, null);
    }
    private String EastLeftFlow;
    private String EastStraightFlow;
    private String WestLeftFlow;
    private String WestStraightFlow;
    private String SouthLeftFlow;
    private String SouthStraightFlow;
    private String NorthLeftFlow;
    private String NorthStraightFlow;
    private int SchemeNO;
    private int CurrentPhase;
    private int PhaseSum;
    private String EastLeftLightStatus;
    private String EastStraightLightStatus;
    private String WestLeftLightStatus;
    private String WestStraightLightStatus;
    private String SouthLeftLightStatus;
    private String SouthStraightLightStatus;
    private String NorthLeftLightStatus;
    private String NorthStraightLightStatus;

    public String getEastLeftLightStatus() {
        return EastLeftLightStatus;
    }

    public void setEastLeftLightStatus(String EastLeftLightStatus) {
        this.EastLeftLightStatus = EastLeftLightStatus;
    }

    public String getEastStraightLightStatus() {
        return EastStraightLightStatus;
    }

    public void setEastStraightLightStatus(String EastStraightLightStatus) {
        this.EastStraightLightStatus = EastStraightLightStatus;
    }

    public String getWestLeftLightStatus() {
        return WestLeftLightStatus;
    }

    public void setWestLeftLightStatus(String WestLeftLightStatus) {
        this.WestLeftLightStatus = WestLeftLightStatus;
    }

    public String getWestStraightLightStatus() {
        return WestStraightLightStatus;
    }

    public void setWestStraightLightStatus(String WestStraightLightStatus) {
        this.WestStraightLightStatus = WestStraightLightStatus;
    }

    public String getSouthLeftLightStatus() {
        return SouthLeftLightStatus;
    }

    public void setSouthLeftLightStatus(String SouthLeftLightStatus) {
        this.SouthLeftLightStatus = SouthLeftLightStatus;
    }

    public String getSouthStraightLightStatus() {
        return SouthStraightLightStatus;
    }

    public void setSouthStraightLightStatus(String SouthStraightLightStatus) {
        this.SouthStraightLightStatus = SouthStraightLightStatus;
    }

    public String getNorthLeftLightStatus() {
        return NorthLeftLightStatus;
    }

    public void setNorthLeftLightStatus(String NorthLeftLightStatus) {
        this.NorthLeftLightStatus = NorthLeftLightStatus;
    }

    public String getNorthStraightLightStatus() {
        return NorthStraightLightStatus;
    }

    public void setNorthStraightLightStatus(String NorthStraightLightStatus) {
        this.NorthStraightLightStatus = NorthStraightLightStatus;
    }

    

    public String getEastLeftFlow() {
        return EastLeftFlow;
    }

    public void setEastLeftFlow(String EastLeftFlow) {
        this.EastLeftFlow = EastLeftFlow;
    }

    public String getEastStraightFlow() {
        return EastStraightFlow;
    }

    public void setEastStraightFlow(String EastStraightFlow) {
        this.EastStraightFlow = EastStraightFlow;
    }

    public String getWestLeftFlow() {
        return WestLeftFlow;
    }

    public void setWestLeftFlow(String WestLeftFlow) {
        this.WestLeftFlow = WestLeftFlow;
    }

    public String getWestStraightFlow() {
        return WestStraightFlow;
    }

    public void setWestStraightFlow(String WestStraightFlow) {
        this.WestStraightFlow = WestStraightFlow;
    }

    public String getSouthLeftFlow() {
        return SouthLeftFlow;
    }

    public void setSouthLeftFlow(String SouthLeftFlow) {
        this.SouthLeftFlow = SouthLeftFlow;
    }

    public String getSouthStraightFlow() {
        return SouthStraightFlow;
    }

    public void setSouthStraightFlow(String SouthStraightFlow) {
        this.SouthStraightFlow = SouthStraightFlow;
    }

    public String getNorthLeftFlow() {
        return NorthLeftFlow;
    }

    public void setNorthLeftFlow(String NorthLeftFlow) {
        this.NorthLeftFlow = NorthLeftFlow;
    }

    public String getNorthStraightFlow() {
        return NorthStraightFlow;
    }

    public void setNorthStraightFlow(String NorthStraightFlow) {
        this.NorthStraightFlow = NorthStraightFlow;
    }

    public int getSchemeNO() {
        return SchemeNO;
    }

    public void setSchemeNO(int SchemeNO) {
        this.SchemeNO = SchemeNO;
    }

    public int getCurrentPhase() {
        return CurrentPhase;
    }

    public void setCurrentPhase(int CurrentPhase) {
        this.CurrentPhase = CurrentPhase;
    }

    public int getPhaseSum() {
        return PhaseSum;
    }

    public void setPhaseSum(int PhaseSum) {
        this.PhaseSum = PhaseSum;
    }

  

    @Override
    public boolean getSucceed() {
        return (devBuffer != null);
    }
}
