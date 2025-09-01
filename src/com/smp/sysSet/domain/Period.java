 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.Date;
 
 public class Period
   implements Serializable
 {
   private Integer id;
   private Date time;
   private Short controlmode;
   private String isactive;
 
   public Period()
   {
   }
 
   public Period(Date time)
   {
     this.time = time;
   }
 
   public Period(Date time, Short controlmode, String isactive)
   {
     this.time = time;
     this.controlmode = controlmode;
     this.isactive = isactive;
   }
 
   public Integer getId()
   {
     return this.id;
   }
 
   public void setId(Integer id) {
     this.id = id;
   }
 
   public Date getTime() {
     return this.time;
   }
 
   public void setTime(Date time) {
     this.time = time;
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
 }

