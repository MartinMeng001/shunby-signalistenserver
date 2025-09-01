 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Specialservicecross
   implements Serializable
 {
   private SpecialservicecrossId id;
   private BasRoute basRoute;
   private BasCross basCross;
   private String indirection;
   private String outdirection;
 
   public Specialservicecross()
   {
   }
 
   public Specialservicecross(SpecialservicecrossId id)
   {
     this.id = id;
   }
 
   public Specialservicecross(SpecialservicecrossId id, BasRoute basRoute, BasCross basCross, String indirection, String outdirection)
   {
     this.id = id;
     this.basRoute = basRoute;
     this.basCross = basCross;
     this.indirection = indirection;
     this.outdirection = outdirection;
   }
 
   public SpecialservicecrossId getId()
   {
     return this.id;
   }
 
   public void setId(SpecialservicecrossId id) {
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

