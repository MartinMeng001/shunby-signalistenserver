 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Recommendrec
   implements Serializable
 {
   private Integer recordid;
   private String recordno;
   private BigDecimal isactive;
   private Set recommendhistories = new HashSet(0);
   private Set recommendsigs = new HashSet(0);
 
   public Recommendrec()
   {
   }
 
   public Recommendrec(String recordno, BigDecimal isactive)
   {
     this.recordno = recordno;
     this.isactive = isactive;
   }
 
   public Recommendrec(String recordno, BigDecimal isactive, Set recommendhistories, Set recommendsigs)
   {
     this.recordno = recordno;
     this.isactive = isactive;
     this.recommendhistories = recommendhistories;
     this.recommendsigs = recommendsigs;
   }
 
   public Integer getRecordid()
   {
     return this.recordid;
   }
 
   public void setRecordid(Integer recordid) {
     this.recordid = recordid;
   }
 
   public String getRecordno() {
     return this.recordno;
   }
 
   public void setRecordno(String recordno) {
     this.recordno = recordno;
   }
 
   public BigDecimal getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(BigDecimal isactive) {
     this.isactive = isactive;
   }
 
   public Set getRecommendhistories() {
     return this.recommendhistories;
   }
 
   public void setRecommendhistories(Set recommendhistories) {
     this.recommendhistories = recommendhistories;
   }
 
   public Set getRecommendsigs() {
     return this.recommendsigs;
   }
 
   public void setRecommendsigs(Set recommendsigs) {
     this.recommendsigs = recommendsigs;
   }
 }

