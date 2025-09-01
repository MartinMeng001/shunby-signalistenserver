 package communicate.ownCommand;
 
 import java.util.Vector;
 
 public class ownDetectorEntry extends ownCommandEntry
 {
   public final Vector<ownDetector> detectors = new Vector();
 
   public ownDetectorEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.Detector, deviceResultBuffer);
   }
 
   public ownDetectorEntry() {
     this(new byte[] { (byte)ownCommandBase.ownCommandType.SetUpRequest.getIndex() });
   }
 
   public int getDetectorCount()
   {
     return this.detectors.size();
   }
 
   public ownDetector AddDetector() {
     return new ownDetector();
   }
 
   public void RemoveDetector(int index) {
     this.detectors.remove(index);
   }
 
   public String getErrorMessage() {
     if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer) {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误。";
       case 2:
         return "检测器编号有误。";
       }
       return "未知错误。";
     }
 
     return ""; } 
   public class ownDetector { private int detectorNumber;
     private ownDetectorEntry.ownDetectorType detectorType;
     private ownDetectorFunction detectorFunction;
     private ownDetectorEntry.ownPositionDirection detectorPositionDirection;
     private int detectorPositionLaneNumber;
     private String detectorIP;
     private int detectorPort;
     private int DistanceFromStopLine;
     private int SaturatedShare;
     private int SaturatedTime;
     private int SaturatedCount;
     private int phno;
     private boolean Enabled;
 
     public ownDetector() {  } 
     public void setDistanceFromStopLine(int DistanceFromStopLine) { this.DistanceFromStopLine = DistanceFromStopLine; }
 
     public void setSaturatedShare(int SaturatedShare)
     {
       this.SaturatedShare = SaturatedShare;
     }
 
     public void setSaturatedTime(int SaturatedTime) {
       this.SaturatedTime = SaturatedTime;
     }
 
     public void setSaturatedCount(int SaturatedCount) {
       this.SaturatedCount = SaturatedCount;
     }
 
     public void setEnabled(boolean Enabled) {
       this.Enabled = Enabled;
     }
 
     public int getDistanceFromStopLine() {
       return this.DistanceFromStopLine;
     }
 
     public int getSaturatedShare() {
       return this.SaturatedShare;
     }
 
     public int getSaturatedTime() {
       return this.SaturatedTime;
     }
 
     public int getSaturatedCount() {
       return this.SaturatedCount;
     }
 
     public boolean isEnabled() {
       return this.Enabled;
     }
     public int getPhno() {
       return this.phno;
     }
 
     public void setPhno(int phno) {
       this.phno = phno;
     }
 
     public int getIPPart(int PartIndex)
     {
       String[] ips = this.detectorIP.replace('.', ':').split(":");
       return Integer.parseInt(ips[(PartIndex - 1)]);
     }
 
     public int getDetectorNumber() {
       return this.detectorNumber;
     }
 
     public void setDetectorNumber(int detectorNumber) {
       this.detectorNumber = detectorNumber;
     }
 
     public ownDetectorEntry.ownDetectorType getDetectorType() {
       return this.detectorType;
     }
 
     public void setDetectorType(ownDetectorEntry.ownDetectorType detectorType) {
       this.detectorType = detectorType;
     }
 
     public ownDetectorFunction getDetectorFunction() {
       return this.detectorFunction;
     }
 
     public void setDetectorFunction(ownDetectorFunction detectorFunction) {
       this.detectorFunction = detectorFunction;
     }
 
     public ownDetectorEntry.ownPositionDirection getDetectorPositionDirection() {
       return this.detectorPositionDirection;
     }
 
     public void setDetectorPositionDirection(ownDetectorEntry.ownPositionDirection detectorPositionDirection)
     {
       this.detectorPositionDirection = detectorPositionDirection;
     }
 
     public int getDetectorPositionLaneNumber() {
       return this.detectorPositionLaneNumber;
     }
 
     public void setDetectorPositionLaneNumber(int detectorPositionLaneNumber) {
       this.detectorPositionLaneNumber = detectorPositionLaneNumber;
     }
 
     public String getDetectorIP() {
       return this.detectorIP;
     }
 
     public void setDetectorIP(String detectorIP) {
       this.detectorIP = detectorIP;
     }
 
     public int getDetectorPort() {
       return this.detectorPort;
     }
 
     public void setDetectorPort(int detectorPortLowByte) {
       this.detectorPort = detectorPortLowByte;
     }
 
     public ownDetectorFunction NewDetectorFunction(int DetectorFunction) {
       return new ownDetectorFunction(DetectorFunction);
     }
 
     public ownDetectorFunction NewDetectorFunction() {
       return new ownDetectorFunction(); } 
     public class ownDetectorFunction { private boolean phaseRequest;
       private boolean sensingControl;
       private boolean collectionFlow;
       private boolean collectionQueueLength;
       private boolean buspriority;
       private boolean signalPriority;
       private boolean reserve1;
       private boolean reserve2;
 
       public boolean getPhaseRequest() { return this.phaseRequest; }
 
       public void setPhaseRequest(boolean phaseRequest)
       {
         this.phaseRequest = phaseRequest;
       }
 
       public boolean getSensingControl() {
         return this.sensingControl;
       }
 
       public void setSensingControl(boolean sensingControl) {
         this.sensingControl = sensingControl;
       }
 
       public boolean getCollectionFlow() {
         return this.collectionFlow;
       }
 
       public void setCollectionFlow(boolean collectionFlow) {
         this.collectionFlow = collectionFlow;
       }
 
       public boolean getCollectionQueueLength() {
         return this.collectionQueueLength;
       }
 
       public void setCollectionQueueLength(boolean collectionQueueLength) {
         this.collectionQueueLength = collectionQueueLength;
       }
 
       public boolean getBuspriority() {
         return this.buspriority;
       }
 
       public void setBuspriority(boolean buspriority) {
         this.buspriority = buspriority;
       }
 
       public boolean getSignalPriority() {
         return this.signalPriority;
       }
 
       public void setSignalPriority(boolean signalPriority) {
         this.signalPriority = signalPriority;
       }
 
       public boolean getReserve1() {
         return this.reserve1;
       }
 
       public void setReserve1(boolean reserve1) {
         this.reserve1 = reserve1;
       }
 
       public boolean getReserve2() {
         return this.reserve2;
       }
 
       public void setReserve2(boolean reserve2) {
         this.reserve2 = reserve2;
       }
 
       public ownDetectorFunction(int DetectorFunction)
       {
         this.phaseRequest = ownDetectorEntry.this.BitValue(DetectorFunction, 1);
         this.sensingControl = ownDetectorEntry.this.BitValue(DetectorFunction, 2);
         this.collectionFlow = ownDetectorEntry.this.BitValue(DetectorFunction, 3);
         this.collectionQueueLength = ownDetectorEntry.this.BitValue(DetectorFunction, 4);
         this.buspriority = ownDetectorEntry.this.BitValue(DetectorFunction, 5);
         this.signalPriority = ownDetectorEntry.this.BitValue(DetectorFunction, 6);
         this.reserve1 = ownDetectorEntry.this.BitValue(DetectorFunction, 7);
         this.reserve2 = ownDetectorEntry.this.BitValue(DetectorFunction, 8);
       }
 
       public ownDetectorFunction() {
         this.phaseRequest = false;
         this.sensingControl = false;
         this.collectionFlow = false;
         this.collectionQueueLength = false;
         this.buspriority = false;
         this.signalPriority = false;
         this.reserve1 = false;
         this.reserve2 = false;
       }
     }
   }
 
   public static enum ownDetectorType
   {
     Undeploy(0), Video(1), Sensing(2), Geomagnetic(3);
 
     private int idx;
 
     private ownDetectorType(int Index) {
       this.idx = Index;
     }
 
     public void setIndex(int Index) {
       this.idx = Index;
     }
 
     public int getIndex() {
       return this.idx;
     }
 
     public static ownDetectorType IndexOf(int Index) throws Exception {
       switch (Index) {
       case 1:
         return Video;
       case 2:
         return Sensing;
       case 3:
         return Geomagnetic;
       }
       return Undeploy;
     }
   }
 
   public static enum ownPositionDirection
   {
     NorthEntrance(1), NorthExit(2), 
     EastEntrance(3), EastExit(4), 
     SouthEntrance(5), SouthExit(6), 
     WestEntrance(7), WestExit(8);
 
     private int idx;
 
     private ownPositionDirection(int Index) { this.idx = Index; }
 
     public void setIndex(int Index)
     {
       this.idx = Index;
     }
 
     public int getIndex() {
       return this.idx;
     }
 
     public static ownPositionDirection IndexOf(int Index) throws Exception {
       switch (Index) {
       case 2:
         return NorthExit;
       case 3:
         return EastEntrance;
       case 4:
         return EastExit;
       case 5:
         return SouthEntrance;
       case 6:
         return SouthExit;
       case 7:
         return WestEntrance;
       case 8:
         return WestExit;
       }
       return NorthEntrance;
     }
   }
 }
