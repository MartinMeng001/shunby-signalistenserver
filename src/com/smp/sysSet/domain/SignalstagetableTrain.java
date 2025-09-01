 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class SignalstagetableTrain
   implements Serializable
 {
   private Integer stageid;
   private SignalschemeTrain signalscheme;
   private String phasename;
   private Short phaseno;
   private Short greentime;
   private Short greenflashtime;
   private Short mingreen;
   private Short maxgreen;
   private Short senseinterval;
   private Short yellowtime;
   private Short allredtime;
   private Short peddalay;
   private Short pedgreen;
   private Short pedgreenflash;
   private Short pedearlyend;
   private String nlight;
   private String elight;
   private String slight;
   private String wlight;
   private String iscoor;
   private BigDecimal seq;
   private Short coortime;
   private String personbutton;
   private Integer yellowFlashTime;
   private Integer redyellowHintTime;
   private String isMain;
   private Integer phaseAdjustStep;
   private Integer maxcount;
 
   public SignalstagetableTrain()
   {
   }
 
   public SignalstagetableTrain(SignalschemeTrain signalscheme, String phasename, Short phaseno, BigDecimal seq)
   {
     this.signalscheme = signalscheme;
     this.phasename = phasename;
     this.phaseno = phaseno;
     this.seq = seq;
   }
 
   public SignalstagetableTrain(SignalschemeTrain signalscheme, String phasename, Short phaseno, Short greentime, Short greenflashtime, Short mingreen, Short maxgreen, Short senseinterval, Short yellowtime, Short allredtime, Short peddalay, Short pedgreen, Short pedgreenflash, Short pedearlyend, String nlight, String elight, String slight, String wlight, String iscoor, BigDecimal seq, Short coortime, String personbutton)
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
     this.seq = seq;
     this.coortime = coortime;
     this.personbutton = personbutton;
   }
 
   public Integer getStageid()
   {
     return this.stageid;
   }
 
   public void setStageid(Integer stageid) {
     this.stageid = stageid;
   }
 
   public SignalschemeTrain getSignalscheme() {
     return this.signalscheme;
   }
 
   public void setSignalscheme(SignalschemeTrain signalscheme) {
     this.signalscheme = signalscheme;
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
 
   public Short getGreentime() {
     return this.greentime;
   }
 
   public void setGreentime(Short greentime) {
     this.greentime = greentime;
   }
 
   public Short getGreenflashtime() {
     return this.greenflashtime;
   }
 
   public void setGreenflashtime(Short greenflashtime) {
     this.greenflashtime = greenflashtime;
   }
 
   public Short getMingreen() {
     return this.mingreen;
   }
 
   public void setMingreen(Short mingreen) {
     this.mingreen = mingreen;
   }
 
   public Short getMaxgreen() {
     return this.maxgreen;
   }
 
   public void setMaxgreen(Short maxgreen) {
     this.maxgreen = maxgreen;
   }
 
   public Short getSenseinterval() {
     return this.senseinterval;
   }
 
   public void setSenseinterval(Short senseinterval) {
     this.senseinterval = senseinterval;
   }
 
   public Short getYellowtime() {
     return this.yellowtime;
   }
 
   public void setYellowtime(Short yellowtime) {
     this.yellowtime = yellowtime;
   }
 
   public Short getAllredtime() {
     return this.allredtime;
   }
 
   public void setAllredtime(Short allredtime) {
     this.allredtime = allredtime;
   }
 
   public Short getPeddalay() {
     return this.peddalay;
   }
 
   public void setPeddalay(Short peddalay) {
     this.peddalay = peddalay;
   }
 
   public Short getPedgreen() {
     return this.pedgreen;
   }
 
   public void setPedgreen(Short pedgreen) {
     this.pedgreen = pedgreen;
   }
 
   public Short getPedgreenflash() {
     return this.pedgreenflash;
   }
 
   public void setPedgreenflash(Short pedgreenflash) {
     this.pedgreenflash = pedgreenflash;
   }
 
   public Short getPedearlyend() {
     return this.pedearlyend;
   }
 
   public void setPedearlyend(Short pedearlyend) {
     this.pedearlyend = pedearlyend;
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
 
   public String getIscoor() {
     return this.iscoor;
   }
 
   public void setIscoor(String iscoor) {
     this.iscoor = iscoor;
   }
 
   public BigDecimal getSeq() {
     return this.seq;
   }
 
   public void setSeq(BigDecimal seq) {
     this.seq = seq;
   }
 
   public Short getCoortime() {
     return this.coortime;
   }
 
   public void setCoortime(Short coortime) {
     this.coortime = coortime;
   }
 
   public String getPersonbutton() {
     return this.personbutton;
   }
 
   public void setPersonbutton(String personbutton) {
     this.personbutton = personbutton;
   }
 
   public Integer getYellowFlashTime() {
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
 }

