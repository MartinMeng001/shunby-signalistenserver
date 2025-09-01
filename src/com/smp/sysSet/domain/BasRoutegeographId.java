 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class BasRoutegeographId
   implements Serializable
 {
   private BasRoute basRoute;
   private BigDecimal seq;
 
   public BasRoutegeographId()
   {
   }
 
   public BasRoutegeographId(BasRoute basRoute, BigDecimal seq)
   {
     this.basRoute = basRoute;
     this.seq = seq;
   }
 
   public BasRoute getBasRoute()
   {
     return this.basRoute;
   }
 
   public void setBasRoute(BasRoute basRoute) {
     this.basRoute = basRoute;
   }
 
   public BigDecimal getSeq() {
     return this.seq;
   }
 
   public void setSeq(BigDecimal seq) {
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

