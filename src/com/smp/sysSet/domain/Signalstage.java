 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signalstage
   implements Serializable
 {
   private Integer stageid;
   private Stagetable stagetable;
   private String phasename;
   private Short phaseno;
   private String nlight;
   private String elight;
   private String slight;
   private String wlight;
   private Integer seq;
 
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
 
   public Signalstage()
   {
   }
 
   public Signalstage(Stagetable stagetable, String phasename, Short phaseno, Integer seq)
   {
     this.stagetable = stagetable;
     this.phasename = phasename;
     this.phaseno = phaseno;
     this.seq = seq;
   }
 
   public Signalstage(Stagetable stagetable, String phasename, Short phaseno, String nlight, String elight, String slight, String wlight, Integer seq)
   {
     this.stagetable = stagetable;
     this.phasename = phasename;
     this.phaseno = phaseno;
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
 
   public Stagetable getStagetable() {
     return this.stagetable;
   }
 
   public void setStagetable(Stagetable stagetable) {
     this.stagetable = stagetable;
   }
 
   public String getPhasename() {
     return this.phasename;
   }
 
   public void setPhasename(String phasename) {
     this.phasename = phasename;
   }
 
   public Short getPhaseno() {
     return this.phaseno;
   }
 
   public void setPhaseno(Short phaseno) {
     this.phaseno = phaseno;
   }
 
   public Integer getSeq()
   {
     return this.seq;
   }
 
   public void setSeq(Integer seq) {
     this.seq = seq;
   }
 }

