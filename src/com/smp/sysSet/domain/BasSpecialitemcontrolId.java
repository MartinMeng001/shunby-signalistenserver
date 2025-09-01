 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasSpecialitemcontrolId
   implements Serializable
 {
   private BasSpecialitem basSpecialitem;
   private Signal signal;
 
   public BasSpecialitemcontrolId()
   {
   }
 
   public BasSpecialitemcontrolId(BasSpecialitem basSpecialitem, Signal signal)
   {
     this.basSpecialitem = basSpecialitem;
     this.signal = signal;
   }
 
   public BasSpecialitem getBasSpecialitem()
   {
     return this.basSpecialitem;
   }
 
   public void setBasSpecialitem(BasSpecialitem basSpecialitem) {
     this.basSpecialitem = basSpecialitem;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
 
   public boolean equals(Object other) {
     if (this == other)
       return true;
     if (other == null)
       return false;
     if (!(other instanceof BasSpecialitemcontrolId))
       return false;
     BasSpecialitemcontrolId castOther = (BasSpecialitemcontrolId)other;
 
     return ((getBasSpecialitem() == castOther.getBasSpecialitem()) || (
       (getBasSpecialitem() != null) && 
       (castOther.getBasSpecialitem() != null) && 
       (getBasSpecialitem().equals(castOther.getBasSpecialitem())))) && (
       (getSignal() == castOther.getSignal()) || (
       (getSignal() != null) && 
       (castOther.getSignal() != null) && 
       (getSignal()
       .equals(castOther.getSignal()))));
   }
 
   public int hashCode() {
     int result = 17;
 
     result = 37 * 
       result + (
       getBasSpecialitem() == null ? 0 : getBasSpecialitem()
       .hashCode());
     result = 37 * result + (
       getSignal() == null ? 0 : getSignal().hashCode());
     return result;
   }
 }

