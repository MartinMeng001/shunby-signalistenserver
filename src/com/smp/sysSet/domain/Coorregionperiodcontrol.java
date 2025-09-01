 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Coorregionperiodcontrol
   implements Serializable
 {
   private CoorregionperiodcontrolId id;
   private Short schemeno;
 
   public Coorregionperiodcontrol()
   {
   }
 
   public Coorregionperiodcontrol(CoorregionperiodcontrolId id, Short schemeno)
   {
     this.id = id;
     this.schemeno = schemeno;
   }
 
   public CoorregionperiodcontrolId getId()
   {
     return this.id;
   }
 
   public void setId(CoorregionperiodcontrolId id) {
     this.id = id;
   }
 
   public Short getschemeno() {
     return this.schemeno;
   }
 
   public void setschemeno(Short schemeno) {
     this.schemeno = schemeno;
   }
 }

