/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Administrator
 */
public class sbSignalStatusEntry extends sbCommandEntry {

    public sbSignalStatusEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbSignalStatusEntry() {
        super(sbCommandBase.sbOperationObject.SetSignalStatus, null);
    }

    @Override
    public boolean getSucceed() {
        if (objOperationObject == sbCommandBase.sbOperationObject.GetSignalStatus) {
            return (devBuffer != null);
        } else {
            return ((devBuffer != null) && ((devBuffer[4] & 0xFF) == 0xC2) && ((devBuffer[3] & 0xFF) == objOperationObject.getIndex()));
        }
    }
    public int ControlTime;
    public sbSignalStatusEntry.LightType East = new sbSignalStatusEntry.LightType();
    public sbSignalStatusEntry.LightType West = new sbSignalStatusEntry.LightType();
    public sbSignalStatusEntry.LightType South = new sbSignalStatusEntry.LightType();
    public sbSignalStatusEntry.LightType North = new sbSignalStatusEntry.LightType();

    public class LightType {

        public sbSignalStatusEntry.OutPutStatus RedLight = new sbSignalStatusEntry.OutPutStatus();
        public sbSignalStatusEntry.OutPutStatus YellowLight = new sbSignalStatusEntry.OutPutStatus();
        public sbSignalStatusEntry.OutPutStatus GreenLight = new sbSignalStatusEntry.OutPutStatus();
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
            return BitValue(_CurrentStatus, 2);
        }

        public void setLeft(boolean Left) {
        	if(Left)
        		this._CurrentStatus = _CurrentStatus | 0x02;
        }

        public boolean isStraight() {
            return BitValue(_CurrentStatus, 3);
        }

        public void setStraight(boolean Straight) {
        	if(Straight)
        		this._CurrentStatus = _CurrentStatus | 0x04;
        }

        public boolean isRight() {
            return BitValue(_CurrentStatus, 4);
        }

        public void setRight(boolean Right) {
        	if(Right)
        		this._CurrentStatus = _CurrentStatus | 0x08;
        }

        public boolean isNonMotorized() {
            return BitValue(_CurrentStatus, 5);
        }

        public void setNonMotorized(boolean NonMotorized) {
        	if(NonMotorized)
        		this._CurrentStatus = _CurrentStatus | 0x10;
        }

        public boolean isAlternate() {
            return BitValue(_CurrentStatus, 6);
        }

        public void setAlternate(boolean Alternate) {
        	if(Alternate)
        		this._CurrentStatus = _CurrentStatus | 0x20;
        }

        public boolean isSideWalk1() {
            return BitValue(_CurrentStatus, 7);
        }

        public void setSideWalk1(boolean SideWalk1) {
        	if(SideWalk1)
        		this._CurrentStatus = _CurrentStatus | 0x40;
        }

        public boolean isSideWalk2() {
            return BitValue(_CurrentStatus, 1);
        }

        public void setSideWalk2(boolean SideWalk2) {
        	if(SideWalk2)
        		this._CurrentStatus = _CurrentStatus | 0x01;
        }
    }
}
