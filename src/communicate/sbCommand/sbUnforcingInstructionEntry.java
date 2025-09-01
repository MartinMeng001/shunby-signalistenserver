/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbUnforcingInstructionEntry extends sbCommandEntry {

    public sbUnforcingInstructionEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }
    public sbUnforcingInstructionEntry() {
        super(sbCommandBase.sbOperationObject.UnforcingInstruction, null);
    }
    private sbUnforcingInstructionEntry.CommandValue CommandValue;

    public CommandValue getCommandValue() {
        return CommandValue;
    }

    public void setCommandValue(CommandValue CommandValue) {
        this.CommandValue = CommandValue;
    }

    @Override
    public boolean getSucceed() {
        return (devBuffer != null);
    }

    public enum CommandValue { 
    	AllCancel(0, "取消"),
        EastWestLeft(1, "东西左"),
        EastWestStraight(2, "东西直"),
        EastWestRight(3, "东西右"),
        SouthNorthLeft(4, "南北左"),
        SouthNorthStraight(5, "南北直"),
        SouthNorthRight(6, "南北右"),
        AllRed(7, "全红"),
        AllYellow(8, "全黄"),
        YellowFlash(9, "黄闪");
        // Private
        private int idx;
        private String name;

        private CommandValue(int Index, String Name) {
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

        public static sbUnforcingInstructionEntry.CommandValue IndexOf(int Index) {
            switch (Index) {
            	case 0:
            	return AllCancel;
                case 1:
                    return EastWestLeft;
                case 2:
                    return EastWestStraight;
                case 3:
                    return EastWestRight;
                case 4:
                    return SouthNorthLeft;
                case 5:
                    return SouthNorthStraight;
                case 6:
                    return SouthNorthRight;
                case 7:
                    return AllRed;
                case 8:
                    return AllYellow;
                case 9:
                    return YellowFlash;
                default:
                    return EastWestLeft;
            }
        }
    }
}
