/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;
 

/**
 *
 * @author Wanghb
 */
public class sbSetFlowAutoSendEntry extends sbCommandEntry {

    public sbSetFlowAutoSendEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }

    public sbSetFlowAutoSendEntry() {
        super(sbCommandBase.sbOperationObject.SetFlowAutoSend, null);
    }
    private OpenOrClose OpenStatus;

    public OpenOrClose getOpenStatus() {
        return OpenStatus;
    }

    public void setOpenStatus(OpenOrClose OpenStatus) {
        this.OpenStatus = OpenStatus;
    }

    public enum OpenOrClose {

        Close(0, "关闭"),
        Open(1, "打开");
        // Private
        private int idx;
        private String name;

        private OpenOrClose(int Index, String Name) {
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

        public static OpenOrClose IndexOf(int Index) {
            switch (Index) {
                case 0:
                    return Close;
                case 1:
                    return Open;
                default:
                    return Close;
            }
        }
    }
 
}
