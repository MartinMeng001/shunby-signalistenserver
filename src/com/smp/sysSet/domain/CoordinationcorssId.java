 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class CoordinationcorssId
   implements Serializable
 {
   private Coordinationline coordinationline;
   private BigDecimal seq;
 
   public CoordinationcorssId()
   {
   }
 
   public CoordinationcorssId(Coordinationline coordinationline, BigDecimal seq)
   {
     this.coordinationline = coordinationline;
     this.seq = seq;
   }
 
   public Coordinationline getCoordinationline()
   {
     return this.coordinationline;
   }
 
   public void setCoordinationline(Coordinationline coordinationline) {
     this.coordinationline = coordinationline;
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
     if (!(other instanceof CoordinationcorssId))
       return false;
     CoordinationcorssId castOther = (CoordinationcorssId)other;
 
     return ((getCoordinationline() == castOther.getCoordinationline()) || (
       (getCoordinationline() != null) && 
       (castOther.getCoordinationline() != null) && 
       (getCoordinationline().equals(castOther.getCoordinationline())))) && (
       (getSeq() == castOther.getSeq()) || ((getSeq() != null) && 
       (castOther.getSeq() != null) && (getSeq().equals(
       castOther.getSeq()))));
   }
 
   public int hashCode() {
     int result = 17;
 
     result = 37 * 
       result + (
       getCoordinationline() == null ? 0 : 
       getCoordinationline().hashCode());
     result = 37 * result + (
       getSeq() == null ? 0 : getSeq().hashCode());
     return result;
   }
 }

