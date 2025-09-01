package com.GB2017.CommandPattern.TroubleCommands;

import com.GB2017.CommandPattern.BaseClass.NtcIPCommand;
import com.GB2017.MediatorPattern.BaseClass.GB2017Mediator;

public class TroubleCommandAction extends NtcIPCommand {

	public TroubleCommandAction(GB2017Mediator mediator) {
		super("16.2.4.0", "TroubleAction", mediator);
		// TODO Auto-generated constructor stub
	}
    @Override
    public boolean parse(byte[] data) {
        try{
            this.troubleAction = byteArray2Int(data, 1);
            this.gb2017Mediator.sendMessage("16.", 4, this.troubleAction, this.getName());
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    protected String getTroubleActionInfo() {
    	switch(troubleAction) {
	    	case 0x00: return "无故障动作";
	    	case 0x10: return "切换到黄闪";
	    	case 0x11: return "切换到特殊黄闪";
	    	case 0x12: return "切换到硬黄闪";
	    	case 0x20: return "切换到灭灯";
	    	case 0x30: return "切换到全红";
	    	case 0x40: return "切换到本地定周期";
	    	case 0x50: return "切换到本地协调";
	    	default: return null;
    	}
    }
	private int troubleAction;
}
