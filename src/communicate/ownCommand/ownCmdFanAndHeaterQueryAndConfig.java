package communicate.ownCommand;

import java.net.DatagramPacket;

import communicate.ownCommand.ownFanAndHeaterQueryAndConfigEntry.OutputBoardType;
import communicate.smpCommunicate.ownSignal;

public class ownCmdFanAndHeaterQueryAndConfig  extends ownCommandBase{
	public ownCmdFanAndHeaterQueryAndConfig(ownCommandType CommandType,
			ownOperationObject OperationObject) {
		super(CommandType, ownOperationObject.FanAndHeaterQueryAndConfig);
	}
	public ownCmdFanAndHeaterQueryAndConfig(ownCommandType CommandType) {
		super(CommandType, ownOperationObject.FanAndHeaterQueryAndConfig);
	}
	
	// 方法
	public int[] getTemperatureValue(ownCommunicateCore core,ownSignal signal) throws Exception {
		int[] ret={0,0};
		ownFanAndHeaterQueryAndConfigEntry Entry=(ownFanAndHeaterQueryAndConfigEntry) super.getValue(core, signal);
		switch(Entry.OutputBoardNorth)
		{
			case NoEquipment: break;
			case Fan: 
				if(ret[0]==0){ret[0]=Entry.OutputBoardTemperatureNorth;}break;
			case Heater:
				if(ret[1]==0){ret[1]=Entry.OutputBoardTemperatureNorth;}break;
		}
		switch(Entry.OutputBoardEast)
		{
			case NoEquipment: break;
			case Fan: 
				if(ret[0]==0){ret[0]=Entry.OutputBoardTemperatureEast;}break;
			case Heater:
				if(ret[1]==0){ret[1]=Entry.OutputBoardTemperatureEast;}break;
		}
		switch(Entry.OutputBoardSouth)
		{
			case NoEquipment: break;
			case Fan: 
				if(ret[0]==0){ret[0]=Entry.OutputBoardTemperatureSouth;}break;
			case Heater:
				if(ret[1]==0){ret[1]=Entry.OutputBoardTemperatureSouth;}break;
		}
		switch(Entry.OutputBoardWest)
		{
			case NoEquipment: break;
			case Fan: 
				if(ret[0]==0){ret[0]=Entry.OutputBoardTemperatureWest;}break;
			case Heater:
				if(ret[1]==0){ret[1]=Entry.OutputBoardTemperatureWest;}break;
		}
		
		return ret;
	}
	
	public ownFanAndHeaterQueryAndConfigEntry getValue( ownCommunicateCore core, ownSignal signal ) throws Exception
	{
		return (ownFanAndHeaterQueryAndConfigEntry)super.getValue(core, signal);
	}

	public ownFanAndHeaterQueryAndConfigSetAnswer setValue(ownCommunicateCore core,ownSignal signal, ownFanAndHeaterQueryAndConfigEntry Entry) throws Exception {
		return (ownFanAndHeaterQueryAndConfigSetAnswer) super.setValue(core, signal, Entry);
	}

	public ownFanAndHeaterQueryAndConfigSetAnswer setValue(ownCommunicateCore core,ownSignal signal, int FanTemperature,int HeaterTemperature) throws Exception {
	
		ownCmdFanAndHeaterQueryAndConfig irObj = new ownCmdFanAndHeaterQueryAndConfig( ownCommandType.InquireRequest );
		this.downloadEntry = irObj.getValue(core,signal);;		
		downloadEntry.objType=ownCommandType.SetUpRequest;
		
		switch(((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardNorth)
		{
			case NoEquipment: 
				((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardTemperatureNorth=0;break;
			case Fan: 
				((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardTemperatureNorth=FanTemperature;break;
			case Heater:
				((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardTemperatureNorth=HeaterTemperature;break;
		}
		switch(((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardEast)
		{
			case NoEquipment: 
				((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardTemperatureEast=0;break;
			case Fan: 
				((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardTemperatureEast=FanTemperature;break;
			case Heater:
				((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardTemperatureEast=HeaterTemperature;break;
		}
		switch(((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardSouth)
		{
			case NoEquipment: 
				((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardTemperatureSouth=0;break;
			case Fan: 
				((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardTemperatureSouth=FanTemperature;break;
			case Heater:
				((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardTemperatureSouth=HeaterTemperature;break;
		}
		switch(((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardWest)
		{
			case NoEquipment: 
				((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardTemperatureWest=0;break;
			case Fan: 
				((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardTemperatureWest=FanTemperature;break;
			case Heater:
				((ownFanAndHeaterQueryAndConfigEntry)downloadEntry).OutputBoardTemperatureWest=HeaterTemperature;break;
		}
		
		return (ownFanAndHeaterQueryAndConfigSetAnswer) super.setValue(core, signal, downloadEntry);
}
	
	protected byte[] BuildCommandPackage() throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			return new byte[] {
					(byte) ownCommandType.InquireRequest.getIndex(),
					(byte) this.getOperationObject().getIndex() };
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			ownFanAndHeaterQueryAndConfigEntry entry = (ownFanAndHeaterQueryAndConfigEntry)downloadEntry;
			return new byte[] {
					(byte) this.getCommandType().getIndex(),
					(byte) this.getOperationObject().getIndex(),
					(byte) entry.OutputBoardNorth.getIndex(),
					ownCommandBase.intToByteArray(entry.OutputBoardTemperatureNorth, 1)[0] ,
					(byte) entry.OutputBoardEast.getIndex(),
					ownCommandBase.intToByteArray(entry.OutputBoardTemperatureEast, 1)[0] ,
					(byte) entry.OutputBoardSouth.getIndex(),
					ownCommandBase.intToByteArray(entry.OutputBoardTemperatureSouth, 1)[0] ,
					(byte) entry.OutputBoardWest.getIndex(),
					ownCommandBase.intToByteArray(entry.OutputBoardTemperatureWest, 1)[0]  
			}; 
		} else {
			return super.BuildCommandPackage();
		}
	}

	protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
			throws Exception {
		if (this.cmdType == ownCommandType.InquireRequest) {
			byte[] tmp = this.GetResultData(receivePacket);

			ownFanAndHeaterQueryAndConfigEntry ret = new ownFanAndHeaterQueryAndConfigEntry(tmp);

			if (ret.objType == ownCommandType.InquireSucceedAnswer) {
				ret.OutputBoardNorth =   OutputBoardType.IndexOf( ( (int)tmp[2] & 0xFF ));
				ret.OutputBoardTemperatureNorth = ( (int)tmp[3]  ) ;     //温度是有符号数 数值在(-128~127)
				ret.OutputBoardEast =   OutputBoardType.IndexOf( ( (int)tmp[4] & 0xFF ));
				ret.OutputBoardTemperatureEast = ( (int)tmp[5]  ) ;
				ret.OutputBoardSouth =   OutputBoardType.IndexOf( ( (int)tmp[6] & 0xFF ));
				ret.OutputBoardTemperatureSouth = ( (int)tmp[7]  ) ;
				ret.OutputBoardWest =   OutputBoardType.IndexOf( ( (int)tmp[8] & 0xFF ));
				ret.OutputBoardTemperatureWest = ( (int)tmp[9] ) ;
				return ret;
			}

			return ret;
		} else if (this.cmdType == ownCommandType.SetUpRequest) {
			return new ownFanAndHeaterQueryAndConfigSetAnswer(this
					.GetResultData(receivePacket));
		} else {
			return super.BuildResult(receivePacket);
		}
	}
}
