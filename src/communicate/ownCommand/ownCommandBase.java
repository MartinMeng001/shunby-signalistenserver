 package communicate.ownCommand;
 
 import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
import java.util.Vector;

import javax.xml.bind.DatatypeConverter;
 
 public class ownCommandBase
 {
   protected ownCommandType cmdType;
   protected ownOperationObject cmdOperationObject;
   protected ownCommandEntry downloadEntry;
 
   public ownCommandBase(ownCommandType CommandType, ownOperationObject OperationObject)
   {
     this.cmdType = CommandType;
     this.cmdOperationObject = OperationObject;
   }
 
   public ownCommandType getCommandType()
   {
     return this.cmdType;
   }
 
   public ownOperationObject getOperationObject() {
     return this.cmdOperationObject;
   }
 
   protected static byte[] intToByteArray(int integer, int byteCount)
   {
     int count = byteCount > 4 ? 4 : byteCount;
     byte[] byteArray = new byte[count];
     for (int i = 0; i < count; i++) {
       byteArray[i] = (byte)(integer >> 8 * i);
     }
 
     return byteArray;
   }
 
   protected static int byteArrayToInt(byte[] src)
   {
     int value = 0;
 
     byte[] b = new byte[src.length];
     for (int i = 0; i < src.length; i++) {
       b[(src.length - i - 1)] = src[i];
     }
 
     for (int i = 0; i < b.length; i++) {
       int shift = (b.length - 1 - i) * 8;
       value += ((b[i] & 0xFF) << shift);
     }
     return value;
   }
 
   protected byte[] GetResultData(DatagramPacket packet)
   {
     byte[] tmp = packet.getData();
     byte[] ret = new byte[packet.getLength()];
     for (int i = 0; i < ret.length; i++) {
       ret[i] = tmp[i];
     }
     return ret;
   }
 
   protected byte[] ConvertToByteArray(Vector<Integer> buffer) {
     byte[] ret = new byte[buffer.size()];
     for (int i = 0; i < buffer.size(); i++) {
       ret[i] = (byte)(((Integer)buffer.elementAt(i)).intValue() & 0xFF);
     }
     return ret;
   }
 
   protected byte[] BuildCommandPackage()
     throws Exception
   {
     if (this.cmdType == ownCommandType.InitiativeUploadAnswer) {
       return new byte[] { 
         (byte)getCommandType().getIndex(), 
         (byte)getOperationObject().getIndex() };
     }
 
     if (this.cmdType == ownCommandType.ExInquireRequest) {
       return new byte[] { 
         0, (byte)getOperationObject().getIndex() };
     }
 
     return new byte[] { 
       (byte)getCommandType().getIndex(), 
       (byte)getOperationObject().getIndex() };
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
     throws Exception
   {
	   byte[] ret = GetResultData(receivePacket);
		String dhs = "00" + Integer.toHexString(((int)ret[1] & 0xFF));
		System.out.print( dhs.substring(dhs.length() - 2, dhs.length()).toUpperCase() + " ");
		String dhs1 = "00" + Integer.toHexString(((int)ret[2] & 0xFF));
		System.out.print( dhs1.substring(dhs1.length() - 2, dhs1.length()).toUpperCase() + " ");
		System.out.println("getSucceed");
	   System.out.println("Base class method cann't call.");
	   //ownOperationObject.ConfigExtensionA
	   //return new ownCommandEntry(ownCommandType.IndexOf(ret[0]), ownOperationObject.IndexOf(ret[1]), ret);//GetResultData(receivePacket)
	   throw new Exception("Base class method cann't call.");
   }
 
    protected ownCommandEntry getValue(ownCommunicateCore core, ownSignal signal, boolean waitAnswer) throws Exception
   {
     byte[] cmdBuffer = BuildCommandPackage();
     /////debug info
     //String debuginfo=DatatypeConverter.printHexBinary(cmdBuffer);
     //System.out.printf("ToSignal:0x%s\n",debuginfo);
     /////
     DatagramPacket retBuffer = null;
     synchronized (core)
     {
       retBuffer = core.sendS(cmdBuffer, signal.getIP(), signal.getPort(), waitAnswer);
     }
     if (retBuffer != null) {
    	 System.out.printf("ready to process by original logic");
    	 return BuildResult(retBuffer);
     }
     return new ownCommandEntry(getCommandType(), getOperationObject(), new byte[] { 4, (byte)getOperationObject().getIndex(), ( byte ) 255 });
     //return new ownCommandEntry(getCommandType(), getOperationObject(), new byte[] { 4, (byte)getOperationObject().getIndex(), -1 });
   }
   protected ownCommandEntry getValue(ownCommunicateCore core, ownSignal signal) throws Exception
   {
     byte[] cmdBuffer = BuildCommandPackage();
     /////debug info
     //String debuginfo=DatatypeConverter.printHexBinary(cmdBuffer);
     //System.out.printf("ToSignal:0x%s\n",debuginfo);
     /////
     DatagramPacket retBuffer = null;
     synchronized (core)
     {
       retBuffer = core.sendS(cmdBuffer, signal.getIP(), signal.getPort());
     }
     if (retBuffer != null) {
    	 //System.out.printf("*****Process by original ");
    	 return BuildResult(retBuffer);
     }
     return new ownCommandEntry(getCommandType(), getOperationObject(), new byte[] { 4, (byte)getOperationObject().getIndex(), ( byte ) 255 });
     //return new ownCommandEntry(getCommandType(), getOperationObject(), new byte[] { 4, (byte)getOperationObject().getIndex(), -1 });
   }
   public ownCommandEntry retryGetValue(ownCommunicateCore core, ownSignal signal) throws Exception{
           DatagramPacket retBuffer = null;
           synchronized(core){
                   retBuffer=core.receiveS();
           }
           if(retBuffer!=null){
                   return BuildResult(retBuffer);
           }
           return new ownCommandEntry(getCommandType(), getOperationObject(), new byte[] { 4, (byte)getOperationObject().getIndex(), ( byte ) 255 }); 
   }
   protected ownCommandEntry setValue(ownCommunicateCore core, ownSignal signal, ownCommandEntry Entry) throws Exception
   {
     this.downloadEntry = Entry;
     byte[] cmdBuffer = BuildCommandPackage();
     DatagramPacket retBuffer = null;
     synchronized (core)
     {///System.out.println("测试00000001");
       retBuffer = core.sendS(cmdBuffer, signal.getIP(), signal.getPort());
     }
     if (retBuffer != null) {//System.out.println("测试00000002");
       return BuildResult(retBuffer);
     }
     //System.out.println("测试00000003");
     return new ownCommandEntry(getCommandType(), getOperationObject(), new byte[] { 4, (byte)getOperationObject().getIndex(), -1 });
   }
 
   protected ownCommandEntry deleteValue(ownCommunicateCore core, ownSignal signal) throws Exception
   {
	   try
	   {
	     byte[] cmdBuffer = BuildCommandPackage();
	     DatagramPacket retBuffer = null;
	     
	     retBuffer = core.sendS(cmdBuffer, signal.getIP(), signal.getPort());
	 
	     if (retBuffer != null) {
	       return BuildResult(retBuffer);
	     }
	   }
	   catch(Exception e)
	   {
		   System.out.println(e.toString());
	   }
     return new ownCommandEntry(getCommandType(), getOperationObject(), new byte[] { 4, (byte)getOperationObject().getIndex(), -1 });
   }
 
   protected void response(ownCommunicateCore core, ownSignal signal) throws Exception
   {
     byte[] cmdBuffer = BuildCommandPackage();
 
     core.sendS(cmdBuffer, signal.getIP(), signal.getPort(), false);
   }
 
   protected void response(ownCommunicateCore core, String IPAddress, int Port) throws Exception
   {
     byte[] cmdBuffer = BuildCommandPackage();
 
     core.sendS(cmdBuffer, IPAddress, Port, false);
   }
 
   public static enum ownCommandType
   {
     InquireRequest(0, "查询请求"), SetUpRequest(1, "设置请求"), SetUpRequestNoAnswer(2, "设置请求，不需要应答"), 
     InquireSucceedAnswer(3, "查询正常应答"), InquireErrorAnswer(4, "查询错误应答"), SetUpAnswer(5, "设置应答"), 
     InitiativeUpload(6, "主动上传"), InitiativeUploadAnswer(7, "主动上传确认应答"), DeleteOperation(8, "删除操作"), 
     DeleteAnswer(9, "删除应答"), Known(-1, "未知"), ExInquireRequest(10, "查询请求");
 
     private int idx;
     private String name;
 
     private ownCommandType(int Index, String Name) { this.idx = Index;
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
 
     public static ownCommandType IndexOf(int Index) {
       switch (Index) {
       case 0:
         return InquireRequest;
       case 1:
         return SetUpRequest;
       case 2:
         return SetUpRequestNoAnswer;
       case 3:
         return InquireSucceedAnswer;
       case 4:
         return InquireErrorAnswer;
       case 5:
         return SetUpAnswer;
       case 6:
         return InitiativeUpload;
       case 7:
         return InitiativeUploadAnswer;
       case 8:
         return DeleteOperation;
       case 9:
         return DeleteAnswer;
       case 10:
         return ExInquireRequest;
       }
       return Known;
     }
   }
 
   public static enum ownOperationObject
   {
     Known(-1, "错误"), 
     SignalBaseInformation(1, "信号机基本参数"), 
     SignalOnlineStatus(2, "信号机在线状态"), 
     CrossingChannelizationInfo(3, "路口渠化信息"), 
     OutputConfiguration(4, "输出配置相关信息"), 
     Detector(5, "检测器相关信息"), 
     OutputStatus(6, "输出状态"), 
     CurrentControlScheme(7, "当前控制方案"), 
     ControlSchemeConfiguration(8, "控制方案配置"), 
     PhaseConfiguration(9, "相位配置"), 
     CenterManualControl(10, "中心手动控制"), 
     PresetGreenLigthPhase(11, "预设放行相位"), 
     CenterSecretControl(12, "中心特勤控制"), 
     DailyScheduleForWeekly(13, "周日调度"), 
     TimeIntervalSchedule(14, "日期段调度信息"), 
     DailyPlan(15, "日计划"), 
     CurrentConfiguration(16, "当前配置"), 
     SignalTime(17, "信号机时间"), 
     FaultInfo(18, "错误信息"), 
     DetectionData(19, "检测器数据"), 
     QueueLength(20, "排队长度"), 
     DetectionPeriod(21, "检测周期"), 
     ControlSchemeList(22, "控制方案列表"), 
     RestartNews(23, "重启消息"), 
     ConflictRules(24, "冲突规则表"), 
     IPAndAddressAndPort(25, "IP地址及端口号"), 
     PedestrianLights(26, "行人灯检测"), 
     DiagnosticDebugMode(27, "诊断调试模式设置"), 
     DeviceInformation(28, "诊断调试模式设置"), 
 
     BasicParameterSettings(29, "基本参数设置"), 
     FanAndHeaterQueryAndConfig(-1, "风扇/加热器查询与设置"), 
 
     ExpirationPeriodSet(30, "有效期设置"), 
     TrafficSignsDayplan(31, "交通标志日计划"), 
     TrafficSigns(32, "交通标志"), 
     InPhaseControl(33, "驻相控制"), 
     AssignationPhaseControl(34, "驻相控制"), 
     CenterManualSecretControl(35, "中心手动控制特勤"), 
     AdjacentOverflowControl(36, "中心手动控制特勤"), 
     TrainPriorityControl(37, "火车优先控制"), 
     BusPriorityControl(38, "公交优先控制"), 
     HandheldRemoteControl(390, "手持遥控控制"), 
     SerialNumber(39, "序列号"), 
     TouchScreenManualControl(40, "触摸屏手动控制"), 
     SpecialHours(41, "特殊时段"), 
     CurrentSchedule(42, "当前调度"), 
     CheckTime(43, "对时"), 
     LightGroupBrightness(44, "灯组亮度"), 
     PedestrianCrossing(45, "行人过街"), 
     ControlPriority(46, "控制优先级"), 
     InductionInfo(47, "诱导信息"), 
     Temperature(48, "温度信息"), 
     Countdown(49, "倒计时"), 
 
     InductionInfoControl(50, "诱导信息控制"), 
 
     MobilePhoneAlarm(55, "手机报警相关"), 
     PulseCountdownConfiguration(560, "脉冲倒计时配置"), 
     TrafficGudiceScreen(56, "诱导屏配置"), 
     DegradedModeConfig(57, "降级模式设置"), 
 
     CommunicationPortSettings(58, "通信端口设置"), 
     SystemComponents(59, "系统构成"), 
     CrossingInformation(60, "路口信息"), 
 
     OperationalRecords(61, "操作记录"), 
     CopySignal(62, "拷贝信号机相关"), 
     ChannelDetectionConfiguration(63, "通道检测配置"), 
     ChannelConfiguration(64,"通道配置相关消息"), 
	 TGuidanceTemplate(65,"诱导信息模板相关"),
	 TGuidanceRule(66,"诱导规则设置"),
	 GuardSwitch(67, "防盗开关"),
	 AutomaticSwitch(68,"自动开关机设置"),
	 ConfigExtensionA(70, "配置数据扩展"),
	 HandControlInfo(71, "手持遥控信息"),
     SignalTimeNew(245, "信号机时间(新)" ),
     VoltageCurrentValue(246, "电压电流检测值"),
     CurrentCommunicationStatus(248, "当前通信状态"), 
     SecretDetectionConfiguration(250, "特勤检测配置"),
     BRTPhaseSetting(251, "BRT相位设置"), 
     ConventionalCountdownSet(252, "常规倒计时设置"), 
 
     NewSignal(253, "新建信号机"), 
     VoltageDetectionThreshold(254, "电压检测阀值");
     
 
     private int idx;
     private String name;
 
     private ownOperationObject(int Index, String Name) { this.idx = Index;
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
 
     public static ownOperationObject IndexOf(int Index) {
       switch (Index) {
       case 1:
         return SignalBaseInformation;
       case 2:
         return SignalOnlineStatus;
       case 3:
         return CrossingChannelizationInfo;
       case 4:
         return OutputConfiguration;
       case 5:
         return Detector;
       case 6:
         return OutputStatus;
       case 7:
         return CurrentControlScheme;
       case 8:
         return ControlSchemeConfiguration;
       case 9:
         return PhaseConfiguration;
       case 10:
         return CenterManualControl;
       case 11:
         return PresetGreenLigthPhase;
       case 12:
         return CenterSecretControl;
       case 13:
         return DailyScheduleForWeekly;
       case 14:
         return TimeIntervalSchedule;
       case 15:
         return DailyPlan;
       case 16:
         return CurrentConfiguration;
       case 17:
         return SignalTime;
       case 18:
         return FaultInfo;
       case 19:
         return DetectionData;
       case 20:
         return QueueLength;
       case 21:
         return DetectionPeriod;
       case 22:
         return ControlSchemeList;
       case 23:
         return RestartNews;
       case 24:
         return ConflictRules;
       case 25:
         return IPAndAddressAndPort;
       case 26:
         return PedestrianLights;
       case 27:
         return DiagnosticDebugMode;
       case 28:
         return DeviceInformation;
       case 29:
         return BasicParameterSettings;
       case 30:
         return ExpirationPeriodSet;
       case 31:
         return TrafficSignsDayplan;
       case 32:
         return TrafficSigns;
       case 33:
         return InPhaseControl;
       case 34:
         return AssignationPhaseControl;
       case 35:
         return CenterManualSecretControl;
       case 36:
         return AdjacentOverflowControl;
       case 37:
         return TrainPriorityControl;
       case 38:
         return BusPriorityControl;
       case 390:
         return HandheldRemoteControl;
       case 39:
         return SerialNumber;
       case 40:
         return TouchScreenManualControl;
       case 41:
         return SpecialHours;
       case 42:
         return CurrentSchedule;
       case 43:
         return CheckTime;
       case 44:
         return LightGroupBrightness;
       case 45:
         return PedestrianCrossing;
       case 46:
         return ControlPriority;
       case 47:
         return InductionInfo;
       case 48:
         return Temperature;
       case 49:
         return Countdown;
       case 50:
         return InductionInfoControl;
       case 55:
         return MobilePhoneAlarm;
       case 560:
         return PulseCountdownConfiguration;
       case 56:
         return TrafficGudiceScreen;
       case 57:
         return DegradedModeConfig;
       case 58:
         return CommunicationPortSettings;
       case 59:
         return SystemComponents;
       case 60:
         return CrossingInformation;
       case 61:
         return OperationalRecords;
       case 62:
         return CopySignal;
       case 63:
         return ChannelDetectionConfiguration;
       case 245:
			return ownOperationObject.SignalTimeNew;
       case 246:
    	   return VoltageCurrentValue;
       case 248:
         return CurrentCommunicationStatus;
       case 250:
    	   return SecretDetectionConfiguration;
       case 251:
         return BRTPhaseSetting;
       case 252:
         return ConventionalCountdownSet;
       case 253:
         return NewSignal;
       case 254:
         return VoltageDetectionThreshold;
       }
 
       return Known;
     }
   }
 }
