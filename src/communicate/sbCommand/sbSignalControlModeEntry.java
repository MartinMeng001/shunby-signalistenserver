/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbSignalControlModeEntry extends sbCommandEntry {

    sbCommandBase.sbOperationObject _Command;

    public sbSignalControlModeEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
        _Command = Command;
    }
    private ControlMode ControlMode;

    public ControlMode getControlMode() {
        return ControlMode;
    }

    public void setControlMode(ControlMode ControlMode) {
        this.ControlMode = ControlMode;
    }

    @Override
    public boolean getSucceed() {
        if (_Command == sbCommandBase.sbOperationObject.GetSignalControlMode) {
            return (devBuffer != null);
        }  
        else {
            return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0xC2) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
        }  
    }

    public enum ControlMode {

        PedestrianSinglePeriod(1, "行人单时段"),
        PedestrianMultiPperiod(2, "行人多时段"),
        SemiInduction(3, "半感应"),
        FullInduction(4, "全感应"),
        SinglePeriodOfTwoPhase(5, "单时段两相位"),
        SinglePeriodOfMultiPhase(6, "单时段多相位"),
        MultiPeriodOfTwoPhase(7, "多时段两相位 "),
        MultiPeriodOfMultiPhase(8, "多时段多相位"),
        RegionalCoordination(9, "区域协调"),
        NoCableCoordination(10, "无线缆协调"),
        LineCoordinatedControl(11, "线协调控制"),
        AdaptiveCntrol(12, "自适应控制");
        // Private
        private int idx;
        private String name;

        private ControlMode(int Index, String Name) {
            this.idx = Index;
            this.name = Name;
        }

        public void setIndex(int Index) {
            this.idx = Index;
        }

        public int getIndex() {
            return this.idx;
        }

        public void setName(String Name) {
            this.name = Name;
        }

        public String getName() {
            return this.name;
        }

        public static ControlMode IndexOf(int Index) {
            switch (Index) {
                case 1:
                    return PedestrianSinglePeriod;
                case 2:
                    return PedestrianMultiPperiod;
                case 3:
                    return SemiInduction;
                case 4:
                    return FullInduction;
                case 5:
                    return SinglePeriodOfTwoPhase;
                case 6:
                    return SinglePeriodOfMultiPhase;
                case 7:
                    return MultiPeriodOfTwoPhase;
                case 8:
                    return MultiPeriodOfMultiPhase;
                case 9:
                    return RegionalCoordination;
                case 10:
                    return NoCableCoordination;
                case 11:
                    return LineCoordinatedControl;
                case 12:
                    return AdaptiveCntrol;
                default:
                    return PedestrianSinglePeriod;
            }
        }
    }
}
