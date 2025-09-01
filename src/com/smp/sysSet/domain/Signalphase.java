 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signalphase
   implements Serializable
 {
   private long itemid;
   private Signal signal;
   private String phasename;
   private Short phaseno;
   private String nlight;
   private String elight;
   private String slight;
   private String wlight;
   private String nlight2;
   private String elight2;
   private String slight2;
   private String wlight2;
   private String haswrite;
   private String available;
   private Integer phasecode;
 
   public Integer getPhasecode()
   {
     return this.phasecode;
   }
 
   public void setPhasecode(Integer phasecode) {
     this.phasecode = phasecode;
   }
 
   public String getAvailable()
   {
     return this.available;
   }
 
   public void setAvailable(String available) {
     this.available = available;
   }
 
   public Signalphase()
   {
   }
 
   public Signalphase(Signal signal, String phasename, Short phaseno, String haswrite)
   {
     this.signal = signal;
     this.phasename = phasename;
     this.phaseno = phaseno;
     this.haswrite = haswrite;
   }
 
   public Signalphase(Signal signal, String phasename, Short phaseno, String nlight, String elight, String slight, String wlight, String haswrite, String available)
   {
     this.signal = signal;
     this.phasename = phasename;
     this.phaseno = phaseno;
     this.nlight = nlight;
     this.elight = elight;
     this.slight = slight;
     this.wlight = wlight;
     this.haswrite = haswrite;
     this.available = available;
     
     this.nlight = "";
     this.elight = "";
     this.slight = "";
     this.wlight = "";
   }
 
   public void reset() {
	     this.available = "0";
	     
	     this.nlight = "";
	     this.elight = "";
	     this.slight = "";
	     this.wlight = "";
   }
   public long getItemid()
   {
     return this.itemid;
   }
 
   public void setItemid(long itemid) {
     this.itemid = itemid;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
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
 
   public String getNlight() {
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
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 }

