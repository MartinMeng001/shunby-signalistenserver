 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class SysModuleevent
   implements Serializable
 {
   private BigDecimal eventId;
   private String event;
 
   public SysModuleevent()
   {
   }
 
   public SysModuleevent(String event)
   {
     this.event = event;
   }
 
   public BigDecimal getEventId()
   {
     return this.eventId;
   }
 
   public void setEventId(BigDecimal eventId) {
     this.eventId = eventId;
   }
 
   public String getEvent() {
     return this.event;
   }
 
   public void setEvent(String event) {
     this.event = event;
   }
 }

