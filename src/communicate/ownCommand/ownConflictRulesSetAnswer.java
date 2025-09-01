package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownConflictRulesSetAnswer extends ownCommandAnswerBase{

	public ownConflictRulesSetAnswer(  byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0] ), ownOperationObject.ConflictRules, deviceResultBuffer);

	}
	public String getErrorMessage() {

		if ( this.objType == ownCommandType.SetUpAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return ""; 
				default : return "冲突规则表有误。";
			}
		} 
		else 
		{
			return "";
		}

	}
}
