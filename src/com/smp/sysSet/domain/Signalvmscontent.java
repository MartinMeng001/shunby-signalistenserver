 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signalvmscontent
   implements Serializable
 {
   private long itemid;
   private Signal signal;
   private String code;
   private String content;
   private String haswrite;
   private String available;
 
   public Signalvmscontent()
   {
   }
 
   public Signalvmscontent(Signal signal, String code, String content, String haswrite, String available)
   {
     this.signal = signal;
     this.code = code;
     this.content = content;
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
 
   public String getContent() {
     return this.content;
   }
 
   public void setContent(String content) {
     this.content = content;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 }

