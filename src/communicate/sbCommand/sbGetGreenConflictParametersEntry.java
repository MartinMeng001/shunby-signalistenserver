/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbGetGreenConflictParametersEntry extends sbCommandEntry {

    public sbGetGreenConflictParametersEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbGetGreenConflictParametersEntry() {
        this(sbCommandBase.sbOperationObject.SetGreenConflictParameters, null);
    }
    public ConflicTable ConflicTable = new ConflicTable();
    public SynchronizationStraightDetectionType SynchronizationStraightDetectionType = new SynchronizationStraightDetectionType();

    // 冲突表
    public class ConflicTable {

        private int _ConflicTable;
        private boolean EastWestLeftToSouthNorthLeft;   //"东西左转< ---- > 南北左转"
        private boolean EastWestLeftToSouthNorthStraight;// "东西左转< ---- > 南北直行"
        private boolean EastWestStraightToSouthNorthLeft;//"东西直行< ---- > 南北左转"
        private boolean EastLeftToWestStraight;//"东左转  < ---- > 西直行"
        private boolean EastStraightToEastLeft;//"东直行  < ---- > 东左转"
        private boolean SouthLeftToNorthStraight;//"南左转  < ---- > 北直行"
        private boolean SouthStraightToNorthLeft; //"南直行  < ---- > 北左转"

        public ConflicTable() {
        }

        protected int getConflicTable() {
            return _ConflicTable;
        }

        protected void setConflicTable(int _ConflicTable) {
            this._ConflicTable = _ConflicTable;
        }

        public boolean isEastWestLeftToSouthNorthLeft() {
            return BitValue(_ConflicTable, 1);
        }

        public boolean isEastWestLeftToSouthNorthStraight() {
            return BitValue(_ConflicTable, 2);
        }

        public boolean isEastWestStraightToSouthNorthLeft() {
            return BitValue(_ConflicTable, 3);
        }

        public boolean isEastLeftToWestStraight() {
            return BitValue(_ConflicTable, 4);
        }

        public boolean isEastStraightToEastLeft() {
            return BitValue(_ConflicTable, 5);
        }

        public boolean isSouthLeftToNorthStraight() {
            return BitValue(_ConflicTable, 6);
        }

        public boolean isSouthStraightToNorthLeft() {
            return BitValue(_ConflicTable, 7);
        }

        public void setEastWestLeftToSouthNorthLeft(boolean EastWestLeftToSouthNorthLeft) {
            if (EastWestLeftToSouthNorthLeft) {
                this._ConflicTable = _ConflicTable | 0x01;
            }

        }

        public void setEastWestLeftToSouthNorthStraight(boolean EastWestLeftToSouthNorthStraight) {
            if (EastWestLeftToSouthNorthStraight) {
                this._ConflicTable = _ConflicTable | 0x02;
            }


        }

        public void setEastWestStraightToSouthNorthLeft(boolean EastWestStraightToSouthNorthLeft) {
            if (EastWestStraightToSouthNorthLeft) {
                this._ConflicTable = _ConflicTable | 0x04;
            }
        }

        public void setEastLeftToWestStraight(boolean EastLeftToWestStraight) {
            if (EastLeftToWestStraight) {
                this._ConflicTable = _ConflicTable | 0x08;
            }
        }

        public void setEastStraightToEastLeft(boolean EastStraightToEastLeft) {
            if (EastStraightToEastLeft) {
                this._ConflicTable = _ConflicTable | 0x10;
            }
        }

        public void setSouthLeftToNorthStraight(boolean SouthLeftToNorthStraight) {
            if (SouthLeftToNorthStraight) {
                this._ConflicTable = _ConflicTable | 0x20;
            }
        }

        public void setSouthStraightToNorthLeft(boolean SouthStraightToNorthLeft) {
            if (SouthStraightToNorthLeft) {
                this._ConflicTable = _ConflicTable | 0x40;
            }
        }
    }

    //同步直行检测 类型
    public class SynchronizationStraightDetectionType {

        private int _TypeValue;
        private boolean NonmotorVehicle;   //"非机动车同步直行检测"
        private boolean Alternate;// "备用同步直行检测"
        private boolean Pedestrian;//"人行同步直行检测" 

        public SynchronizationStraightDetectionType() {
        }

        protected int getTypeValue() {
            return _TypeValue;
        }

        protected void setTypeValue(int _TypeValue) {
            this._TypeValue = _TypeValue;
        }

        public boolean isNonmotorVehicle() {
            return BitValue(_TypeValue, 1);
        }

        public boolean isAlternate() {
            return BitValue(_TypeValue, 2);
        }

        public boolean isPedestrian() {
            return BitValue(_TypeValue, 3);
        }

        public void setNonmotorVehicle(boolean NonmotorVehicle) {
            if (NonmotorVehicle) {
                this._TypeValue = _TypeValue | 0x01;
            }
        }

        public void setAlternate(boolean Alternate) {
            if (Alternate) {
                this._TypeValue = _TypeValue | 0x02;
            }
        }

        public void setPedestrian(boolean Pedestrian) {
            if (Pedestrian) {
                this._TypeValue = _TypeValue | 0x04;
            }
        }
    }

    @Override
    public boolean getSucceed() {
        if (objOperationObject == sbCommandBase.sbOperationObject.SetGreenConflictParameters) {
            return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0xC2) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
        } else {
            return (devBuffer != null);
        }
    }
}
