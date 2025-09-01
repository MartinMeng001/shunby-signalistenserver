 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Signalschemelab
   implements Serializable
 {
   private Integer labid;
   private String name;
   private Short controlmode;
   private String shape;
   private String strategytitle;
   private String isactive;
   private Set signalstagetableitems = new HashSet(0);
 
   public Signalschemelab()
   {
   }
 
   public Signalschemelab(String name, Short controlmode, String shape, String strategytitle, String isactive)
   {
     this.name = name;
     this.controlmode = controlmode;
     this.shape = shape;
     this.strategytitle = strategytitle;
     this.isactive = isactive;
   }
 
   public Signalschemelab(String name, Short controlmode, String shape, String strategytitle, String isactive, Set signalstagetableitems)
   {
     this.name = name;
     this.controlmode = controlmode;
     this.shape = shape;
     this.strategytitle = strategytitle;
     this.isactive = isactive;
     this.signalstagetableitems = signalstagetableitems;
   }
 
   public Integer getLabid()
   {
     return this.labid;
   }
 
   public void setLabid(Integer labid) {
     this.labid = labid;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public Short getControlmode() {
     return this.controlmode;
   }
 
   public void setControlmode(Short controlmode) {
     this.controlmode = controlmode;
   }
 
   public String getShape() {
     return this.shape;
   }
 
   public void setShape(String shape) {
     this.shape = shape;
   }
 
   public String getStrategytitle() {
     return this.strategytitle;
   }
 
   public void setStrategytitle(String strategytitle) {
     this.strategytitle = strategytitle;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 
   public Set getSignalstagetableitems()
   {
     return this.signalstagetableitems;
   }
 
   public void setSignalstagetableitems(Set signalstagetableitems) {
     this.signalstagetableitems = signalstagetableitems;
   }
 }

