 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasRegionandcrossId
   implements Serializable
 {
   private BasRegion basRegion;
   private BasCross basCross;
 
   public BasRegionandcrossId()
   {
   }
 
   public BasRegionandcrossId(BasRegion basRegion, BasCross basCross)
   {
     this.basRegion = basRegion;
     this.basCross = basCross;
   }
 
   public BasRegion getBasRegion()
   {
     return this.basRegion;
   }
 
   public void setBasRegion(BasRegion basRegion) {
     this.basRegion = basRegion;
   }
 
   public BasCross getBasCross() {
     return this.basCross;
   }
 
   public void setBasCross(BasCross basCross) {
     this.basCross = basCross;
   }
 
   public boolean equals(Object other) {
     if (this == other)
       return true;
     if (other == null)
       return false;
     if (!(other instanceof BasRegionandcrossId))
       return false;
     BasRegionandcrossId castOther = (BasRegionandcrossId)other;
 
     return ((getBasRegion() == castOther.getBasRegion()) || (
       (getBasRegion() != null) && 
       (castOther.getBasRegion() != null) && 
       (getBasRegion()
       .equals(castOther.getBasRegion())))) && (
       (getBasCross() == castOther.getBasCross()) || (
       (getBasCross() != null) && 
       (castOther.getBasCross() != null) && 
       (getBasCross().equals(castOther.getBasCross()))));
   }
 
   public int hashCode() {
     int result = 17;
 
     result = 37 * result + (
       getBasRegion() == null ? 0 : getBasRegion().hashCode());
     result = 37 * result + (
       getBasCross() == null ? 0 : getBasCross().hashCode());
     return result;
   }
 }

