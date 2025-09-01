 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Stagetable
   implements Serializable
 {
   private int stagetableid;
   private Signal signal;
   private String name;
   private String isactive;
   private String sourcetype;
   private String haswrite;
   private Set signalstages = new HashSet(0);
 
   public Stagetable()
   {
   }
 
   public Stagetable(Signal signal, String name, String isactive, String sourcetype, String haswrite)
   {
     this.signal = signal;
     this.name = name;
     this.isactive = isactive;
     this.sourcetype = sourcetype;
     this.haswrite = haswrite;
   }
 
   public Stagetable(Signal signal, String name, String isactive, String sourcetype, String haswrite, Set signalstages)
   {
     this.signal = signal;
     this.name = name;
     this.isactive = isactive;
     this.sourcetype = sourcetype;
     this.haswrite = haswrite;
     this.signalstages = signalstages;
   }
 
   public int getStagetableid()
   {
     return this.stagetableid;
   }
 
   public void setStagetableid(int stagetableid) {
     this.stagetableid = stagetableid;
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
 
   public Set getSignalstages() {
     return this.signalstages;
   }
 
   public void setSignalstages(Set signalstages) {
     this.signalstages = signalstages;
   }
 }

