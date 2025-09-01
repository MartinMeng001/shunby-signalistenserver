 package com.smp.sysSet.domain;
 
 import java.util.ArrayList;
 import java.util.List;
 
 public class VideoBufferData
 {
   public static int seed = 1;
   public static byte[] BufferData = new byte[0];
   public static List<VideoCamera> objectList = new ArrayList();
   public static Boolean IsLock = Boolean.valueOf(false);
   public static Thread GlobalThread = null;
   public static ownCameraPool CameraPool = null;
 }

