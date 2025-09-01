 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Coorregion
   implements Serializable
 {
   private Integer rid;
   private String name;
   private String isactive;
   private String haswrite;
   private Set coordinationareas = new HashSet(0);
   private Set coorregionperiods = new HashSet(0);
   private Set coorregionsims = new HashSet(0);
 
   public Coorregion()
   {
   }
 
   public Coorregion(String name, String isactive, String haswrite)
   {
     this.name = name;
     this.isactive = isactive;
     this.haswrite = haswrite;
   }
 
   public Coorregion(String name, String isactive, String haswrite, Set coordinationareas, Set coorregionperiods, Set coorregionsims)
   {
     this.name = name;
     this.isactive = isactive;
     this.haswrite = haswrite;
     this.coordinationareas = coordinationareas;
     this.coorregionperiods = coorregionperiods;
     this.coorregionsims = coorregionsims;
   }
 
   public Integer getRid()
   {
     return this.rid;
   }
 
   public void setRid(Integer rid) {
     this.rid = rid;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 
   public Set getCoordinationareas() {
     return this.coordinationareas;
   }
 
   public void setCoordinationareas(Set coordinationareas) {
     this.coordinationareas = coordinationareas;
   }
 
   public Set getCoorregionperiods() {
     return this.coorregionperiods;
   }
 
   public void setCoorregionperiods(Set coorregionperiods) {
     this.coorregionperiods = coorregionperiods;
   }
 
   public Set getCoorregionsims() {
     return this.coorregionsims;
   }
 
   public void setCoorregionsims(Set coorregionsims) {
     this.coorregionsims = coorregionsims;
   }
 }

