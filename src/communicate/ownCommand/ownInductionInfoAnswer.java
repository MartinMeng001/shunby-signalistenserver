package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownInductionInfoAnswer extends ownCommandAnswerBase{

	public ownInductionInfoAnswer( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.InductionInfo, deviceResultBuffer);

	}

	
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";				
				case 1 : return "长度有误。";			
				case 2 : return "编号不存在。";		
				case 3 : return "诱导信息已满，不能新增。";	
				case 4: return "诱导信息操作最大长度。";	
				default : return "未知错误。";
			}
		}
		else { return ""; }

	}

	
	
}

