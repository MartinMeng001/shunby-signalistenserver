 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class CoorregionperiodcontrolId
   implements Serializable
 {
   private Coorregionperiod coorregionperiod;
   private Signal signal;
 
   public CoorregionperiodcontrolId()
   {
   }
 
   public CoorregionperiodcontrolId(Coorregionperiod coorregionperiod, Signal signal)
   {
     this.coorregionperiod = coorregionperiod;
     this.signal = signal;
   }
 
   public Coorregionperiod getCoorregionperiod()
   {
     return this.coorregionperiod;
   }
 
   public void setCoorregionperiod(Coorregionperiod coorregionperiod) {
     this.coorregionperiod = coorregionperiod;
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
     if (!(other instanceof CoorregionperiodcontrolId))
       return false;
     CoorregionperiodcontrolId castOther = (CoorregionperiodcontrolId)other;
 
     return ((getCoorregionperiod() == castOther.getCoorregionperiod()) || (
       (getCoorregionperiod() != null) && 
       (castOther.getCoorregionperiod() != null) && 
       (getCoorregionperiod().equals(castOther.getCoorregionperiod())))) && (
       (getSignal() == castOther.getSignal()) || (
       (getSignal() != null) && 
       (castOther.getSignal() != null) && 
       (getSignal()
       .equals(castOther.getSignal()))));
   }
 
   public int hashCode()
   {
     int result = 17;
 
     result = 37 * 
       result + (
       getCoorregionperiod() == null ? 0 : 
       getCoorregionperiod().hashCode());
     result = 37 * result + (
       getSignal() == null ? 0 : getSignal().hashCode());
 
     return result;
   }
 }

