 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasSpecialcrossId
   implements Serializable
 {
   private BasSpecial basSpecial;
   private BasCross basCross;
 
   public BasSpecialcrossId()
   {
   }
 
   public BasSpecialcrossId(BasSpecial basSpecial, BasCross basCross)
   {
     this.basSpecial = basSpecial;
     this.basCross = basCross;
   }
 
   public BasSpecial getBasSpecial()
   {
     return this.basSpecial;
   }
 
   public void setBasSpecial(BasSpecial basSpecial) {
     this.basSpecial = basSpecial;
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
     if (!(other instanceof BasSpecialcrossId))
       return false;
     BasSpecialcrossId castOther = (BasSpecialcrossId)other;
 
     return ((getBasSpecial() == castOther.getBasSpecial()) || (
       (getBasSpecial() != null) && 
       (castOther.getBasSpecial() != null) && 
       (getBasSpecial()
       .equals(castOther.getBasSpecial())))) && (
       (getBasCross() == castOther.getBasCross()) || (
       (getBasCross() != null) && 
       (castOther.getBasCross() != null) && 
       (getBasCross().equals(castOther.getBasCross()))));
   }
 
   public int hashCode() {
     int result = 17;
 
     result = 37 * 
       result + (
       getBasSpecial() == null ? 0 : getBasSpecial()
       .hashCode());
     result = 37 * result + (
       getBasCross() == null ? 0 : getBasCross().hashCode());
     return result;
   }
 }

