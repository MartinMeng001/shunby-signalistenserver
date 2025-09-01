package communicate.sbCommand;

import communicate.smpCommunicate.sbSignal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class sbCommandBase {

    private static SimpleDateFormat signalDateFormat = new SimpleDateFormat("yyMMddHHmmss");

    public static byte ConvertOne(char src) {
        switch (src) {
            case '1':
                return 0x01;
            case '2':
                return 0x02;
            case '3':
                return 0x03;
            case '4':
                return 0x04;
            case '5':
                return 0x05;
            case '6':
                return 0x06;
            case '7':
                return 0x07;
            case '8':
                return 0x08;
            case '9':
                return 0x09;
            case '0':
                return 0x00;
            case 'A':
            case 'a':
                return 0x0A;
            case 'B':
            case 'b':
                return 0x0B;
            case 'C':
            case 'c':
                return 0x0C;
            case 'D':
            case 'd':
                return 0x0D;
            case 'E':
            case 'e':
                return 0x0E;
            case 'F':
            case 'f':
                return 0x0F;
            default:
                return 0x00;
        }
    }

    public static byte ConvertToHex(String Str) {
        byte hi = ConvertOne(Str.charAt(0));
        byte lo = ConvertOne(Str.charAt(1));

        return (byte) ((hi << 4) | (lo));
    }

    public static int GetUTCOffset() {
        TimeZone timeZone = TimeZone.getDefault();
        return timeZone.getOffset(new Date().getTime());
    }

    public static long ConvertZoneToUTC(long ZoneTime) {
        return ZoneTime - GetUTCOffset();
    }

    public static Date ConvertZoneToUTC(Date ZoneTime) {
        return ConvertMSToDate(ConvertDateToMS(ZoneTime) - GetUTCOffset());
    }

    public static long ConvertUTCToZone(long UTCTime) {
        return UTCTime + GetUTCOffset();
    }

    public static Date ConvertUTCToZone(Date UTCTime) {
        return ConvertMSToDate(ConvertDateToMS(UTCTime) + GetUTCOffset());
    }

    public static Date ConvertMSToDate(long MilliSecond) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(MilliSecond);
        return cal.getTime();
    }

    public static long ConvertDateToMS(Date dTime) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(dTime);
        return cal.getTimeInMillis();
    }
    //protected sbCommandType cmdType;
    protected sbOperationObject cmdOperationObject;
    protected sbCommandEntry downloadEntry;

    // 构造器
    public sbCommandBase(sbOperationObject OperationObject) { //sbCommandType CommandType, 
        //cmdType = CommandType;
        cmdOperationObject = OperationObject;
    }

    // 属性
    //public sbCommandType getCommandType() { return this.cmdType; }
    public sbOperationObject getOperationObject() {
        return this.cmdOperationObject;
    }

    // 内部方法	================================================================
    // 将 int 数据转化为 byte 数组
    protected static byte[] intToByteArray(final int integer, int byteCount) {
        int count = byteCount > 4 ? 4 : byteCount;
        byte[] byteArray = new byte[count];
        for (int i = 0; i < count; i++) {
            byteArray[i] = (byte) (integer >> (8 * i));
        }

        return (byteArray);
    }
    // 将 byte 数组转化为 int 数据

    protected static int byteArrayToInt(byte[] src) {
        int value = 0;
        byte[] b;
        b = new byte[src.length];
        for (int i = 0; i < src.length; i++) {
            b[src.length - i - 1] = src[i];
        }

        for (int i = 0; i < b.length; i++) {
            int shift = (b.length - 1 - i) * 8;
            value += (b[i] & 0x000000FF) << shift;
        }
        return value;
    }

    protected static byte getVerifyCode(byte[] data) {
        byte ret = data[0];
        for (int i = 1; i < data.length; i++) {
            ret = (byte) (ret ^ data[i]);
        }
        return ret;
    }
    //flag : flag=0取 低四位 字节；flag=1取 高四位 字节  

    protected static int getFourByte(byte data, int flag) {
        int tmp = 0;
        if (flag == 0) {
            tmp = (data & 0xFF) & 0xF;
        } else {
            tmp = (data & 0xFF) >> 4;
        }
        return tmp;
    }

    protected static byte MergerDecimalToByte(int HighNumber, int LowNumber) {
        int high = HighNumber * 16;
        int low = LowNumber;

        return (byte) (high | low);
    }
    public static String converByteToString(byte data){
            return String.format("%d", (int)(data&0xFF));
    }
    public static String convertASCIIToString(byte data) {
            if(data==0)return "0";
        return String.valueOf((char) (data & 0xff));
    }

    // 子类继承方法	============================================================
    // 生成下发命令包
    protected byte[] BuildCommandPackage() throws Exception {

        // Default 4 byte package, DeviceAddress [0x00] + Command + Value [0x00] + VerifyCode
        byte[] ret = new byte[4];
        ret[0] = 0x00;
        ret[1] = (byte) this.getOperationObject().getIndex();
        ret[2] = 0x00;
        ret[3] = getVerifyCode(ret);

        return ret;
    }

    // 生成返回的数据对象
    protected sbCommandEntry BuildResult(byte[] receivePacket) throws Exception {
        throw new Exception("Base class method cann't call.");
    }

    protected byte[] getCommandBuffer(byte[] matterBuffer) {

        byte[] cmdBuffer = new byte[matterBuffer.length + 6];
        cmdBuffer[0] = (byte) 0x53;
        cmdBuffer[1] = (byte) 0x42;
        cmdBuffer[2] = (byte) 0x44;
        cmdBuffer[3] = (byte) 0x5A;
        for (int i = 4; i < cmdBuffer.length - 2; i++) {
            cmdBuffer[i] = matterBuffer[i - 4];
        }
        cmdBuffer[cmdBuffer.length - 2] = (byte) 0xAA;
        cmdBuffer[cmdBuffer.length - 1] = (byte) 0x55;
        return cmdBuffer;
    }

        // 从设备获取数据 
        protected sbCommandEntry getValue( sbSignal signal ) throws Exception {
                this.downloadEntry = null;
                // Get command matter package
                byte[] cmdBuffer = getCommandBuffer( this.BuildCommandPackage() );
                // Send and return
                System.out.println("4U send cmd for getvalue");
                byte[] ret = null;    
//                try {
//                	if(signal.isIs4Gmode()) {                		
//                		int count = 0;
//                		while(true) {
//                			ret = sbSignal.corePort4G.SendWithHeader(cmdBuffer, signal.getIP());
//                			if(ret != null || count>2) {
//                				signal.setLastUsedTime();
//                				System.out.println("get Result ok 4U, 4G mode");
//                				break;
//                			}else {
//                				count++;
//                				System.out.println("failed 4U, 4G mode");
//                				//Thread.sleep( 1000 );
//                				break;
//                			}
//                		}
//                	}else {
//                        int count = 0;
//                        System.out.println("4U no 4G mode send cmd for getvalue 001");
//                        while ( true ) {
//                                ret = signal.getListenPort().sendS( cmdBuffer, true );
//                                if ( ( ret != null ) || ( count > 2 ) ) {
//                                        if(ret!=null)signal.setLastUsedTime();
//                                        System.out.println("send ok or timeout, quit");
//                                        break;
//                                } else {
//                                        count++;
//                                        System.out.println("failed, return");
//                                        //signal.getListenPort().DisconnectionSignal();
//                                        break;
//                                }
//                        }
//                	}
//                } catch(Exception e) {
//                        System.out.println("4U get value Exception="+e.toString());
//                }
                return this.BuildResult( ret );
        }

		protected sbCommandEntry setValue( sbSignal signal, sbCommandEntry Entry ) throws Exception {

				this.downloadEntry = Entry;

				// Get command matter package
				byte[] cmdBuffer = getCommandBuffer( this.BuildCommandPackage() );
				byte[] ret = null;
//            	if(signal.isIs4Gmode()) {
////            		while(true) {
////            			ret = sbSignal.corePort4G.SendWithHeader(cmdBuffer, signal.getIP());
////            			if(ret != null) {
////            				signal.setLastUsedTime();
////            				System.out.println("get Result ok 4U, 4G mode");
////            				break;
////            			}else {
////            				System.out.println("failed 4U, 4G mode");
////            			}
////            		}
//            		int count = 0;
//            		while(true) {
//            			ret = sbSignal.corePort4G.SendWithHeader(cmdBuffer, signal.getIP());
//            			if(ret != null || count>2) {
//            				signal.setLastUsedTime();
//            				System.out.println("get Result ok 4U, 4G mode");
//            				break;
//            			}else {
//            				count++;
//            				System.out.println("failed 4U, 4G mode");
//            				Thread.sleep( 1000 );
//            			}
//            		}
//            	}else {
//					int count = 0;
//					while ( true ) {
//							ret = signal.getListenPort().sendS( cmdBuffer, true );
//							if ( ( ret != null ) || ( count > 2 ) ) {
//									break;
//							} else {
//									count++;
//									signal.getListenPort().DisconnectionSignal();
//									Thread.sleep( 1000 );
//							}
//					}
//            	}
				return this.BuildResult( ret );
		}

		protected sbCommandEntry deleteValue( sbSignal signal ) throws Exception {

				this.downloadEntry = null;

				// Get command matter package
				byte[] cmdBuffer = getCommandBuffer( this.BuildCommandPackage() );

				// Send and return
				byte[] ret = null;
//            	if(signal.isIs4Gmode()) {
//            		int count = 0;
//            		while(true) {
//            			ret = sbSignal.corePort4G.SendWithHeader(cmdBuffer, signal.getIP());
//            			if(ret != null || count>2) {
//            				signal.setLastUsedTime();
//            				System.out.println("get Result ok 4U, 4G mode");
//            				break;
//            			}else {
//            				count++;
//            				System.out.println("failed 4U, 4G mode");
//            				Thread.sleep( 1000 );
//            			}
//            		}
//            	}else {
//					int count = 0;
//					while ( true ) {
//							ret = signal.getListenPort().sendS( cmdBuffer, true );
//							if ( ( ret != null ) || ( count > 2 ) ) {
//									break;
//							} else {
//									count++;
//									signal.getListenPort().DisconnectionSignal();
//									Thread.sleep( 1000 );
//							}
//					}
//            	}
				return this.BuildResult( ret );
		}

    // 定义	===================================================================
    // 命令类型
    public enum sbCommandType {

        InquireRequest(0, "查询请求"), SetUpRequest(1, "设置请求"), SetUpRequestNoAnswer(2, "设置请求，不需要应答"),
        InquireSucceedAnswer(3, "查询正常应答"), InquireErrorAnswer(4, "查询错误应答"), SetUpAnswer(5, "设置应答"),
        InitiativeUpload(6, "主动上传"), InitiativeUploadAnswer(7, "主动上传确认应答"), DeleteOperation(8, "删除操作"),
        DeleteAnswer(9, "删除应答"), Known(-1, "未知");
        private int idx;
        private String name;

        private sbCommandType(int Index, String Name) {
            this.idx = Index;
            this.name = Name;
        }

        public void setIndex(int Index) {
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

        public static sbCommandType IndexOf(int Index) {
            switch (Index) {
                case 0:
                    return sbCommandType.InquireRequest;
                case 1:
                    return sbCommandType.SetUpRequest;
                case 2:
                    return sbCommandType.SetUpRequestNoAnswer;
                case 3:
                    return sbCommandType.InquireSucceedAnswer;
                case 4:
                    return sbCommandType.InquireErrorAnswer;
                case 5:
                    return sbCommandType.SetUpAnswer;
                case 6:
                    return sbCommandType.InitiativeUpload;
                case 7:
                    return sbCommandType.InitiativeUploadAnswer;
                case 8:
                    return sbCommandType.DeleteOperation;
                case 9:
                    return sbCommandType.DeleteAnswer;
                default:
                    return sbCommandType.Known;
            }
        }
    }

    // 命令对象
    public enum sbOperationObject {

        Known(-1, "错误"),
        CommunicateStart(0x80, "开始通讯"),
        CommunicateStop(0x81, "通讯结束"),
        SystemInitialization(0x82, "系统初始化"),
        SetSignalTime(0x87, "修改时间"),
        GetSignalTime(0x88, "获取时间"),
        GetCurrentPeriod(0x8A, "获取当前时段列表"),
        GetSpecifiedPeriod(0x8B, "获取指定时段列表"),
        SetSpecifiedPeriod(0x8C, "设定指定时段列表"),
        QuerySensingParameters(0x9A, "查询感应参数"),
        SetSensingParameters(0x9B, "设置感应参数"),
        QueryVehicleParameters(0x9C, "查询车辆线圈参数"),
        SetVehicleParameters(0x9D, "修改车辆线圈参数"),
        FlowAutomaticallyUploaded(0x9E, "流量自动上传"),
        FailureAutomaticallyUploaded(0xA0, "故障自动上传"),
        QueryAFault(0xA1, "查询一条故障"),
        FaultQuery(0xA2, "故障查询"),
        FaultAddRepairTime(0xAA, "故障添加修复时间"),
        ClearAllFault(0xA9, "清除全部故障"),
        ForceChangeSignalState(0xB5, "强制改变信号状态指令"),
        UnforcingInstruction(0xE7, "取消强制指令"),
        SetSignalControlMode(0xB6, "设置信号机控制模式"),
        GetSignalControlMode(0xB8, "获取信号机控制模式"),
        GetSignalSchemeStatus(0xB7, "获取信号机方案状态"),
        StepInstruction(0xBB, "步进指令"),
        GetCurrentSchemeList(0xBE, "获取当前方案列表"),
        GetCurrentPhaseGreenLightRuntime(0xBF, "获取当前相位绿灯时长"),
        GetSpecifiedSchemeList(0xC0, "获取指定方案列表"),
        GetGreenConflictParameters(0xE2, "获取绿冲突参数"),
        SetGreenConflictParameters(0xE3, "设置绿冲突参数"),
        GetOutputDetection(0xE4, "获取输出检测"),
        SetOutputDetection(0xE5, "设置输出检测"),
        GetSignalStatus(0xE6, "获取信号灯状态"),
        SetSignalStatus(0xE9, "设置信号灯状态"),
        ResetSignal(0xE8, "复位信号机"),
        SetFlowAutoSend(0xEA, "设置流量自动发送"),
        SetTimePeriod(0xEC, "设置时段"),
        SetSpecifiedSchemeList(0xED, "修改指定方案列表"),
        SetGreenWave(0xEE, "设置绿波带"),
        QueryGreenWave(0xEF, "查询绿波带"),
        SetGreenWaveOne(0xE1, "设置绿波带（单条）"),
        QueryGreenWaveOne(0xE0, "查询绿波带（单条）"),
        QueryBRT(0xD0, "查询BRT"),
        SetBRT(0xF0, " 设置BRT"),
        QueryFlow(0xF1, "查询流量"),
        QueryFieldCode(0xF2, "查询区域码");
        // Private
        private int idx;
        private String name;

        private sbOperationObject(int Index, String Name) {
            this.idx = Index;
            this.name = Name;
        }

        public void setIndex(int Index) {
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

        public static sbOperationObject IndexOf(int Index) {
            switch (Index) {
                case 0x80:
                    return sbOperationObject.CommunicateStart;
                case 0x81:
                    return sbOperationObject.CommunicateStop;
                case 0x87:
                    return sbOperationObject.SetSignalTime;
                case 0x88:
                    return sbOperationObject.GetSignalTime;
                case 0x8A:
                    return sbOperationObject.GetCurrentPeriod;
                case 0x8B:
                    return sbOperationObject.GetSpecifiedPeriod;
                case 0x8C:
                    return sbOperationObject.SetSpecifiedPeriod;
                case 0x9A:
                    return sbOperationObject.QuerySensingParameters;
                case 0x9B:
                    return sbOperationObject.SetSensingParameters;
                case 0x9C:
                    return sbOperationObject.QueryVehicleParameters;
                case 0x9D:
                    return sbOperationObject.SetVehicleParameters;
                case 0x9E:
                    return sbOperationObject.FlowAutomaticallyUploaded;
                case 0xA0:
                    return sbOperationObject.FailureAutomaticallyUploaded;
                case 0xA1:
                    return sbOperationObject.QueryAFault;
                case 0xA2:
                    return sbOperationObject.FaultQuery;
                case 0xA8:
                    return sbOperationObject.FaultAddRepairTime;
                case 0xA9:
                    return sbOperationObject.ClearAllFault;
                case 0xB5:
                    return sbOperationObject.ForceChangeSignalState;
                case 0xE7:
                    return sbOperationObject.UnforcingInstruction;
                case 0xB6:
                    return sbOperationObject.SetSignalControlMode;
                case 0xB8:
                    return sbOperationObject.GetSignalControlMode;
                case 0xB7:
                    return sbOperationObject.GetSignalSchemeStatus;
                case 0xBB:
                    return sbOperationObject.StepInstruction;
                case 0xBE:
                    return sbOperationObject.GetCurrentSchemeList;
                case 0xBF:
                    return sbOperationObject.GetCurrentPhaseGreenLightRuntime;
                case 0xC0:
                    return sbOperationObject.GetSpecifiedSchemeList;
                case 0xE2:
                    return sbOperationObject.GetGreenConflictParameters;
                case 0xE3:
                    return sbOperationObject.SetGreenConflictParameters;
                case 0xE4:
                    return sbOperationObject.GetOutputDetection;
                case 0xE5:
                    return sbOperationObject.SetOutputDetection;
                case 0xE6:
                    return sbOperationObject.GetSignalStatus;
                case 0xE9:
                    return sbOperationObject.SetSignalStatus;
                case 0xE8:
                    return sbOperationObject.ResetSignal;
                case 0xEA:
                    return sbOperationObject.SetFlowAutoSend;
                case 0xEC:
                    return sbOperationObject.SetTimePeriod;
                case 0xED:
                    return sbOperationObject.SetSpecifiedSchemeList;
                case 0xEE:
                    return sbOperationObject.SetGreenWave;
                case 0xEF:
                    return sbOperationObject.QueryGreenWave;
                case 0xD0:
                    return sbOperationObject.QueryBRT;
                case 0xF0:
                    return sbOperationObject.SetBRT;
                case 0xF1:
                    return sbOperationObject.QueryFlow;
                case 0xF2:
                        return sbOperationObject.QueryFieldCode;
                default:
                    return sbOperationObject.Known;
            }
        }
    }
}
