 package com.smp.sysSet.domain;
 
 import java.util.Vector;
 
 public class ownCameraPool
 {
   protected Vector<ownCamera> cameraArray = null;
   protected long heartBeatTimeOut = 5000L;
   protected thdHeartBeatScan heartScan = null;
 
   public long getHeartBeatTimeOut() {
     return this.heartBeatTimeOut;
   }
 
   public void setHeartBeatTimeOut(long v) {
     this.heartBeatTimeOut = v;
   }
 
   public ownCameraPool() {
     this.cameraArray = new Vector();
   }
 
   public ownCamera getCamera(String IPAddress, int DataPort)
   {
     for (int i = 0; i < this.cameraArray.size(); i++) {
       if (((ownCamera)this.cameraArray.elementAt(i)).getIP().equals(IPAddress)) {
         return (ownCamera)this.cameraArray.elementAt(i);
       }
     }
 
     ownCamera nc = new ownCamera(IPAddress, DataPort);
     this.cameraArray.add(nc);
     return nc;
   }
 
   public void removeCamera(String IPAddress) {
     for (int i = 0; i < this.cameraArray.size(); i++)
       if (((ownCamera)this.cameraArray.elementAt(i)).getIP().equals(IPAddress)) {
         if (((ownCamera)this.cameraArray.elementAt(i)).IsConnected()) {
           ((ownCamera)this.cameraArray.elementAt(i)).Disconnect();
         }
         this.cameraArray.remove(i);
         return;
       }
   }
 
   public void clear()
   {
     while (this.cameraArray.size() > 0) {
       if (((ownCamera)this.cameraArray.elementAt(0)).IsConnected()) {
         ((ownCamera)this.cameraArray.elementAt(0)).Disconnect();
       }
       this.cameraArray.remove(0);
     }
   }
 
   public class thdHeartBeatScan extends Thread
   {
     public thdHeartBeatScan() {
       setDaemon(true);
     }
 
     public void run() {
       while (true)
         for (int i = 0; i < ownCameraPool.this.cameraArray.size(); i++)
           if (System.currentTimeMillis() - ((ownCamera)ownCameraPool.this.cameraArray.elementAt(i)).getLastHeartBeat() > ownCameraPool.this.heartBeatTimeOut)
             ((ownCamera)ownCameraPool.this.cameraArray.elementAt(i)).Disconnect();
     }
   }
 }

