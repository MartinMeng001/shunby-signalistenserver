 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasRoutemapId
   implements Serializable
 {
   private BasRoute basRoute;
   private BasMapgeograph basMapgeograph;
 
   public BasRoutemapId()
   {
   }
 
   public BasRoutemapId(BasRoute basRoute, BasMapgeograph basMapgeograph)
   {
     this.basRoute = basRoute;
     this.basMapgeograph = basMapgeograph;
   }
 
   public BasRoute getBasRoute()
   {
     return this.basRoute;
   }
 
   public void setBasRoute(BasRoute basRoute) {
     this.basRoute = basRoute;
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
     if (!(other instanceof BasRoutemapId))
       return false;
     BasRoutemapId castOther = (BasRoutemapId)other;
 
     return ((getBasRoute() == castOther.getBasRoute()) || (
       (getBasRoute() != null) && 
       (castOther.getBasRoute() != null) && 
       (getBasRoute()
       .equals(castOther.getBasRoute())))) && (
       (getBasMapgeograph() == castOther.getBasMapgeograph()) || (
       (getBasMapgeograph() != null) && 
       (castOther.getBasMapgeograph() != null) && 
       (getBasMapgeograph().equals(
       castOther.getBasMapgeograph()))));
   }
 
   public int hashCode() {
     int result = 17;
 
     result = 37 * result + (
       getBasRoute() == null ? 0 : getBasRoute().hashCode());
     result = 37 * 
       result + (
       getBasMapgeograph() == null ? 0 : getBasMapgeograph()
       .hashCode());
     return result;
   }
 }

