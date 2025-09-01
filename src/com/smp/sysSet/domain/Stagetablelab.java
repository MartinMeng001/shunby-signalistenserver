 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Stagetablelab
   implements Serializable
 {
   private Integer labid;
   private String name;
   private String shape;
   private String strategytitle;
   private String isactive;
   private Set stagetableitems = new HashSet(0);
 
   public Stagetablelab()
   {
   }
 
   public Stagetablelab(String name, String shape, String strategytitle, String isactive)
   {
     this.name = name;
     this.shape = shape;
     this.strategytitle = strategytitle;
     this.isactive = isactive;
   }
 
   public Stagetablelab(String name, String shape, String strategytitle, String isactive, Set stagetableitems)
   {
     this.name = name;
     this.shape = shape;
     this.strategytitle = strategytitle;
     this.isactive = isactive;
     this.stagetableitems = stagetableitems;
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
 
   public Set getStagetableitems() {
     return this.stagetableitems;
   }
 
   public void setStagetableitems(Set stagetableitems) {
     this.stagetableitems = stagetableitems;
   }
 }

