package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownExtensionConfigAnswer extends ownCommandAnswerBase {
	public ownExtensionConfigAnswer( byte[] deviceResultBuffer ) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.ConfigExtensionA, deviceResultBuffer);
		System.out.println("ownExtensionConfigAnswer");
		String dhs = "00" + Integer.toHexString(((int)deviceResultBuffer[1] & 0xFF));
		System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
		String dhs1 = "00" + Integer.toHexString(((int)deviceResultBuffer[2] & 0xFF));
		System.out.print( dhs1.substring(dhs1.length() - 2, dhs1.length()).toUpperCase() + " ");
		System.out.println("getSucceed");
	}

	public String getErrorMessage() {
		return "";
//		if ( this.objType == ownCommandType.SetUpAnswer )
//		{
//			switch ( this.devBuffer[2] )
//			{
//				case 0 : return "";
//				case 1 : return "消息长度错误。";
//				case 2 : return "编号不存在。";
//				case 3 : return "规则已满，不能新增。 ";
//				case 4 : return "诱导信息编号不存在。 ";
//				case 5 : return "诱导模板不存在。 ";
//				case 6 : return "诱导屏编号不存在。 ";
//				default :  return "未知错误。";
//			}
//		}
//		else if ( this.objType == ownCommandType.DeleteAnswer )
//		{
//			switch ( this.devBuffer[2] )
//			{
//				case 0 : return "";
//				case 1 : return "消息长度错误。";
//				case 2 : return "诱导规则不存在。";
//				default : return "未知错误。";
//			}
//		}
//		else
//		{
//			return "";
//		}
	}
}
