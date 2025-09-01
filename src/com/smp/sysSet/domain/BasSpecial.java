 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 import java.util.HashSet;
 import java.util.Set;
 
 public class BasSpecial
   implements Serializable
 {
   private Integer specialid;
   private String name;
   private BigDecimal isactive;
   private String haswrite;
   private Set basSpecialitems = new HashSet(0);
   private Set basSpecialcrosses = new HashSet(0);
 
   public BasSpecial()
   {
   }
 
   public BasSpecial(String name, BigDecimal isactive, String haswrite)
   {
     this.name = name;
     this.isactive = isactive;
     this.haswrite = haswrite;
   }
 
   public BasSpecial(String name, BigDecimal isactive, String haswrite, Set basSpecialitems, Set basSpecialcrosses)
   {
     this.name = name;
     this.isactive = isactive;
     this.haswrite = haswrite;
     this.basSpecialitems = basSpecialitems;
     this.basSpecialcrosses = basSpecialcrosses;
   }
 
   public Integer getSpecialid()
   {
     return this.specialid;
   }
 
   public void setSpecialid(Integer specialid) {
     this.specialid = specialid;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public BigDecimal getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(BigDecimal isactive) {
     this.isactive = isactive;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 
   public Set getBasSpecialitems() {
     return this.basSpecialitems;
   }
 
   public void setBasSpecialitems(Set basSpecialitems) {
     this.basSpecialitems = basSpecialitems;
   }
 
   public Set getBasSpecialcrosses() {
     return this.basSpecialcrosses;
   }
 
   public void setBasSpecialcrosses(Set basSpecialcrosses) {
     this.basSpecialcrosses = basSpecialcrosses;
   }
 }

