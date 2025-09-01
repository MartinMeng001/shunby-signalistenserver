 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class PubActorandarea
   implements Serializable
 {
   private PubActorandareaId id;
 
   public PubActorandarea()
   {
   }
 
   public PubActorandarea(PubActorandareaId id)
   {
     this.id = id;
   }
 
   public PubActorandareaId getId()
   {
     return this.id;
   }
 
   public void setId(PubActorandareaId id) {
     this.id = id;
   }
 }

