package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import java.util.Vector;

public class ownTGuidanceRuleEntry extends ownCommandEntry {

		public ownTGuidanceRuleEntry( byte[] deviceResultBuffer ) {
				super( ownCommandType.IndexOf( deviceResultBuffer[0] ), ownOperationObject.TGuidanceRule, deviceResultBuffer );
		}

		public ownTGuidanceRuleEntry() {
				this( new byte[]{ ( byte ) ownCommandType.SetUpRequest.getIndex() } );
		}
		public Integer tgRuleNo;
		public Integer tgInfoNo;
		public Integer tgTemplateNo;
		public Integer flowGreater;
		public Integer flowLessthan;
		public Integer occupancyGreater;
		public Integer occupancyLessthan;
		public Integer direction;
		public Integer tgScreenNo;
		public Integer nchancel;
		public Integer echancel;
		public Integer schancel;
		public Integer wchancel;
		
		
		
		
		
		public String getErrorMessage() {
			if ( this.objType == ownCommandType.InquireErrorAnswer )
			{
				switch ( this.devBuffer[2] )
				{
					case 0 : return "";
					case 1 : return "消息长度错误。";
					case 2 : return "编号不存在。";
					default : return "未知错误。";
				}
			}
			else
			{
				return "";
			}
		}
		
}