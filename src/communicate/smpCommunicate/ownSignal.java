package communicate.smpCommunicate;

import java.util.Vector;

import communicate.ownCommand.*;
import communicate.ownCommand.ownCmdCurrentConfiguration.ownCurrentConfigurationCommand;
import communicate.ownCommand.ownCmdSignalBaseInformation.ownSignalBaseInformationCommand;
import communicate.ownCommand.ownCommandBase.ownCommandType;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import communicate.ownCommand.ownControlSchemeConfigurationEntry.ownControlSchemeControlMode;
import communicate.ownCommand.ownTimeIntervalScheduleEntry.ownScheduleType;

public class ownSignal extends smpSignal {
	
	public static boolean debugOutput = false;

	private ownCommunicateCore mainPort = null;
	private ownCommunicateCore listenPort = null;
	private Monitoring scanThread = null;
	public smpPortBuffer receiveBuffer = new smpPortBuffer();

	

	protected ownSignal(String IPAddress, int Port, ownCommunicateCore MainPort, ownCommunicateCore ListenPort ) throws Exception 
	{
		super(IPAddress, Port);
		this.mainPort = MainPort;
		this.setListenPort( ListenPort );
	}
	public ownSignal(String IPAddress, int Port, ownCommunicateCore MainPort ) throws Exception 
	{
		this(IPAddress, Port, MainPort, MainPort );
	}
	
	private ownSignal ( String IPAddress, int Port ) throws Exception
	{
		super( IPAddress, Port );
	}
	
	
	public ownCommunicateCore getListenPort()
	{
		return listenPort;
	}
	
	public void setListenPort( ownCommunicateCore newListenPort )
	{
		if ( listenPort == newListenPort ) return;

		if ( ( scanThread != null ) && ( scanThread.isAlive() ) )
		{
			try
			{
				scanThread.interrupt();
				scanThread.join();
				scanThread = null;
			}
			catch ( Exception ex ) {}
		}
		
		if ( listenPort != null )
		{
			listenPort.removeSignal( this );
		}
		if ( newListenPort != null )
		{
			newListenPort.addSignal( this );
		}
		
		this.listenPort = newListenPort; 
		this.scanThread = new Monitoring();
		scanThread.start();
	}
	
	// 2.1
			public ownSignalBaseInformationEntry getSignalBaseInformation( ownSignalBaseInformationCommand[] Command ) {
					try {
							ownCmdSignalBaseInformation cmdObj = new ownCmdSignalBaseInformation( ownCommandType.InquireRequest );
							return cmdObj.getValue( mainPort, this, Command );
					} catch ( Exception ex ) {
							return new ownSignalBaseInformationEntry( new byte[]{ 4, ( byte ) ownOperationObject.SignalBaseInformation.getIndex(), -1 } );
					}
			}

			// 2.2 
			public ownSignalOnlineStatusEntry getSignalOnlineStatus() {
					try {
							ownCmdSignalOnlineStatus cmdObj = new ownCmdSignalOnlineStatus( ownCommandType.InquireRequest );
							return cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownSignalOnlineStatusEntry( new byte[]{ 4, ( byte ) ownOperationObject.SignalOnlineStatus.getIndex(), -1 } );
					}
			}

			// 2.3 
			public ownCrossingChannelizationInfoEntry getCrossingChannelizationInfo() {
					try {
							ownCmdCrossingChannelizationInfo cmdObj = new ownCmdCrossingChannelizationInfo( ownCommandType.InquireRequest );
							return cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
	                                    System.out.println(ex.toString());
							return new ownCrossingChannelizationInfoEntry( new byte[]{ 4, ( byte ) ownOperationObject.CrossingChannelizationInfo.getIndex(), -1 } );
					}
			}

			public ownCrossingChannelizationInfoSetAnswer setCrossingChannelizationInfo( ownCrossingChannelizationInfoEntry channelizationInfo ) {
					try {
							ownCmdCrossingChannelizationInfo cmdObj = new ownCmdCrossingChannelizationInfo( ownCommandType.SetUpRequest );
							return ( ownCrossingChannelizationInfoSetAnswer ) cmdObj.setValue( mainPort, this, channelizationInfo );
					} catch ( Exception ex ) {
							return new ownCrossingChannelizationInfoSetAnswer( new byte[]{ 5, ( byte ) ownOperationObject.CrossingChannelizationInfo.getIndex(), -1, 0 } );
					}
			}

			// 2.4 �������
			public ownOutputConfigurationEntry getOutputConfiguration() {
					try {
							ownCmdOutputConfiguration cmdObj = new ownCmdOutputConfiguration( ownCommandType.InquireRequest );
							return cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownOutputConfigurationEntry( new byte[]{ 4, ( byte ) ownOperationObject.OutputConfiguration.getIndex(), -1 } );
					}
			}

			public ownOutputConfigurationSetAnswer setOutputConfiguration( ownOutputConfigurationEntry OutputConfiguration ) {
					try {
							ownCmdOutputConfiguration cmdObj = new ownCmdOutputConfiguration( ownCommandType.SetUpRequest );
							return ( ownOutputConfigurationSetAnswer ) cmdObj.setValue( mainPort, this, OutputConfiguration );
					} catch ( Exception ex ) {
							return new ownOutputConfigurationSetAnswer( new byte[]{ 5, ( byte ) ownOperationObject.OutputConfiguration.getIndex(), -1, 0 } );
					}
			}

			// 2.5 ����������
			public ownDetectorEntry getDetector( int[] Detectors ) {
					try {
							ownCmdDetecotor cmdObj = new ownCmdDetecotor( ownCommandType.InquireRequest );
							return cmdObj.getValue( mainPort, this, Detectors );
					} catch ( Exception ex ) {
							return new ownDetectorEntry( new byte[]{ 4, ( byte ) ownOperationObject.Detector.getIndex(), -1 } );
					}
			}

			public ownDetectorSetAnswer setDetector( ownDetectorEntry Detector ) {
					try {
							ownCmdDetecotor cmdObj = new ownCmdDetecotor( ownCommandType.SetUpRequest );
							return ( ownDetectorSetAnswer ) cmdObj.setValue( mainPort, this, Detector );
					} catch ( Exception ex ) {
							return new ownDetectorSetAnswer( new byte[]{ 5, ( byte ) ownOperationObject.Detector.getIndex(), -1, 0 } );
					}
			}

			// 2.6 �����״̬
			public ownOutputStatusEntry getOutputStatus() {
					try {
							ownCmdOutputStatus cmdObj = new ownCmdOutputStatus( ownCommandType.InquireRequest );
							return cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownOutputStatusEntry( new byte[]{ 4, ( byte ) ownOperationObject.OutputStatus.getIndex(), -1 } );
					}
			}

			public ownCurrentControlSchemeEntry getCurrentControlScheme() {
					try {
							ownCmdCurrentControlScheme cmdObj = new ownCmdCurrentControlScheme( ownCommandType.InquireRequest );
							return cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownCurrentControlSchemeEntry( new byte[]{ 4, ( byte ) ownOperationObject.CurrentControlScheme.getIndex(), -1 } );
					}
			}
			public ownCurrentControlSchemeSetAnswer setCurrentControlScheme( ownCurrentControlSchemeSetEntry ControlScheme ) {
					try {
							ownCmdCurrentControlScheme cmdObj = new ownCmdCurrentControlScheme( ownCommandType.SetUpRequest );
							return ( ownCurrentControlSchemeSetAnswer ) cmdObj.setValue( mainPort, this, ControlScheme );
					} catch ( Exception ex ) {
							return new ownCurrentControlSchemeSetAnswer( new byte[]{ 5, ( byte ) ownOperationObject.CurrentControlScheme.getIndex(), -1, 0 } );
					}
			}

			public ownControlSchemeConfigurationEntry getControlSchemeConfiguration( ownControlSchemeControlMode QueryMode, int SchemeNo ) {
					try {
							ownCmdControlSchemeConfiguration cmdObj = new ownCmdControlSchemeConfiguration( ownCommandType.InquireRequest );
							return cmdObj.getValue( mainPort, this, QueryMode, SchemeNo );
					} catch ( Exception ex ) {
							return new ownControlSchemeConfigurationEntry( new byte[]{ 4, ( byte ) ownOperationObject.ControlSchemeConfiguration.getIndex(), -1 } );
					}
			}

			public ownControlSchemeConfigurationSetAnswer setControlSchemeConfiguration( ownControlSchemeConfigurationEntry ControlScheme ) {
					try {
							ownCmdControlSchemeConfiguration cmdObj = new ownCmdControlSchemeConfiguration( ownCommandType.SetUpRequest );
							return ( ownControlSchemeConfigurationSetAnswer ) cmdObj.setValue( mainPort, this, ControlScheme );
					} catch ( Exception ex ) {
							return new ownControlSchemeConfigurationSetAnswer( new byte[]{ 5, ( byte ) ownOperationObject.ControlSchemeConfiguration.getIndex(), -1, 0 } );
					}
			}

			public ownControlSchemeConfigurationSetAnswer deleteControlSchemeConfiguration( ownControlSchemeControlMode QueryMode, int SchemeNo ) {
					try {
							ownCmdControlSchemeConfiguration cmdObj = new ownCmdControlSchemeConfiguration( ownCommandType.DeleteOperation );
							return ( ownControlSchemeConfigurationSetAnswer ) cmdObj.deleteValue( mainPort, this, QueryMode, SchemeNo );
					} catch ( Exception ex ) {
							return new ownControlSchemeConfigurationSetAnswer( new byte[]{ 5, ( byte ) ownOperationObject.ControlSchemeConfiguration.getIndex(), -1, 0 } );
					}
			}

			// 2.9 ��λ����
			public ownPhaseConfigurationEntry getPhaseConfigurationEntry( ownControlSchemeControlMode QueryMode, int SchemeNo, int PhaseNo ) {
					try {
							ownCmdPhaseConfiguration cmdObj = new ownCmdPhaseConfiguration( ownCommandType.InquireRequest );
							return cmdObj.getValue( mainPort, this, QueryMode, SchemeNo, PhaseNo );
					} catch ( Exception ex ) {
							return new ownPhaseConfigurationEntry( new byte[]{ 4, ( byte ) ownOperationObject.PhaseConfiguration.getIndex(), -1 } );
					}
			}

			public ownPhaseConfigurationSetAnswer setPhaseConfigurationEntry( ownPhaseConfigurationEntry PhaseConfiguration ) {
					try {
							ownCmdPhaseConfiguration cmdObj = new ownCmdPhaseConfiguration( ownCommandType.SetUpRequest );
							return ( ownPhaseConfigurationSetAnswer ) cmdObj.setValue( mainPort, this, PhaseConfiguration );
					} catch ( Exception ex ) {
							return new ownPhaseConfigurationSetAnswer( new byte[]{ 5, ( byte ) ownOperationObject.PhaseConfiguration.getIndex(), -1, 0 } );
					}
			}

			public ownPhaseConfigurationSetAnswer deletePhaseConfigurationEntry( ownControlSchemeControlMode QueryMode, int SchemeNo, int PhaseNo ) {
					try {
							ownCmdPhaseConfiguration cmdObj = new ownCmdPhaseConfiguration( ownCommandType.DeleteOperation );
							return ( ownPhaseConfigurationSetAnswer ) cmdObj.deleteValue( mainPort, this, QueryMode, SchemeNo, PhaseNo );
					} catch ( Exception ex ) {
							return new ownPhaseConfigurationSetAnswer( new byte[]{ 5, ( byte ) ownOperationObject.PhaseConfiguration.getIndex(), -1, 0 } );
					}
			}

			// 2.10 �����ֶ�����
			public ownCenterManualControlSetAnswer setCenterManualControlSet( ownCenterManualControlSetEntry CenterManualControl ) {
					try {
							ownCmdCenterManualControlSet cmdObj = new ownCmdCenterManualControlSet( ownCommandType.SetUpRequest );
							return ( ownCenterManualControlSetAnswer ) cmdObj.setValue( mainPort, this, CenterManualControl );
					} catch ( Exception ex ) {
						System.out.println("中心控制异常");
						System.out.println(ex.toString());
							return new ownCenterManualControlSetAnswer( new byte[]{ ( byte ) ownCommandType.SetUpAnswer.getIndex(),
											( byte ) ownOperationObject.CenterManualControl.getIndex(), -1, 0 } );
					}
			}

			// 2.11 Ԥ�������λ�����Ϣ
			public ownPresetGreenLightPhaseEntry getPresetGreenLightPhase( int QueryCount, int[] PhaseNo ) {
					try {
							ownCmdPresetGreenLightPhase cmdObj = new ownCmdPresetGreenLightPhase( ownCommandType.InquireRequest );
							return ( ownPresetGreenLightPhaseEntry ) cmdObj.getValue( mainPort, this, QueryCount, PhaseNo );
					} catch ( Exception ex ) {
							return new ownPresetGreenLightPhaseEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.PresetGreenLigthPhase.getIndex(), -1 } );
					}
			}

			public ownPresetGreenLightPhaseSetAnswer setPresetGreenLigthPhase( ownPresetGreenLightPhaseEntry PresetGreenLigthPhase ) {
					try {
							ownCmdPresetGreenLightPhase cmdObj = new ownCmdPresetGreenLightPhase( ownCommandType.SetUpRequest );
							return ( ownPresetGreenLightPhaseSetAnswer ) cmdObj.setValue( mainPort, this, PresetGreenLigthPhase );
					} catch ( Exception ex ) {
							return new ownPresetGreenLightPhaseSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.PresetGreenLigthPhase.getIndex(), -1 } );
					}
			}

			public ownPresetGreenLightPhaseSetAnswer deletePresetGreenLigthPhase( int PhaseNo ) {
					try {
							ownCmdPresetGreenLightPhase cmdObj = new ownCmdPresetGreenLightPhase( ownCommandType.DeleteOperation );
							return ( ownPresetGreenLightPhaseSetAnswer ) cmdObj.deleteValue( mainPort, this, PhaseNo );
					} catch ( Exception ex ) {
							return new ownPresetGreenLightPhaseSetAnswer( new byte[]{
											( byte ) ownCommandType.DeleteAnswer.getIndex(), ( byte ) ownOperationObject.PresetGreenLigthPhase.getIndex(), -1 } );
					}
			}

			// 2.12 �������ڿ���
			public ownCenterSecretControlEntry getCenterSecretControl( int QueryCount, int[] RouteNo ) {
					try {
							ownCmdCenterSecretControl cmdObj = new ownCmdCenterSecretControl( ownCommandType.InquireRequest );
							return ( ownCenterSecretControlEntry ) cmdObj.getValue( mainPort, this, QueryCount, RouteNo );
					} catch ( Exception ex ) {
							return new ownCenterSecretControlEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.CenterSecretControl.getIndex(), -1 } );
					}
			}

			public ownCenterSecretControlSetAnswer setCenterSecretControl( ownCenterSecretControlEntry CenterSecretControl ) {
					try {
							ownCmdCenterSecretControl cmdObj = new ownCmdCenterSecretControl( ownCommandType.SetUpRequest );
							return ( ownCenterSecretControlSetAnswer ) cmdObj.setValue( mainPort, this, CenterSecretControl );
					} catch ( Exception ex ) {
							return new ownCenterSecretControlSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.CenterSecretControl.getIndex(), -1 } );
					}
			}

			public ownCenterSecretControlSetAnswer deleteCenterSecretControl( int RouteNo ) {
					try {
							ownCmdCenterSecretControl cmdObj = new ownCmdCenterSecretControl( ownCommandType.DeleteOperation );
							return ( ownCenterSecretControlSetAnswer ) cmdObj.deleteValue( mainPort, this, RouteNo );
					} catch ( Exception ex ) {
							return new ownCenterSecretControlSetAnswer( new byte[]{
											( byte ) ownCommandType.DeleteAnswer.getIndex(), ( byte ) ownOperationObject.CenterSecretControl.getIndex(), -1 } );
					}
			}

			// 2.13 ���յ���
			public ownDailyScheduleForWeeklyEntry getDailyScheduleForWeekly( int ScheduleNo ) {
					try {
							ownCmdDailyScheduleForWeekly cmdObj = new ownCmdDailyScheduleForWeekly( ownCommandType.InquireRequest );
							return ( ownDailyScheduleForWeeklyEntry ) cmdObj.getValue( mainPort, this, ScheduleNo );
					} catch ( Exception ex ) {
							return new ownDailyScheduleForWeeklyEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.DailyScheduleForWeekly.getIndex(), -1 } );
					}
			}

			public ownDailyScheduleForWeeklySetAnswer setDailyScheduleForWeekly( ownDailySchedule DailySchedule ) {
					try {
							ownCmdDailyScheduleForWeekly cmdObj = new ownCmdDailyScheduleForWeekly( ownCommandType.SetUpRequest );
							return ( ownDailyScheduleForWeeklySetAnswer ) cmdObj.setValue( mainPort, this, DailySchedule );
					} catch ( Exception ex ) {
							return new ownDailyScheduleForWeeklySetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.DailyScheduleForWeekly.getIndex(), -1 } );
					}
			}

			// 2.14
			public ownTimeIntervalScheduleEntry getTimeIntervalSchedule( int ScheduleNo, ownScheduleType ScheduleType ) {
					try {
							ownCmdTimeIntervalSchedule cmdObj = new ownCmdTimeIntervalSchedule( ownCommandType.InquireRequest );
							return ( ownTimeIntervalScheduleEntry ) cmdObj.getValue( mainPort, this, ScheduleNo, ScheduleType );
					} catch ( Exception ex ) {
							return new ownTimeIntervalScheduleEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.TimeIntervalSchedule.getIndex(), -1 } );
					}
			}

			public ownTimeIntervalScheduleSetAnswer setTimeIntervalSchedule( ownTimeIntervalScheduleEntry TimeIntervalScheduleEntry ) {
					try {
							ownCmdTimeIntervalSchedule cmdObj = new ownCmdTimeIntervalSchedule( ownCommandType.SetUpRequest );
							return ( ownTimeIntervalScheduleSetAnswer ) cmdObj.setValue( mainPort, this, TimeIntervalScheduleEntry );
					} catch ( Exception ex ) {
							return new ownTimeIntervalScheduleSetAnswer( new byte[]{ ( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.TimeIntervalSchedule.getIndex(), -1 } );
					}
			}

			public ownTimeIntervalScheduleSetAnswer deleteTimeIntervalSchedule( int RouteNo ) {
					try {
							ownCmdTimeIntervalSchedule cmdObj = new ownCmdTimeIntervalSchedule( ownCommandType.DeleteOperation );
							return ( ownTimeIntervalScheduleSetAnswer ) cmdObj.deleteValue( mainPort, this, RouteNo );
					} catch ( Exception ex ) {
							return new ownTimeIntervalScheduleSetAnswer( new byte[]{
											( byte ) ownCommandType.DeleteAnswer.getIndex(), ( byte ) ownOperationObject.TimeIntervalSchedule.getIndex(), -1 } );
					}
			}

			public ownDailyPlanSetAnswer deleteDailyPlan( int PlanNo ) {
				try {
					ownCmdDailyPlan cmdObj = new ownCmdDailyPlan( ownCommandType.DeleteOperation );
						return ( ownDailyPlanSetAnswer ) cmdObj.deleteValue( mainPort, this, PlanNo );
				} catch ( Exception ex ) {
						return new ownDailyPlanSetAnswer( new byte[]{
										( byte ) ownCommandType.DeleteAnswer.getIndex(), ( byte ) ownOperationObject.DailyPlan.getIndex(), -1 } );
				}
		}
			// 2.15
			public ownDailyPlanEntry getDailyPlan( int PlanNo ) {
					try {
							ownCmdDailyPlan cmdObj = new ownCmdDailyPlan( ownCommandType.InquireRequest );
							return ( ownDailyPlanEntry ) cmdObj.getValue( mainPort, this, PlanNo );
					} catch ( Exception ex ) {
							return new ownDailyPlanEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.DailyPlan.getIndex(), -1 } );
					}
			}

			public ownDailyPlanSetAnswer setDailyPlan( ownDailyPlanEntry DailyPlanEntry ) {
					try {
							ownCmdDailyPlan cmdObj = new ownCmdDailyPlan( ownCommandType.SetUpRequest );
							return ( ownDailyPlanSetAnswer ) cmdObj.setValue( mainPort, this, DailyPlanEntry );
					} catch ( Exception ex ) {
							return new ownDailyPlanSetAnswer( new byte[]{ ( byte ) ownCommandType.SetUpAnswer.getIndex(),
											( byte ) ownOperationObject.DailyPlan.getIndex(), -1 } );
					}
			}

			// 2.16
			public ownCurrentConfigurationEntry getCurrentConfiguration( ownCurrentConfigurationCommand[] QueryCommand ) {
					try {
							ownCmdCurrentConfiguration cmdObj = new ownCmdCurrentConfiguration( ownCommandType.InquireRequest );
							return ( ownCurrentConfigurationEntry ) cmdObj.getValue( mainPort, this, QueryCommand );
					} catch ( Exception ex ) {
							return new ownCurrentConfigurationEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.CurrentConfiguration.getIndex(), -1 } );
					}
			}

			// 2.17
			public ownSignalTimeEntry getSignalTime() {
					try {
							ownCmdSignalTime cmdObj = new ownCmdSignalTime( ownCommandType.InquireRequest );
							return ( ownSignalTimeEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownSignalTimeEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.SignalTime.getIndex(), -1 } );
					}
			}

			public ownSignalTimeSetAnswer setSignalTime( int TimeIntervalInSeconds ) {
					try {
							ownCmdSignalTime cmdObj = new ownCmdSignalTime( ownCommandType.SetUpRequest );
							return ( ownSignalTimeSetAnswer ) cmdObj.setValue( mainPort, this, TimeIntervalInSeconds );
					} catch ( Exception ex ) {
							return new ownSignalTimeSetAnswer( new byte[]{ ( byte ) ownCommandType.SetUpAnswer.getIndex(),
											( byte ) ownOperationObject.SignalTime.getIndex(), -1 } );
					}
			}

			public ownSignalTimeEntryNew getSignalTimeNew() {
				try {
						ownCmdSignalTimeNew cmdObj = new ownCmdSignalTimeNew( ownCommandType.InquireRequest );
						return ( ownSignalTimeEntryNew ) cmdObj.getValue( mainPort, this );
				} catch ( Exception ex ) {
						return new ownSignalTimeEntryNew( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
										( byte ) ownOperationObject.SignalTimeNew.getIndex(), -1 } );
				}
		   }

			public ownSignalTimeSetAnswerNew setSignalTimeNew( ownSignalTimeEntryNew entry ) {
					try {
						   ownCmdSignalTimeNew cmdObj = new ownCmdSignalTimeNew( ownCommandType.SetUpRequest );
							return ( ownSignalTimeSetAnswerNew ) cmdObj.setValue( mainPort, this, entry );
					} catch ( Exception ex ) {
							return new ownSignalTimeSetAnswerNew( new byte[]{ ( byte ) ownCommandType.SetUpAnswer.getIndex(),
											( byte ) ownOperationObject.SignalTimeNew.getIndex(), -1 } );
					}
			}
			
			public ownGuardSwitchAnswer setGuardSwitch(ownGuardSwitchEntry entry) {
				try {
					ownCmdGuardSwitch cmdObj = new ownCmdGuardSwitch( ownCommandType.SetUpRequest );
					return ( ownGuardSwitchAnswer ) cmdObj.setValue( mainPort, this, entry);
				}catch(Exception ex) {
					return new ownGuardSwitchAnswer( new byte[]{ ( byte ) ownCommandType.SetUpAnswer.getIndex(),
							( byte ) ownOperationObject.GuardSwitch.getIndex(), -1 } );
				}
			}
			
			
			public ownGuardSwitchEntry getGuardSwitch() {
				try {
					ownCmdGuardSwitch cmdObj = new ownCmdGuardSwitch( ownCommandType.InquireRequest );
					return ( ownGuardSwitchEntry ) cmdObj.getValue( mainPort, this);
				}catch(Exception ex) {
					return new ownGuardSwitchEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
							( byte ) ownOperationObject.GuardSwitch.getIndex(), -1 } );
				}
			}
			// 2.18
			public ownFaultInfoEntry getFaultInfo( int StartIndex, int QueryCount ) {
					try {
							ownCmdFaultInfo cmdObj = new ownCmdFaultInfo( ownCommandType.InquireRequest );
							return ( ownFaultInfoEntry ) cmdObj.getValue( mainPort, this, StartIndex, QueryCount );
					} catch ( Exception ex ) {
						System.out.println("getFaultInfo Exception:"+ex.toString());
							return new ownFaultInfoEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.FaultInfo.getIndex(), -1 } );
					}
			}

			public ownFaultInfoSetAnswer deleteFaultInfo( int DeleteIndex, int DeleteCount ) {
					try {
	                                        ownCmdFaultInfo cmdObj = new ownCmdFaultInfo( ownCommandType.DeleteOperation );
	                                        return ( ownFaultInfoSetAnswer ) cmdObj.deleteValue( mainPort, this, DeleteIndex, DeleteCount );
					} catch ( Exception ex ) {
							return new ownFaultInfoSetAnswer( new byte[]{ ( byte ) ownCommandType.DeleteOperation.getIndex(),
											( byte ) ownOperationObject.FaultInfo.getIndex(), -1 } );
					}
			}
	                
	                // 2.61
	                public ownOperatorLogEntry getOperatorLog(int StartIndex, int EndIndex) throws Exception{
	                    try
	                    {
	                        ownCmdOperationLog cmdObj=new ownCmdOperationLog(ownCommandType.InquireRequest);
	                        return (ownOperatorLogEntry)cmdObj.getValue(mainPort, this, StartIndex, EndIndex);
	                    }
	                    catch(Exception e)
	                    {
	                        System.out.println(e.toString());
	                        return new ownOperatorLogEntry(new byte[]{
	                            (byte)ownCommandType.InquireErrorAnswer.getIndex(),
	                            (byte)ownOperationObject.OperationalRecords.getIndex(),
	                            -1
	                        });
	                    }
	                }
	                public ownOperationLogDeleteAnswer deleteOperatorLog(){
	                    try{
	                        ownCmdOperationLog cmdObj=new ownCmdOperationLog(ownCommandType.DeleteOperation);
	                        return (ownOperationLogDeleteAnswer)cmdObj.deleteValue(mainPort, this);
	                    }
	                    catch(Exception e)
	                    {
	                        return new ownOperationLogDeleteAnswer(new byte[]{
	                            (byte)ownCommandType.DeleteOperation.getIndex(),
	                            (byte)ownOperationObject.OperationalRecords.getIndex(),
	                            -1
	                        });
	                    }
	                }

			// 
			public ownDetectionPeriodEntry getDetectionPeriod() {
					try {
							ownCmdDetectionPeriod cmdObj = new ownCmdDetectionPeriod( ownCommandType.InquireRequest );
							return ( ownDetectionPeriodEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownDetectionPeriodEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.DetectionPeriod.getIndex(), -1 } );
					}
			}

			public ownDetectionPeriodSetAnswer setDetectionPeriod( ownDetectionPeriodEntry DetectionPeriodEntry ) {
					try {
							ownCmdDetectionPeriod cmdObj = new ownCmdDetectionPeriod( ownCommandType.SetUpRequest );
							return ( ownDetectionPeriodSetAnswer ) cmdObj.setValue( mainPort, this, DetectionPeriodEntry );
					} catch ( Exception ex ) {
							return new ownDetectionPeriodSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.DetectionPeriod.getIndex(), -1 } );
					}
			}
			// 2.22 ���Ʒ����б��ѯ

			public ownControlSchemeListEntry getControlSchemeList( ownControlSchemeControlMode _ControlMode ) {
					try {
							ownCmdControlSchemeList cmdObj = new ownCmdControlSchemeList( ownCommandType.InquireRequest );
							return ( ownControlSchemeListEntry ) cmdObj.getValue( mainPort, this, _ControlMode );
					} catch ( Exception ex ) {
							return new ownControlSchemeListEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.ControlSchemeList.getIndex(), -1 } );
					}
			}
			// 2.23������Ϣ

			public ownRestartNewsSetAnswer setRestartNews( ownRestartNewsEntry RestartNewsEntry ) {
					try {
							ownCmdRestartNews cmdObj = new ownCmdRestartNews( ownCommandType.SetUpRequest );
							return ( ownRestartNewsSetAnswer ) cmdObj.setValue( mainPort, this, RestartNewsEntry );
					} catch ( Exception ex ) {
							return new ownRestartNewsSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.RestartNews.getIndex(), -1 } );
					}
			}
			// 2.24 ��ͻ�����

			public ownConflictRulesEntry getConflictRules() {
					try {
							ownCmdConflictRules cmdObj = new ownCmdConflictRules( ownCommandType.InquireRequest );
							return ( ownConflictRulesEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownConflictRulesEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.ConflictRules.getIndex(), -1 } );
					}
			}

			public ownConflictRulesSetAnswer setConflictRules( ownConflictRulesEntry ConflictRulesEntry ) {
					try {
							ownCmdConflictRules cmdObj = new ownCmdConflictRules( ownCommandType.SetUpRequest );
							return ( ownConflictRulesSetAnswer ) cmdObj.setValue( mainPort, this, ConflictRulesEntry );
					} catch ( Exception ex ) {
							return new ownConflictRulesSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.ConflictRules.getIndex(), -1 } );
					}
			}
			// 2.25 IP��ַ���˿ں�

			public ownIPAddressAndPortEntry getIPAddressAndPort() {
					try {
							ownCmdIPAddressAndPort cmdObj = new ownCmdIPAddressAndPort( ownCommandType.InquireRequest );
							return ( ownIPAddressAndPortEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownIPAddressAndPortEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.IPAndAddressAndPort.getIndex(), -1 } );
					}
			}

			public ownIPAddressAndPortSetAnswer setIPAddressAndPort( ownIPAddressAndPortEntry IPAddressAndPortEntry ) {
					try {
							ownCmdIPAddressAndPort cmdObj = new ownCmdIPAddressAndPort( ownCommandType.SetUpRequest );
							return ( ownIPAddressAndPortSetAnswer ) cmdObj.setValue( mainPort, this, IPAddressAndPortEntry );
					} catch ( Exception ex ) {
							return new ownIPAddressAndPortSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.IPAndAddressAndPort.getIndex(), -1 } );
					}
			}

			// 2.26 ������˵�
			// Wanghb modify on 2013-04-27, by doc v1.3.17 ========
			public ownPedestrianLightsEntry getPedestrianLights() {
					try {
							ownCmdPedestrianLights cmdObj = new ownCmdPedestrianLights( ownCommandType.InquireRequest );
							return ( ownPedestrianLightsEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownPedestrianLightsEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.PedestrianLights.getIndex(), -1 } );
					}
			}

			public ownPedestrianLightsSetAnswer setPedestrianLights( ownPedestrianLightsEntry PedestrianLightsEntry ) {
					try {
							ownCmdPedestrianLights cmdObj = new ownCmdPedestrianLights( ownCommandType.SetUpRequest );
							return ( ownPedestrianLightsSetAnswer ) cmdObj.setValue( mainPort, this, PedestrianLightsEntry );
					} catch ( Exception ex ) {
							return new ownPedestrianLightsSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.PedestrianLights.getIndex(), -1 } );
					}
			}
			// 2.27 ��ϵ���ģʽ����

			public ownDiagnosticDebugModeEntry getDiagnosticDebugModeEntry() {
					try {
							ownCmdDiagnosticDebugMode cmdObj = new ownCmdDiagnosticDebugMode( ownCommandType.InquireRequest );
							return ( ownDiagnosticDebugModeEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownDiagnosticDebugModeEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.DiagnosticDebugMode.getIndex(), -1 } );
					}
			}

			public ownDiagnosticDebugModeSetAnswer setDiagnosticDebugModeSetAnswer( ownDiagnosticDebugModeEntry DiagnosticDebugModeEntry ) {
					try {
							ownCmdDiagnosticDebugMode cmdObj = new ownCmdDiagnosticDebugMode( ownCommandType.SetUpRequest );
							return ( ownDiagnosticDebugModeSetAnswer ) cmdObj.setValue( mainPort, this, DiagnosticDebugModeEntry );
					} catch ( Exception ex ) {
							return new ownDiagnosticDebugModeSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.DiagnosticDebugMode.getIndex(), -1 } );
					}
			}

			// 2.28 �豸��Ϣ�����Ϣ
			public ownDeviceInformationEntry getDeviceInformationEntry() {
					try {
							ownCmdDeviceInformation cmdObj = new ownCmdDeviceInformation( ownCommandType.InquireRequest );
							return ( ownDeviceInformationEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownDeviceInformationEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.DeviceInformation.getIndex(), -1 } );
					}
			}

			public ownDeviceInformationSetAnswer setDeviceInformationSetAnswer( ownDeviceInformationEntry DeviceInformationEntry ) {
					try {
							ownCmdDeviceInformation cmdObj = new ownCmdDeviceInformation( ownCommandType.SetUpRequest );
							return ( ownDeviceInformationSetAnswer ) cmdObj.setValue( mainPort, this, DeviceInformationEntry );
					} catch ( Exception ex ) {
							return new ownDeviceInformationSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.DeviceInformation.getIndex(), -1 } );
					}
			}

			// 2.29���÷��ȼ�����
			public ownBasicParameterSettingsEntry getBasicParameterSettings() {
					try {
							ownCmdBasicParameterSettings cmdObj = new ownCmdBasicParameterSettings( ownCommandType.InquireRequest );
							return ( ownBasicParameterSettingsEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownBasicParameterSettingsEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.BasicParameterSettings.getIndex(), -1 } );
					}
			}

			public ownBasicParameterSettingsSetAnswer setBasicParameterSettings( ownBasicParameterSettingsEntry BasicParameterSettingsEntry ) {
					try {
							ownCmdBasicParameterSettings cmdObj = new ownCmdBasicParameterSettings( ownCommandType.SetUpRequest );
							return ( ownBasicParameterSettingsSetAnswer ) cmdObj.setValue( mainPort, this, BasicParameterSettingsEntry );
					} catch ( Exception ex ) {
							return new ownBasicParameterSettingsSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.BasicParameterSettings.getIndex(), -1 } );
					}
			}

//			public ownFanAndHeaterQueryAndConfigEntry getFanAndHeaterQueryAndConfigEntry() {
//					try {
//							ownCmdFanAndHeaterQueryAndConfig cmdObj = new ownCmdFanAndHeaterQueryAndConfig( ownCommandType.InquireRequest );
//							return ( ownFanAndHeaterQueryAndConfigEntry ) cmdObj.getValue( mainPort, this );
//					} catch ( Exception ex ) {
//							return new ownFanAndHeaterQueryAndConfigEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
//											( byte ) ownOperationObject.FanAndHeaterQueryAndConfig.getIndex(), -1 } );
//					}
//			}
	//
//			public ownFanAndHeaterQueryAndConfigSetAnswer setFanAndHeaterQueryAndConfigSetAnswer( ownFanAndHeaterQueryAndConfigEntry Entry ) {
//					try {
//							ownCmdFanAndHeaterQueryAndConfig cmdObj = new ownCmdFanAndHeaterQueryAndConfig( ownCommandType.SetUpRequest );
//							return ( ownFanAndHeaterQueryAndConfigSetAnswer ) cmdObj.setValue( mainPort, this, Entry );
//					} catch ( Exception ex ) {
//							return new ownFanAndHeaterQueryAndConfigSetAnswer( new byte[]{
//											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.FanAndHeaterQueryAndConfig.getIndex(), -1 } );
//					}
//			}
	//
//			public int[] getFanAndHeaterQueryAndConfigValue() {
//					try {
//							ownCmdFanAndHeaterQueryAndConfig cmdObj = new ownCmdFanAndHeaterQueryAndConfig( ownCommandType.InquireRequest );
//							return cmdObj.getTemperatureValue( mainPort, this );
//					} catch ( Exception ex ) {
//							return new int[]{ 0, 0 };
//					}
//			}
	//
//			public ownFanAndHeaterQueryAndConfigSetAnswer setFanAndHeaterQueryAndConfigSetAnswer( int FanTemperature, int HeaterTemperature ) {
//					try {
//							ownCmdFanAndHeaterQueryAndConfig cmdObj = new ownCmdFanAndHeaterQueryAndConfig( ownCommandType.SetUpRequest );
//							return ( ownFanAndHeaterQueryAndConfigSetAnswer ) cmdObj.setValue( mainPort, this, FanTemperature, HeaterTemperature );
//					} catch ( Exception ex ) {
//							return new ownFanAndHeaterQueryAndConfigSetAnswer( new byte[]{
//											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.FanAndHeaterQueryAndConfig.getIndex(), -1 } );
//					}
//			}
			//2.30 ��Ч������
			public ownExpirationPeriodSetEntry getExpirationPeriodSet() {
					try {
							ownCmdExpirationPeriodSet cmdObj = new ownCmdExpirationPeriodSet( ownCommandType.InquireRequest );
							return ( ownExpirationPeriodSetEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownExpirationPeriodSetEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.ExpirationPeriodSet.getIndex(), -1 } );
					}
			}

			public ownExpirationPeriodSetAnswer setExpirationPeriodSet( ownExpirationPeriodSetEntry ExpirationPeriodSet ) {
					try {
							ownCmdExpirationPeriodSet cmdObj = new ownCmdExpirationPeriodSet( ownCommandType.SetUpRequest );
							return ( ownExpirationPeriodSetAnswer ) cmdObj.setValue( mainPort, this, ExpirationPeriodSet );
					} catch ( Exception ex ) {
							return new ownExpirationPeriodSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.ExpirationPeriodSet.getIndex(), -1 } );
					}
			}

			//2.31 ��ͨ��־�ռƻ������Ϣ
			public ownTrafficSignsDayplanEntry getTrafficSignsDayplan( int DayplanNo ) {
					try {
							ownCmdTrafficSignsDayplan cmdObj = new ownCmdTrafficSignsDayplan( ownCommandType.InquireRequest );
							return ( ownTrafficSignsDayplanEntry ) cmdObj.getValue( mainPort, this, DayplanNo );
					} catch ( Exception ex ) {
							return new ownTrafficSignsDayplanEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.TrafficSignsDayplan.getIndex(), -1 } );
					}
			}

			public ownTrafficSignsDayplanAnswer setTrafficSignsDayplan( ownTrafficSignsDayplanEntry TrafficSignsDayplan ) {
					try {
							ownCmdTrafficSignsDayplan cmdObj = new ownCmdTrafficSignsDayplan( ownCommandType.SetUpRequest );
							return ( ownTrafficSignsDayplanAnswer ) cmdObj.setValue( mainPort, this, TrafficSignsDayplan );
					} catch ( Exception ex ) {
							return new ownTrafficSignsDayplanAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.TrafficSignsDayplan.getIndex(), -1 } );
					}
			}

			public ownTrafficSignsDayplanAnswer deleteTrafficSignsDayplan( int DayplanNo ) {
					try {
							ownCmdTrafficSignsDayplan cmdObj = new ownCmdTrafficSignsDayplan( ownCommandType.DeleteOperation );
							return ( ownTrafficSignsDayplanAnswer ) cmdObj.deleteValue( mainPort, this, DayplanNo );
					} catch ( Exception ex ) {
							return new ownTrafficSignsDayplanAnswer( new byte[]{
											( byte ) ownCommandType.DeleteAnswer.getIndex(), ( byte ) ownOperationObject.TrafficSignsDayplan.getIndex(), -1 } );
					}
			}

			//2.32 ��ͨ��־�����Ϣ
			public ownTrafficSignsEntry getTrafficSigns( int QueryCount, int[] SignNo ) {
					try {
							ownCmdTrafficSigns cmdObj = new ownCmdTrafficSigns( ownCommandType.InquireRequest );
							return ( ownTrafficSignsEntry ) cmdObj.getValue( mainPort, this, QueryCount, SignNo );
					} catch ( Exception ex ) {
							return new ownTrafficSignsEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.TrafficSigns.getIndex(), -1 } );
					}
			}

			public ownTrafficSignsAnswer setTrafficSigns( ownTrafficSignsEntry TrafficSigns ) {
					try {
							ownCmdTrafficSigns cmdObj = new ownCmdTrafficSigns( ownCommandType.SetUpRequest );
							return ( ownTrafficSignsAnswer ) cmdObj.setValue( mainPort, this, TrafficSigns );
					} catch ( Exception ex ) {
							return new ownTrafficSignsAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.TrafficSigns.getIndex(), -1 } );
					}
			}

			public ownTrafficSignsAnswer deleteTrafficSigns( int SignNo ) {
					try {
							ownCmdTrafficSigns cmdObj = new ownCmdTrafficSigns( ownCommandType.DeleteOperation );
							return ( ownTrafficSignsAnswer ) cmdObj.deleteValue( mainPort, this, SignNo );
					} catch ( Exception ex ) {
							return new ownTrafficSignsAnswer( new byte[]{
											( byte ) ownCommandType.DeleteAnswer.getIndex(), ( byte ) ownOperationObject.TrafficSigns.getIndex(), -1 } );
					}
			}

			//2.33 פ����������Ϣ
			public ownInPhaseControlAnswer setInPhaseControl( ownInPhaseControlEntry InPhaseControl ) {
					try {
							ownCmdInPhaseControl cmdObj = new ownCmdInPhaseControl( ownCommandType.SetUpRequest );
							return ( ownInPhaseControlAnswer ) cmdObj.setValue( mainPort, this, InPhaseControl );
					} catch ( Exception ex ) {
							return new ownInPhaseControlAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.InPhaseControl.getIndex(), -1 } );
					}
			}

			//2.34 ָ����λ���������Ϣ
			public ownAssignationPhaseControlAnswer setAssignationPhaseControl( ownAssignationPhaseControlEntry AssignationPhaseControl ) {
					try {
							ownCmdAssignationPhaseControl cmdObj = new ownCmdAssignationPhaseControl( ownCommandType.SetUpRequest );
							return ( ownAssignationPhaseControlAnswer ) cmdObj.setValue( mainPort, this, AssignationPhaseControl );
					} catch ( Exception ex ) {
							return new ownAssignationPhaseControlAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.AssignationPhaseControl.getIndex(), -1 } );
					}
			}

			//2.35 �����ֶ����ڿ��������Ϣ
			public ownCenterManualSecretControlAnswer setCenterManualSecretControl( ownCenterManualSecretControlEntry CenterManualSecretControl ) {
					try {
							ownCmdCenterManualSecretControl cmdObj = new ownCmdCenterManualSecretControl( ownCommandType.SetUpRequest );
							return ( ownCenterManualSecretControlAnswer ) cmdObj.setValue( mainPort, this, CenterManualSecretControl );
					} catch ( Exception ex ) {
							return new ownCenterManualSecretControlAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.CenterManualSecretControl.getIndex(), -1 } );
					}
			}

			//2.36 ����������������Ϣ
			public ownAdjacentOverflowControlAnswer setAdjacentOverflowControl( ownAdjacentOverflowControlEntry AdjacentOverflowControl ) {
					try {
							ownCmdAdjacentOverflowControl cmdObj = new ownCmdAdjacentOverflowControl( ownCommandType.SetUpRequest );
							return ( ownAdjacentOverflowControlAnswer ) cmdObj.setValue( mainPort, this, AdjacentOverflowControl );
					} catch ( Exception ex ) {
							return new ownAdjacentOverflowControlAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.AdjacentOverflowControl.getIndex(), -1 } );
					}
			}

			//2.37 �����ȿ��������Ϣ
			// Wanghb modify on 2013-04-27, by doc v1.3.17 ========
			public ownTrainPriorityControlEntry getTrainPriorityControl() {
					try {
							ownCmdTrainPriorityControl cmdObj = new ownCmdTrainPriorityControl( ownCommandType.InquireRequest );
							return ( ownTrainPriorityControlEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownTrainPriorityControlEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.TrainPriorityControl.getIndex(), -1 } );
					}
			}

			// Wanghb modify on 2013-04-27, by doc v1.3.17 ========
			public ownTrainPriorityControlAnswer setTrainPriorityControl( ownTrainPriorityControlEntry TrainPriorityControl ) {
					try {
							ownCmdTrainPriorityControl cmdObj = new ownCmdTrainPriorityControl( ownCommandType.SetUpRequest );
							return ( ownTrainPriorityControlAnswer ) cmdObj.setValue( mainPort, this, TrainPriorityControl );
					} catch ( Exception ex ) {
							return new ownTrainPriorityControlAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.TrainPriorityControl.getIndex(), -1 } );
					}
			}

			//2.38 �������ȿ��������Ϣ
			// Wanghb modify on 2013-04-27, by doc v1.3.17 ========
			public ownBusPriorityControlEntry getBusPriorityControl(int BusLineID) {
					try {
							ownCmdBusPriorityControl cmdObj = new ownCmdBusPriorityControl( ownCommandType.ExInquireRequest );
							return ( ownBusPriorityControlEntry ) cmdObj.getValue( mainPort, this ,BusLineID);
					} catch ( Exception ex ) {
							return new ownBusPriorityControlEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.BusPriorityControl.getIndex(), -1 } );
					}
			}

			public ownBusPriorityControlAnswer setBusPriorityControl( ownBusPriorityControlEntry BusPriorityControl ) {
					try {
							ownCmdBusPriorityControl cmdObj = new ownCmdBusPriorityControl( ownCommandType.SetUpRequest );
							return ( ownBusPriorityControlAnswer ) cmdObj.setValue( mainPort, this, BusPriorityControl );
					} catch ( Exception ex ) {
							return new ownBusPriorityControlAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.BusPriorityControl.getIndex(), -1 } );
					}
			}

			public ownBusPriorityControlAnswer deleteBusPriorityControl( int BusLineID ) {
					try {
							ownCmdBusPriorityControl cmdObj = new ownCmdBusPriorityControl( ownCommandType.DeleteOperation );
							return ( ownBusPriorityControlAnswer ) cmdObj.deleteValue( mainPort, this, BusLineID );
					} catch ( Exception ex ) {
							return new ownBusPriorityControlAnswer( new byte[]{
											( byte ) ownCommandType.DeleteAnswer.getIndex(), ( byte ) ownOperationObject.BusPriorityControl.getIndex(), -1 } );
					}
			}

			//2.39 �ֳ�ң�ؿ��������Ϣ
			public ownHandheldRemoteControlAnswer setHandheldRemoteControl( ownHandheldRemoteControlEntry HandheldRemoteControl ) {
					try {
							ownCmdHandheldRemoteControl cmdObj = new ownCmdHandheldRemoteControl( ownCommandType.SetUpRequest );
							return ( ownHandheldRemoteControlAnswer ) cmdObj.setValue( mainPort, this, HandheldRemoteControl );
					} catch ( Exception ex ) {
							return new ownHandheldRemoteControlAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.HandheldRemoteControl.getIndex(), -1 } );
					}
			}
			public ownSerialNumberEntry getSerialNum() {
				try {
					ownCmdSerialNumber cmdObj = new ownCmdSerialNumber( ownCommandType.InquireRequest );
						return ( ownSerialNumberEntry ) cmdObj.getValue( mainPort, this );
				} catch ( Exception ex ) {
						return new ownSerialNumberEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
										( byte ) ownOperationObject.SerialNumber.getIndex(), -1 } );
				}
		    }

			//2.40 �������ֶ����������Ϣ
			public ownTouchScreenManualControlAnswer setTouchScreenManualControl( ownTouchScreenManualControlEntry TouchScreenManualControl ) {
					try {
							ownCmdTouchScreenManualControl cmdObj = new ownCmdTouchScreenManualControl( ownCommandType.SetUpRequest );
							return ( ownTouchScreenManualControlAnswer ) cmdObj.setValue( mainPort, this, TouchScreenManualControl );
					} catch ( Exception ex ) {
							return new ownTouchScreenManualControlAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.TouchScreenManualControl.getIndex(), -1 } );
					}
			}

			//2.41 ����ʱ�������Ϣ
			public ownSpecialHoursEntry getSpecialHours( int SpecialHoursNo ) {
					try {
							ownCmdSpecialHours cmdObj = new ownCmdSpecialHours( ownCommandType.InquireRequest );
							return ( ownSpecialHoursEntry ) cmdObj.getValue( mainPort, this, SpecialHoursNo );
					} catch ( Exception ex ) {
							return new ownSpecialHoursEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.SpecialHours.getIndex(), -1 } );
					}
			}

			public ownSpecialHoursAnswer setSpecialHours( ownSpecialHoursEntry SpecialHours ) {
					try {
							ownCmdSpecialHours cmdObj = new ownCmdSpecialHours( ownCommandType.SetUpRequest );
							return ( ownSpecialHoursAnswer ) cmdObj.setValue( mainPort, this, SpecialHours );
					} catch ( Exception ex ) {
							return new ownSpecialHoursAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.SpecialHours.getIndex(), -1 } );
					}
			}
			public ownSpecialHoursAnswer deleteSpecialHours( int specialno  ) {
				try {
					ownCmdSpecialHours cmdObj = new ownCmdSpecialHours( ownCommandType.DeleteOperation );
						return ( ownSpecialHoursAnswer ) cmdObj.deleteValue( mainPort, this, specialno );
				} catch ( Exception ex ) {
						return new ownSpecialHoursAnswer( new byte[]{
										( byte ) ownCommandType.DeleteAnswer.getIndex(), ( byte ) ownOperationObject.SpecialHours.getIndex(), -1 } );
				}
		}
			//2.42 ����ʱ�������Ϣ
			public ownCurrentScheduleEntry getCurrentSchedule() {
					try {
							ownCmdCurrentSchedule cmdObj = new ownCmdCurrentSchedule( ownCommandType.InquireRequest );
							return ( ownCurrentScheduleEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownCurrentScheduleEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.CurrentSchedule.getIndex(), -1 } );
					}
			}

	//2.43 ��ʱ�����Ϣ
			public ownCheckTimeEntry getCheckTime() {
					try {
							ownCmdCheckTime cmdObj = new ownCmdCheckTime( ownCommandType.InquireRequest );
							return ( ownCheckTimeEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownCheckTimeEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.CheckTime.getIndex(), -1 } );
					}
			}

			public ownCheckTimeAnswer setCheckTime( ownCheckTimeEntry CheckTime ) {
					try {
							ownCmdCheckTime cmdObj = new ownCmdCheckTime( ownCommandType.SetUpRequest );
							return ( ownCheckTimeAnswer ) cmdObj.setValue( mainPort, this, CheckTime );
					} catch ( Exception ex ) {
							return new ownCheckTimeAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.CheckTime.getIndex(), -1 } );
					}
			}

			//2.44 �������������Ϣ
			public ownLightGroupBrightnessEntry getLightGroupBrightness() {
					try {
							ownCmdLightGroupBrightness cmdObj = new ownCmdLightGroupBrightness( ownCommandType.InquireRequest );
							return ( ownLightGroupBrightnessEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownLightGroupBrightnessEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.LightGroupBrightness.getIndex(), -1 } );
					}
			}

			public ownLightGroupBrightnessAnswer setLightGroupBrightness( ownLightGroupBrightnessEntry LightGroupBrightness ) {
					try {
							ownCmdLightGroupBrightness cmdObj = new ownCmdLightGroupBrightness( ownCommandType.SetUpRequest );
							return ( ownLightGroupBrightnessAnswer ) cmdObj.setValue( mainPort, this, LightGroupBrightness );
					} catch ( Exception ex ) {
							return new ownLightGroupBrightnessAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.LightGroupBrightness.getIndex(), -1 } );
					}
			}

			//2.45 ���˹�������Ϣ
			public ownPedestrianCrossingEntry getPedestrianCrossing() {
					try {
							ownCmdPedestrianCrossing cmdObj = new ownCmdPedestrianCrossing( ownCommandType.InquireRequest );
							return ( ownPedestrianCrossingEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownPedestrianCrossingEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.PedestrianCrossing.getIndex(), -1 } );
					}
			}

			public ownPedestrianCrossingAnswer setPedestrianCrossing( ownPedestrianCrossingEntry PedestrianCrossing ) {
					try {
							ownCmdPedestrianCrossing cmdObj = new ownCmdPedestrianCrossing( ownCommandType.SetUpRequest );
							return ( ownPedestrianCrossingAnswer ) cmdObj.setValue( mainPort, this, PedestrianCrossing );
					} catch ( Exception ex ) {
							return new ownPedestrianCrossingAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.PedestrianCrossing.getIndex(), -1 } );
					}
			}

			//2.46 �������ȼ������Ϣ
			public ownControlPriorityEntry getControlPriority() {
					try {
							ownCmdControlPriority cmdObj = new ownCmdControlPriority( ownCommandType.InquireRequest );
							return ( ownControlPriorityEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownControlPriorityEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.ControlPriority.getIndex(), -1 } );
					}
			}

			public ownControlPriorityAnswer setControlPriority( ownControlPriorityEntry ControlPriority ) {
					try {
							ownCmdControlPriority cmdObj = new ownCmdControlPriority( ownCommandType.SetUpRequest );
							return ( ownControlPriorityAnswer ) cmdObj.setValue( mainPort, this, ControlPriority );
					} catch ( Exception ex ) {
							return new ownControlPriorityAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.ControlPriority.getIndex(), -1 } );
					}
			}

	//2.47 �յ���Ϣ�����Ϣ
			public ownInductionInfoEntry getInductionInfo( int InductionInfoNo ) {
					try {
							ownCmdInductionInfo cmdObj = new ownCmdInductionInfo( ownCommandType.InquireRequest );
							return ( ownInductionInfoEntry ) cmdObj.getValue( mainPort, this, InductionInfoNo );
					} catch ( Exception ex ) {
							return new ownInductionInfoEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.InductionInfo.getIndex(), -1 } );
					}
			}

			public ownInductionInfoAnswer setInductionInfo( ownInductionInfoEntry InductionInfo ) {
					try {
							ownCmdInductionInfo cmdObj = new ownCmdInductionInfo( ownCommandType.SetUpRequest );
							return ( ownInductionInfoAnswer ) cmdObj.setValue( mainPort, this, InductionInfo );
					} catch ( Exception ex ) {
							return new ownInductionInfoAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.InductionInfo.getIndex(), -1 } );
					}
			}

			public ownInductionInfoAnswer deleteInductionInfo( int InductionInfoNo ) {
					try {
							ownCmdInductionInfo cmdObj = new ownCmdInductionInfo( ownCommandType.DeleteOperation );
							return ( ownInductionInfoAnswer ) cmdObj.deleteValue( mainPort, this, InductionInfoNo );
					} catch ( Exception ex ) {
							return new ownInductionInfoAnswer( new byte[]{
											( byte ) ownCommandType.DeleteAnswer.getIndex(), ( byte ) ownOperationObject.InductionInfo.getIndex(), -1 } );
					}
			}

			//2.50
			public ownInductionInfoAnswer setInductionInfo( int InductionInfo ) {
					try {
							ownCmdInductionInfo cmdObj = new ownCmdInductionInfo( ownCommandType.SetUpRequest );
							return ( ownInductionInfoAnswer ) cmdObj.setValue( mainPort, this, InductionInfo );
					} catch ( Exception ex ) {
							return new ownInductionInfoAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.InductionInfo.getIndex(), -1 } );
					}
			}
			
			//2.48 �¶������Ϣ
			public ownTemperatureEntry getTemperatureEntry() {
					try {
							ownCmdTemperature cmdObj = new ownCmdTemperature( ownCommandType.InquireRequest );
							return ( ownTemperatureEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownTemperatureEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.Temperature.getIndex(), -1 } );
					}
			}

			//2.49 ����ʱ�����Ϣ
			public ownCountdownEntry getCountdown() {
					try {
							ownCmdCountdown cmdObj = new ownCmdCountdown( ownCommandType.InquireRequest );
							return ( ownCountdownEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownCountdownEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.Countdown.getIndex(), -1 } );
					}
			}
			
			//2.50诱导控制信息查询
			// Wanghb modify on 2013-04-27, by doc v1.3.17 ========
			public ownInductionInfoControlEntry getInductionInfoControl(int screenID) {
				try {
					ownCmdInductionInfoControl cmdObj = new ownCmdInductionInfoControl( ownCommandType.InquireRequest );
						return ( ownInductionInfoControlEntry ) cmdObj.getValue( mainPort, this,screenID);
				} catch ( Exception ex ) {
						return new ownInductionInfoControlEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
										( byte ) ownOperationObject.InductionInfoControl.getIndex(), -1 } );
				}
			}
			//2.50 诱导控制信息 更新
			// Wanghb modify on 2013-04-27, by doc v1.3.17 ========
			public ownInductionInfoControlAnswer setInductionInfoControl(ownInductionInfoControlEntry _entry) {
					try {
						ownCmdInductionInfoControl cmdObj = new ownCmdInductionInfoControl( ownCommandType.SetUpRequest );
							return ( ownInductionInfoControlAnswer ) cmdObj.setValue( mainPort, this, _entry);
					} catch ( Exception ex ) {
							return new ownInductionInfoControlAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.InductionInfoControl.getIndex(), -1 } );
					}
			}
			//2.55 手机报警相关
			public ownMobilePhoneAlarmEntry getMobilePhoneAlarm( int MobilePhoneNo ) {
				try {
						ownCmdMobilePhoneAlarm cmdObj = new ownCmdMobilePhoneAlarm( ownCommandType.InquireRequest );
						return cmdObj.getValue( mainPort, this, MobilePhoneNo );
				} catch ( Exception ex ) {
						return new ownMobilePhoneAlarmEntry( new byte[]{ 4, ( byte ) ownOperationObject.MobilePhoneAlarm.getIndex(), -1 } );
				}
			}
		
			public ownMobilePhoneAlarmSetAnswer setMobilePhoneAlarm( ownMobilePhoneAlarmEntry Entry ) {
					try {
						ownCmdMobilePhoneAlarm cmdObj = new ownCmdMobilePhoneAlarm( ownCommandType.SetUpRequest );
							return ( ownMobilePhoneAlarmSetAnswer ) cmdObj.setValue( mainPort, this, Entry );
					} catch ( Exception ex ) {
							return new ownMobilePhoneAlarmSetAnswer( new byte[]{ 5, ( byte ) ownOperationObject.MobilePhoneAlarm.getIndex(), -1, 0 } );
					}
			}
		
			public ownMobilePhoneAlarmSetAnswer deleteMobilePhoneAlarm( int MobilePhoneNo ) {
					try {
							ownCmdMobilePhoneAlarm cmdObj = new ownCmdMobilePhoneAlarm( ownCommandType.DeleteOperation );
							return ( ownMobilePhoneAlarmSetAnswer ) cmdObj.deleteValue( mainPort, this, MobilePhoneNo );
					} catch ( Exception ex ) {
							return new ownMobilePhoneAlarmSetAnswer( new byte[]{ 5, ( byte ) ownOperationObject.MobilePhoneAlarm.getIndex(), -1, 0 } );
					}
			}
			
			//2.56 查询脉冲倒计时配置
			// Wanghb modify on 2013-04-27, by doc v1.3.17 ========
			public ownPulseCountdownConfigurationEntry getPulseCountdownConfiguration() {
				try {
					ownCmdPulseCountdownConfiguration cmdObj = new ownCmdPulseCountdownConfiguration( ownCommandType.InquireRequest );
						return ( ownPulseCountdownConfigurationEntry ) cmdObj.getValue( mainPort, this);
				} catch ( Exception ex ) {
						return new ownPulseCountdownConfigurationEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
										( byte ) ownOperationObject.PulseCountdownConfiguration.getIndex(), -1 } );
				}
			}
			//2.56设置脉冲倒计时
			// Wanghb modify on 2013-04-27, by doc v1.3.17 ========
			public ownPulseCountdownConfigurationSetAnswer setPulseCountdownConfiguration(ownPulseCountdownConfigurationEntry _entry) {
					try {
						ownCmdPulseCountdownConfiguration cmdObj = new ownCmdPulseCountdownConfiguration( ownCommandType.SetUpRequest );
							return ( ownPulseCountdownConfigurationSetAnswer ) cmdObj.setValue( mainPort, this, _entry);
					} catch ( Exception ex ) {
							return new ownPulseCountdownConfigurationSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.PulseCountdownConfiguration.getIndex(), -1 } );
					}
			}
			// 诱导屏配置   v1.3.27.doc
			public ownTrafficGudiceScreenEntry getTrafficGudiceScreen( int screenNo ) {
				try {
					ownCmdTrafficGudiceScreen cmdObj = new ownCmdTrafficGudiceScreen( ownCommandType.InquireRequest );
						return ( ownTrafficGudiceScreenEntry ) cmdObj.getValue( mainPort, this, screenNo );
				} catch ( Exception ex ) {
						return new ownTrafficGudiceScreenEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
										( byte ) ownOperationObject.TrafficGudiceScreen.getIndex(), -1 } );
				}
		}

		public ownTrafficGudiceScreenAnswer setTrafficGudiceScreen( ownTrafficGudiceScreenEntry entry ) {
				try {
					ownCmdTrafficGudiceScreen cmdObj = new ownCmdTrafficGudiceScreen( ownCommandType.SetUpRequest );
						return ( ownTrafficGudiceScreenAnswer ) cmdObj.setValue( mainPort, this, entry );
				} catch ( Exception ex ) {
						return new ownTrafficGudiceScreenAnswer( new byte[]{ ( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.TimeIntervalSchedule.getIndex(), -1 } );
				}
		}

		public ownTrafficGudiceScreenAnswer deleteTrafficGudiceScreen( int screenNo  ) {
				try {
					ownCmdTrafficGudiceScreen cmdObj = new ownCmdTrafficGudiceScreen( ownCommandType.DeleteOperation );
						return ( ownTrafficGudiceScreenAnswer ) cmdObj.deleteValue( mainPort, this, screenNo );
				} catch ( Exception ex ) {
						return new ownTrafficGudiceScreenAnswer( new byte[]{
										( byte ) ownCommandType.DeleteAnswer.getIndex(), ( byte ) ownOperationObject.TimeIntervalSchedule.getIndex(), -1 } );
				}
		}
			//2.57 	查询降级模式
			public ownDegradedModeConfigEntry getDegradedModeConfig() {
				try {
						ownCmdDegradedModeConfig cmdObj = new ownCmdDegradedModeConfig( ownCommandType.InquireRequest );
						return ( ownDegradedModeConfigEntry ) cmdObj.getValue( mainPort, this );
				} catch ( Exception ex ) {
						return new ownDegradedModeConfigEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
										( byte ) ownOperationObject.DegradedModeConfig.getIndex(), -1 } );
				}
			}

			public ownDegradedModeConfigSetAnswer setDegradedModeConfig( ownDegradedModeConfigEntry Entry ) {
				try {
						ownCmdDegradedModeConfig cmdObj = new ownCmdDegradedModeConfig( ownCommandType.SetUpRequest );
						return ( ownDegradedModeConfigSetAnswer ) cmdObj.setValue( mainPort, this, Entry );
				} catch ( Exception ex ) {
						return new ownDegradedModeConfigSetAnswer( new byte[]{
										( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.DegradedModeConfig.getIndex(), -1 } );
				}
			}
			//2.58 �������ȼ������Ϣ
			public ownCommunicationPortSettingsEntry getCommunicationPortSettings() {
					try {
							ownCmdCommunicationPortSettings cmdObj = new ownCmdCommunicationPortSettings( ownCommandType.InquireRequest );
							return ( ownCommunicationPortSettingsEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownCommunicationPortSettingsEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.CommunicationPortSettings.getIndex(), -1 } );
					}
			}

			public ownCommunicationPortSettingsSetAnswer setCommunicationPortSettings( ownCommunicationPortSettingsEntry ControlPriority ) {
					try {
							ownCmdCommunicationPortSettings cmdObj = new ownCmdCommunicationPortSettings( ownCommandType.SetUpRequest );
							return ( ownCommunicationPortSettingsSetAnswer ) cmdObj.setValue( mainPort, this, ControlPriority );
					} catch ( Exception ex ) {
							return new ownCommunicationPortSettingsSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.CommunicationPortSettings.getIndex(), -1 } );
					}
			}

			//2.59 �������ȼ������Ϣ
			public ownSystemComponentsEntry getSystemComponents() {
					try {
							ownCmdSystemComponents cmdObj = new ownCmdSystemComponents( ownCommandType.InquireRequest );
							return ( ownSystemComponentsEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownSystemComponentsEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.SystemComponents.getIndex(), -1 } );
					}
			}

			public ownSystemComponentsSetAnswer setSystemComponents( ownSystemComponentsEntry ControlPriority ) {
					try {
							ownCmdSystemComponents cmdObj = new ownCmdSystemComponents( ownCommandType.SetUpRequest );
							return ( ownSystemComponentsSetAnswer ) cmdObj.setValue( mainPort, this, ControlPriority );
					} catch ( Exception ex ) {
							return new ownSystemComponentsSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.SystemComponents.getIndex(), -1 } );
					}
			}

			//2.60 Crossing Information
			public ownCrossingInformationEntry getCrossingInformation() {
					try {
							ownCmdCrossingInformation cmdObj = new ownCmdCrossingInformation( ownCommandType.InquireRequest );
							return ( ownCrossingInformationEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownCrossingInformationEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.CrossingInformation.getIndex(), -1 } );
					}
			}

			public ownCrossingInformationSetAnswer setCrossingInformation( ownCrossingInformationEntry ControlPriority ) {
					try {
							ownCmdCrossingInformation cmdObj = new ownCmdCrossingInformation( ownCommandType.SetUpRequest );
							return ( ownCrossingInformationSetAnswer ) cmdObj.setValue( mainPort, this, ControlPriority );
					} catch ( Exception ex ) {
							return new ownCrossingInformationSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.CrossingInformation.getIndex(), -1 } );
					}
			}
			//2.62  通知信号机 
			// Wanghb modify on 2013-04-27, by doc v1.3.17 ========
			public ownCopySignalSetAnswer setNoticeToSignal( ownCopySignalEntry Entry ) {
				try {
					ownCmdCopySignal cmdObj = new ownCmdCopySignal( ownCommandType.SetUpRequest );
						return ( ownCopySignalSetAnswer ) cmdObj.setValue( mainPort, this, Entry );
				} catch ( Exception ex ) {
						return new ownCopySignalSetAnswer( new byte[]{
									( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.CopySignal.getIndex(), -1 } );
				}
			}
			//2.63  通道检测配置
			// Wanghb modify on 2013-04-27, by doc v1.3.17 ========
			public ownChannelDetectionConfigurationEntry getChannelDetectionConfiguration() {
				try {
					ownCmdChannelDetectionConfiguration cmdObj = new ownCmdChannelDetectionConfiguration( ownCommandType.InquireRequest );
						return ( ownChannelDetectionConfigurationEntry ) cmdObj.getValue( mainPort, this );
				} catch ( Exception ex ) {
						return new ownChannelDetectionConfigurationEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
										( byte ) ownOperationObject.ChannelDetectionConfiguration.getIndex(), -1 } );
				}
			}

			public ownChannelDetectionConfigurationSetAnswer setChannelDetectionConfiguration( ownChannelDetectionConfigurationEntry Entry ) {
					try {
						ownCmdChannelDetectionConfiguration cmdObj = new ownCmdChannelDetectionConfiguration( ownCommandType.SetUpRequest );
							return ( ownChannelDetectionConfigurationSetAnswer ) cmdObj.setValue( mainPort, this, Entry );
					} catch ( Exception ex ) {
							return new ownChannelDetectionConfigurationSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.ChannelDetectionConfiguration.getIndex(), -1 } );
					}
			}
			//3.64.	通道配置相关消息
			public ownChannelConfigurationEntry getChannelConfiguration() {
				try {
					ownCmdChannelConfiguration cmdObj = new ownCmdChannelConfiguration( ownCommandType.InquireRequest );
						return ( ownChannelConfigurationEntry ) cmdObj.getValue( mainPort, this );
				} catch ( Exception ex ) {
						return new ownChannelConfigurationEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
										( byte ) ownOperationObject.ChannelConfiguration.getIndex(), -1 } );
				}
			}

			public ownChannelConfigurationAnswer setChannelConfiguration( ownChannelConfigurationEntry Entry ) {
					try {
						ownCmdChannelConfiguration cmdObj = new ownCmdChannelConfiguration( ownCommandType.SetUpRequest );
							return ( ownChannelConfigurationAnswer ) cmdObj.setValue( mainPort, this, Entry );
					} catch ( Exception ex ) {
							return new ownChannelConfigurationAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.ChannelConfiguration.getIndex(), -1 } );
					}
			}
			// 2.65 获得诱导屏模板信息
			public ownTGuidanceTemplateEntry getTGuidanceTemplate(int tgno) {
				try {
					ownCmdTGuidanceTemplate cmdObj = new ownCmdTGuidanceTemplate( ownCommandType.InquireRequest);
					return cmdObj.getValue(mainPort, this, tgno);
				} catch (Exception ex) {
					return new ownTGuidanceTemplateEntry(
							new byte[] {4,(byte) ownOperationObject.TGuidanceTemplate.getIndex(), -1 });
				}
			}
			public ownTGuidanceTemplateAnswer setTGuidanceTemplate(
					ownTGuidanceTemplateEntry entry) {
				try {
					ownCmdTGuidanceTemplate cmdObj = new ownCmdTGuidanceTemplate(ownCommandType.SetUpRequest);
					return (ownTGuidanceTemplateAnswer) cmdObj.setValue(mainPort, this,entry);
				} catch (Exception ex) {
					return new ownTGuidanceTemplateAnswer(new byte[] { 5,
							(byte) ownOperationObject.TGuidanceTemplate.getIndex(), -1,0 });
				}
			}

			public ownTGuidanceTemplateAnswer deleteTGuidanceTemplate(int tgno) {
				try {
					ownCmdTGuidanceTemplate cmdObj = new ownCmdTGuidanceTemplate(ownCommandType.DeleteOperation);
					return (ownTGuidanceTemplateAnswer) cmdObj.deleteValue(mainPort,
							this, tgno);
				} catch (Exception ex) {
					return new ownTGuidanceTemplateAnswer(new byte[] { 9,
							(byte) ownOperationObject.TGuidanceTemplate.getIndex(), -1,0 });
				}
			}
			// 2.65 诱导屏规则操作
			public ownTGuidanceRuleEntry getTGuidanceRule(int tgno) {
				try {
					ownCmdTGuidanceRule cmdObj = new ownCmdTGuidanceRule(ownCommandType.InquireRequest);
					return cmdObj.getValue(mainPort, this, tgno);
				} catch (Exception ex) {
					return new ownTGuidanceRuleEntry(
							new byte[] {
									4,
									(byte) ownOperationObject.TGuidanceRule.getIndex(), -1 });
				}
			}

			public ownTGuidanceRuleAnswer setTGuidanceRule(
					ownTGuidanceRuleEntry entry,String type) {
				try { 
					ownCmdTGuidanceRule cmdObj = new ownCmdTGuidanceRule(ownCommandType.SetUpRequest);
					return (ownTGuidanceRuleAnswer) cmdObj.setValue(mainPort, this,entry,type);
				} catch (Exception ex) {
					return new ownTGuidanceRuleAnswer(new byte[] { 5,
							(byte) ownOperationObject.TGuidanceRule.getIndex(), -1,0 });
				}
			}

			public ownTGuidanceRuleAnswer deleteTGuidanceRule(int tgno) {
				try {
					ownCmdTGuidanceRule cmdObj = new ownCmdTGuidanceRule(ownCommandType.DeleteOperation);
					return (ownTGuidanceRuleAnswer) cmdObj.deleteValue(mainPort,this, tgno);
				} catch (Exception ex) {
					return new ownTGuidanceRuleAnswer(new byte[] { 9,
							(byte) ownOperationObject.TGuidanceRule.getIndex(), -1,0 });
				}
			}
			//2.68.	自动开关机配置
			public ownAutomaticSwitchEntry getAutomaticSwitch() {
					try {
						ownCmdAutomaticSwitchControl cmdObj = new ownCmdAutomaticSwitchControl( ownCommandType.InquireRequest );
							return ( ownAutomaticSwitchEntry ) cmdObj.getValue( mainPort, this);
					} catch ( Exception ex ) {
							return new ownAutomaticSwitchEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.AutomaticSwitch.getIndex(), -1 } );
					}
			}

			public ownAutomaticSwitchAnswer setAutomaticSwitch( ownAutomaticSwitchEntry entry ) {
					try {
						ownCmdAutomaticSwitchControl cmdObj = new ownCmdAutomaticSwitchControl( ownCommandType.SetUpRequest );
							return ( ownAutomaticSwitchAnswer ) cmdObj.setValue( mainPort, this, entry );
					} catch ( Exception ex ) {
							return new ownAutomaticSwitchAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.AutomaticSwitch.getIndex(), -1 } );
					}
			}
			
			public ownExtensionConfigAEntry getExtensionConfigA() {
				try {
					ownExtensionConfigA cmdObj = new ownExtensionConfigA(ownCommandType.InquireRequest);
					return (ownExtensionConfigAEntry) cmdObj.getValue(mainPort,this);
				} catch (Exception ex) {
					return new ownExtensionConfigAEntry(
							new byte[] {
									4,
									(byte) ownOperationObject.ConfigExtensionA.getIndex(), -1 });
				}
			}
			public ownCommandEntry setExtensionConfigA(ownExtensionConfigAEntry entry) {
				try { 
					ownExtensionConfigA cmdObj = new ownExtensionConfigA(ownCommandType.SetUpRequest);
					return cmdObj.setValue(mainPort, this,entry);
				} catch (Exception ex) {
					System.out.println("setExtensionConfigA Exception");
					return (ownCommandEntry)new ownExtensionConfigAnswer(new byte[] { 5,
							(byte) ownOperationObject.ConfigExtensionA.getIndex(), -1,0 });
				}
			}
			//2.248 当前通信状态
			// Wanghb modify on 2013-04-28, by doc v1.3.17 ========
			public ownCurrentCommunicationStatusEntry getCurrentCommunicationStatus() {
				try {
					ownCmdCurrentCommunicationStatus cmdObj = new ownCmdCurrentCommunicationStatus( ownCommandType.InquireRequest );
						return ( ownCurrentCommunicationStatusEntry ) cmdObj.getValue( mainPort, this );
				} catch ( Exception ex ) {
						return new ownCurrentCommunicationStatusEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
										( byte ) ownOperationObject.CurrentCommunicationStatus.getIndex(), -1 } );
				}
			}

			//2.250 特勤检测配置
			// Wanghb modify on 2013-04-27, by doc v1.3.17 ========
			public ownSecretDetectionConfigurationEntry getSecretDetectionConfiguration() {
				try {
					ownCmdSecretDetectionConfiguration cmdObj = new ownCmdSecretDetectionConfiguration( ownCommandType.InquireRequest );
						return ( ownSecretDetectionConfigurationEntry ) cmdObj.getValue( mainPort, this );
				} catch ( Exception ex ) {
						return new ownSecretDetectionConfigurationEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
										( byte ) ownOperationObject.SecretDetectionConfiguration.getIndex(), -1 } );
				}
			}

			public ownSecretDetectionConfigurationSetAnswer setSecretDetectionConfiguration( ownSecretDetectionConfigurationEntry Entry ) {
					try {
						ownCmdSecretDetectionConfiguration cmdObj = new ownCmdSecretDetectionConfiguration( ownCommandType.SetUpRequest );
							return ( ownSecretDetectionConfigurationSetAnswer ) cmdObj.setValue( mainPort, this, Entry );
					} catch ( Exception ex ) {
							return new ownSecretDetectionConfigurationSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.SecretDetectionConfiguration.getIndex(), -1 } );
					}
			}
			//2.251 BRT相位设置
			public ownBRTPhaseSettingEntry getBRTPhaseSetting( int PhaseNo ) 
			{
				try 
				{
					ownCmdBRTPhaseSetting cmdObj = new ownCmdBRTPhaseSetting( ownCommandType.InquireRequest );
					return cmdObj.getValue( mainPort, this, PhaseNo );
				} 
				catch ( Exception ex ) 
				{
					return new ownBRTPhaseSettingEntry( new byte[]{ 4, ( byte ) ownOperationObject.BRTPhaseSetting.getIndex(), -1 } );
				}
			}

			public ownBRTPhaseSettingSetAnswer setBRTPhaseSetting( ownBRTPhaseSettingEntry Entry ) 
			{
				try 
				{
					ownCmdBRTPhaseSetting cmdObj = new ownCmdBRTPhaseSetting( ownCommandType.SetUpRequest );
					return ( ownBRTPhaseSettingSetAnswer ) cmdObj.setValue( mainPort, this, Entry );
				} 
				catch ( Exception ex ) 
				{
					return new ownBRTPhaseSettingSetAnswer( new byte[]{ 5, ( byte ) ownOperationObject.BRTPhaseSetting.getIndex(), -1, 0 } );
				}
			}

			public ownBRTPhaseSettingSetAnswer deleteBRTPhaseSetting( int PhaseNo ) 
			{
				try 
				{
					ownCmdBRTPhaseSetting cmdObj = new ownCmdBRTPhaseSetting( ownCommandType.DeleteOperation );
					return ( ownBRTPhaseSettingSetAnswer ) cmdObj.deleteValue( mainPort, this, PhaseNo );
				} 
				catch ( Exception ex ) 
				{
					return new ownBRTPhaseSettingSetAnswer( new byte[]{ 5, ( byte ) ownOperationObject.BRTPhaseSetting.getIndex(), -1, 0 } );
				}
			}
			//2.252  	查询倒计时
			public OwnConventionalCountdownSetEntry getConventionalCountdownSet() {
					try {
						OwnCmdConventionalCountdownSet cmdObj = new OwnCmdConventionalCountdownSet( ownCommandType.InquireRequest );
							return ( OwnConventionalCountdownSetEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
						System.out.println("Unexcepted Exception?");
							return new OwnConventionalCountdownSetEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.ConventionalCountdownSet.getIndex(), -1 } );
					}
			}
			//2.252.4.	倒计时设置
			public OwnConventionalCountdownSetAnswer setConventionalCountdownSet( OwnConventionalCountdownSetEntry ControlPriority ) {
					try {
						OwnCmdConventionalCountdownSet cmdObj = new OwnCmdConventionalCountdownSet( ownCommandType.SetUpRequest );
							return ( OwnConventionalCountdownSetAnswer ) cmdObj.setValue( mainPort, this, ControlPriority );
					} catch ( Exception ex ) {
							return new OwnConventionalCountdownSetAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.ConventionalCountdownSet.getIndex(), -1 } );
					}
			}
			//253 �½��źŻ���Ϣ
			public ownNewSignalAnswer setNewSignal() {
					try {
							ownCmdNewSignal cmdObj = new ownCmdNewSignal( ownCommandType.SetUpRequest );
							return ( ownNewSignalAnswer ) cmdObj.setValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownNewSignalAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.NewSignal.getIndex(), -1 } );
					}
			}

			//2.254 ��ѹ��ֵⷧ
			public ownVoltageDetectionThresholdEntry getVoltageDetectionThreshold() {
					try {
							ownCmdVoltageDetectionThreshold cmdObj = new ownCmdVoltageDetectionThreshold( ownCommandType.InquireRequest );
							return ( ownVoltageDetectionThresholdEntry ) cmdObj.getValue( mainPort, this );
					} catch ( Exception ex ) {
							return new ownVoltageDetectionThresholdEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),
											( byte ) ownOperationObject.VoltageDetectionThreshold.getIndex(), -1 } );
					}
			}

			public ownVoltageDetectionThresholdAnswer setVoltageDetectionThreshold( ownVoltageDetectionThresholdEntry VoltageDetectionThreshold ) {
					try {
							ownCmdVoltageDetectionThreshold cmdObj = new ownCmdVoltageDetectionThreshold( ownCommandType.SetUpRequest );
							return ( ownVoltageDetectionThresholdAnswer ) cmdObj.setValue( mainPort, this, VoltageDetectionThreshold );
					} catch ( Exception ex ) {
							return new ownVoltageDetectionThresholdAnswer( new byte[]{
											( byte ) ownCommandType.SetUpAnswer.getIndex(), ( byte ) ownOperationObject.VoltageDetectionThreshold.getIndex(), -1 } );
					}
			}
			//2.246 电压电流检测值 - Martin Added 2018-11-05
			public OwnVoltageCurrentMonitorEntry getVoltageCurrentData()
			{
				try
				{
					//System.out.println("getVoltageCurrentData");
					ownCmdVoltageCurrent cmdObj = new ownCmdVoltageCurrent( ownCommandType.InquireRequest );
					return ( OwnVoltageCurrentMonitorEntry ) cmdObj.getValue( mainPort, this );
				}
				catch ( Exception ex ) 
				{
					System.out.println("getVoltageCurrentData Exception = " + ex.toString());
					return new OwnVoltageCurrentMonitorEntry( new byte[]{ ( byte ) ownCommandType.InquireErrorAnswer.getIndex(),( byte ) ownOperationObject.VoltageDetectionThreshold.getIndex(), -1 } );
				}
			}
	
	
	public void OnReceiveNewPacket( ownCommandEntry entry )
	{
		
	}
	
	protected ownOutputStatusEntry outputStatus = null;
	public ownOutputStatusEntry getCurrentOutputStatus()
	{
		return this.outputStatus;
	}
	protected ownFaultInfoUploadEntry faultInfo = null;
	public ownFaultInfoUploadEntry getCurrentoFaultInfo()
	{
		return this.faultInfo;
	}
	protected ownDetectionDataUploadEntry detectionData = null;
	public ownDetectionDataUploadEntry getCurrentDetectionDataUpload()
	{
		return this.detectionData; 
	}
	protected ownQueueLengthUploadEntry queueLength = null;
	public ownQueueLengthUploadEntry getCurrentQueueLength()
	{
		return this.queueLength;
	}
	
	public class Monitoring extends Thread 
	{
		
		public Monitoring ()
		{
			this.setDaemon( true );
		}
		
		public void run()
		{
			if ( ownSignal.debugOutput ) System.out.println( "Signal [ " + getIP() + " ] [ " + getPort() + " ] scan thread started......." );
			while ( !this.isInterrupted() )
			{
				if ( ownSignal.debugOutput ) System.out.println( "." );
				
				while ( receiveBuffer.buffer.size() <= 0)
				{
					try
					{
						Thread.sleep(50);//this.wait();
					}catch ( InterruptedException ie) {
						this.interrupt();
					}catch ( Exception ex ) { }
				}
				
				smpPortBufferItem rData = receiveBuffer.getSignalUploadData(ownSignal.this); //ownSignal.this
				
				if ( rData != null )
				{
					// ����ϴ�����Ϣ�����źŻ����״̬
					switch ( ( ((ownCommandEntry)rData.DataPacket).getDevBuffer()[1] & 0xFF ) )
					{
						case 0x06: { // ���״̬�����ϴ�
							outputStatus = ((ownOutputStatusEntry)rData.DataPacket);
							break;
						}
						case 0x12: { // ������Ϣ
							faultInfo = ((ownFaultInfoUploadEntry)rData.DataPacket);
							break;
						}
						case 0x13: { // ������
							detectionData = ((ownDetectionDataUploadEntry)rData.DataPacket);
							break;
						}
						case 0x14: { // �Ŷӳ���
							queueLength = ((ownQueueLengthUploadEntry)rData.DataPacket);
							break;
						}
						default: break;
					}
					
					OnReceiveNewPacket( ((ownCommandEntry)rData.DataPacket) );
				}
//				try {
//					Thread.sleep(10);
//				} catch (InterruptedException e) {
//					//this.isAlive()
//					
//					if( this.isInterrupted() ) break;
//				}
			}
			if ( ownSignal.debugOutput ) System.out.println( "Signal [ " + getIP() + " ] [ " + getPort() + " ] scan thread stoped." );
		}
	}
	
	
	
	public static Vector<ownSignal> signalList = new Vector<ownSignal>();
	
	public static ownSignal getSignal( String IPAddress, int Port )
	{
		for ( int i = 0; i < signalList.size(); i++ )
		{
			if ( ( signalList.elementAt(i).getIP().equals(IPAddress) ) ) //&& ( signalList.elementAt(i).getPort() == Port ) )
			{
				return signalList.elementAt(i);
			}
		}
		
		// This method because no Core paramert, so return null when signal not found in signal list
		// It will be created and save to signal list on other two method getSignal() 
		return null;
	}
	
	public static ownSignal getSignal( String IPAddress, int Port, ownCommunicateCore MainPort, ownCommunicateCore ListenPort )
	{
		for ( int i = 0; i < signalList.size(); i++ )
		{
			if ( ( signalList.elementAt(i).getIP().equals(IPAddress) ) ) //&& ( signalList.elementAt(i).getPort() == Port ) )
			{
				return signalList.elementAt(i);
			}
		}
		
		try
		{
			ownSignal ret = new ownSignal( IPAddress, Port, MainPort, ListenPort );
			signalList.add( ret );
			
			return ret;
		} catch ( Exception ex )
		{
			return null;
		}
	}

	public static ownSignal getSignal( String IPAddress, int Port, ownCommunicateCore MainPort )
	{
		for ( int i = 0; i < signalList.size(); i++ )
		{
			if ( ( signalList.elementAt(i).getIP().equals(IPAddress) ) )//&& ( signalList.elementAt(i).getPort() == Port ) )
			{
				return signalList.elementAt(i);
			}
		}
		
		try
		{
			ownSignal ret = new ownSignal( IPAddress, Port, MainPort, MainPort );
			signalList.add( ret );
			
			return ret;
		} catch ( Exception ex )
		{
			return null;
		}
	}

	
	public static void RemoveSignal( String IPAddress, int Port  )
	{
		int i = 0;
		while ( i < signalList.size() )
		{
			if ( ( signalList.elementAt(i).getIP().equals(IPAddress) ) )//&& ( signalList.elementAt(i).getPort() == Port ) )
			{
				signalList.remove(i);
			}
			else
			{
				i++;
			}
		}
	}
	public ownCommunicateCore getMainPort() {
		// TODO Auto-generated method stub
		return this.mainPort;
	}
	
	
	
}
