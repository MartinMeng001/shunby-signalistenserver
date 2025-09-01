/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.sbCommand;

/**
 *
 * @author Wanghb
 */
public class sbSchemeStatusEntry extends sbCommandEntry {

    public sbSchemeStatusEntry(sbCommandBase.sbOperationObject Command, byte[] deviceResultBuffer) {
        super(Command, deviceResultBuffer);
    }
    private SchemeStatusMode _SchemeStatusMode;

    public SchemeStatusMode getSchemeStatusMode() {
        return _SchemeStatusMode;
    }

    public void setSchemeStatusMode(SchemeStatusMode SchemeStatusMode) {
        this._SchemeStatusMode = SchemeStatusMode;
    }

    @Override
    public boolean getSucceed() {
        return (devBuffer != null);
    }

    public enum SchemeStatusMode {

        Usually(1, "平时"),
        Weekend(2, "周末"),
        Festival(3, "节日"),
        Special(4, "特殊");
        // Private
        private int idx;
        private String name;

        private SchemeStatusMode(int Index, String Name) {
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

        public static SchemeStatusMode IndexOf(int Index) {
            switch (Index) {
                case 1:
                    return Usually;
                case 2:
                    return Weekend;
                case 3:
                    return Festival;
                case 4:
                    return Special;
                default:
                    return Usually;
            }
        }
    }
}
