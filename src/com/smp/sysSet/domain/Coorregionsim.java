 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class Coorregionsim
   implements Serializable
 {
   private BigDecimal simno;
   private Coorregion coorregion;
   private Double simvalue;
   private Double simvalue1;
   private Double simvalue2;
   private Double simvalue3;
 
   public Coorregionsim()
   {
   }
 
   public Coorregionsim(Coorregion coorregion)
   {
     this.coorregion = coorregion;
   }
 
   public Coorregionsim(Coorregion coorregion, Double simvalue, Double simvalue1, Double simvalue2, Double simvalue3)
   {
     this.coorregion = coorregion;
     this.simvalue = simvalue;
     this.simvalue1 = simvalue1;
     this.simvalue2 = simvalue2;
     this.simvalue3 = simvalue3;
   }
 
   public BigDecimal getSimno()
   {
     return this.simno;
   }
 
   public void setSimno(BigDecimal simno) {
     this.simno = simno;
   }
 
   public Coorregion getCoorregion() {
     return this.coorregion;
   }
 
   public void setCoorregion(Coorregion coorregion) {
     this.coorregion = coorregion;
   }
 
   public Double getSimvalue() {
     return this.simvalue;
   }
 
   public void setSimvalue(Double simvalue) {
     this.simvalue = simvalue;
   }
 
   public Double getSimvalue1() {
     return this.simvalue1;
   }
 
   public void setSimvalue1(Double simvalue1) {
     this.simvalue1 = simvalue1;
   }
 
   public Double getSimvalue2() {
     return this.simvalue2;
   }
 
   public void setSimvalue2(Double simvalue2) {
     this.simvalue2 = simvalue2;
   }
 
   public Double getSimvalue3() {
     return this.simvalue3;
   }
 
   public void setSimvalue3(Double simvalue3) {
     this.simvalue3 = simvalue3;
   }
 }

