 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasCrossmap
   implements Serializable
 {
   private BasCrossmapId id;
 
   public BasCrossmap()
   {
   }
 
   public BasCrossmap(BasCrossmapId id)
   {
     this.id = id;
   }
 
   public BasCrossmapId getId()
   {
     return this.id;
   }
 
   public void setId(BasCrossmapId id) {
     this.id = id;
   }
 }

