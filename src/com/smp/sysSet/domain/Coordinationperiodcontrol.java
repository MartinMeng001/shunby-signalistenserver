 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class Coordinationperiodcontrol
   implements Serializable
 {
   private CoordinationperiodcontrolId id;
   private Short schemeno;
   private BigDecimal returnspeed;
   private Integer second;
 
   public Coordinationperiodcontrol()
   {
   }
 
   public Coordinationperiodcontrol(CoordinationperiodcontrolId id, Short schemeno)
   {
     this.id = id;
     this.schemeno = schemeno;
   }
 
   public CoordinationperiodcontrolId getId()
   {
     return this.id;
   }
 
   public void setId(CoordinationperiodcontrolId id) {
     this.id = id;
   }
 
   public Short getschemeno() {
     return this.schemeno;
   }
 
   public void setschemeno(Short schemeno) {
     this.schemeno = schemeno;
   }
   public BigDecimal getReturnspeed() {
     return this.returnspeed;
   }
 
   public void setReturnspeed(BigDecimal returnspeed) {
     this.returnspeed = returnspeed;
   }
 
   public Integer getSecond() {
     return this.second;
   }
 
   public void setSecond(Integer second) {
     this.second = second;
   }
 }

