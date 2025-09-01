package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownFanAndHeaterQueryAndConfigEntry  extends ownCommandEntry{

	public ownFanAndHeaterQueryAndConfigEntry( byte[] deviceResultBuffer) {
		super( ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.FanAndHeaterQueryAndConfig, deviceResultBuffer);
	}
	
	
	public ownFanAndHeaterQueryAndConfigEntry( ) 
	{
		this( new byte[] { (byte)ownCommandType.SetUpRequest.getIndex() } );
	}
	
	
	public OutputBoardType OutputBoardNorth; 
	public int OutputBoardTemperatureNorth; 
	public OutputBoardType OutputBoardEast; 
	public int OutputBoardTemperatureEast; 
	public OutputBoardType OutputBoardSouth; 
	public int OutputBoardTemperatureSouth; 
	public OutputBoardType OutputBoardWest; 
	public int OutputBoardTemperatureWest; 
	     
	public enum OutputBoardType
	{
		NoEquipment(0),Fan(1),Heater(2);
		
		private int idx;
		
		private OutputBoardType( int Index )
		{
			this.idx = Index;
		}
		
		public void setIndex( int Index ) { this.idx = Index; }
		public int getIndex( ) { return this.idx; }
		
		public static OutputBoardType IndexOf( int Index ) throws Exception
		{
			switch ( Index )
			{
				case 0 : return OutputBoardType.NoEquipment;
				case 1 : return OutputBoardType.Fan;  
				case 2 : return OutputBoardType.Heater; 
				default : return OutputBoardType.NoEquipment;
			}
		}
	}
	public String getErrorMessage() {
		if ( this.objType == ownCommandType.InquireErrorAnswer )
		{
			switch ( this.devBuffer[2] )
			{
				case 0 : return "";
				case 1 : return "消息长度错误。"; 
				default : return "未知错误。";
			}
		}
		else
		{
			return "";
		}
	}
}
