package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import java.util.Vector;

public class ownTGuidanceTemplateEntry extends ownCommandEntry {

		public ownTGuidanceTemplateEntry( byte[] deviceResultBuffer ) {
				super( ownCommandType.IndexOf( deviceResultBuffer[0] ), ownOperationObject.TGuidanceTemplate, deviceResultBuffer );
		}

		public ownTGuidanceTemplateEntry() {
				this( new byte[]{ ( byte ) ownCommandType.SetUpRequest.getIndex() } );
		}
		public Integer tguidanceNo;
		public Integer outputHeight;
		public Integer outputWidth;
		public Integer upLeftCornerLeft;
		public Integer upLeftCornerUp;
		public Integer fontColor;
		public Integer chineseCharacter;
		public Integer westernCharacter;
		public Integer backgroundColor;
		public Integer wordsOutputDirection;
		public Integer wordsOutputModel;
		public Integer leftCornerX;
		public Integer leftCornerY;
		public Integer rightCornerX;
		public Integer rightCornerY;
		public Integer outputWordsStartX;
		public Integer outputWordsStartY;
		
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