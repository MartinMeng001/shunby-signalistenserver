 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.Date;
 
 public class Handcontrol implements Serializable
 {
   private Integer id;
   private Signal signal;
   private Date controltime;
   private String control;
   private Short prephaseno;
   private Short schemeno;
   private String remoteid;
 
   public String getRemoteid() {
	return remoteid;
}

public void setRemoteid(String remoteid) {
	this.remoteid = remoteid;
}

public Handcontrol()
   {
   }
 
   public Handcontrol(Signal signal, Date controltime, String control)
   {
     this.signal = signal;
     this.controltime = controltime;
     this.control = control;
   }
 
   public Handcontrol(Signal signal, Date controltime, String control, Short prephaseno, Short schemeno)
   {
     this.signal = signal;
     this.controltime = controltime;
     this.control = control;
     this.prephaseno = prephaseno;
     this.schemeno = schemeno;
   }
   public Handcontrol(Signal signal, Date controltime, String control, Short prephaseno, Short schemeno, String remoteid)
   {
     this.signal = signal;
     this.controltime = controltime;
     this.control = control;
     this.prephaseno = prephaseno;
     this.schemeno = schemeno;
     this.remoteid=remoteid;
   }
 
   public Integer getId()
   {
     return this.id;
   }
 
   public void setId(Integer id) {
     this.id = id;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
 
   public Date getControltime() {
     return this.controltime;
   }
 
   public void setControltime(Date controltime) {
     this.controltime = controltime;
   }
 
   public String getControl() {
     return this.control;
   }
 
   public void setControl(String control) {
     this.control = control;
   }
 
   public Short getPrephaseno() {
     return this.prephaseno;
   }
 
   public void setPrephaseno(Short prephaseno) {
     this.prephaseno = prephaseno;
   }
 
   public Short getSchemeno() {
     return this.schemeno;
   }
 
   public void setSchemeno(Short schemeno) {
     this.schemeno = schemeno;
   }
 }

