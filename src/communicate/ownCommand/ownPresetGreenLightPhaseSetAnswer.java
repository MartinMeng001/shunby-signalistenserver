package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownPresetGreenLightPhaseSetAnswer extends ownCommandAnswerBase {

	public ownPresetGreenLightPhaseSetAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.PresetGreenLigthPhase, deviceResultBuffer);
	}

	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				default : 
					switch ( this.devBuffer[3] )
					{
						case 1 : return "修改的相位编号为 " + ((Integer)(int)this.devBuffer[3]).toString() + " 的预设相位不存在";
						default :  return "设置的相位编号为 " + ((Integer)(int)this.devBuffer[3]).toString() + " 的预设相位数超过最大值";
					}
			}
		}
		else if ( this.objType == ownCommandType.DeleteAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				default : return "超出范围。";
			}
		}
		else
		{
			return "";
		}
	}

}
