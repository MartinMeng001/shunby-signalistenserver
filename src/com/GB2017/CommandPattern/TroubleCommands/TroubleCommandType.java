package com.GB2017.CommandPattern.TroubleCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class TroubleCommandType extends NtcIPCommand {

	public TroubleCommandType(GB2017Mediator mediator) {
		super("16.2.2.0", "TroubleType", mediator);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean parse(byte[] data) {
        try{
            this.troubleType = byteArray2Int(data, 1);
            this.gb2017Mediator.sendMessage("16.", 2, this.getTroubleTypeInfo(), this.getName(), troubleType);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
	}

	protected String getTroubleTypeInfo() {
		switch(troubleType) {
		case 0x10: return "Type_Fault_GreenConfict";
		case 0x11: return "Type_Fault_GreenRedConfict";
		case 0x20: return "Type_Fault_RedLight";
		case 0x21: return "Type_Fault_YellowLight";
		case 0x22: return "Type_Fault_GreenLight";
		case 0x30: return "Type_Fault_Communication";
		case 0x40: return "Type_Fault_Self";
		case 0x41: return "Type_Fault_Detector";
		case 0x42: return "Type_Fault_Relay";
		case 0x43: return "Type_Fault_Memory";
		case 0x44: return "Type_Fault_Clock";
		case 0x45: return "Type_Fault_MotherBoard";
		case 0x46: return "Type_Fault_PhaseBoard";
		case 0x47: return "Type_Fault_DetectorBoard";
		case 0x50: return "Type_Fault_Config";
		case 0x70: return "Type_Fault_Response";
		default: return "TroubleType_Unknown:"+troubleType;
		}
	}
	@Override
	public boolean isValid() {
		// TODO Auto-generated method stub
		return super.isValid();
	}
	private int troubleType;
}
