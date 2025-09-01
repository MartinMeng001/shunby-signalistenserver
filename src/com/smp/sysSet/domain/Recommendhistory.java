 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class Recommendhistory
   implements Serializable
 {
   private Integer itemid;
   private Signal signal;
   private Recommendrec recommendrec;
   private BigDecimal seqhour;
   private BigDecimal seqminute;
   private Double seqmark;
   private String seqstrategy;
 
   public Recommendhistory()
   {
   }
 
   public Recommendhistory(Signal signal, Recommendrec recommendrec)
   {
     this.signal = signal;
     this.recommendrec = recommendrec;
   }
 
   public Recommendhistory(Signal signal, Recommendrec recommendrec, BigDecimal seqhour, BigDecimal seqminute, Double seqmark, String seqstrategy)
   {
     this.signal = signal;
     this.recommendrec = recommendrec;
     this.seqhour = seqhour;
     this.seqminute = seqminute;
     this.seqmark = seqmark;
     this.seqstrategy = seqstrategy;
   }
 
   public Integer getItemid()
   {
     return this.itemid;
   }
 
   public void setItemid(Integer itemid) {
     this.itemid = itemid;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
 
   public Recommendrec getRecommendrec() {
     return this.recommendrec;
   }
 
   public void setRecommendrec(Recommendrec recommendrec) {
     this.recommendrec = recommendrec;
   }
 
   public BigDecimal getSeqhour() {
     return this.seqhour;
   }
 
   public void setSeqhour(BigDecimal seqhour) {
     this.seqhour = seqhour;
   }
 
   public BigDecimal getSeqminute() {
     return this.seqminute;
   }
 
   public void setSeqminute(BigDecimal seqminute) {
     this.seqminute = seqminute;
   }
 
   public Double getSeqmark() {
     return this.seqmark;
   }
 
   public void setSeqmark(Double seqmark) {
     this.seqmark = seqmark;
   }
 
   public String getSeqstrategy() {
     return this.seqstrategy;
   }
 
   public void setSeqstrategy(String seqstrategy) {
     this.seqstrategy = seqstrategy;
   }
 }

