 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 import java.util.Date;
 
 public class PubLog
   implements Serializable
 {
   private Integer id;
   private String eventtype;
   private Date eventtime;
   private BigDecimal eventid;
   private BigDecimal eventuserid;
   private String userip;
   private String eventdetail;
   private String eventsource;
   private BigDecimal businessno;
 
   public PubLog()
   {
   }
 
   public PubLog(String eventtype, Date eventtime, BigDecimal eventid, String userip)
   {
     this.eventtype = eventtype;
     this.eventtime = eventtime;
     this.eventid = eventid;
     this.userip = userip;
   }
 
   public PubLog(String eventtype, Date eventtime, BigDecimal eventid, BigDecimal eventuserid, String userip, String eventdetail, String eventsource, BigDecimal businessno)
   {
     this.eventtype = eventtype;
     this.eventtime = eventtime;
     this.eventid = eventid;
     this.eventuserid = eventuserid;
     this.userip = userip;
     this.eventdetail = eventdetail;
     this.eventsource = eventsource;
     this.businessno = businessno;
   }
 
   public Integer getId()
   {
     return this.id;
   }
 
   public void setId(Integer id) {
     this.id = id;
   }
 
   public String getEventtype() {
     return this.eventtype;
   }
 
   public void setEventtype(String eventtype) {
     this.eventtype = eventtype;
   }
 
   public Date getEventtime() {
     return this.eventtime;
   }
 
   public void setEventtime(Date eventtime) {
     this.eventtime = eventtime;
   }
 
   public BigDecimal getEventid() {
     return this.eventid;
   }
 
   public void setEventid(BigDecimal eventid) {
     this.eventid = eventid;
   }
 
   public BigDecimal getEventuserid() {
     return this.eventuserid;
   }
 
   public void setEventuserid(BigDecimal eventuserid) {
     this.eventuserid = eventuserid;
   }
 
   public String getUserip() {
     return this.userip;
   }
 
   public void setUserip(String userip) {
     this.userip = userip;
   }
 
   public String getEventdetail() {
     return this.eventdetail;
   }
 
   public void setEventdetail(String eventdetail) {
     this.eventdetail = eventdetail;
   }
 
   public String getEventsource() {
     return this.eventsource;
   }
 
   public void setEventsource(String eventsource) {
     this.eventsource = eventsource;
   }
 
   public BigDecimal getBusinessno() {
     return this.businessno;
   }
 
   public void setBusinessno(BigDecimal businessno) {
     this.businessno = businessno;
   }
 }

