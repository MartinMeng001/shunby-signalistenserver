 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class PubUserandactor
   implements Serializable
 {
   private PubUserandactorId id;
 
   public PubUserandactor()
   {
   }
 
   public PubUserandactor(PubUserandactorId id)
   {
     this.id = id;
   }
 
   public PubUserandactorId getId()
   {
     return this.id;
   }
 
   public void setId(PubUserandactorId id) {
     this.id = id;
   }
 }

