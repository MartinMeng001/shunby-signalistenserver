 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Coordinationarea
   implements Serializable
 {
   private CoordinationareaId id;
 
   public Coordinationarea()
   {
   }
 
   public Coordinationarea(CoordinationareaId id)
   {
     this.id = id;
   }
 
   public CoordinationareaId getId()
   {
     return this.id;
   }
 
   public void setId(CoordinationareaId id) {
     this.id = id;
   }
 }
