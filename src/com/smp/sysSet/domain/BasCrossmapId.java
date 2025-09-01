 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasCrossmapId
   implements Serializable
 {
   private BasCross basCross;
   private BasMapgeograph basMapgeograph;
 
   public BasCrossmapId()
   {
   }
 
   public BasCrossmapId(BasCross basCross, BasMapgeograph basMapgeograph)
   {
     this.basCross = basCross;
     this.basMapgeograph = basMapgeograph;
   }
 
   public BasCross getBasCross()
   {
     return this.basCross;
   }
 
   public void setBasCross(BasCross basCross) {
     this.basCross = basCross;
   }
 
   public BasMapgeograph getBasMapgeograph() {
     return this.basMapgeograph;
   }
 
   public void setBasMapgeograph(BasMapgeograph basMapgeograph) {
     this.basMapgeograph = basMapgeograph;
   }
 
   public boolean equals(Object other) {
     if (this == other)
       return true;
     if (other == null)
       return false;
     if (!(other instanceof BasCrossmapId))
       return false;
     BasCrossmapId castOther = (BasCrossmapId)other;
 
     return ((getBasCross() == castOther.getBasCross()) || (
       (getBasCross() != null) && 
       (castOther.getBasCross() != null) && 
       (getBasCross()
       .equals(castOther.getBasCross())))) && (
       (getBasMapgeograph() == castOther.getBasMapgeograph()) || (
       (getBasMapgeograph() != null) && 
       (castOther.getBasMapgeograph() != null) && 
       (getBasMapgeograph().equals(
       castOther.getBasMapgeograph()))));
   }
 
   public int hashCode() {
     int result = 17;
 
     result = 37 * result + (
       getBasCross() == null ? 0 : getBasCross().hashCode());
     result = 37 * 
       result + (
       getBasMapgeograph() == null ? 0 : getBasMapgeograph()
       .hashCode());
     return result;
   }
 }

