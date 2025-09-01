 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signalexoutputtime
   implements Serializable
 {
   private Integer timeid;
   private Signalexoutput signalexoutput;
   private Integer starthour;
   private Integer startminute;
   private Integer startsecond;
   private Integer endhour;
   private Integer endminute;
   private Integer endsecond;
 
   public Signalexoutputtime(Signalexoutput signalexoutput, Integer starthour, Integer startminute, Integer startsecond, Integer endhour, Integer endminute, Integer endsecond)
   {
     this.signalexoutput = signalexoutput;
     this.starthour = starthour;
     this.startminute = startminute;
     this.startsecond = startsecond;
     this.endhour = endhour;
     this.endminute = endminute;
     this.endsecond = endsecond;
   }
 
   public Integer getTimeid()
   {
     return this.timeid;
   }
 
   public void setTimeid(Integer timeid) {
     this.timeid = timeid;
   }
 
   public Signalexoutput getSignalexoutput() {
     return this.signalexoutput;
   }
 
   public void setSignalexoutput(Signalexoutput signalexoutput) {
     this.signalexoutput = signalexoutput;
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
 
   public Signalexoutputtime()
   {
   }
 }

