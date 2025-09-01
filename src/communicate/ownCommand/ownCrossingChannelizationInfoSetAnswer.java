package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownCrossingChannelizationInfoSetAnswer extends ownCommandAnswerBase {

	public ownCrossingChannelizationInfoSetAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf( deviceResultBuffer[0] ), ownOperationObject.CrossingChannelizationInfo, deviceResultBuffer);

	}
	
	public String getErrorMessage() {
		
		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			String s;
			switch ( this.devBuffer[3] )
			{
				case 1 : s = "北入口。"; break;
				case 2 : s = "北出口。"; break;
				case 3 : s = "东入口。"; break;
				case 4 : s = "东出口。"; break;
				case 5 : s = "西入口。"; break;
				case 6 : s = "西出口。"; break;
				case 7 : s = "南入口。"; break;
				case 8 : s = "南出口。"; break;
				default : s = "";
			}
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return s + "路口类型错误。";
				case 3 : return s + "车道配置和路口类型不符合。";
				case 4 : return s + "车道数超出最大范围。";
				default : return "未知错误。";
			}
		}
		else { return ""; }
	}


}
