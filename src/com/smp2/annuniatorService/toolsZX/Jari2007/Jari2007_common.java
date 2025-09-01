package com.smp2.annuniatorService.toolsZX.Jari2007;

public class Jari2007_common {
	public static enum JariOperationObjectType{
		UnKnown(-1, "未知"),
		CommonTime(0x86, "公共时间"),
		CommonParam(0xDA, "公共参数"), 
		CurrentStatus(0xCA, "当前状态"), 
		ScheduleTableParam(0x8D, "调度表参数"),
		TimeIntervalTableParam(0x8E, "时段表参数"),
		PhaseParamTable(0x95, "相位参数表"),
		PhaseConflictTable(0x97, "相位冲突表"),
		LaneParamTable(0xB0, "通道参数表"),
		SchemeTable(0xC0, "配时方案表"),
		StageTimingTable(0xC1, "阶段配时表"),
		HandControl(0xCC, "方向强制"),
		CentrolControl(0xDC, "灯色强控、步进");
		

		public static JariOperationObjectType IndexOf(int Index) {
		       switch (Index) {
		       case 0x86:
		         return CommonTime;
		       case 0x8D:
		         return ScheduleTableParam;
		       case 0x8E:
		         return TimeIntervalTableParam;
		       case 0x95:
		         return PhaseParamTable;
		       case 0x97:
		         return PhaseConflictTable;
		       case 0xB0:
		         return LaneParamTable;
		       case 0xC0:
		         return SchemeTable;
		       case 0xC1:
			         return StageTimingTable;
		       case 0xCC:
			         return HandControl;
		       case 0xCA:
		    	   return CurrentStatus;
		       case 0xDC:
			         return CentrolControl;
		       case 0xDA:
		    	   return CommonParam;
		       }
		       return UnKnown;
		     }
		
	     private int idx;
	     private String name;
	 
	     private JariOperationObjectType(int Index, String Name) { this.idx = Index;
	       this.name = Name; }
	 
	     public void setIndex(int Index)
	     {
	       this.idx = Index;
	     }
	 
	     public int getIndex() {
	       return this.idx;
	     }
	 
	     public void setName(String Name) {
	       this.name = Name;
	     }
	 
	     public String getName() {
	       return this.name;
	     }
	}
	public static enum JariCommandType{
		InquireRequest(0, "查询请求"), SetUpRequest(1, "设置请求"), SetUpRequestNoAnswer(2, "设置请求，不需要应答"),
		InitiativeUpload(3, "主动上传"), InquireAnswer(4, "查询应答"), SetUpAnswer(5, "设置应答"), 
		ErrorAnswer(6, "出错应答"), UnKnown(-1, "未知");

		public static JariCommandType IndexOf(int Index) {
		       switch (Index) {
		       case 0:
		         return InquireRequest;
		       case 1:
		         return SetUpRequest;
		       case 2:
		         return SetUpRequestNoAnswer;
		       case 3:
		         return InitiativeUpload;
		       case 4:
		         return InquireAnswer;
		       case 5:
		         return SetUpAnswer;
		       case 6:
		         return ErrorAnswer;
		       }
		       return UnKnown;
		     }
		
	     private int idx;
	     private String name;
	 
	     private JariCommandType(int Index, String Name) { this.idx = Index;
	       this.name = Name; }
	 
	     public void setIndex(int Index)
	     {
	       this.idx = Index;
	     }
	 
	     public int getIndex() {
	       return this.idx;
	     }
	 
	     public void setName(String Name) {
	       this.name = Name;
	     }
	 
	     public String getName() {
	       return this.name;
	     }
	}
}
