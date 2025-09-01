 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.Date;
 
 public class Detectiondata
   implements Serializable
 {
   private Integer id;
   private Signal signal;
   private String direction;
   private Date time;
   private Short speed;
   private Integer flow;
   private Short occupancy;
   private Short density;
   private Short vehiclelength;
   private Short vehicletimespan;
   private Short bigvehicle;
   private Short middlevehicle;
   private Short smallvehicle;
   private String period;
   private Short avg_flow;
   private Integer sigid;
   private Integer second;
   private Integer detectno;
   private Integer queuelength;
 
   public Integer getQueuelength()
   {
     return this.queuelength;
   }
 
   public void setQueuelength(Integer queuelength) {
     this.queuelength = queuelength;
   }
 
   public Integer getDetectno() {
     return this.detectno;
   }
 
   public void setDetectno(Integer detectno) {
     this.detectno = detectno;
   }
 
   public Integer getSecond() {
     return this.second;
   }
 
   public void setSecond(Integer second) {
     this.second = second;
   }
 
   public Integer getSigid() {
     return this.sigid;
   }
 
   public void setSigid(Integer sigid) {
     this.sigid = sigid;
   }
 
   public Short getAvg_flow() {
     return this.avg_flow;
   }
 
   public void setAvg_flow(Short avgFlow) {
     this.avg_flow = avgFlow;
   }
 
   public String getPeriod() {
     return this.period;
   }
 
   public void setPeriod(String period) {
     this.period = period;
   }
 
   public Detectiondata()
   {
   }
 
   public Detectiondata(Signal signal, String direction, Date time)
   {
     this.signal = signal;
     this.direction = direction;
     this.time = time;
   }
 
   public Detectiondata(Signal signal, String direction, Date time, Short speed, Integer flow, Short occupancy, Short density, Short vehiclelength, Short vehicletimespan, Short bigvehicle, Short middlevehicle, Short smallvehicle, Integer queuelength)
   {
     this.signal = signal;
     this.direction = direction;
     this.time = time;
     this.speed = speed;
     this.flow = flow;
     this.occupancy = occupancy;
     this.density = density;
     this.vehiclelength = vehiclelength;
     this.vehicletimespan = vehicletimespan;
     this.bigvehicle = bigvehicle;
     this.middlevehicle = middlevehicle;
     this.smallvehicle = smallvehicle;
     this.queuelength = queuelength;
   }
 
   public Integer getId()
   {
     return this.id;
   }
 
   public void setId(Integer id) {
     this.id = id;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
 
   public String getDirection() {
     return this.direction;
   }
 
   public void setDirection(String direction) {
     this.direction = direction;
   }
 
   public Date getTime() {
     return this.time;
   }
 
   public void setTime(Date time) {
     this.time = time;
   }
 
   public Short getSpeed() {
     return this.speed;
   }
 
   public void setSpeed(Short speed) {
     this.speed = speed;
   }
 
   public Integer getFlow() {
     return this.flow;
   }
 
   public void setFlow(Integer flow) {
     this.flow = flow;
   }
 
   public Short getOccupancy() {
     return this.occupancy;
   }
 
   public void setOccupancy(Short occupancy) {
     this.occupancy = occupancy;
   }
 
   public Short getDensity() {
     return this.density;
   }
 
   public void setDensity(Short density) {
     this.density = density;
   }
 
   public Short getVehiclelength() {
     return this.vehiclelength;
   }
 
   public void setVehiclelength(Short vehiclelength) {
     this.vehiclelength = vehiclelength;
   }
 
   public Short getVehicletimespan() {
     return this.vehicletimespan;
   }
 
   public void setVehicletimespan(Short vehicletimespan) {
     this.vehicletimespan = vehicletimespan;
   }
 
   public Short getBigvehicle() {
     return this.bigvehicle;
   }
 
   public void setBigvehicle(Short bigvehicle) {
     this.bigvehicle = bigvehicle;
   }
 
   public Short getMiddlevehicle() {
     return this.middlevehicle;
   }
 
   public void setMiddlevehicle(Short middlevehicle) {
     this.middlevehicle = middlevehicle;
   }
 
   public Short getSmallvehicle() {
     return this.smallvehicle;
   }
 
   public void setSmallvehicle(Short smallvehicle) {
     this.smallvehicle = smallvehicle;
   }
 }

