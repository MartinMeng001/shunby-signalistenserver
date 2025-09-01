 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 import java.util.Date;
 
 public class PubRegister
   implements Serializable
 {
   private BigDecimal registerId;
   private String productname;
   private String companyname;
   private String registercode;
   private Date registerdate;
   private Date registercodedate;
   private String isactive;
 
   public PubRegister()
   {
   }
 
   public PubRegister(String productname, String companyname, String registercode, Date registerdate, Date registercodedate, String isactive)
   {
     this.productname = productname;
     this.companyname = companyname;
     this.registercode = registercode;
     this.registerdate = registerdate;
     this.registercodedate = registercodedate;
     this.isactive = isactive;
   }
 
   public BigDecimal getRegisterId()
   {
     return this.registerId;
   }
 
   public void setRegisterId(BigDecimal registerId) {
     this.registerId = registerId;
   }
 
   public String getproductname() {
     return this.productname;
   }
 
   public void setproductname(String productname) {
     this.productname = productname;
   }
 
   public String getcompanyname() {
     return this.companyname;
   }
 
   public void setcompanyname(String companyname) {
     this.companyname = companyname;
   }
 
   public String getregistercode() {
     return this.registercode;
   }
 
   public void setregistercode(String registercode) {
     this.registercode = registercode;
   }
 
   public Date getregisterdate() {
     return this.registerdate;
   }
 
   public void setregisterdate(Date registerdate) {
     this.registerdate = registerdate;
   }
 
   public Date getregistercodedate() {
     return this.registercodedate;
   }
 
   public void setregistercodedate(Date registercodedate) {
     this.registercodedate = registercodedate;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 }

