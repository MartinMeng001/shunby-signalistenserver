 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class Signallights
   implements Serializable
 {
   private long itemid;
   private Signal signal;
   private String code;
   private String lights;
   private String direction;
   private BigDecimal seq;
   private String haswrite;
   private String available;
 
   public String getAvailable()
   {
     return this.available;
   }
 
   public void setAvailable(String available) {
     this.available = available;
   }
 
   public Signallights()
   {
   }
 
   public Signallights(Signal signal, String code, String lights, String direction, BigDecimal seq, String haswrite, String available)
   {
     this.signal = signal;
     this.code = code;
     this.lights = lights;
     this.direction = direction;
     this.seq = seq;
     this.haswrite = haswrite;
     this.available = available;
   }
 
   public long getItemid()
   {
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
 
   public String getLights() {
     return this.lights;
   }
 
   public void setLights(String lights) {
     this.lights = lights;
   }
 
   public String getDirection() {
     return this.direction;
   }
 
   public void setDirection(String direction) {
     this.direction = direction;
   }
 
   public BigDecimal getSeq() {
     return this.seq;
   }
 
   public void setSeq(BigDecimal seq) {
     this.seq = seq;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 }

