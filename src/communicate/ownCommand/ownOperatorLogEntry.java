/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownOperationObject;
import java.util.Vector;

/**
 *
 * @author dell
 */
public class ownOperatorLogEntry extends ownCommandEntry{
    public Vector<ownOperatorLogEntry.ownOperationLogItem> OperatorMessages = new Vector();
    public ownOperatorLogEntry(byte[] deviceResultBuffer)
    {
        super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.OperationalRecords, deviceResultBuffer);
    }
    public int OperatorLogCount() {
        return this.OperatorMessages.size();
    }
    public ownOperationLogItem NewOperatorMessage()
    {
        return new ownOperationLogItem();
    }
    
    @Override
    public String getErrorMessage()
    {
        if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer)
        {
            switch (this.devBuffer[2]) {
            case 0:
                return "";
            case 1:
                return "消息长度错误。";
            case 2:
                return "按时间查询超出范围。";
            case 3:
                return "开始时间或索引小于结束时间或索引";
            case 4:
                return "按时间查询，跨度太大";
            }
            return "未知错误。";
        } 
        return "";
    }
    public class ownOperationLogItem
    {
        public int MessageNo;       // 2bytes
        public int MessageTime;     // 4bytes
        public int MessageType;     // 1bytes
        public int MessageCode1;    // 1bytes
        public int MessageCode2;    // 1bytes
 
        public ownOperationLogItem()
        {
        }
    }
}
