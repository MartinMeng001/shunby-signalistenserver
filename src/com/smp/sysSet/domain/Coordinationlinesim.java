 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class Coordinationlinesim
   implements Serializable
 {
   private BigDecimal simno;
   private Coordinationline coordinationline;
   private Double simvalue;
   private Double simvalue1;
   private Double simvalue2;
   private Double simvalue3;
   private Double speed;
 
   public Double getSpeed()
   {
     return this.speed;
   }
 
   public void setSpeed(Double speed) {
     this.speed = speed;
   }
 
   public Coordinationlinesim()
   {
   }
 
   public Coordinationlinesim(Coordinationline coordinationline)
   {
     this.coordinationline = coordinationline;
   }
 
   public Coordinationlinesim(Coordinationline coordinationline, Double simvalue, Double simvalue1, Double simvalue2, Double simvalue3)
   {
     this.coordinationline = coordinationline;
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
 
   public Coordinationline getCoordinationline() {
     return this.coordinationline;
   }
 
   public void setCoordinationline(Coordinationline coordinationline) {
     this.coordinationline = coordinationline;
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

