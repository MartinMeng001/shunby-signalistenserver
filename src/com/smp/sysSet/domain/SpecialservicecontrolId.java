 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class SpecialservicecontrolId
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private Specialline specialline;
   private Signal signal;
 
   public SpecialservicecontrolId()
   {
   }
 
   public SpecialservicecontrolId(Specialline specialline, Signal signal)
   {
     this.specialline = specialline;
     this.signal = signal;
   }
 
   public Specialline getSpecialline()
   {
     return this.specialline;
   }
 
   public void setSpecialline(Specialline specialline) {
     this.specialline = specialline;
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
     if (!(other instanceof SpecialservicecontrolId))
       return false;
     SpecialservicecontrolId castOther = (SpecialservicecontrolId)other;
 
     return ((getSpecialline() == castOther.getSpecialline()) || (
       (getSpecialline() != null) && 
       (castOther.getSpecialline() != null) && 
       (getSpecialline()
       .equals(castOther.getSpecialline())))) && (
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
       getSpecialline() == null ? 0 : getSpecialline()
       .hashCode());
     result = 37 * result + (
       getSignal() == null ? 0 : getSignal().hashCode());
     return result;
   }
 }

