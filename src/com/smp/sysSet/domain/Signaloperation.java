 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signaloperation
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private Integer sigid;
   private Signal signal;
   private String serialNumber;
   private String supplier;
   private String Combinationcodes;
   private String remark;
 
   public Integer getSigid()
   {
     return this.sigid;
   }
   public void setSigid(Integer sigid) {
     this.sigid = sigid;
   }
 
   public Signal getSignal()
   {
     return this.signal;
   }
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
   public String getSerialNumber() {
     return this.serialNumber;
   }
   public void setSerialNumber(String serialNumber) {
     this.serialNumber = serialNumber;
   }
   public String getSupplier() {
     return this.supplier;
   }
   public void setSupplier(String supplier) {
     this.supplier = supplier;
   }
   public String getCombinationcodes() {
     return this.Combinationcodes;
   }
   public void setCombinationcodes(String combinationcodes) {
     this.Combinationcodes = combinationcodes;
   }
   public String getRemark() {
     return this.remark;
   }
   public void setRemark(String remark) {
     this.remark = remark;
   }
 }

