/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbOutputDetectionEntry extends sbCommandEntry {

    public sbOutputDetectionEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbOutputDetectionEntry() {
        super(sbCommandBase.sbOperationObject.SetOutputDetection, null);
    }

    @Override
    public boolean getSucceed() {
        if (objOperationObject == sbCommandBase.sbOperationObject.GetOutputDetection) {
            return (devBuffer != null);
        } else {
            return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0xC2) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
        }
    }
    public LightType East = new LightType();
    public LightType West = new LightType();
    public LightType South = new LightType();
    public LightType North = new LightType();

    public class LightType {

        public OutPutStatus RedLight = new OutPutStatus();
        public OutPutStatus YellowLight = new OutPutStatus();
        public OutPutStatus GreenLight = new OutPutStatus();
    }

    public class OutPutStatus {

        private int _CurrentStatus;

        public OutPutStatus() {
        }

        public int getCurrentStatus() {
            return _CurrentStatus;
        }

        public void setCurrentStatus(int _CurrentStatus) {
            this._CurrentStatus = _CurrentStatus;
        }

        public boolean isLeft() {
            return BitValue(_CurrentStatus, 1);
        }

        public void setLeft(boolean Left) {
            if (Left) {
                //this._CurrentStatus = _CurrentStatus | 0x01;	// old
                this._CurrentStatus = _CurrentStatus | 0x02;	// new
            }
        }

        public boolean isStraight() {
            return BitValue(_CurrentStatus, 2);
        }

        public void setStraight(boolean Straight) {
            if (Straight) {
                //this._CurrentStatus = _CurrentStatus | 0x02;	// old
                this._CurrentStatus = _CurrentStatus | 0x04;	// new
            }
        }

        public boolean isRight() {
            return BitValue(_CurrentStatus, 3);
        }

        public void setRight(boolean Right) {
            if (Right) {
                //this._CurrentStatus = _CurrentStatus | 0x04;	// old
                this._CurrentStatus = _CurrentStatus | 0x08;	// new
            }
        }

        public boolean isNonMotorized() {
            return BitValue(_CurrentStatus, 4);
        }

        public void setNonMotorized(boolean NonMotorized) {
            if (NonMotorized) {
                //this._CurrentStatus = _CurrentStatus | 0x08;	// old
                this._CurrentStatus = _CurrentStatus | 0x10;	// new
            }
        }

        public boolean isAlternate() {
            return BitValue(_CurrentStatus, 5);
        }

        public void setAlternate(boolean Alternate) {
            if (Alternate) {
                //this._CurrentStatus = _CurrentStatus | 0x10;	// old
                this._CurrentStatus = _CurrentStatus | 0x20;	// new
            }
        }

        public boolean isSideWalk1() {
            return BitValue(_CurrentStatus, 6);
        }

        public void setSideWalk1(boolean SideWalk1) {
            if (SideWalk1) {
                //this._CurrentStatus = _CurrentStatus | 0x20;	// old
                this._CurrentStatus = _CurrentStatus | 0x40;	// new
            }
        }

        public boolean isSideWalk2() {
            return BitValue(_CurrentStatus, 7);
        }

        public void setSideWalk2(boolean SideWalk2) {
            if (SideWalk2) {
                //this._CurrentStatus = _CurrentStatus | 0x40;	// old
            	this._CurrentStatus = _CurrentStatus | 0x01;	// new
            }
        }
    }
}
