 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class CoordinationareaId
   implements Serializable
 {
   private Coorregion coorregion;
   private BasCross basCross;
 
   public CoordinationareaId()
   {
   }
 
   public CoordinationareaId(Coorregion coorregion, BasCross basCross)
   {
     this.coorregion = coorregion;
     this.basCross = basCross;
   }
 
   public Coorregion getCoorregion()
   {
     return this.coorregion;
   }
 
   public void setCoorregion(Coorregion coorregion) {
     this.coorregion = coorregion;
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
     if (!(other instanceof CoordinationareaId))
       return false;
     CoordinationareaId castOther = (CoordinationareaId)other;
 
     return ((getCoorregion() == castOther.getCoorregion()) || (
       (getCoorregion() != null) && 
       (castOther.getCoorregion() != null) && 
       (getCoorregion()
       .equals(castOther.getCoorregion())))) && (
       (getBasCross() == castOther.getBasCross()) || (
       (getBasCross() != null) && 
       (castOther.getBasCross() != null) && 
       (getBasCross().equals(castOther.getBasCross()))));
   }
 
   public int hashCode() {
     int result = 17;
 
     result = 37 * 
       result + (
       getCoorregion() == null ? 0 : getCoorregion()
       .hashCode());
     result = 37 * result + (
       getBasCross() == null ? 0 : getBasCross().hashCode());
     return result;
   }
 }

