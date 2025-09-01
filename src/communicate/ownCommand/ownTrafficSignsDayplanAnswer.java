package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownTrafficSignsDayplanAnswer extends ownCommandAnswerBase {

	public ownTrafficSignsDayplanAnswer(byte[] deviceResultBuffer) {
		super(ownCommandType.IndexOf(deviceResultBuffer[0]),
				ownOperationObject.TrafficSignsDayplan, deviceResultBuffer);

	}

	public int DayplanNo() {
		return (int) this.getDevBuffer()[3];
	}

	public String getErrorMessage() {

		if (this.objType == ownCommandType.SetUpAnswer) {
			switch (this.devBuffer[2]) {
			case 0:
				return "";
			case 1:
				return "消息长度错误。";
			case 2:
				return "交通标志日计划不存在。";
			default:
				return "未知错误。";
			}
		} else if (this.objType == ownCommandType.DeleteOperation) {
			switch (this.devBuffer[2]) {
			case 0:
				return "";
			default:
					return "未知错误。";
			}
		} else {
			return "";
		}
	}

}
