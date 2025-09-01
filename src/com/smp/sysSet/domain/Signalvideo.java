 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signalvideo
   implements Serializable
 {
   private long itemid;
   private Signal signal;
   private String code;
   private String direction;
   private String ip;
   private String mac;
   private String haswrite;
   private String available;
 
   public Signalvideo()
   {
   }
 
   public Signalvideo(Signal signal, String code, String direction, String ip, String haswrite, String available)
   {
     this.signal = signal;
     this.code = code;
     this.direction = direction;
     this.ip = ip;
     this.haswrite = haswrite;
     this.available = available;
   }
 
   public Signalvideo(Signal signal, String code, String direction, String ip, String mac, String haswrite, String available)
   {
     this.signal = signal;
     this.code = code;
     this.direction = direction;
     this.ip = ip;
     this.mac = mac;
     this.haswrite = haswrite;
     this.available = available;
   }
 
   public String getAvailable()
   {
     return this.available;
   }
   public void setAvailable(String available) {
     this.available = available;
   }
   public long getItemid() {
     return this.itemid;
   }
 
   public void setItemid(long itemid) {
     this.itemid = itemid;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
 
   public String getCode() {
     return this.code;
   }
 
   public void setCode(String code) {
     this.code = code;
   }
 
   public String getDirection() {
     return this.direction;
   }
 
   public void setDirection(String direction) {
     this.direction = direction;
   }
 
   public String getIp() {
     return this.ip;
   }
 
   public void setIp(String ip) {
     this.ip = ip;
   }
 
   public String getMac() {
     return this.mac;
   }
 
   public void setMac(String mac) {
     this.mac = mac;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 }

