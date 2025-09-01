 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasRoutemap
   implements Serializable
 {
   private BasRoutemapId id;
 
   public BasRoutemap()
   {
   }
 
   public BasRoutemap(BasRoutemapId id)
   {
     this.id = id;
   }
 
   public BasRoutemapId getId()
   {
     return this.id;
   }
 
   public void setId(BasRoutemapId id) {
     this.id = id;
   }
 }

