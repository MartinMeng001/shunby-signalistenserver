 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class PubUserandactorId
   implements Serializable
 {
   private PubUser pubUser;
   private PubActor pubActor;
 
   public PubUserandactorId()
   {
   }
 
   public PubUserandactorId(PubUser pubUser, PubActor pubActor)
   {
     this.pubUser = pubUser;
     this.pubActor = pubActor;
   }
 
   public PubUser getPubUser()
   {
     return this.pubUser;
   }
 
   public void setPubUser(PubUser pubUser) {
     this.pubUser = pubUser;
   }
 
   public PubActor getPubActor() {
     return this.pubActor;
   }
 
   public void setPubActor(PubActor pubActor) {
     this.pubActor = pubActor;
   }
 
   public boolean equals(Object other) {
     if (this == other)
       return true;
     if (other == null)
       return false;
     if (!(other instanceof PubUserandactorId))
       return false;
     PubUserandactorId castOther = (PubUserandactorId)other;
 
     if ((getPubUser() == castOther.getPubUser()) || (
       (getPubUser() != null) && 
       (castOther.getPubUser() != null) && (getPubUser().equals(
       castOther.getPubUser()))))
       if ((getPubActor() == castOther.getPubActor()) || (
         (getPubActor() != null) && 
         (castOther.getPubActor() != null) && 
         (getPubActor().equals(castOther.getPubActor())))) return true;
     return 
       false;
   }
 
   public int hashCode() {
     int result = 17;
 
     result = 37 * result + (
       getPubUser() == null ? 0 : getPubUser().hashCode());
     result = 37 * result + (
       getPubActor() == null ? 0 : getPubActor().hashCode());
     return result;
   }
 }

