 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class SpecialservicecrossId
   implements Serializable
 {
   private Specialline specialline;
   private BigDecimal seq;
 
   public SpecialservicecrossId()
   {
   }
 
   public SpecialservicecrossId(Specialline specialline, BigDecimal seq)
   {
     this.specialline = specialline;
     this.seq = seq;
   }
 
   public Specialline getSpecialline()
   {
     return this.specialline;
   }
 
   public void setSpecialline(Specialline specialline) {
     this.specialline = specialline;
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
     if (!(other instanceof SpecialservicecrossId))
       return false;
     SpecialservicecrossId castOther = (SpecialservicecrossId)other;
 
     return ((getSpecialline() == castOther.getSpecialline()) || (
       (getSpecialline() != null) && 
       (castOther.getSpecialline() != null) && 
       (getSpecialline()
       .equals(castOther.getSpecialline())))) && (
       (getSeq() == castOther.getSeq()) || ((getSeq() != null) && 
       (castOther.getSeq() != null) && (getSeq().equals(
       castOther.getSeq()))));
   }
 
   public int hashCode() {
     int result = 17;
 
     result = 37 * 
       result + (
       getSpecialline() == null ? 0 : getSpecialline()
       .hashCode());
     result = 37 * result + (
       getSeq() == null ? 0 : getSeq().hashCode());
     return result;
   }
 }

