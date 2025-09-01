 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signalcontrolseq
   implements Serializable
 {
   private Integer itemid;
   private Signal signal;
   private Integer controltype;
   private Integer seq;
   private String isenable;
   private Short codeno;
   private Short phaseno;
   private String haswrite;
   private String available;
 
   public String getAvailable()
   {
     return this.available;
   }
 
   public void setAvailable(String available) {
     this.available = available;
   }
 
   public Signalcontrolseq()
   {
   }
 
   public Signalcontrolseq(Signal signal, Integer controltype, Integer seq, String isenable, String haswrite, String available)
   {
     this.signal = signal;
     this.controltype = controltype;
     this.seq = seq;
     this.isenable = isenable;
     this.haswrite = haswrite;
     this.available = available;
   }
 
   public Signalcontrolseq(Signal signal, Integer controltype, Integer seq, String isenable, Short codeno, Short phaseno, String haswrite, String available)
   {
     this.signal = signal;
     this.controltype = controltype;
     this.seq = seq;
     this.isenable = isenable;
     this.codeno = codeno;
     this.phaseno = phaseno;
     this.haswrite = haswrite;
     this.available = available;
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
 
   public Integer getControltype() {
     return this.controltype;
   }
 
   public void setControltype(Integer controltype) {
     this.controltype = controltype;
   }
 
   public Integer getSeq() {
     return this.seq;
   }
 
   public void setSeq(Integer seq) {
     this.seq = seq;
   }
 
   public String getIsenable() {
     return this.isenable;
   }
 
   public void setIsenable(String isenable) {
     this.isenable = isenable;
   }
 
   public Short getCodeno() {
     return this.codeno;
   }
 
   public void setCodeno(Short codeno) {
     this.codeno = codeno;
   }
 
   public Short getPhaseno() {
     return this.phaseno;
   }
 
   public void setPhaseno(Short phaseno) {
     this.phaseno = phaseno;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 }

