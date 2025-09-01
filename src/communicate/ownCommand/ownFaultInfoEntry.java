package communicate.ownCommand;

import java.util.Vector;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownFaultInfoEntry extends ownCommandEntry {
	
	public ownFaultInfoEntry( byte[] deviceResultBuffer) 
	{
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.FaultInfo, deviceResultBuffer);
	}

	public int FaultInfoCount() { return FaultMessages.size(); };
	public Vector<ownFaultMessage>FaultMessages = new Vector<ownFaultMessage>();
	
	public ownFaultMessage NewFaultMessage()
	{
		return new ownFaultMessage();
	}
	
	public String getErrorMessage() {
		
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。";
				case 2 : return "超出故障信息范围。";
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}

	public class ownFaultMessage
	{
		public int MessageNo;
		public int MessageCode1;
		public int MessageCode2;
		public int MessageCode3;
		public int MessageCode4;
		public int MessageCode5;
		public int MessageCode6;
		public int MessageCode7;
		public int MessageCode8;
		public int MessageCode9;
		public int MessageCode10;
		public int MessageCode11;
		public int MessageCode12;
		public int MessageCode13;
		public int MessageCode14;
		public int MessageCode15;
		public int MessageCode16;
	}
	
}
