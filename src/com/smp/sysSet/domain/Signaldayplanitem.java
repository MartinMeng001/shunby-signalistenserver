 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signaldayplanitem
   implements Serializable
 {
   private Integer period;
   private Signalschemelab signalschemelab;
   private Signaldayplanlab signaldayplanlab;
   private Integer starthour;
   private Integer startminute;
   private Integer startsecond;
   private Integer endhour;
   private Integer endminute;
   private Integer endsecond;
 
   public Integer getEndhour()
   {
     return this.endhour;
   }
 
   public void setEndhour(Integer endhour) {
     this.endhour = endhour;
   }
 
   public Integer getEndsecond() {
     return this.endsecond;
   }
 
   public void setEndsecond(Integer endsecond) {
     this.endsecond = endsecond;
   }
 
   public Integer getEndminute()
   {
     return this.endminute;
   }
 
   public void setEndminute(Integer endminute) {
     this.endminute = endminute;
   }
 
   public Signaldayplanitem()
   {
   }
 
   public Signaldayplanitem(Signalschemelab signalschemelab, Signaldayplanlab signaldayplanlab, Integer starthour, Integer startminute, Integer startsecond)
   {
     this.signalschemelab = signalschemelab;
     this.signaldayplanlab = signaldayplanlab;
     this.starthour = starthour;
     this.startminute = startminute;
     this.startsecond = startsecond;
   }
 
   public Integer getPeriod()
   {
     return this.period;
   }
 
   public void setPeriod(Integer period) {
     this.period = period;
   }
 
   public Signalschemelab getSignalschemelab() {
     return this.signalschemelab;
   }
 
   public void setSignalschemelab(Signalschemelab signalschemelab) {
     this.signalschemelab = signalschemelab;
   }
 
   public Signaldayplanlab getSignaldayplanlab() {
     return this.signaldayplanlab;
   }
 
   public void setSignaldayplanlab(Signaldayplanlab signaldayplanlab) {
     this.signaldayplanlab = signaldayplanlab;
   }
 
   public Integer getStarthour() {
     return this.starthour;
   }
 
   public void setStarthour(Integer starthour) {
     this.starthour = starthour;
   }
 
   public Integer getStartminute() {
     return this.startminute;
   }
 
   public void setStartminute(Integer startminute) {
     this.startminute = startminute;
   }
 
   public Integer getStartsecond() {
     return this.startsecond;
   }
 
   public void setStartsecond(Integer startsecond) {
     this.startsecond = startsecond;
   }
 }

