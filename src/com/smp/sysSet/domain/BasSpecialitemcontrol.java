 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasSpecialitemcontrol
   implements Serializable
 {
   private BasSpecialitemcontrolId id;
   private Short schemeno;
 
   public BasSpecialitemcontrol()
   {
   }
 
   public BasSpecialitemcontrol(BasSpecialitemcontrolId id, Short schemeno)
   {
     this.id = id;
     this.schemeno = schemeno;
   }
 
   public BasSpecialitemcontrolId getId()
   {
     return this.id;
   }
 
   public void setId(BasSpecialitemcontrolId id) {
     this.id = id;
   }
 
   public Short getschemeno() {
     return this.schemeno;
   }
 
   public void setschemeno(Short schemeno) {
     this.schemeno = schemeno;
   }
 }

