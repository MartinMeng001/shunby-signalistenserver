 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class Coordinationcorss
   implements Serializable
 {
   private CoordinationcorssId id;
   private BasRoute basRoute;
   private BasCross basCross;
   private String indirection;
   private String outdirection;
   private BigDecimal greenlanerate;
   private BigDecimal tonextcrosslength;
   private String inlight;
   private String outlight;
 
   public Coordinationcorss()
   {
   }
 
   public Coordinationcorss(CoordinationcorssId id)
   {
     this.id = id;
   }
 
   public Coordinationcorss(CoordinationcorssId id, BasRoute basRoute, BasCross basCross, String indirection, String outdirection)
   {
     this.id = id;
     this.basRoute = basRoute;
     this.basCross = basCross;
     this.indirection = indirection;
     this.outdirection = outdirection;
   }
   public Coordinationcorss(CoordinationcorssId id, BasRoute basRoute, BasCross basCross, String indirection, String outdirection, BigDecimal distance)
   {
     this.id = id;
     this.basRoute = basRoute;
     this.basCross = basCross;
     this.indirection = indirection;
     this.outdirection = outdirection;
     this.tonextcrosslength=distance;
   }
   public CoordinationcorssId getId()
   {
     return this.id;
   }
 
   public void setId(CoordinationcorssId id) {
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
 
   public BigDecimal getGreenlanerate()
   {
     return this.greenlanerate;
   }
 
   public void setGreenlanerate(BigDecimal greenlanerate) {
     this.greenlanerate = greenlanerate;
   }
 
   public BigDecimal getTonextcrosslength() {
     return this.tonextcrosslength;
   }
 
   public void setTonextcrosslength(BigDecimal tonextcrosslength) {
     this.tonextcrosslength = tonextcrosslength;
   }
 
   public String getInlight() {
     return this.inlight;
   }
 
   public void setInlight(String inlight) {
     this.inlight = inlight;
   }
 
   public String getOutlight() {
     return this.outlight;
   }
 
   public void setOutlight(String outlight) {
     this.outlight = outlight;
   }
 }

