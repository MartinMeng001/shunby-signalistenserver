 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class Stagetableitem
   implements Serializable
 {
   private Integer stageid;
   private Stagetablelab stagetablelab;
   private String nlight;
   private String elight;
   private String slight;
   private String wlight;
   private BigDecimal seq;
 
   public String getNlight()
   {
     return this.nlight;
   }
 
   public void setNlight(String nlight) {
     this.nlight = nlight;
   }
 
   public String getElight() {
     return this.elight;
   }
 
   public void setElight(String elight) {
     this.elight = elight;
   }
 
   public String getSlight() {
     return this.slight;
   }
 
   public void setSlight(String slight) {
     this.slight = slight;
   }
 
   public String getWlight() {
     return this.wlight;
   }
 
   public void setWlight(String wlight) {
     this.wlight = wlight;
   }
 
   public Stagetableitem()
   {
   }
 
   public Stagetableitem(Stagetablelab stagetablelab, BigDecimal seq)
   {
     this.stagetablelab = stagetablelab;
     this.seq = seq;
   }
 
   public Stagetableitem(Stagetablelab stagetablelab, String nlight, String elight, String slight, String wlight, BigDecimal seq)
   {
     this.stagetablelab = stagetablelab;
     this.nlight = nlight;
     this.elight = elight;
     this.slight = slight;
     this.wlight = wlight;
     this.seq = seq;
   }
 
   public Integer getStageid()
   {
     return this.stageid;
   }
 
   public void setStageid(Integer stageid) {
     this.stageid = stageid;
   }
 
   public Stagetablelab getStagetablelab() {
     return this.stagetablelab;
   }
 
   public void setStagetablelab(Stagetablelab stagetablelab) {
     this.stagetablelab = stagetablelab;
   }
 
   public BigDecimal getSeq()
   {
     return this.seq;
   }
 
   public void setSeq(BigDecimal seq) {
     this.seq = seq;
   }
 }

