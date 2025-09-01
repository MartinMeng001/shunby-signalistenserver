 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 import java.util.HashSet;
 import java.util.Set;
 
 public class PubUser
   implements Serializable
 {
   private BigDecimal id;
   private BasMapgeograph basMapgeograph;
   private String loginname;
   private String pwd;
   private String orgname;
   private String empname;
   private String contactdetail;
   private BigDecimal isactive;
   private String remark;
   private Set pubUserandactors = new HashSet(0);
 
   public PubUser()
   {
   }
 
   public PubUser(String loginname, String pwd, BigDecimal isactive)
   {
     this.loginname = loginname;
     this.pwd = pwd;
     this.isactive = isactive;
   }
 
   public PubUser(BasMapgeograph basMapgeograph, String loginname, String pwd, String orgname, String empname, String contactdetail, BigDecimal isactive, String remark, Set pubUserandactors)
   {
     this.basMapgeograph = basMapgeograph;
     this.loginname = loginname;
     this.pwd = pwd;
     this.orgname = orgname;
     this.empname = empname;
     this.contactdetail = contactdetail;
     this.isactive = isactive;
     this.remark = remark;
     this.pubUserandactors = pubUserandactors;
   }
 
   public BigDecimal getId()
   {
     return this.id;
   }
 
   public void setId(BigDecimal id) {
     this.id = id;
   }
 
   public BasMapgeograph getBasMapgeograph() {
     return this.basMapgeograph;
   }
 
   public void setBasMapgeograph(BasMapgeograph basMapgeograph) {
     this.basMapgeograph = basMapgeograph;
   }
 
   public String getLoginname() {
     return this.loginname;
   }
 
   public void setLoginname(String loginname) {
     this.loginname = loginname;
   }
 
   public String getPwd() {
     return this.pwd;
   }
 
   public void setPwd(String pwd) {
     this.pwd = pwd;
   }
 
   public String getOrgname() {
     return this.orgname;
   }
 
   public void setOrgname(String orgname) {
     this.orgname = orgname;
   }
 
   public String getEmpname() {
     return this.empname;
   }
 
   public void setEmpname(String empname) {
     this.empname = empname;
   }
 
   public String getContactdetail() {
     return this.contactdetail;
   }
 
   public void setContactdetail(String contactdetail) {
     this.contactdetail = contactdetail;
   }
 
   public BigDecimal getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(BigDecimal isactive) {
     this.isactive = isactive;
   }
 
   public String getRemark() {
     return this.remark;
   }
 
   public void setRemark(String remark) {
     this.remark = remark;
   }
 
   public Set getPubUserandactors() {
     return this.pubUserandactors;
   }
 
   public void setPubUserandactors(Set pubUserandactors) {
     this.pubUserandactors = pubUserandactors;
   }
 }

