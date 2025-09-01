 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 import java.util.Date;
 
 public class Trouble
   implements Serializable
 {
   private BigDecimal id;
   private BasCross basCross;
   private Date time;
   private Date solvetime;
   private String isactive;
 
   public Trouble()
   {
   }
 
   public Trouble(BasCross basCross, Date time)
   {
     this.basCross = basCross;
     this.time = time;
   }
 
   public Trouble(BasCross basCross, Date time, Date solvetime, String isactive)
   {
     this.basCross = basCross;
     this.time = time;
     this.solvetime = solvetime;
     this.isactive = isactive;
   }
 
   public BigDecimal getId()
   {
     return this.id;
   }
 
   public void setId(BigDecimal id) {
     this.id = id;
   }
 
   public BasCross getBasCross() {
     return this.basCross;
   }
 
   public void setBasCross(BasCross basCross) {
     this.basCross = basCross;
   }
 
   public Date getTime() {
     return this.time;
   }
 
   public void setTime(Date time) {
     this.time = time;
   }
 
   public Date getSolvetime() {
     return this.solvetime;
   }
 
   public void setSolvetime(Date solvetime) {
     this.solvetime = solvetime;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 }

