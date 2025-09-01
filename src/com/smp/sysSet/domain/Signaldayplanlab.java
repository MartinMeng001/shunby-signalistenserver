 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Signaldayplanlab
   implements Serializable
 {
   private Integer labid;
   private String name;
   private String type;
   private String shape;
   private String strategytitle;
   private String isactive;
   private Set signaldayschedulelabs = new HashSet(0);
   private Set signaldayplanitems = new HashSet(0);
 
   public Signaldayplanlab()
   {
   }
 
   public Signaldayplanlab(String name, String type, String shape, String strategytitle, String isactive)
   {
     this.name = name;
     this.type = type;
     this.shape = shape;
     this.strategytitle = strategytitle;
     this.isactive = isactive;
   }
 
   public Signaldayplanlab(String name, String type, String shape, String strategytitle, String isactive, Set signaldayschedulelabs, Set signaldayplanitems)
   {
     this.name = name;
     this.type = type;
     this.shape = shape;
     this.strategytitle = strategytitle;
     this.isactive = isactive;
     this.signaldayschedulelabs = signaldayschedulelabs;
     this.signaldayplanitems = signaldayplanitems;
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
 
   public String getType() {
     return this.type;
   }
 
   public void setType(String type) {
     this.type = type;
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
 
   public Set getSignaldayschedulelabs() {
     return this.signaldayschedulelabs;
   }
 
   public void setSignaldayschedulelabs(Set signaldayschedulelabs) {
     this.signaldayschedulelabs = signaldayschedulelabs;
   }
 
   public Set getSignaldayplanitems() {
     return this.signaldayplanitems;
   }
 
   public void setSignaldayplanitems(Set signaldayplanitems) {
     this.signaldayplanitems = signaldayplanitems;
   }
 }

