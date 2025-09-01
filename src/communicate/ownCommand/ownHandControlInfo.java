package communicate.ownCommand;

import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;

public class ownHandControlInfo extends ownCommandEntry {
	public ownHandControlInfo(byte[] deviceResultBuffer) {
		super(ownCommandType.IndexOf(deviceResultBuffer[0]), ownOperationObject.HandControlInfo, deviceResultBuffer);
		this.time4HandControl = ownCommandBase.byteArrayToInt(new byte[] {
				(byte)(this.devBuffer[2]&0xFF),
				(byte)(this.devBuffer[3]&0xFF),
				(byte)(this.devBuffer[4]&0xFF),
				(byte)(this.devBuffer[5]&0xFF)
		});
		this.id4HandControl = (0x0FF & this.devBuffer[6]);
		this.action4HandControl = (0x0FF & this.devBuffer[7]);
		this.direction4HandControl =  (0x0FF & this.devBuffer[8]);//	reserved
		this.id4Organization = (0x0FF & this.devBuffer[9]);//	reserved
		if(this.id4Organization == 0) {
			if(this.id4HandControl>81) {
				this.id4Organization = (this.id4HandControl%81);
			}
		}
	}
	// 将遥控值转换为实际id的算法，id与值的对应关系如下
	/*	id	   值	id     值   id     值
	 * 	FFFF - 0	FFF0 - 1	FFF1 - 2
		FF0F - 3	FF00 - 4	FF01 - 5
		FF1F - 6	FF10 - 7	FF11 - 8
		F0FF - 9	F0F0 - 10	F0F1 - 11
		F00F - 12	F000 - 13	F001 - 14
		F01F - 15	F010 - 16	F011 - 17
		F1FF - 18	F1F0 - 19	F1F1 - 20
		F10F - 21	F100 - 22	F101 - 23
		F11F - 24	F110 - 25	F111 - 26
		
		0FFF - 27	0FF0 - 28	0FF1 - 29
		0F0F - 30	0F00 - 31	0F01 - 32
		0F1F - 33	0F10 - 34	0F11 - 35
		00FF - 36	00F0 - 37	00F1 - 38
		000F - 39	0000 - 40	0001 - 41
		001F - 42	0010 - 43	0011 - 44
		01FF - 45	01F0 - 46	01F1 - 47
		010F - 48	0100 - 49	0101 - 50
		011F - 51	0110 - 52	0111 - 53
		
		1FFF - 54	1FF0 - 55	1FF1 - 56
		1F0F - 57	1F00 - 58	1F01 - 59
		1F1F - 60	1F10 - 61	1F11 - 62
		10FF - 63	10F0 - 64	10F1 - 65
		100F - 66	1000 - 67	1001 - 68
		101F - 69	1010 - 70	1011 - 71
		11FF - 72	11F0 - 73	11F1 - 74
		110F - 75	1100 - 76	1101 - 77
		111F - 78	1110 - 79	1111 - 80
	 */
	protected String value2String(int value) {
		if(value>80) return "----";
		char retdata[] = {'F', 'F', 'F', 'F'};
		int val = value;
		for(int i=0;i<4;i++){
			int a = val/3;
			int b = val%3;
			if(b==2) retdata[i]='1';
			else if(b==1) retdata[i]='0';
			if(a==0) break;
			val = a;
		}
		String ret=new String(retdata);
		return ret;
	}
	public String getHandControlId() {
		String valA = "";
		String valB = "";
		if(id4HandControl>80) {// 双百模式
			int a = id4HandControl%81;
			int b = id4HandControl/81;
			valA = value2String(a);
			valB = value2String(b).substring(0, 1);
		}else {// 新郑模式
			valA = value2String(id4HandControl);
			valB = value2String(id4Organization);
		}
		return valA+valB;
	}
	public String getHandControlInfo() {
		String ret = String.format("%s手持遥控，Id:%d", this.action4HandControl==1?"进入" : "退出", this.id4HandControl);
		return ret;
	}
	public String getHandControlInfoMore() {
		String directioninfo="";
		if(direction4HandControl==1)directioninfo="东西直";
		else if(direction4HandControl==2)directioninfo="南北直";
		else if(direction4HandControl==3)directioninfo="东西左";
		else if(direction4HandControl==4)directioninfo="南北左";
		else if(direction4HandControl==5)directioninfo="东全放";
		else if(direction4HandControl==6)directioninfo="西全放";
		else if(direction4HandControl==7)directioninfo="南全放";
		else if(direction4HandControl==8)directioninfo="北全放";
		String ret = String.format("%s手持遥控(%s)，Id:%d", this.action4HandControl==1?"进入" : "退出", directioninfo, this.id4HandControl);
		return ret;
	}
	public int time4HandControl;
	public int id4HandControl;
	public int id4Organization;
	public int direction4HandControl;
	public int action4HandControl;	// 0-quit, 1-enter
}
