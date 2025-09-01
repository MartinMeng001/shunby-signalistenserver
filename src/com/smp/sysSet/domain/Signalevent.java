 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.Date;
 
 public class Signalevent
   implements Serializable
 {
   private Integer eventid;
   private Signal signal;
   private Eventtype eventtype;
   private Short eventcode;
   private Integer eventno;
   private Date eventtime;
   private Long eventvalue;
   private Date solvetime;
   private Integer eventchildno;
   private String eventcontent;
   private String islisten;
 
   public String getIslisten()
   {
     return this.islisten;
   }
 
   public void setIslisten(String islisten) {
     this.islisten = islisten;
   }
 
   public Signalevent()
   {
   }
 
   public Signalevent(Signal signal, Eventtype eventtype, Short eventcode, Integer eventno, Date eventtime)
   {
     this.signal = signal;
     this.eventtype = eventtype;
     this.eventcode = eventcode;
     this.eventno = eventno;
     this.eventtime = eventtime;
   }
 
   public Signalevent(Signal signal, Eventtype eventtype, Short eventcode, Integer eventno, Date eventtime, Long eventvalue, Date solvetime)
   {
     this.signal = signal;
     this.eventtype = eventtype;
     this.eventcode = eventcode;
     this.eventno = eventno;
     this.eventtime = eventtime;
     this.eventvalue = eventvalue;
     this.solvetime = solvetime;
   }
 
   public Integer getEventid()
   {
     return this.eventid;
   }
 
   public void setEventid(Integer eventid) {
     this.eventid = eventid;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
 
   public Eventtype getEventtype() {
     return this.eventtype;
   }
 
   public void setEventtype(Eventtype eventtype) {
     this.eventtype = eventtype;
   }
 
   public Short getEventcode() {
     return this.eventcode;
   }
 
   public void setEventcode(Short eventcode) {
     this.eventcode = eventcode;
   }
 
   public Integer getEventno() {
     return this.eventno;
   }
 
   public void setEventno(Integer eventno) {
     this.eventno = eventno;
   }
 
   public Date getEventtime() {
     return this.eventtime;
   }
 
   public void setEventtime(Date eventtime) {
     this.eventtime = eventtime;
   }
 
   public Long getEventvalue() {
     return this.eventvalue;
   }
 
   public void setEventvalue(Long eventvalue) {
     this.eventvalue = eventvalue;
   }
 
   public Date getSolvetime() {
     return this.solvetime;
   }
 
   public void setSolvetime(Date solvetime) {
     this.solvetime = solvetime;
   }
 
   public Integer getEventchildno() {
     return this.eventchildno;
   }
 
   public void setEventchildno(Integer eventchildno) {
     this.eventchildno = eventchildno;
   }
 
   public String getEventcontent() {
     return this.eventcontent;
   }
 
   public void setEventcontent(String eventcontent) {
     this.eventcontent = eventcontent;
   }
 }

