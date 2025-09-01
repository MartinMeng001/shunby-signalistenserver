/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.smpCommunicate;

import communicate.ownCommand.ownCmdSignalBaseInformation;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import communicate.ownCommand.ownCommandEntry;
import communicate.ownCommand.ownCrossingChannelizationInfoEntry;

/**
 *
 * @author Liyan
 */
public class ownBatchTask {

		public ownSignal TaskSignal = null;
		public ownCommandType CommandType = ownCommandBase.ownCommandType.Known;
		public ownOperationObject CommandOperation = ownCommandBase.ownOperationObject.Known;
		public Object TaskSetting = null;
		public ownCommandEntry TaskResult = null;

		public ownBatchTask( ownSignal Signal, ownCommandType cmdType, ownOperationObject cmdOperation, Object Settings ) throws Exception {

				if ( Signal == null ) {
						throw new Exception( "Signal not initialization." );
				}
				if ( cmdType == ownCommandType.Known ) {
						throw new Exception( "Command type not initialization." );
				}
				if ( cmdOperation == ownOperationObject.Known ) {
						throw new Exception( "Command operation not initialization." );
				}

				this.TaskSignal = Signal;
				this.CommandType = cmdType;
				this.CommandOperation = cmdOperation;
				this.TaskSetting = Settings;
		}

		public void Execute() {
				switch ( CommandOperation ) {
						case SignalBaseInformation:
								TaskResult = TaskSignal.getSignalBaseInformation( ( ownCmdSignalBaseInformation.ownSignalBaseInformationCommand[] ) TaskSetting );
								break;
						case SignalOnlineStatus:
								TaskResult = TaskSignal.getSignalOnlineStatus();
								break;
						case CrossingChannelizationInfo:
								switch ( CommandType ) {
										case InquireRequest:
												TaskResult = TaskSignal.getCrossingChannelizationInfo();
												break;
										case SetUpRequest:
												TaskResult = TaskSignal.setCrossingChannelizationInfo( ( ownCrossingChannelizationInfoEntry ) TaskSetting );
												break;
										default:
												break;
								}
								break;
						case OutputConfiguration:
								break;
						case Detector:
								break;
						case OutputStatus:
								break;
						case CurrentControlScheme:
								break;
						case ControlSchemeConfiguration:
								break;
						case PhaseConfiguration:
								break;
						case CenterManualControl:
								break;
						case PresetGreenLigthPhase:
								break;
						case CenterSecretControl:
								break;
						case DailyScheduleForWeekly:
								break;
						case TimeIntervalSchedule:
								break;
						case DailyPlan:
								break;
						case CurrentConfiguration:
								break;
						case SignalTime:
								break;
						case FaultInfo:
								break;
						case DetectionData:
								break;
						case QueueLength:
								break;
						case DetectionPeriod:
								break;
						case ControlSchemeList:
								break;
						case RestartNews:
								break;
						case ConflictRules:
								break;
						case IPAndAddressAndPort:
								break;
						case PedestrianLights:
								break;
						case DiagnosticDebugMode:
								break;
						case DeviceInformation:
								break;
						case FanAndHeaterQueryAndConfig:
								break;
						case ExpirationPeriodSet:
								break;
						case TrafficSignsDayplan:
								break;
						case TrafficSigns:
								break;
						case InPhaseControl:
								break;
						case AssignationPhaseControl:
								break;
						case CenterManualSecretControl:
								break;
						case AdjacentOverflowControl:
								break;
						case TrainPriorityControl:
								break;
						case BusPriorityControl:
								break;
						case HandheldRemoteControl:
								break;
						case TouchScreenManualControl:
								break;
						case SpecialHours:
								break;
						case CurrentSchedule:
								break;
						case CheckTime:
								break;
						case LightGroupBrightness:
								break;
						case PedestrianCrossing:
								break;
						case ControlPriority:
								break;
						case InductionInfo:
								break;
						case Temperature:
								break;
						case Countdown:
								break;
						case NewSignal:
								break;
						case VoltageDetectionThreshold:
								break;
						default:
								break;
				}
		}
}
