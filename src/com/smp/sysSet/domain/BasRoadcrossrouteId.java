 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasRoadcrossrouteId
   implements Serializable
 {
   private BasRoad basRoad;
   private Integer seq;
 
   public BasRoadcrossrouteId()
   {
   }
 
   public BasRoadcrossrouteId(BasRoad basRoad, Integer seq)
   {
     this.basRoad = basRoad;
     this.seq = seq;
   }
 
   public BasRoad getBasRoad()
   {
     return this.basRoad;
   }
 
   public void setBasRoad(BasRoad basRoad) {
     this.basRoad = basRoad;
   }
 
   public Integer getSeq() {
     return this.seq;
   }
 
   public void setSeq(Integer seq) {
     this.seq = seq;
   }
   public boolean equals(Object other) {
     if (this == other)
       return true;
     if (other == null)
       return false;
     return false;
   }
 
   public int hashCode() {
     int result = 17;
     return result;
   }
 }

