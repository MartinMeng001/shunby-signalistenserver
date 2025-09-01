 package com.smp.sysSet.domain;
 
 import java.io.PrintStream;
 import java.util.List;
 
 public class VideoThreadPool
 {
   public synchronized VideoCamera CreateThread(VideoCamera item, Boolean IsLock)
   {
     VideoBufferData.IsLock = IsLock;
     VideoCamera tmp = null;
     Boolean flag = Boolean.valueOf(false);
     if (VideoBufferData.GlobalThread == null) {
       Thread t = new Thread(new VideoGlobalThread());
       VideoBufferData.GlobalThread = t;
       t.start();
       System.out.println("全局线程开启。");
     }
     for (int i = 0; i < VideoBufferData.objectList.size(); i++) {
       if ((((VideoCamera)VideoBufferData.objectList.get(i)).IP == item.IP) && 
         (((VideoCamera)VideoBufferData.objectList.get(i)).Port == item.Port)) {
         flag = Boolean.valueOf(true);
         tmp = (VideoCamera)VideoBufferData.objectList.get(i);
         tmp.HeartTime = System.currentTimeMillis();
         break;
       }
     }
     if (!flag.booleanValue())
     {
       VideoStartThread t = new VideoStartThread(item.IP, item.Port);
       Thread thread = new Thread(t);
       item.thread = thread;
       item.HeartTime = System.currentTimeMillis();
       VideoBufferData.objectList.add(item);
       thread.start();
       int i = 0;
       while (!thread.isAlive())
       {
         i++;
         if (i > 10000) {
           break;
         }
       }
       System.out.println("启动线程：" + item.IP + "端口:" + item.Port);
       item.thread = thread;
       tmp = item;
     }
     return tmp;
   }
 }

