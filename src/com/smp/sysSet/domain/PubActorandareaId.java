 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class PubActorandareaId
   implements Serializable
 {
   private PubActor pubActor;
   private BasRegion basRegion;
 
   public PubActorandareaId()
   {
   }
 
   public PubActorandareaId(PubActor pubActor, BasRegion basRegion)
   {
     this.pubActor = pubActor;
     this.basRegion = basRegion;
   }
 
   public PubActor getPubActor()
   {
     return this.pubActor;
   }
 
   public void setPubActor(PubActor pubActor) {
     this.pubActor = pubActor;
   }
 
   public BasRegion getBasRegion() {
     return this.basRegion;
   }
 
   public void setBasRegion(BasRegion basRegion) {
     this.basRegion = basRegion;
   }
 
   public boolean equals(Object other) {
     if (this == other)
       return true;
     if (other == null)
       return false;
     if (!(other instanceof PubActorandareaId))
       return false;
     PubActorandareaId castOther = (PubActorandareaId)other;
 
     return ((getPubActor() == castOther.getPubActor()) || (
       (getPubActor() != null) && 
       (castOther.getPubActor() != null) && 
       (getPubActor()
       .equals(castOther.getPubActor())))) && (
       (getBasRegion() == castOther.getBasRegion()) || (
       (getBasRegion() != null) && 
       (castOther.getBasRegion() != null) && 
       (getBasRegion().equals(castOther.getBasRegion()))));
   }
 
   public int hashCode() {
     int result = 17;
 
     result = 37 * result + (
       getPubActor() == null ? 0 : getPubActor().hashCode());
     result = 37 * result + (
       getBasRegion() == null ? 0 : getBasRegion().hashCode());
     return result;
   }
 }

