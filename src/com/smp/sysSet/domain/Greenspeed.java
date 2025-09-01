 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Greenspeed
   implements Serializable
 {
   private Double speed;
 
   public Greenspeed()
   {
   }
 
   public Greenspeed(Double speed)
   {
     this.speed = speed;
   }
   public Double getSpeed() {
     return this.speed;
   }
 
   public void setSpeed(Double speed) {
     this.speed = speed;
   }
 }

