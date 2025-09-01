 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasChannelization
   implements Serializable
 {
   private long itemid;
   private BasRoute basRoute;
   private BasCross basCross;
   private String direction;
   private Integer isin;
   private Integer lanenum;
   private String inchannel;
   private String isused;
   private Double lenthtocenter;
 
   public BasChannelization()
   {
   }
 
   public BasChannelization(BasCross basCross, String direction, Integer isin, Integer lanenum)
   {
     this.basCross = basCross;
     this.direction = direction;
     this.isin = isin;
     this.lanenum = lanenum;
   }
 
   public BasChannelization(BasRoute basRoute, BasCross basCross, String direction, Integer isin, Integer lanenum, String inchannel, Double lenthtocenter)
   {
     this.basRoute = basRoute;
     this.basCross = basCross;
     this.direction = direction;
     this.isin = isin;
     this.lanenum = lanenum;
     this.inchannel = inchannel;
     this.lenthtocenter = lenthtocenter;
   }
 
   public BasChannelization(BasRoute basRoute, BasCross basCross, String direction, Integer isin, Integer lanenum, String inchannel, Double lenthtocenter, String isused)
   {
     this.basRoute = basRoute;
     this.basCross = basCross;
     this.direction = direction;
     this.isin = isin;
     this.lanenum = lanenum;
     this.inchannel = inchannel;
     this.lenthtocenter = lenthtocenter;
     this.isused = isused;
   }
 
   public long getItemid()
   {
     return this.itemid;
   }
 
   public void setItemid(long itemid) {
     this.itemid = itemid;
   }
 
   public BasRoute getBasRoute() {
     return this.basRoute;
   }
 
   public void setBasRoute(BasRoute basRoute) {
     this.basRoute = basRoute;
   }
 
   public BasCross getBasCross() {
     return this.basCross;
   }
 
   public void setBasCross(BasCross basCross) {
     this.basCross = basCross;
   }
 
   public String getDirection() {
     return this.direction;
   }
 
   public void setDirection(String direction) {
     this.direction = direction;
   }
 
   public Integer getIsin() {
     return this.isin;
   }
 
   public void setIsin(Integer isin) {
     this.isin = isin;
   }
 
   public Integer getLanenum() {
     return this.lanenum;
   }
 
   public void setLanenum(Integer lanenum) {
     this.lanenum = lanenum;
   }
 
   public String getInchannel() {
     return this.inchannel;
   }
 
   public void setInchannel(String inchannel) {
     this.inchannel = inchannel;
   }
 
   public Double getLenthtocenter() {
     return this.lenthtocenter;
   }
 
   public void setLenthtocenter(Double lenthtocenter) {
     this.lenthtocenter = lenthtocenter;
   }
 
   public String getIsused() {
     return this.isused;
   }
 
   public void setIsused(String isused) {
     this.isused = isused;
   }
 }

