 package com.smp.sysSet.domain;
 
 import java.io.PrintStream;
 import java.util.List;
 
 public class VideoGlobalThread
   implements Runnable
 {
   public void run()
   {
     try
     {
       while (true)
       {
         for (int i = 0; i < VideoBufferData.objectList.size(); i++) {
           VideoCamera camera = (VideoCamera)VideoBufferData.objectList.get(i);
           Thread t = camera.thread;
           long lbegin = camera.HeartTime;
           long lend = System.currentTimeMillis();
           int hearttime = (int)(lend - lbegin) / 1000;
           System.out.println("心跳时间间隔：" + hearttime);
           if (hearttime > 10)
           {
             VideoThreadPool tp = new VideoThreadPool();
 
             tp.CreateThread(camera, Boolean.valueOf(true));
             System.out.println("上锁了");
             t.interrupt();
             int m = 0;
             while (t.isInterrupted())
             {
               VideoBufferData.objectList.remove(camera);
               m++;
               if (m < 100000) {
                 break;
               }
             }
             VideoBufferData.IsLock = Boolean.valueOf(false);
 
             System.out.println("解锁了");
           }
         }
 
         Thread.sleep(1000L);
       }
     } catch (Exception e) {
       e.printStackTrace();
     }
   }
 }

