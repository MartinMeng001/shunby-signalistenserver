 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 import java.util.HashSet;
 import java.util.Set;
 
 public class PubActor
   implements Serializable
 {
   private BigDecimal actorId;
   private String actorname;
   private String remark;
   private BigDecimal isactive;
   private Set pubActorandmodules = new HashSet(0);
   private Set pubUserandactors = new HashSet(0);
   private Set pubActorandareas = new HashSet(0);
 
   public PubActor()
   {
   }
 
   public PubActor(String actorname, BigDecimal isactive)
   {
     this.actorname = actorname;
     this.isactive = isactive;
   }
 
   public PubActor(String actorname, String remark, BigDecimal isactive, Set pubActorandmodules, Set pubUserandactors, Set pubActorandareas)
   {
     this.actorname = actorname;
     this.remark = remark;
     this.isactive = isactive;
     this.pubActorandmodules = pubActorandmodules;
     this.pubUserandactors = pubUserandactors;
     this.pubActorandareas = pubActorandareas;
   }
 
   public BigDecimal getActorId()
   {
     return this.actorId;
   }
 
   public void setActorId(BigDecimal actorId) {
     this.actorId = actorId;
   }
 
   public String getActorname() {
     return this.actorname;
   }
 
   public void setActorname(String actorname) {
     this.actorname = actorname;
   }
 
   public String getRemark() {
     return this.remark;
   }
 
   public void setRemark(String remark) {
     this.remark = remark;
   }
 
   public BigDecimal getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(BigDecimal isactive) {
     this.isactive = isactive;
   }
 
   public Set getPubActorandmodules() {
     return this.pubActorandmodules;
   }
 
   public void setPubActorandmodules(Set pubActorandmodules) {
     this.pubActorandmodules = pubActorandmodules;
   }
 
   public Set getPubUserandactors() {
     return this.pubUserandactors;
   }
 
   public void setPubUserandactors(Set pubUserandactors) {
     this.pubUserandactors = pubUserandactors;
   }
 
   public Set getPubActorandareas() {
     return this.pubActorandareas;
   }
 
   public void setPubActorandareas(Set pubActorandareas) {
     this.pubActorandareas = pubActorandareas;
   }
 }

