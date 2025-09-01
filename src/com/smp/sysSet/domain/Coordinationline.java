 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Coordinationline
   implements Serializable
 {
   private Integer cid;
   private String name;
   private String direction;
   private Double speed;
   private String isactive;
   private String haswrite;
   private Set coordinationperiods = new HashSet(0);
   private Set coordinationlinesims = new HashSet(0);
   private Set coordinationcorsses = new HashSet(0);
 
   public Coordinationline()
   {
   }
 
   public Coordinationline(String name, String direction, String isactive, String haswrite)
   {
     this.name = name;
     this.direction = direction;
     this.isactive = isactive;
     this.haswrite = haswrite;
   }
 
   public Coordinationline(String name, String direction, Double speed, String isactive, String haswrite, Set coordinationperiods, Set coordinationlinesims, Set coordinationcorsses)
   {
     this.name = name;
     this.direction = direction;
     this.speed = speed;
     this.isactive = isactive;
     this.haswrite = haswrite;
     this.coordinationperiods = coordinationperiods;
     this.coordinationlinesims = coordinationlinesims;
     this.coordinationcorsses = coordinationcorsses;
   }
 
   public Integer getCid()
   {
     return this.cid;
   }
 
   public void setCid(Integer cid) {
     this.cid = cid;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public String getDirection() {
     return this.direction;
   }
 
   public void setDirection(String direction) {
     this.direction = direction;
   }
 
   public Double getSpeed() {
     return this.speed;
   }
 
   public void setSpeed(Double speed) {
     this.speed = speed;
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
 
   public Set getCoordinationperiods() {
     return this.coordinationperiods;
   }
 
   public void setCoordinationperiods(Set coordinationperiods) {
     this.coordinationperiods = coordinationperiods;
   }
 
   public Set getCoordinationlinesims() {
     return this.coordinationlinesims;
   }
 
   public void setCoordinationlinesims(Set coordinationlinesims) {
     this.coordinationlinesims = coordinationlinesims;
   }
 
   public Set getCoordinationcorsses() {
     return this.coordinationcorsses;
   }
 
   public void setCoordinationcorsses(Set coordinationcorsses) {
     this.coordinationcorsses = coordinationcorsses;
   }
 }

