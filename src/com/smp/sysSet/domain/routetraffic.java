 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class routetraffic
   implements Serializable
 {
   private int routeid;
   private String direction;
   private double avgspeed;
   private int roadclass;
   private double length;
 
   public double getLength()
   {
     return this.length;
   }
   public void setLength(double length) {
     this.length = length;
   }
   public int getRouteid() {
     return this.routeid;
   }
   public void setRouteid(int routeid) {
     this.routeid = routeid;
   }
   public String getDirection() {
     return this.direction;
   }
   public void setDirection(String direction) {
     this.direction = direction;
   }
   public double getAvgspeed() {
     return this.avgspeed;
   }
   public void setAvgspeed(double avgspeed) {
     this.avgspeed = avgspeed;
   }
   public int getRoadclass() {
     return this.roadclass;
   }
   public void setRoadclass(int roadclass) {
     this.roadclass = roadclass;
   }
   public routetraffic() {
   }
   public routetraffic(int routeid, String direction, double avgspeed, int roadclass) {
     this.routeid = routeid;
     this.direction = direction;
     this.avgspeed = avgspeed;
     this.roadclass = roadclass;
   }
 
   public routetraffic(int routeid, String direction, double avgspeed, int roadclass, double length) {
     this.routeid = routeid;
     this.direction = direction;
     this.avgspeed = avgspeed;
     this.roadclass = roadclass;
     this.length = length;
   }
 }

