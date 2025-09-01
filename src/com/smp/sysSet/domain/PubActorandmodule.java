 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class PubActorandmodule
   implements Serializable
 {
   private PubActorandmoduleId id;
 
   public PubActorandmodule()
   {
   }
 
   public PubActorandmodule(PubActorandmoduleId id)
   {
     this.id = id;
   }
 
   public PubActorandmoduleId getId()
   {
     return this.id;
   }
 
   public void setId(PubActorandmoduleId id) {
     this.id = id;
   }
 }

