 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signalstagetable
   implements Serializable
 {
   private Integer stageid;
   private Signalscheme signalscheme;
   private String phasename;
   private Integer phaseno;
   private Integer greentime;
   private Integer greenflashtime;
   private Integer mingreen;
   private Integer maxgreen;
   private Integer senseinterval;
   private Integer yellowtime;
   private Integer allredtime;
   private Integer peddalay;
   private Integer pedgreen;
   private Integer pedgreenflash;
   private Integer pedearlyend;
   private Integer yellowFlashTime;
   private Integer redyellowHintTime;
   private String isMain;
   private Integer phaseAdjustStep;
   private Integer maxcount;
   private String nlight;
   private String elight;
   private String slight;
   private String wlight;
   private String personbutton;
   private String iscoor;
   private Integer seq;
   private Short coortime;
 
   public Integer getYellowFlashTime()
   {
     return this.yellowFlashTime;
   }
 
   public void setYellowFlashTime(Integer yellowFlashTime) {
     this.yellowFlashTime = yellowFlashTime;
   }
 
   public Integer getRedyellowHintTime() {
     return this.redyellowHintTime;
   }
 
   public void setRedyellowHintTime(Integer redyellowHintTime) {
     this.redyellowHintTime = redyellowHintTime;
   }
 
   public String getIsMain() {
     return this.isMain;
   }
 
   public void setIsMain(String isMain) {
     this.isMain = isMain;
   }
 
   public Integer getPhaseAdjustStep() {
     return this.phaseAdjustStep;
   }
 
   public void setPhaseAdjustStep(Integer phaseAdjustStep) {
     this.phaseAdjustStep = phaseAdjustStep;
   }
 
   public Integer getMaxcount() {
     return this.maxcount;
   }
 
   public void setMaxcount(Integer maxcount) {
     this.maxcount = maxcount;
   }
 
   public String getPersonbutton()
   {
     return this.personbutton;
   }
 
   public void setPersonbutton(String personbutton) {
     this.personbutton = personbutton;
   }
 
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
 
   public Short getCoortime()
   {
     return this.coortime;
   }
 
   public void setCoortime(Short coortime) {
     this.coortime = coortime;
   }
 
   public Signalstagetable()
   {
   }
 
   public Signalstagetable(Signalscheme signalscheme, String phasename, Integer phaseno, Integer seq, String available)
   {
     this.signalscheme = signalscheme;
     this.phasename = phasename;
     this.phaseno = phaseno;
     this.seq = seq;
   }
 
   public Signalstagetable(Signalscheme signalscheme, String phasename, Integer phaseno, Integer greentime, Integer greenflashtime, Integer mingreen, Integer maxgreen, Integer senseinterval, Integer yellowtime, Integer allredtime, Integer peddalay, Integer pedgreen, Integer pedgreenflash, Integer pedearlyend, String nlight, String elight, String slight, String wlight, String iscoor, Integer seq, Short coortime, String personbutton)
   {
     this.signalscheme = signalscheme;
     this.phasename = phasename;
     this.phaseno = phaseno;
     this.greentime = greentime;
     this.greenflashtime = greenflashtime;
     this.mingreen = mingreen;
     this.maxgreen = maxgreen;
     this.senseinterval = senseinterval;
     this.yellowtime = yellowtime;
     this.allredtime = allredtime;
     this.peddalay = peddalay;
     this.pedgreen = pedgreen;
     this.pedgreenflash = pedgreenflash;
     this.pedearlyend = pedearlyend;
     this.nlight = nlight;
     this.elight = elight;
     this.slight = slight;
     this.wlight = wlight;
     this.iscoor = iscoor;
     this.coortime = coortime;
     this.seq = seq;
     this.personbutton = personbutton;
   }
 
   public Integer getStageid()
   {
     return this.stageid;
   }
 
   public void setStageid(Integer stageid) {
     this.stageid = stageid;
   }
 
   public Signalscheme getSignalscheme() {
     return this.signalscheme;
   }
 
   public void setSignalscheme(Signalscheme signalscheme) {
     this.signalscheme = signalscheme;
   }
 
   public String getPhasename() {
     return this.phasename;
   }
 
   public void setPhasename(String phasename) {
     this.phasename = phasename;
   }
 
   public Integer getPhaseno() {
     return this.phaseno;
   }
 
   public void setPhaseno(Integer phaseno) {
     this.phaseno = phaseno;
   }
 
   public Integer getGreentime() {
     return this.greentime;
   }
 
   public int getGreentimeAll() {
	   return this.greentime+this.greenflashtime+this.yellowtime+this.yellowFlashTime+this.allredtime+this.redyellowHintTime;
   }
   
   public int getMinGreentimeAll() {
	   if(this.mingreen == 0) return 0;
	   return this.mingreen+this.greenflashtime+this.yellowtime+this.yellowFlashTime+this.allredtime+this.redyellowHintTime;
   }
   
   public int getMaxGreentimeAll() {
	   if(this.maxgreen == 0) return 0;
	   return this.maxgreen+this.greenflashtime+this.yellowtime+this.yellowFlashTime+this.allredtime+this.redyellowHintTime;
   }
   
   public void setGreentime(Integer greentime) {
     this.greentime = greentime;
   }
 
   public Integer getGreenflashtime() {
     return this.greenflashtime;
   }
 
   public void setGreenflashtime(Integer greenflashtime) {
     this.greenflashtime = greenflashtime;
   }
 
   public Integer getMingreen() {
     return this.mingreen;
   }
 
   public void setMingreen(Integer mingreen) {
     this.mingreen = mingreen;
   }
 
   public Integer getMaxgreen() {
     return this.maxgreen;
   }
 
   public void setMaxgreen(Integer maxgreen) {
     this.maxgreen = maxgreen;
   }
 
   public Integer getSenseinterval() {
     return this.senseinterval;
   }
 
   public void setSenseinterval(Integer senseinterval) {
     this.senseinterval = senseinterval;
   }
 
   public Integer getYellowtime() {
     return this.yellowtime;
   }
 
   public void setYellowtime(Integer yellowtime) {
     this.yellowtime = yellowtime;
   }
 
   public Integer getAllredtime() {
     return this.allredtime;
   }
 
   public void setAllredtime(Integer allredtime) {
     this.allredtime = allredtime;
   }
 
   public Integer getPeddalay() {
     return this.peddalay;
   }
 
   public void setPeddalay(Integer peddalay) {
     this.peddalay = peddalay;
   }
 
   public Integer getPedgreen() {
     return this.pedgreen;
   }
 
   public void setPedgreen(Integer pedgreen) {
     this.pedgreen = pedgreen;
   }
 
   public Integer getPedgreenflash() {
     return this.pedgreenflash;
   }
 
   public void setPedgreenflash(Integer pedgreenflash) {
     this.pedgreenflash = pedgreenflash;
   }
 
   public Integer getPedearlyend() {
     return this.pedearlyend;
   }
 
   public void setPedearlyend(Integer pedearlyend) {
     this.pedearlyend = pedearlyend;
   }
 
   public String getIscoor()
   {
     return this.iscoor;
   }
 
   public void setIscoor(String iscoor) {
     this.iscoor = iscoor;
   }
 
   public Integer getSeq() {
     return this.seq;
   }
 
   public void setSeq(Integer seq) {
     this.seq = seq;
   }
 }

