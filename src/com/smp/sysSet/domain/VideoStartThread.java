 package com.smp.sysSet.domain;
 
 import java.io.BufferedInputStream;
 import java.io.ByteArrayOutputStream;
 import java.io.File;
 import java.io.FileInputStream;
 import java.io.PrintStream;
 
 public class VideoStartThread
   implements Runnable
 {
   private String ip = "";
   private int port;
 
   public void setIp(String ip)
   {
     this.ip = ip;
   }
 
   public String getIp() {
     return this.ip;
   }
 
   public void setPort(int port) {
     this.port = port;
   }
 
   public int getPort() {
     return this.port;
   }
 
   public VideoStartThread(String IP, int Port) {
     setIp(IP);
     setPort(Port);
   }
 
   public void run()
   {
     try
     {
       while (true)
       {
         if (VideoBufferData.seed == 890)
         {
           VideoBufferData.seed = 0;
         }
         VideoBufferData.seed += 1;
         String tmps = Integer.valueOf(VideoBufferData.seed).toString();
         tmps = "000" + tmps;
         tmps = tmps.substring(tmps.length() - 3);
         File _file = new File("C:/A/01" + tmps + ".jpg");
 
         System.out.println("C:/A/01" + tmps + ".jpg");
 
         BufferedInputStream in = new BufferedInputStream(
           new FileInputStream(_file));
         ByteArrayOutputStream out = new ByteArrayOutputStream(in
           .available());
 
         byte[] temp = new byte[in.available()];
         int size = 0;
         while ((size = in.read(temp)) != -1) {
           out.write(temp, 0, size);
         }
         in.close();
 
         VideoBufferData.BufferData = out.toByteArray();
 
         Thread.sleep(40L);
       }
     }
     catch (Exception e)
     {
     }
   }
 }

