package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownDetectorSetAnswer extends ownCommandAnswerBase {

	public ownDetectorSetAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.Detector, deviceResultBuffer);

	}

	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "检测器个数超过最大值。";
				case 3 : return "第 " + ((Integer)(int)this.devBuffer[3]).toString() + " 个检测器序号超过最大值。";
				case 4 : return "第 " + ((Integer)(int)this.devBuffer[3]).toString() + " 个检测器类型有误。";
				case 5 : return "第 " + ((Integer)(int)this.devBuffer[3]).toString() + " 个检测器功能有误。";
				case 6 : return "第 " + ((Integer)(int)this.devBuffer[3]).toString() + " 个检测器所在方位有误。";
				case 7 : return "第 " + ((Integer)(int)this.devBuffer[3]).toString() + " 个检测器所在车道有误。";
				default : return "未知错误。";
			}
		}
		else { return ""; }

	}

}
