/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.ownCommand;

/**
 *
 * @author dell
 */
public class ownOperationLogDeleteAnswer extends ownCommandAnswerBase{
    
    public ownOperationLogDeleteAnswer(byte[] deviceResultBuffer)
    {
        super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.OperationalRecords, deviceResultBuffer);
    }
    @Override
    public String getErrorMessage()
    {
        if (this.objType == ownCommandBase.ownCommandType.DeleteAnswer)
        {
            switch (this.devBuffer[2]) {
            case 0:
                return "";
            case 1:
                return "消息长度错误。";
            //case 2:
            //    return "超出故障信息范围。";
            }
            return "未知错误。";
        } 
        return "";
    }
}
