 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Analysis
   implements Serializable
 {
   private String period;
   private Short sumspeed;
   private Short avgspeed;
 
   public String getPeriod()
   {
     return this.period;
   }
 
   public void setPeriod(String period) {
     this.period = period;
   }
 
   public Short getSumspeed() {
     return this.sumspeed;
   }
 
   public void setSumspeed(Short sumspeed) {
     this.sumspeed = sumspeed;
   }
 
   public Short getAvgspeed() {
     return this.avgspeed;
   }
 
   public void setAvgspeed(Short avgspeed) {
     this.avgspeed = avgspeed;
   }
 
   public Analysis()
   {
   }
 
   public Analysis(String period, Short sumspeed, Short avgspeed)
   {
     this.period = period;
     this.sumspeed = sumspeed;
     this.avgspeed = avgspeed;
   }
 }

