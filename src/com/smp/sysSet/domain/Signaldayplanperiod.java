 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signaldayplanperiod
   implements Serializable
 {
   private Integer period;
   private Signaldayplan signaldayplan;
   private Signalscheme signalscheme;
   private Integer starthour;
   private Integer startminute;
   private Integer startsecond;
   private Integer endhour;
   private String trafficfeature;
   private Integer controlmode;
   private Integer endminute;
   private Integer endsecond;
 
   public String getTrafficfeature()
   {
     return this.trafficfeature;
   }
 
   public void setTrafficfeature(String trafficfeature) {
     this.trafficfeature = trafficfeature;
   }
 
   public Integer getControlmode() {
     return this.controlmode;
   }
 
   public void setControlmode(Integer controlmode) {
     this.controlmode = controlmode;
   }
 
   public Integer getEndhour() {
     return this.endhour;
   }
 
   public void setEndhour(Integer endhour) {
     this.endhour = endhour;
   }
 
   public Integer getEndminute() {
     return this.endminute;
   }
 
   public void setEndminute(Integer endminute) {
     this.endminute = endminute;
   }
 
   public Integer getEndsecond() {
     return this.endsecond;
   }
 
   public void setEndsecond(Integer endsecond) {
     this.endsecond = endsecond;
   }
 
   public Signaldayplanperiod()
   {
   }
 
   public Signaldayplanperiod(Signaldayplan signaldayplan, Signalscheme signalscheme, Integer starthour, Integer startminute, Integer startsecond)
   {
     this.signaldayplan = signaldayplan;
     this.signalscheme = signalscheme;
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
 
   public Signaldayplan getSignaldayplan() {
     return this.signaldayplan;
   }
 
   public void setSignaldayplan(Signaldayplan signaldayplan) {
     this.signaldayplan = signaldayplan;
   }
 
   public Signalscheme getSignalscheme() {
     return this.signalscheme;
   }
 
   public void setSignalscheme(Signalscheme signalscheme) {
     this.signalscheme = signalscheme;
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

