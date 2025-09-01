 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class RecommendsigId
   implements Serializable
 {
   private Recommendrec recommendrec;
   private Signal signal;
 
   public RecommendsigId()
   {
   }
 
   public RecommendsigId(Recommendrec recommendrec, Signal signal)
   {
     this.recommendrec = recommendrec;
     this.signal = signal;
   }
 
   public Recommendrec getRecommendrec()
   {
     return this.recommendrec;
   }
 
   public void setRecommendrec(Recommendrec recommendrec) {
     this.recommendrec = recommendrec;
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
     if (!(other instanceof RecommendsigId))
       return false;
     RecommendsigId castOther = (RecommendsigId)other;
 
     return ((getRecommendrec() == castOther.getRecommendrec()) || (
       (getRecommendrec() != null) && 
       (castOther.getRecommendrec() != null) && 
       (getRecommendrec().equals(castOther.getRecommendrec())))) && (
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
       getRecommendrec() == null ? 0 : getRecommendrec()
       .hashCode());
     result = 37 * result + (
       getSignal() == null ? 0 : getSignal().hashCode());
     return result;
   }
 }

