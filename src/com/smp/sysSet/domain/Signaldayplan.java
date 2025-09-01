 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Signaldayplan implements Serializable
 {
   private Integer dayplanid;
   private Signal signal;
   private String name;
   private Integer writecode;
   private String isactive;
   private String sourcetype;
   private String haswrite;
   private Set signaldayplanperiods = new HashSet(0);
   private String available;
   private Integer schemeno;
 
   public Integer getSchemeno()
   {
	   if(this.schemeno==null) return 0;
     return this.schemeno;
   }
 
   public void setSchemeno(Integer schemeno) {this.schemeno = schemeno;}
 
   public Signaldayplan(){}
 
   public Signaldayplan(Signal signal, String name, String isactive, String sourcetype, String haswrite, String available)
   {
     this.signal = signal;
     this.name = name;
     this.isactive = isactive;
     this.sourcetype = sourcetype;
     this.haswrite = haswrite;
     this.available = available;
   }
 
   public Signaldayplan(Signal signal, String name, Integer writecode, String isactive, String sourcetype, String haswrite, Set signaldayplanperiods, String available)
   {
     this.signal = signal;
     this.name = name;
     this.writecode = writecode;
     this.isactive = isactive;
     this.sourcetype = sourcetype;
     this.haswrite = haswrite;
     this.signaldayplanperiods = signaldayplanperiods;
     this.available = available;
   }
 
   public String getAvailable()
   {
     return this.available;
   }
   public void setAvailable(String available) {
     this.available = available;
   }
   public Integer getDayplanid() {
     return this.dayplanid;
   }
 
   public void setDayplanid(Integer dayplanid) {
     this.dayplanid = dayplanid;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public Integer getWritecode() {
     return this.writecode;
   }
 
   public void setWritecode(Integer writecode) {
     this.writecode = writecode;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 
   public String getSourcetype() {
     return this.sourcetype;
   }
 
   public void setSourcetype(String sourcetype) {
     this.sourcetype = sourcetype;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 
   public Set getSignaldayplanperiods()
   {
     return this.signaldayplanperiods;
   }
 
   public void setSignaldayplanperiods(Set signaldayplanperiods) {
     this.signaldayplanperiods = signaldayplanperiods;
   }
 }

