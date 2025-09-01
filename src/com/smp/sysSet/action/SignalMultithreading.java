 package com.smp.sysSet.action;
 
 import communicate.ownCommand.ownSignalOnlineStatusEntry;
 import communicate.smpCommunicate.ownSignal;
 
 public class SignalMultithreading extends Thread
 {
   public ownSignalOnlineStatusEntry rtn = null;
   public ownSignal sig;
 
   public SignalMultithreading(ownSignal sig)
     throws Exception
   {
     try
     {
       this.sig = sig;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
   }
 
   public void run() {
     this.rtn = this.sig.getSignalOnlineStatus();
   }
 }

