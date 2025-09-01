 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Coordinationarterialcross
   implements Serializable
 {
   private Integer id;
   private Coordinationarterialroad coordinationarterialroad;
   private Integer crossid;
   private Short ord;
   private Integer distance;
   private Short speed;
   private Integer planid;
   private String isactive;
 
   public Coordinationarterialcross()
   {
   }
 
   public Coordinationarterialcross(Coordinationarterialroad coordinationarterialroad, Integer crossid)
   {
     this.coordinationarterialroad = coordinationarterialroad;
     this.crossid = crossid;
   }
 
   public Coordinationarterialcross(Coordinationarterialroad coordinationarterialroad, Integer crossid, Short ord, Integer distance, Short speed, Integer planid, String isactive)
   {
     this.coordinationarterialroad = coordinationarterialroad;
     this.crossid = crossid;
     this.ord = ord;
     this.distance = distance;
     this.speed = speed;
     this.planid = planid;
     this.isactive = isactive;
   }
 
   public Integer getId()
   {
     return this.id;
   }
 
   public void setId(Integer id) {
     this.id = id;
   }
 
   public Coordinationarterialroad getCoordinationarterialroad() {
     return this.coordinationarterialroad;
   }
 
   public void setCoordinationarterialroad(Coordinationarterialroad coordinationarterialroad)
   {
     this.coordinationarterialroad = coordinationarterialroad;
   }
 
   public Integer getCrossid() {
     return this.crossid;
   }
 
   public void setCrossid(Integer crossid) {
     this.crossid = crossid;
   }
 
   public Short getOrd() {
     return this.ord;
   }
 
   public void setOrd(Short ord) {
     this.ord = ord;
   }
 
   public Integer getDistance() {
     return this.distance;
   }
 
   public void setDistance(Integer distance) {
     this.distance = distance;
   }
 
   public Short getSpeed() {
     return this.speed;
   }
 
   public void setSpeed(Short speed) {
     this.speed = speed;
   }
 
   public Integer getPlanid() {
     return this.planid;
   }
 
   public void setPlanid(Integer planid) {
     this.planid = planid;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 }

