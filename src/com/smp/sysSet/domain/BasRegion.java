 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class BasRegion
   implements Serializable
 {
   private Integer id;
   private String name;
   private String remark;
   private String isactive;
   private Set basRegionandcrosses = new HashSet(0);
 
   public BasRegion()
   {
   }
 
   public BasRegion(String name, String isactive)
   {
     this.name = name;
     this.isactive = isactive;
   }
 
   public BasRegion(String name, String remark, String isactive, Set basRegionandcrosses)
   {
     this.name = name;
     this.remark = remark;
     this.isactive = isactive;
     this.basRegionandcrosses = basRegionandcrosses;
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
 
   public Set getBasRegionandcrosses()
   {
     return this.basRegionandcrosses;
   }
 
   public void setBasRegionandcrosses(Set basRegionandcrosses) {
     this.basRegionandcrosses = basRegionandcrosses;
   }
 }

