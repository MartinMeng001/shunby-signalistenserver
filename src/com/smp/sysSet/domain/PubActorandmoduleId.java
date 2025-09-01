 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class PubActorandmoduleId
   implements Serializable
 {
   private PubActor pubActor;
   private SysModule sysModule;
   private SysModuleevent sysModuleevent;
 
   public PubActorandmoduleId()
   {
   }
 
   public PubActorandmoduleId(PubActor pubActor, SysModule sysModule, SysModuleevent sysModuleevent)
   {
     this.pubActor = pubActor;
     this.sysModule = sysModule;
     this.sysModuleevent = sysModuleevent;
   }
 
   public PubActor getPubActor()
   {
     return this.pubActor;
   }
 
   public void setPubActor(PubActor pubActor) {
     this.pubActor = pubActor;
   }
 
   public SysModule getSysModule() {
     return this.sysModule;
   }
 
   public void setSysModule(SysModule sysModule) {
     this.sysModule = sysModule;
   }
 
   public SysModuleevent getSysModuleevent() {
     return this.sysModuleevent;
   }
 
   public void setSysModuleevent(SysModuleevent sysModuleevent) {
     this.sysModuleevent = sysModuleevent;
   }
 
   public boolean equals(Object other) {
     if (this == other)
       return true;
     if (other == null)
       return false;
     if (!(other instanceof PubActorandmoduleId))
       return false;
     PubActorandmoduleId castOther = (PubActorandmoduleId)other;
 
     return ((getPubActor() == castOther.getPubActor()) || (
       (getPubActor() != null) && 
       (castOther.getPubActor() != null) && 
       (getPubActor()
       .equals(castOther.getPubActor())))) && 
       ((getSysModule() == castOther.getSysModule()) || (
       (getSysModule() != null) && 
       (castOther.getSysModule() != null) && 
       (getSysModule().equals(castOther.getSysModule())))) && (
       (getSysModuleevent() == castOther.getSysModuleevent()) || (
       (getSysModuleevent() != null) && 
       (castOther.getSysModuleevent() != null) && 
       (getSysModuleevent().equals(
       castOther.getSysModuleevent()))));
   }
 
   public int hashCode() {
     int result = 17;
 
     result = 37 * result + (
       getPubActor() == null ? 0 : getPubActor().hashCode());
     result = 37 * result + (
       getSysModule() == null ? 0 : getSysModule().hashCode());
     result = 37 * 
       result + (
       getSysModuleevent() == null ? 0 : getSysModuleevent()
       .hashCode());
     return result;
   }
 }

