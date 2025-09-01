 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class SignalschemeTrain
   implements Serializable
 {
   private Integer schemeid;
   private Signal signal;
   private Stagetable stagetable;
   private String name;
   private Short writecode;
   private Short controlmode;
   private String isactive;
   private String sourcetype;
   private String haswrite;
   private String personpassmode;
   private String available;
   private Short schemeno;
   private Short modeschemeno;
   private Set signalstagetables = new HashSet(0);
 
   public Set getSignalstagetables()
   {
     return this.signalstagetables;
   }
 
   public void setSignalstagetables(Set signalstagetables) {
     this.signalstagetables = signalstagetables;
   }
 
   public SignalschemeTrain()
   {
   }
 
   public SignalschemeTrain(Signal signal, String name, Short controlmode, String isactive, String haswrite, String available)
   {
     this.signal = signal;
     this.name = name;
     this.controlmode = controlmode;
     this.isactive = isactive;
     this.haswrite = haswrite;
     this.available = available;
   }
 
   public SignalschemeTrain(Signal signal, Stagetable stagetable, String name, Short writecode, Short controlmode, String isactive, String sourcetype, String haswrite, String personpassmode, String available, Short schemeno, Short modeschemeno)
   {
     this.signal = signal;
     this.stagetable = stagetable;
     this.name = name;
     this.writecode = writecode;
     this.controlmode = controlmode;
     this.isactive = isactive;
     this.sourcetype = sourcetype;
     this.haswrite = haswrite;
     this.personpassmode = personpassmode;
     this.available = available;
     this.schemeno = schemeno;
     this.modeschemeno = modeschemeno;
   }
 
   public Integer getSchemeid()
   {
     return this.schemeid;
   }
 
   public void setSchemeid(Integer schemeid) {
     this.schemeid = schemeid;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
 
   public Stagetable getStagetable() {
     return this.stagetable;
   }
 
   public void setStagetable(Stagetable stagetable) {
     this.stagetable = stagetable;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public Short getWritecode() {
     return this.writecode;
   }
 
   public void setWritecode(Short writecode) {
     this.writecode = writecode;
   }
 
   public Short getControlmode() {
     return this.controlmode;
   }
 
   public void setControlmode(Short controlmode) {
     this.controlmode = controlmode;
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
 
   public String getPersonpassmode() {
     return this.personpassmode;
   }
 
   public void setPersonpassmode(String personpassmode) {
     this.personpassmode = personpassmode;
   }
 
   public String getAvailable() {
     return this.available;
   }
 
   public void setAvailable(String available) {
     this.available = available;
   }
 
   public Short getSchemeno() {
     return this.schemeno;
   }
 
   public void setSchemeno(Short schemeno) {
     this.schemeno = schemeno;
   }
 
   public Short getModeschemeno() {
     return this.modeschemeno;
   }
 
   public void setModeschemeno(Short modeschemeno) {
     this.modeschemeno = modeschemeno;
   }
 }

