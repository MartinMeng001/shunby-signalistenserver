 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class BasRoute
   implements Serializable
 {
   private Integer routeid;
   private BasCross basCrossByOutcrossid;
   private BasCross basCrossByIncrossid;
   private String name;
   private String code;
   private Integer lanenum;
   private Integer length;
   private Float limitspeed;
   public String indirection;
   public String outdirection;
   private String isvalid;
   private String isactive;
   private Set basRoutegeographs = new HashSet(0);
   private Set basRoutemaps = new HashSet(0);
   private Set<BasChannelization> basChannelizations = new HashSet(0);
   private String isboundary;
   private String isonewaystreet;
 
   public Float getLimitspeed()
   {
     return this.limitspeed;
   }
 
   public void setLimitspeed(Float limitspeed)
   {
     this.limitspeed = limitspeed;
   }
 
   public BasRoute()
   {
   }
 
   public BasRoute(Integer routeid, String name, String code, Integer lanenum, Integer length, String isvalid, String isactive)
   {
     this.routeid = routeid;
     this.name = name;
     this.code = code;
     this.lanenum = lanenum;
     this.length = length;
     this.isvalid = isvalid;
     this.isactive = isactive;
   }
 
   public BasRoute(String name, String code, Integer lanenum, Integer length, String indirection, String outdirection, String isvalid, String isactive)
   {
     this.name = name;
     this.code = code;
     this.lanenum = lanenum;
     this.length = length;
     this.indirection = indirection;
     this.outdirection = outdirection;
     this.isvalid = isvalid;
     this.isactive = isactive;
   }
 
   public BasRoute(BasCross basCrossByOutcrossid, BasCross basCrossByIncrossid, String name, String code, Integer lanenum, Integer length, String indirection, String outdirection, String isvalid, String isactive, Set basRoutegeographs)
   {
     this.basCrossByOutcrossid = basCrossByOutcrossid;
     this.basCrossByIncrossid = basCrossByIncrossid;
     this.name = name;
     this.code = code;
     this.lanenum = lanenum;
     this.length = length;
     this.indirection = indirection;
     this.outdirection = outdirection;
     this.isvalid = isvalid;
     this.isactive = isactive;
     this.basRoutegeographs = basRoutegeographs;
   }
 
   public Integer getRouteid()
   {
     return this.routeid;
   }
 
   public void setRouteid(Integer routeid) {
     this.routeid = routeid;
   }
 
   public BasCross getBasCrossByOutcrossid() {
     return this.basCrossByOutcrossid;
   }
 
   public void setBasCrossByOutcrossid(BasCross basCrossByOutcrossid) {
     this.basCrossByOutcrossid = basCrossByOutcrossid;
   }
 
   public BasCross getBasCrossByIncrossid() {
     return this.basCrossByIncrossid;
   }
 
   public void setBasCrossByIncrossid(BasCross basCrossByIncrossid) {
     this.basCrossByIncrossid = basCrossByIncrossid;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public String getCode() {
     return this.code;
   }
 
   public void setCode(String code) {
     this.code = code;
   }
 
   public Integer getLanenum() {
     return this.lanenum;
   }
 
   public void setLanenum(Integer lanenum) {
     this.lanenum = lanenum;
   }
 
   public Integer getLength() {
     return this.length;
   }
 
   public void setLength(Integer length) {
     this.length = length;
   }
 
   public String getIndirection() {
     return this.indirection;
   }
 
   public void setIndirection(String indirection) {
     this.indirection = indirection;
   }
 
   public String getOutdirection() {
     return this.outdirection;
   }
 
   public void setOutdirection(String outdirection) {
     this.outdirection = outdirection;
   }
 
   public String getIsvalid() {
     return this.isvalid;
   }
 
   public void setIsvalid(String isvalid) {
     this.isvalid = isvalid;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 
   public Set getBasRoutegeographs() {
     return this.basRoutegeographs;
   }
 
   public void setBasRoutegeographs(Set basRoutegeographs) {
     this.basRoutegeographs = basRoutegeographs;
   }
 
   public Set getBasRoutemaps()
   {
     return this.basRoutemaps;
   }
 
   public void setBasRoutemaps(Set basRoutemaps) {
     this.basRoutemaps = basRoutemaps;
   }
   public Set<BasChannelization> getBasChannelizations() {
     return this.basChannelizations;
   }
 
   public void setBasChannelizations(Set<BasChannelization> basChannelizations) {
     this.basChannelizations = basChannelizations;
   }
 
   public String getIsboundary()
   {
     return this.isboundary;
   }
 
   public void setIsboundary(String isboundary)
   {
     this.isboundary = isboundary;
   }
 
   public String getIsonewaystreet()
   {
     return this.isonewaystreet;
   }
 
   public void setIsonewaystreet(String isonewaystreet)
   {
     this.isonewaystreet = isonewaystreet;
   }
 }

