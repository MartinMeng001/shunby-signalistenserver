 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasSpecialcross
   implements Serializable
 {
   private BasSpecialcrossId id;
 
   public BasSpecialcross()
   {
   }
 
   public BasSpecialcross(BasSpecialcrossId id)
   {
     this.id = id;
   }
 
   public BasSpecialcrossId getId()
   {
     return this.id;
   }
 
   public void setId(BasSpecialcrossId id) {
     this.id = id;
   }
 }

