 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signalbrt
   implements Serializable
 {
   private Integer signalbrtid;
   private Signal signal;
   private Integer brtline;
   private Integer priority;
   private String isuse;
   private String updirection;
   private String downdirection;
   private Integer updistance;
   private Integer downdistance;
   private Integer switchdistance;
   private Double speed;
   private Integer step;
   private Integer reps;
   private Integer mingreensecond;
   private String samephasededuct;
 
   public Signalbrt()
   {
   }
 
   public Signalbrt(Signal signal, Integer brtline)
   {
     this.signal = signal;
     this.brtline = brtline;
   }
 
   public Signalbrt(Signal signal, Integer brtline, Integer priority, String isuse, String updirection, String downdirection, Integer updistance, Integer downdistance, Integer switchdistance, Double speed, Integer step, Integer reps, Integer mingreensecond, String samephasededuct)
   {
     this.signal = signal;
     this.brtline = brtline;
     this.priority = priority;
     this.isuse = isuse;
     this.updirection = updirection;
     this.downdirection = downdirection;
     this.updistance = updistance;
     this.downdistance = downdistance;
     this.switchdistance = switchdistance;
     this.speed = speed;
     this.step = step;
     this.reps = reps;
     this.mingreensecond = mingreensecond;
     this.samephasededuct = samephasededuct;
   }
 
   public Integer getSignalbrtid()
   {
     return this.signalbrtid;
   }
 
   public void setSignalbrtid(Integer signalbrtid) {
     this.signalbrtid = signalbrtid;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
 
   public Integer getBrtline() {
     return this.brtline;
   }
 
   public void setBrtline(Integer brtline) {
     this.brtline = brtline;
   }
 
   public Integer getPriority() {
     return this.priority;
   }
 
   public void setPriority(Integer priority) {
     this.priority = priority;
   }
 
   public String getIsuse() {
     return this.isuse;
   }
 
   public void setIsuse(String isuse) {
     this.isuse = isuse;
   }
 
   public String getUpdirection() {
     return this.updirection;
   }
 
   public void setUpdirection(String updirection) {
     this.updirection = updirection;
   }
 
   public String getDowndirection() {
     return this.downdirection;
   }
 
   public void setDowndirection(String downdirection) {
     this.downdirection = downdirection;
   }
 
   public Integer getUpdistance() {
     return this.updistance;
   }
 
   public void setUpdistance(Integer updistance) {
     this.updistance = updistance;
   }
 
   public Integer getDowndistance() {
     return this.downdistance;
   }
 
   public void setDowndistance(Integer downdistance) {
     this.downdistance = downdistance;
   }
 
   public Integer getSwitchdistance() {
     return this.switchdistance;
   }
 
   public void setSwitchdistance(Integer switchdistance) {
     this.switchdistance = switchdistance;
   }
 
   public Double getSpeed() {
     return this.speed;
   }
 
   public void setSpeed(Double speed) {
     this.speed = speed;
   }
 
   public Integer getStep() {
     return this.step;
   }
 
   public void setStep(Integer step) {
     this.step = step;
   }
 
   public Integer getReps() {
     return this.reps;
   }
 
   public void setReps(Integer reps) {
     this.reps = reps;
   }
 
   public Integer getMingreensecond() {
     return this.mingreensecond;
   }
 
   public void setMingreensecond(Integer mingreensecond) {
     this.mingreensecond = mingreensecond;
   }
 
   public String getSamephasededuct() {
     return this.samephasededuct;
   }
 
   public void setSamephasededuct(String samephasededuct) {
     this.samephasededuct = samephasededuct;
   }
 }

