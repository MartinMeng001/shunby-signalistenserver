 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasRoutegeograph
   implements Serializable
 {
   private BasRoutegeographId id;
   private Double longtitude;
   private Double latitude;
 
   public BasRoutegeograph()
   {
   }
 
   public BasRoutegeograph(BasRoutegeographId id, Double longtitude, Double latitude)
   {
     this.id = id;
     this.longtitude = longtitude;
     this.latitude = latitude;
   }
 
   public BasRoutegeographId getId()
   {
     return this.id;
   }
 
   public void setId(BasRoutegeographId id) {
     this.id = id;
   }
 
   public Double getLongtitude() {
     return this.longtitude;
   }
 
   public void setLongtitude(Double longtitude) {
     this.longtitude = longtitude;
   }
 
   public Double getLatitude() {
     return this.latitude;
   }
 
   public void setLatitude(Double latitude) {
     this.latitude = latitude;
   }
 }

