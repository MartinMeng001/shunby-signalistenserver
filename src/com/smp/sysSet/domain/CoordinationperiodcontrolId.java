 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class CoordinationperiodcontrolId
   implements Serializable
 {
   private Coordinationperiod coordinationperiod;
   private Signal signal;
 
   public CoordinationperiodcontrolId()
   {
   }
 
   public CoordinationperiodcontrolId(Coordinationperiod coordinationperiod, Signal signal)
   {
     this.coordinationperiod = coordinationperiod;
     this.signal = signal;
   }
 
   public Coordinationperiod getCoordinationperiod()
   {
     return this.coordinationperiod;
   }
 
   public void setCoordinationperiod(Coordinationperiod coordinationperiod) {
     this.coordinationperiod = coordinationperiod;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
 
   public boolean equals(Object other)
   {
     if (this == other)
       return true;
     if (other == null)
       return false;
     if (!(other instanceof CoordinationperiodcontrolId))
       return false;
     CoordinationperiodcontrolId castOther = (CoordinationperiodcontrolId)other;
 
     if ((getCoordinationperiod() == castOther
       .getCoordinationperiod()) || (
       (getCoordinationperiod() != null) && 
       (castOther.getCoordinationperiod() != null) && 
       (getCoordinationperiod().equals(
       castOther.getCoordinationperiod()))))
       if ((getSignal() == castOther.getSignal()) || (
         (getSignal() != null) && 
         (castOther.getSignal() != null) && 
         (getSignal()
         .equals(castOther.getSignal())))) return true;
     return 
       false;
   }
 
   public int hashCode()
   {
     int result = 17;
 
     result = 37 * 
       result + (
       getCoordinationperiod() == null ? 0 : 
       getCoordinationperiod().hashCode());
     result = 37 * result + (
       getSignal() == null ? 0 : getSignal().hashCode());
 
     return result;
   }
 }

