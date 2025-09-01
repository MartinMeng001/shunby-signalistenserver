 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasRegionandcross
   implements Serializable
 {
   private BasRegionandcrossId id;
 
   public BasRegionandcross()
   {
   }
 
   public BasRegionandcross(BasRegionandcrossId id)
   {
     this.id = id;
   }
 
   public BasRegionandcrossId getId()
   {
     return this.id;
   }
 
   public void setId(BasRegionandcrossId id) {
     this.id = id;
   }
 }

