 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class Signaltraincontrol
   implements Serializable
 {
   private Integer sigid;
   private Signal signal;
   private String isno1use;
   private BigDecimal no1schemeno;
   private String isno2use;
   private BigDecimal no2schemeno;
   private String isno3use;
   private BigDecimal no3schemeno;
   private String isno4use;
   private BigDecimal no4schemeno;
 
   public Signaltraincontrol()
   {
   }
 
   public Signaltraincontrol(Signal signal)
   {
     this.signal = signal;
   }
 
   public Signaltraincontrol(Signal signal, String isno1use, BigDecimal no1schemeno, String isno2use, BigDecimal no2schemeno, String isno3use, BigDecimal no3schemeno, String isno4use, BigDecimal no4schemeno)
   {
     this.signal = signal;
     this.isno1use = isno1use;
     this.no1schemeno = no1schemeno;
     this.isno2use = isno2use;
     this.no2schemeno = no2schemeno;
     this.isno3use = isno3use;
     this.no3schemeno = no3schemeno;
     this.isno4use = isno4use;
     this.no4schemeno = no4schemeno;
   }
 
   public Integer getSigid()
   {
     return this.sigid;
   }
 
   public void setSigid(Integer sigid) {
     this.sigid = sigid;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
 
   public String getIsno1use() {
     return this.isno1use;
   }
 
   public void setIsno1use(String isno1use) {
     this.isno1use = isno1use;
   }
 
   public BigDecimal getNo1schemeno() {
     return this.no1schemeno;
   }
 
   public void setNo1schemeno(BigDecimal no1schemeno) {
     this.no1schemeno = no1schemeno;
   }
 
   public String getIsno2use() {
     return this.isno2use;
   }
 
   public void setIsno2use(String isno2use) {
     this.isno2use = isno2use;
   }
 
   public BigDecimal getNo2schemeno() {
     return this.no2schemeno;
   }
 
   public void setNo2schemeno(BigDecimal no2schemeno) {
     this.no2schemeno = no2schemeno;
   }
 
   public String getIsno3use() {
     return this.isno3use;
   }
 
   public void setIsno3use(String isno3use) {
     this.isno3use = isno3use;
   }
 
   public BigDecimal getNo3schemeno() {
     return this.no3schemeno;
   }
 
   public void setNo3schemeno(BigDecimal no3schemeno) {
     this.no3schemeno = no3schemeno;
   }
 
   public String getIsno4use() {
     return this.isno4use;
   }
 
   public void setIsno4use(String isno4use) {
     this.isno4use = isno4use;
   }
 
   public BigDecimal getNo4schemeno() {
     return this.no4schemeno;
   }
 
   public void setNo4schemeno(BigDecimal no4schemeno) {
     this.no4schemeno = no4schemeno;
   }
 }

