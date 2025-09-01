 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Signalexoutput
   implements Serializable
 {
   private Integer itemid;
   private Signal signal;
   private String code;
   private Integer seq;
   private String isvms;
   private String haswrite;
   private Set signalexoutputtimes = new HashSet(0);
   private String available;
 
   public String getAvailable()
   {
     return this.available;
   }
 
   public void setAvailable(String available) {
     this.available = available;
   }
 
   public Signalexoutput()
   {
   }
 
   public Signalexoutput(Signal signal, String code, Integer seq, String isvms, String haswrite, String available)
   {
     this.signal = signal;
     this.code = code;
     this.seq = seq;
     this.isvms = isvms;
     this.haswrite = haswrite;
     this.available = available;
   }
 
   public Signalexoutput(Signal signal, String code, Integer seq, String isvms, String haswrite, Set signalexoutputtimes, String available)
   {
     this.signal = signal;
     this.code = code;
     this.seq = seq;
     this.isvms = isvms;
     this.haswrite = haswrite;
     this.signalexoutputtimes = signalexoutputtimes;
     this.available = available;
   }
 
   public Integer getItemid()
   {
     return this.itemid;
   }
 
   public void setItemid(Integer itemid) {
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
 
   public Integer getSeq() {
     return this.seq;
   }
 
   public void setSeq(Integer seq) {
     this.seq = seq;
   }
 
   public String getIsvms() {
     return this.isvms;
   }
 
   public void setIsvms(String isvms) {
     this.isvms = isvms;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 
   public Set getSignalexoutputtimes() {
     return this.signalexoutputtimes;
   }
 
   public void setSignalexoutputtimes(Set signalexoutputtimes) {
     this.signalexoutputtimes = signalexoutputtimes;
   }
 }

