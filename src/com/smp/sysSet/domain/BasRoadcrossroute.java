 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasRoadcrossroute
   implements Serializable
 {
   private BasRoadcrossrouteId id;
   private BasRoute basRoute;
   private BasCross basCross;
   private String indirection;
   private String outdirection;
 
   public BasRoadcrossroute()
   {
   }
 
   public BasRoadcrossroute(BasRoadcrossrouteId id)
   {
     this.id = id;
   }
 
   public BasRoadcrossroute(BasRoadcrossrouteId id, BasRoute basRoute, BasCross basCross, String indirection, String outdirection)
   {
     this.id = id;
     this.basRoute = basRoute;
     this.basCross = basCross;
     this.indirection = indirection;
     this.outdirection = outdirection;
   }
 
   public BasRoadcrossrouteId getId()
   {
     return this.id;
   }
 
   public void setId(BasRoadcrossrouteId id) {
     this.id = id;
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
 }

