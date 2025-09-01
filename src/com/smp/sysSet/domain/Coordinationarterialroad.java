 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.Date;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Coordinationarterialroad
   implements Serializable
 {
   private Integer id;
   private String name;
   private Date operationtime;
   private String remark;
   private String isactive;
   private Set coordinationarterialcrosses = new HashSet(0);
 
   public Coordinationarterialroad()
   {
   }
 
   public Coordinationarterialroad(String name)
   {
     this.name = name;
   }
 
   public Coordinationarterialroad(String name, Date operationtime, String remark, String isactive, Set coordinationarterialcrosses)
   {
     this.name = name;
     this.operationtime = operationtime;
     this.remark = remark;
     this.isactive = isactive;
     this.coordinationarterialcrosses = coordinationarterialcrosses;
   }
 
   public Integer getId()
   {
     return this.id;
   }
 
   public void setId(Integer id) {
     this.id = id;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public Date getOperationtime() {
     return this.operationtime;
   }
 
   public void setOperationtime(Date operationtime) {
     this.operationtime = operationtime;
   }
 
   public String getRemark() {
     return this.remark;
   }
 
   public void setRemark(String remark) {
     this.remark = remark;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 
   public Set getCoordinationarterialcrosses() {
     return this.coordinationarterialcrosses;
   }
 
   public void setCoordinationarterialcrosses(Set coordinationarterialcrosses) {
     this.coordinationarterialcrosses = coordinationarterialcrosses;
   }
 }

