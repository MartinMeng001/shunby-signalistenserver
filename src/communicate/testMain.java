package communicate;

import communicate.ownCommand.ownCmdSignalBaseInformation.ownSignalBaseInformationCommand;
import communicate.ownCommand.ownCommandBase.ownOperationObject;
import communicate.ownCommand.ownCommandBase;
import communicate.ownCommand.ownCommunicateCore;
import communicate.ownCommand.ownSignalOnlineStatusEntry;
import communicate.smpCommunicate.ownBatchExecute;
import communicate.smpCommunicate.ownBatchTask;
import communicate.smpCommunicate.ownSignal;

public class testMain {

		/**
		 * @param args
		 */
		public static void main( String[] args ) {

				// Prepare communication core
				ownCommunicateCore core = null;
				ownCommunicateCore core2 = null;
				ownSignal sig157 = null;
				ownSignal sig158 = null;
				ownCommunicateCore[] corelist = new ownCommunicateCore[]{
						ownCommunicateCore.getCore( "192.168.0.28", 7654 )
						,ownCommunicateCore.getCore( "192.168.0.28", 7655 )
						,ownCommunicateCore.getCore( "192.168.0.28", 7656 )
						,ownCommunicateCore.getCore( "192.168.0.28", 7657 )
						,ownCommunicateCore.getCore( "192.168.0.28", 7658 )
						,ownCommunicateCore.getCore( "192.168.0.28", 7659 )
						,ownCommunicateCore.getCore( "192.168.0.28", 7660 )
		
						};
				
				try {
					for (int i=0;i< corelist.length;i++){
						
						corelist[i].Open();	
					}
					
					ownSignal[] signallist = new ownSignal[]{
							new ownSignal( "192.168.0.6", 1111, corelist[0] )
							,new ownSignal( "192.168.0.18", 1111, corelist[1] )
							,new ownSignal( "192.168.0.47", 1111, corelist[2] )
							,new ownSignal( "192.168.0.77", 1111, corelist[3] )
							,new ownSignal( "192.168.0.137", 1111, corelist[4] )
							,new ownSignal( "192.168.0.147", 1111, corelist[5] )
							,new ownSignal( "192.168.0.157", 1111, corelist[6] )
						
							};
					

					final ownBatchExecute be = new ownBatchExecute() {
						@Override
						public void OnExecuteFinished() {
							System.out.println("end"+System.currentTimeMillis());
							for (int i=0;i<this.getTasks().size();i++)
							{   
								ownBatchTask task =  this.getTasks().get(i);
								if (task.CommandOperation == ownOperationObject.SignalOnlineStatus){
									String rtnstr="";
									if (task.TaskResult.getSucceed()){
										ownSignalOnlineStatusEntry rtn = (ownSignalOnlineStatusEntry)task.TaskResult;
										if(rtn.Communicate&&rtn.Detector&&rtn.PowerSupply&&rtn.PowerSupply&&rtn.Signal&&rtn.ConfigurationFileErrors){
											rtnstr="0";
										}else{
											rtnstr=rtn.Communicate==false?"通信故障":"";
											rtnstr+=rtn.Detector==false?"检测器故障":"";
											rtnstr+=rtn.PowerSupply==false?"电源故障":"";
											rtnstr+=rtn.Signal==false?"信号故障":"";
											rtnstr+=rtn.ConfigurationFileErrors==false?"配置文件错误":"";
										}
									}
									else{
										rtnstr=	"无连接";
									}
									System.out.println( rtnstr);
								}
							}
							
							System.out.println( "Detected batch execute finished ========================" );
						}
					};
					for (int i=0;i< signallist.length;i++){
						be.AddTask( new ownBatchTask(
								signallist[i],																						// Signal for execute, this is signal 157 
								ownCommandBase.ownCommandType.InquireRequest,				// Execute command type
								ownCommandBase.ownOperationObject.SignalOnlineStatus,	// Execute command 
								null ) );	
					}
					System.out.println("begin"+System.currentTimeMillis());
					
					be.StartExecute();
																									// Execute param, For example: Some set command or some request command

				
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

				
//				try {
//						// Create core
//						core = ownCommunicateCore.getCore( "192.168.0.28", 169 );
//						core2 = ownCommunicateCore.getCore( "192.168.0.28", 170 );
//						sig157 = new ownSignal( "192.168.0.127", 1111, core );
//						sig158 = new ownSignal( "192.168.0.77", 1111, core2 );
//				
//						
//						/*  Demo start ======================================================= */
//						
//						// New batch execute object, override OnExecuteFinished method for detected finished event
//						ownBatchExecute be = new ownBatchExecute() {
//								@Override
//								public void OnExecuteFinished() {
//										System.out.println( "Detected batch execute finished ========================" );
//								}
//						};
//						
//						// Begin add signal task  =========================
//
//						// Demo 1. Add a need param command task  --------------------
//
//						// Prepare command param 
//						ownSignalBaseInformationCommand[] param = new ownSignalBaseInformationCommand[ 1 ];
//						param[0] = ownSignalBaseInformationCommand.configuredAreaCoordinationSchemeCount;
//						// Add new task
//						be.AddTask( new ownBatchTask(
//								sig157,																						// Signal for execute, this is signal 157 
//								ownCommandBase.ownCommandType.InquireRequest,				// Execute command type
//								ownCommandBase.ownOperationObject.SignalBaseInformation,	// Execute command 
//								param ) );																					// Execute param, For example: Some set command or some request command
//
//						// Demo 1 over  -------------------------------------------------------
//
//						// Demo 2. Add a needn't param command task ------------------
//
//						// Add new task
//						be.AddTask( new ownBatchTask(
//								sig157,
//								ownCommandBase.ownCommandType.InquireRequest,
//								ownCommandBase.ownOperationObject.SignalOnlineStatus,
//								null ) );
//
//						// Demo 2 over  -------------------------------------------------------
//
//						// Demo 3. Same demo 1, but param is two -----------------------
//
//						// Prepare command param 
//						param = new ownSignalBaseInformationCommand[ 2 ];
//						param[0] = ownSignalBaseInformationCommand.configuredAreaCoordinationSchemeCount;
//						param[1] = ownSignalBaseInformationCommand.configuredDailyPlanCount;
//						// Add new task
//						be.AddTask( new ownBatchTask(
//								sig158,									// This is signal 158, use core2
//								ownCommandBase.ownCommandType.InquireRequest,
//								ownCommandBase.ownOperationObject.SignalBaseInformation,
//								param ) );
//
//						// Demo 3 over  -------------------------------------------------------
//
//						// Demo 4. Same demo 2 --------------------------------------------
//
//						// Add new task
//						be.AddTask( new ownBatchTask(
//								sig158,									// Use core2
//								ownCommandBase.ownCommandType.InquireRequest,
//								ownCommandBase.ownOperationObject.SignalOnlineStatus,
//								null ) );
//
//						// Demo 4 over  -------------------------------------------------------
//
//						// OK , Task prepare finish, readfy for execute ===========
//						Thread.sleep( 1000 ); // this step is option 
//						// Execute start
//						be.StartExecute();
//
//						// Demo for manual stop batch execute ( stop on unfinished, no this step the batch execute  )
//						Thread.sleep( 3000 );
//						be.StopExecute();
//
//				} catch ( Exception ex ) {
//						if ( core != null ) {
//								core.Close();
//						}
//						if ( core2 != null ) {
//								core2.Close();
//						}
//				}
		}

}

