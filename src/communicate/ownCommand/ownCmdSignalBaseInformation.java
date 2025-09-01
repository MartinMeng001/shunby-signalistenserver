 package communicate.ownCommand;
 
 import communicate.smpCommunicate.ownSignal;
 import java.net.DatagramPacket;
 import java.util.Vector;
import org.apache.commons.lang3.StringUtils;
 
 public class ownCmdSignalBaseInformation extends ownCommandBase
 {
   private ownSignalBaseInformationCommand[] sendCommand;
 
   private ownCmdSignalBaseInformation(ownCommandBase.ownCommandType CommandType, ownCommandBase.ownOperationObject OperationObject)
   {
     super(CommandType, ownCommandBase.ownOperationObject.SignalBaseInformation);
   }
 
   public ownCmdSignalBaseInformation(ownCommandBase.ownCommandType CommandType) {
     super(CommandType, ownCommandBase.ownOperationObject.SignalBaseInformation);
   }
 
   public ownSignalBaseInformationEntry getValue(ownCommunicateCore core, ownSignal signal, ownSignalBaseInformationCommand[] Command) throws Exception
   {
     this.sendCommand = Command;
     return (ownSignalBaseInformationEntry)super.getValue(core, signal);
   }
 
   protected byte[] BuildCommandPackage() throws Exception {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       Vector buffer = new Vector();
       buffer.add(Integer.valueOf(getCommandType().getIndex()));
       buffer.add(Integer.valueOf(getOperationObject().getIndex()));
       buffer.add(Integer.valueOf(this.sendCommand.length));
       for (int i = 0; i < this.sendCommand.length; i++) {
         buffer.add(Integer.valueOf(this.sendCommand[i].getIndex()));
       }
       return ConvertToByteArray(buffer);
     }
     return super.BuildCommandPackage();
   }
 
   protected ownCommandEntry BuildResult(DatagramPacket receivePacket)
     throws Exception
   {
     if (this.cmdType == ownCommandBase.ownCommandType.InquireRequest) {
       byte[] tmp = GetResultData(receivePacket);
 
       ownSignalBaseInformationEntry ret = new ownSignalBaseInformationEntry(tmp);
 
       if (ret.objType == ownCommandBase.ownCommandType.InquireSucceedAnswer) {
         int i = 3;
         while (i < tmp.length) {
           ownSignalBaseInformationCommand cmd = ownSignalBaseInformationCommand.IndexOf(tmp[i]);
           i++;
           if (i < tmp.length) {
             if (cmd == ownSignalBaseInformationCommand.maxPhase) {
               ret.maxPhase = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.maxPrePassPhase) {
               ret.maxPrePassPhase = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.maxTimingSchemeCount) {
               ret.maxTimingSchemeCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.maxInductionSchemeCount) {
               ret.maxInductionSchemeCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.maxCoordinationSchemeCount) {
               ret.maxCoordinationSchemeCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.maxAreaCoordinationSchemeCount) {
               ret.maxAreaCoordinationSchemeCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.maxDailyPlanCount) {
               ret.maxDailyPlanCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.maxNumberOfWeekSchedule) {
               ret.maxNumberOfWeekSchedule = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.maxNumberOfHolidaySchedule) {
               ret.maxNumberOfHolidaySchedule = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.maxDetectorCount) {
               ret.maxDetectorCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.softVersion)
             {
               String[] softVersionPart = new String[4];
               for (int index = 0; index < 4; i++) {
                 softVersionPart[index] = Integer.valueOf(tmp[i] & 0xFF).toString();
 
                 index++;
               }
 
               ret.softVersion = StringUtils.join(softVersionPart, ".");
             }
             else if (cmd == ownSignalBaseInformationCommand.configuredPerPassPhaseCount) {
               ret.configuredPerPassPhaseCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredTimingSchemeCount) {
               ret.configuredTimingSchemeCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredInductionSchemeCount) {
               ret.configuredInductionSchemeCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredCoordinationSchemeCount) {
               ret.configuredCoordinationSchemeCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredAreaCoordinationSchemeCount) {
               ret.configuredAreaCoordinationSchemeCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredDailyPlanCount) {
               ret.configuredDailyPlanCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredNumberOfWeekSchedule) {
               ret.configuredNumberOfWeekSchedule = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredNumberOfHolidaySchedule) {
               ret.configuredNumberOfHolidaySchedule = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredDetectorCount) {
               ret.configuredDetectorCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.faultCount) {
               ret.faultCount = ((tmp[(i + 1)] & 0xFF) * 256 + (tmp[i] & 0xFF));
               i += 2;
             } else if (cmd == ownSignalBaseInformationCommand.signalDeviceNumber)
             {
               String[] signalDeviceNumberPart = new String[8];
               for (int index = 0; index < 8; i++) {
                 signalDeviceNumberPart[index] = Integer.valueOf(tmp[i] & 0xFF).toString();
 
                 index++;
               }
 
               ret.signalDeviceNumber = StringUtils.join(signalDeviceNumberPart, ".");
             }
             else if (cmd == ownSignalBaseInformationCommand.signalInternalVersion)
             {
               ret.signalInternalVersion = (Integer.valueOf(tmp[i] & 0xFF).toString() + ".");
               ret.signalInternalVersion = (ret.signalInternalVersion + Integer.valueOf(tmp[(i + 1)] & 0xFF).toString() + ".");
               ret.signalInternalVersion = (ret.signalInternalVersion + Integer.valueOf(tmp[(i + 2)] & 0xFF).toString() + ".");
               ret.signalInternalVersion = (ret.signalInternalVersion + Integer.valueOf(tmp[(i + 3)] & 0xFF).toString() + ".");
               ret.signalInternalVersion = (ret.signalInternalVersion + Integer.valueOf(tmp[(i + 4)] & 0xFF).toString() + ".");
               ret.signalInternalVersion += Integer.valueOf(tmp[(i + 5)] & 0xFF).toString();
               i += 6;
             }
             else if (cmd == ownSignalBaseInformationCommand.configuredMaxSecretPhaseCount) {
               ret.configuredMaxSecretPhaseCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredMaxTrafficSignsDailyPlanNumber) {
               ret.configuredMaxTrafficSignsDailyPlanNumber = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredMaxTrafficSignsNumber) {
               ret.configuredMaxTrafficSignsNumber = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredCoordinationInductionSchemeCount) {
               ret.configuredCoordinationInductionSchemeCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.currentControlPriority) {
               ret.currentControlPriority = ownCommandBase.byteArrayToInt(new byte[] { (byte)(tmp[i] & 0xFF), (byte)(tmp[(i + 1)] & 0xFF) });
               i += 2;
             }
             else if (cmd == ownSignalBaseInformationCommand.configuredSpecialHoursCount) {
               ret.configuredSpecialHoursCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.maxAdaptiveSchemeCount) {
               ret.maxAdaptiveSchemeCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredAdaptiveSchemeCount) {
               ret.configuredAdaptiveSchemeCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.maxMobileNumberCount) {
               ret.maxMobileNumberCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredMobileNumberCount) {
               ret.configuredMobileNumberCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.currentLightGroupBrightness) {
               ret.currentLightGroupBrightness = (tmp[i] & 0xFF);
               i++;
             }
             else if (cmd == ownSignalBaseInformationCommand.configuredTrainSchemeCount) {
               ret.configuredTrainSchemeCount = (tmp[i] & 0xFF);
               i++;
             } else if (cmd == ownSignalBaseInformationCommand.configuredInducedInfoCount) {
               ret.configuredInducedInfoCount = (tmp[i] & 0xFF);
               i++;
             }
             else if (cmd == ownSignalBaseInformationCommand.operationRecordCount) {
               ret.operationRecordCount = ownCommandBase.byteArrayToInt(new byte[] { (byte)(tmp[i] & 0xFF), (byte)(tmp[(i + 1)] & 0xFF) });
               i += 2;
             }
             else if (cmd == ownSignalBaseInformationCommand.configuredBusPhaseCount) {
               ret.configuredBusPhaseCount = (tmp[i] & 0xFF);
               i++;
             }
             else if ( cmd == ownSignalBaseInformationCommand.configuredTGTemplatgeCount ) {
					ret.configuredTGTemplatgeCount = ( ( int ) tmp[i] & 0xFF );
					i++;				
				}
			else if ( cmd == ownSignalBaseInformationCommand.configuredTGRulesCount ) {
				ret.configuredTGRulesCount = ( ( int ) tmp[i] & 0xFF );
				i++;			
			}else if ( cmd == ownSignalBaseInformationCommand.configuredTGScreenCount ) {
				ret.configuredTGScreenCount = ( ( int ) tmp[i] & 0xFF );
				i++;	
			}
           }
         }
 
       }
 
       return ret;
     }
     return super.BuildResult(receivePacket);
   }
 
   public static enum ownSignalBaseInformationCommand
   {
     maxPhase(1), 
     maxPrePassPhase(2), 
     maxTimingSchemeCount(3), 
     maxInductionSchemeCount(4), 
     maxCoordinationSchemeCount(5), 
     maxAreaCoordinationSchemeCount(6), 
     maxDailyPlanCount(7), 
     maxNumberOfWeekSchedule(8), 
     maxNumberOfHolidaySchedule(9), 
     maxDetectorCount(10), 
     softVersion(11), 
     configuredPerPassPhaseCount(12), 
     configuredTimingSchemeCount(13), 
     configuredInductionSchemeCount(14), 
     configuredCoordinationSchemeCount(15), 
     configuredAreaCoordinationSchemeCount(16), 
     configuredDailyPlanCount(17), 
     configuredNumberOfWeekSchedule(18), 
     configuredNumberOfHolidaySchedule(19), 
     configuredDetectorCount(20), 
     faultCount(21), 
     signalDeviceNumber(22), 
 
     signalInternalVersion(23), 
 
     configuredMaxSecretPhaseCount(24), 
     configuredMaxTrafficSignsDailyPlanNumber(25), 
     configuredMaxTrafficSignsNumber(26), 
 
     configuredCoordinationInductionSchemeCount(27), 
 
     currentControlPriority(28), 
 
     configuredSpecialHoursCount(29), 
     maxAdaptiveSchemeCount(30), 
     configuredAdaptiveSchemeCount(31), 
     maxMobileNumberCount(32), 
     configuredMobileNumberCount(33), 
     currentLightGroupBrightness(34), 
 
     configuredTrainSchemeCount(35), 
     configuredInducedInfoCount(36), 
 
     operationRecordCount(37), 
     configuredBusPhaseCount(38),
     configuredTGTemplatgeCount(39),
	 configuredTGRulesCount(40),
	configuredTGScreenCount(41);
 
     private int idx;
 
     private ownSignalBaseInformationCommand(int Index)
     {
       this.idx = Index;
     }
 
     public void setIndex(int Index) {
       this.idx = Index;
     }
 
     public int getIndex() {
       return this.idx;
     }
 
     public static ownSignalBaseInformationCommand IndexOf(int Index) throws Exception {
       switch (Index) {
       case 1:
         return maxPhase;
       case 2:
         return maxPrePassPhase;
       case 3:
         return maxTimingSchemeCount;
       case 4:
         return maxInductionSchemeCount;
       case 5:
         return maxCoordinationSchemeCount;
       case 6:
         return maxAreaCoordinationSchemeCount;
       case 7:
         return maxDailyPlanCount;
       case 8:
         return maxNumberOfWeekSchedule;
       case 9:
         return maxNumberOfHolidaySchedule;
       case 10:
         return maxDetectorCount;
       case 11:
         return softVersion;
       case 12:
         return configuredPerPassPhaseCount;
       case 13:
         return configuredTimingSchemeCount;
       case 14:
         return configuredInductionSchemeCount;
       case 15:
         return configuredCoordinationSchemeCount;
       case 16:
         return configuredAreaCoordinationSchemeCount;
       case 17:
         return configuredDailyPlanCount;
       case 18:
         return configuredNumberOfWeekSchedule;
       case 19:
         return configuredNumberOfHolidaySchedule;
       case 20:
         return configuredDetectorCount;
       case 21:
         return faultCount;
       case 22:
         return signalDeviceNumber;
       case 23:
         return signalInternalVersion;
       case 24:
         return configuredMaxSecretPhaseCount;
       case 25:
         return configuredMaxTrafficSignsDailyPlanNumber;
       case 26:
         return configuredMaxTrafficSignsNumber;
       case 27:
         return configuredCoordinationInductionSchemeCount;
       case 28:
         return currentControlPriority;
       case 29:
         return configuredSpecialHoursCount;
       case 30:
         return maxAdaptiveSchemeCount;
       case 31:
         return configuredAdaptiveSchemeCount;
       case 32:
         return maxMobileNumberCount;
       case 33:
         return configuredMobileNumberCount;
       case 34:
         return currentLightGroupBrightness;
       case 35:
         return configuredTrainSchemeCount;
       case 36:
         return configuredInducedInfoCount;
       case 37:
         return operationRecordCount;
       case 38:
         return configuredBusPhaseCount;
		case 39:
			return configuredTGTemplatgeCount; 
		case 40:
			return configuredTGRulesCount;
		case 41:
			return configuredTGScreenCount;          
       }
 
       throw new Exception("Kunown command.");
     }
   }
 }
