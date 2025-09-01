 package communicate.ownCommand;
 
 public class ownSignalBaseInformationEntry extends ownCommandEntry
 {
   public int maxPhase;
   public int maxPrePassPhase;
   public int maxTimingSchemeCount;
   public int maxInductionSchemeCount;
   public int maxCoordinationSchemeCount;
   public int maxAreaCoordinationSchemeCount;
   public int maxDailyPlanCount;
   public int maxNumberOfWeekSchedule;
   public int maxNumberOfHolidaySchedule;
   public int maxDetectorCount;
   public String softVersion;
   public int configuredPerPassPhaseCount;
   public int configuredTimingSchemeCount;
   public int configuredInductionSchemeCount;
   public int configuredCoordinationSchemeCount;
   public int configuredAreaCoordinationSchemeCount;
   public int configuredDailyPlanCount;
   public int configuredNumberOfWeekSchedule;
   public int configuredNumberOfHolidaySchedule;
   public int configuredDetectorCount;
   public int faultCount;
   public String signalDeviceNumber;
   public String signalInternalVersion;
   public int configuredMaxSecretPhaseCount;
   public int configuredMaxTrafficSignsDailyPlanNumber;
   public int configuredMaxTrafficSignsNumber;
   public int configuredCoordinationInductionSchemeCount;
   public int currentControlPriority;
   public int configuredSpecialHoursCount;
   public int maxAdaptiveSchemeCount;
   public int configuredAdaptiveSchemeCount;
   public int maxMobileNumberCount;
   public int configuredMobileNumberCount;
   public int currentLightGroupBrightness;
   public int configuredTrainSchemeCount;
   public int configuredInducedInfoCount;
   public int operationRecordCount;
   public int configuredBusPhaseCount;
   public int configuredTGTemplatgeCount;
   public int configuredTGRulesCount;
   public int configuredTGScreenCount;
 
   public ownSignalBaseInformationEntry(byte[] deviceResultBuffer)
   {
     super(ownCommandBase.ownCommandType.IndexOf(deviceResultBuffer[0]), ownCommandBase.ownOperationObject.SignalBaseInformation, deviceResultBuffer);
   }
 
   public String getErrorMessage()
   {
     if (this.objType == ownCommandBase.ownCommandType.InquireErrorAnswer) {
       switch (this.devBuffer[2]) {
       case 0:
         return "";
       case 1:
         return "消息长度错误。";
       case 2:
         return this.reserveErrorMessage + "对象不支持。";
       }
       return "未知错误。";
     }
 
     return "";
   }
 }
