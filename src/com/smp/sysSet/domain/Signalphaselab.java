 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signalphaselab
   implements Serializable
 {
   private Integer labid;
   private String shape;
   private String phasename;
   private String nlight;
   private String elight;
   private String slight;
   private String wlight;
   private String isactive;
 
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
 
   public Signalphaselab()
   {
   }
 
   public Signalphaselab(String shape, String phasename, String isactive)
   {
     this.shape = shape;
     this.phasename = phasename;
     this.isactive = isactive;
   }
 
   public Signalphaselab(String shape, String phasename, String nlight, String elight, String slight, String wlight, String isactive)
   {
     this.shape = shape;
     this.phasename = phasename;
     this.nlight = nlight;
     this.elight = elight;
     this.slight = slight;
     this.wlight = wlight;
     this.isactive = isactive;
   }
 
   public Integer getLabid()
   {
     return this.labid;
   }
 
   public void setLabid(Integer labid) {
     this.labid = labid;
   }
 
   public String getShape() {
     return this.shape;
   }
 
   public void setShape(String shape) {
     this.shape = shape;
   }
 
   public String getPhasename() {
     return this.phasename;
   }
 
   public void setPhasename(String phasename) {
     this.phasename = phasename;
   }
 
   public String getIsactive()
   {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 }

