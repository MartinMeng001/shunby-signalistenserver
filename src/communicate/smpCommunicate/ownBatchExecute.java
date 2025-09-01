/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package communicate.smpCommunicate;

import communicate.ownCommand.ownCommunicateCore;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Liyan
 */
public class ownBatchExecute {
		
		protected BatchExecuteThreadPool threadPool = new BatchExecuteThreadPool();
		protected boolean started = false;
		private Vector<ownBatchTask> ttlTaskList = new Vector<ownBatchTask>();
		private ExecuteMonitor monitor = null;
		
		public ownBatchExecute () {
				
		}
		
		// Add new execute task
		public void AddTask( ownBatchTask Task ) throws Exception {
				
				// Check started flage
				if ( this.started ) {
						throw new Exception( "Batch execute already started!" );
				}
				
				// Locate same core thread
				int thdIdx = threadPool.IndexOfCore( Task.TaskSignal.getMainPort() );
				if  ( thdIdx == -1 ) {
						// Unlocate core thread, new thread and add task
						BatchExecuteThread tmp = new BatchExecuteThread( Task.TaskSignal.getMainPort() );
						tmp.AddTask( Task );
						threadPool.add( tmp );
						tmp.start();
				} else {
						// Add new task to same core thread
						threadPool.elementAt( thdIdx ).AddTask( Task );
				}
				ttlTaskList.add( Task );
		}
		
		public Vector<ownBatchTask> getTasks() {
				return this.ttlTaskList;
		}
		
		// Start execute thread
		public synchronized void StartExecute() throws InterruptedException {
				// Set started flage for stop add new task
				started = true;
				// Notify all thread to start
				notifyAll();
				
				monitor = new ExecuteMonitor();
				monitor.start();
		}
		
		// Manual stop execute thread
		public void StopExecute() throws InterruptedException {
				for ( int i = 0; i < threadPool.size(); i++ ) {
						threadPool.elementAt( i ).interrupt();
				}
				for ( int i = 0; i < threadPool.size(); i++ ) {
						threadPool.elementAt( i ).join();
				}
				System.out.println( "Bactch execute terminited.");
				started = false;
		}
		
		public synchronized void OnExecuteFinished() {
				
		}
		
		// Bloking thread method for wait start
		protected synchronized void WaitStart() throws InterruptedException {
				wait();
		}
		
		// Thread pool
		public class BatchExecuteThreadPool extends Vector<BatchExecuteThread>  {
				
				// Locate thread index by specify core 
				public int IndexOfCore ( ownCommunicateCore Core ) {
						for ( int i = 0; i < this.size(); i++ ) {
								if( this.elementAt( i ).getCoreInfo() == Core ) {
										return i;
								}
						}
						return -1;
				}
				
		}
		
		// Thread
		public class BatchExecuteThread extends Thread {
				
				// Communication core
				private ownCommunicateCore _core = null;
				// Task list for need execute
				private Vector<ownBatchTask> taskList = new Vector<ownBatchTask>();
				
				public BatchExecuteThread ( ownCommunicateCore Core ) {
						// Record core information
						_core = Core;
						System.out.println( "Thread " + Core.getListenAddress() + " created.");
				}
				
				public ownCommunicateCore getCoreInfo() {
						// Return core information
						return _core;
				}
				
				public void AddTask( ownBatchTask Task ) throws Exception {
						// Added task must be use the same core
						if ( Task.TaskSignal.getMainPort() != this._core ) {
								throw new Exception("Task core unlike thread core !");
						}
						// Add task to list
						this.taskList.add( Task );
				}
				
				@Override
				public void run() {
						try {
								// Wait for start flage
								System.out.println( "Thread " + threadPool.indexOf( this) + " " + _core.getListenAddress() + " wait ...");
								WaitStart();
								System.out.println( "Thread " + threadPool.indexOf( this) + " " + _core.getListenAddress() + " start");
								
								// Scan every task and execute it
								int idx = 0;
								while ( !this.isInterrupted() && ( idx < this.taskList.size() ) ) {
										
										// Execute task
										System.out.print( "Thread " + threadPool.indexOf( this) + " execute signal " );
										this.taskList.elementAt( idx ).Execute();
										idx++;
										
										// Sleep 10ms, process manual stop execute
										try {
												Thread.sleep( 10 );
										} catch ( InterruptedException ex ) {
												this.interrupt();
										}
								}
								
						} catch ( InterruptedException ex ) {
								this.interrupt();
						}
						System.out.println( "Thread " + _core.getListenAddress() + " stoped");
				}
		}
		
		public class ExecuteMonitor extends Thread {
				
				@Override
				public void run() {
						
						while ( !this.isInterrupted() ) {
								
								int idx = -1;
								for ( int i = 0; i < threadPool.size(); i++ ){
										if ( threadPool.elementAt( i ).isAlive() ){
												idx = i;
												break;
										}
								}
								
								if ( idx == -1 ) {
										break;
								}
						}
						
						OnExecuteFinished();
				}
		}
}
